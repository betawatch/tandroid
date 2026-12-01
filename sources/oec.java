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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class oec extends ka {
    public yf0 F;
    public lec J;
    public lec K;
    public int L;
    public boolean M;
    public lhc N;
    public boolean O;
    public final tb9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public lhc w;
    public final ysb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final fd P = new fd(this, 5);

    public oec(tb9 tb9Var, Context context, int i, int i2, boolean z, lhc lhcVar, ysb ysbVar) {
        this.d = tb9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = lhcVar;
        this.x = ysbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        edc H = fdc.H(i);
        return H != null && H.g();
    }

    @Override // sb9
    public boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        fdc G = G(yc9Var.b());
        if (i >= 10000) {
            edc H = fdc.H(i);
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
                lec lecVar = (lec) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(lecVar.a, lecVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final fdc G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (i < arrayList.size()) {
            return (fdc) arrayList.get(i);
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
            lec lecVar = (lec) arrayList.get(i2);
            if (i >= lecVar.a && i <= lecVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return ctb.v0(i, this.x);
    }

    public final boolean J(int i) {
        fdc G = G(i);
        fdc G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        lec lecVar = this.K;
        if (lecVar != null) {
            lecVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        lec lecVar = new lec();
        this.K = lecVar;
        lecVar.a = this.E.size();
        lec lecVar2 = this.K;
        lecVar2.b = -1;
        this.I.add(lecVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        tb9 tb9Var = this.d;
        if (tb9Var != null && tb9Var.g1() && tb9Var.getSectionsDrawBackground()) {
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
            case nr7.S /* 30 */:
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
        tb9 tb9Var = this.d;
        if (tb9Var == null || !tb9Var.e0()) {
            Q(z);
        } else {
            tb9Var.post(new a88((byte) 24, (Object) this, z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(yc9 yc9Var) {
        View view = yc9Var.a;
        if (view instanceof vsb) {
            ((vsb) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = aub.b;
            if (N(yc9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? ctb.h5 : ctb.d6));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        tb9 tb9Var = this.d;
        if (tb9Var == null || !tb9Var.e0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            lhc lhcVar = this.w;
            if (lhcVar != null) {
                lhcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(yc9 yc9Var, boolean z) {
        if (yc9Var != null) {
            View view = yc9Var.a;
            int i = yc9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((m59) view).setReorder(z);
            } else {
                edc H = fdc.H(i);
                if (H != null) {
                    H.a(this.d, view, G(yc9Var.b()));
                }
            }
        }
    }

    public final void S() {
        tb9 tb9Var = this.d;
        if (tb9Var != null) {
            ArrayList arrayList = tb9Var.L2;
            if (arrayList == null) {
                tb9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                lec lecVar = (lec) obj;
                tb9Var.L2.add(Long.valueOf(gl.v2(lecVar.a, lecVar.b)));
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
        lhc lhcVar = this.w;
        if (lhcVar != null) {
            lhcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        lec lecVar = this.J;
        if (lecVar != null) {
            lecVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            lec lecVar2 = this.J;
            if (lecVar2.a == lecVar2.b) {
                this.H.remove(lecVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        lec lecVar = new lec();
        this.J = lecVar;
        lecVar.a = this.E.size() + (this.G ? 1 : 0);
        lec lecVar2 = this.J;
        lecVar2.b = -1;
        this.H.add(lecVar2);
    }

    @Override // bc9
    public final int b() {
        return this.E.size();
    }

    @Override // bc9
    public final int d(int i) {
        fdc G = G(i);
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
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(yc9 yc9Var, int i) {
        String str;
        lqb lqbVar;
        ImageReceiver imageReceiver;
        long j;
        jq5 jq5Var;
        String str2;
        fdc fdcVar;
        long j2;
        boolean z;
        char c;
        long j3;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        tb9 tb9Var = this.d;
        ysb ysbVar = this.x;
        fdc G = G(i);
        fdc G2 = G(i + 1);
        fdc G3 = G(i - 1);
        if (G != null) {
            int i4 = yc9Var.f;
            View view = yc9Var.a;
            boolean J = J(i);
            P(yc9Var);
            if (i4 < 10000) {
                long j4 = 0;
                byte b = 2;
                str = "";
                switch (i4) {
                    case -5:
                        dd9 dd9Var = (dd9) view;
                        if (dd9Var.getChildCount() != (G.c == null ? 0 : 1) || dd9Var.getChildAt(0) != G.c) {
                            dd9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                gl.C2(view2);
                                dd9Var.addView(G.c, uxe.c(-1.0f, -1));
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
                                gl.C2(view3);
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? uxe.c(G.A, -1) : uxe.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        kec kecVar = (kec) view;
                        kecVar.setMinusHeight(G.A);
                        kecVar.setMinusPadding(azd.a(G.z, 1));
                        if (kecVar.getChildCount() != (G.c == null ? 0 : 1) || kecVar.getChildAt(0) != G.c) {
                            kecVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                gl.C2(view4);
                                kecVar.addView(G.c, uxe.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        mi5 mi5Var = (mi5) view;
                        mi5Var.setText(G.m);
                        mi5Var.b(G.g);
                        break;
                    case 2:
                        u2c u2cVar = (u2c) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                u2cVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            u2cVar.getClass();
                            ov6.d0(bgc.t0).f2(u2cVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            u2cVar.setEmojiStatic(i5);
                        } else {
                            u2cVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            u2cVar.a(charSequence3, G.p);
                            break;
                        } else {
                            u2cVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        vpb vpbVar = (vpb) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            vpbVar.x = vpbVar.getDefaultImageLeft();
                            vpbVar.s = vpbVar.c(false);
                            dra draVar = vpbVar.a;
                            draVar.l(charSequence4, false);
                            draVar.i(null);
                            hn hnVar = vpbVar.c;
                            vpbVar.R = null;
                            hnVar.c(null, false, true);
                            vpbVar.h.setVisibility(8);
                            hnVar.setVisibility(8);
                            vpbVar.d.setVisibility(8);
                            u69 u69Var = vpbVar.e;
                            u69Var.setVisibility(8);
                            u69Var.setPadding(0, gl.M(7.0f), 0, 0);
                            vpbVar.r = J;
                            vpbVar.setWillNotDraw(!J);
                            Switch r0 = vpbVar.f;
                            if (r0 != null) {
                                r0.setVisibility(8);
                            }
                            vpbVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            vpbVar.x = vpbVar.getDefaultImageLeft();
                            vpbVar.s = vpbVar.c(false);
                            dra draVar2 = vpbVar.a;
                            draVar2.l(charSequence5, false);
                            draVar2.i(null);
                            hn hnVar2 = vpbVar.c;
                            vpbVar.R = null;
                            hnVar2.c(null, false, true);
                            vpbVar.h.setVisibility(8);
                            hnVar2.setVisibility(8);
                            vpbVar.d.setVisibility(8);
                            u69 u69Var2 = vpbVar.e;
                            u69Var2.setVisibility(8);
                            u69Var2.setPadding(0, gl.M(7.0f), 0, 0);
                            vpbVar.r = J;
                            vpbVar.setWillNotDraw(!J);
                            Switch r02 = vpbVar.f;
                            if (r02 != null) {
                                r02.setVisibility(8);
                            }
                            vpbVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    vpbVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        vpbVar.k(charSequence6, J);
                                    } else {
                                        vpbVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                vpbVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    vpbVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    vpbVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = ctb.q6;
                            vpbVar.g(i9, i9);
                        } else if (G.s) {
                            vpbVar.g(ctb.q7, ctb.p7);
                        } else {
                            vpbVar.g(ctb.m6, ctb.G6);
                        }
                        vpbVar.h(45, G.u, true);
                        vpbVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        zpb zpbVar = (zpb) view;
                        if (zpbVar.b == G.d) {
                            zpbVar.setChecked(G.e);
                        }
                        zpbVar.e(null, G.g);
                        zpbVar.f(G.m, G.e, J);
                        zpbVar.b = G.d;
                        if (i4 == 9) {
                            aub.h(G.e ? ctb.f6 : ctb.e6, null, view);
                            break;
                        }
                        break;
                    case 5:
                        zs7 zs7Var = (zs7) view;
                        CharSequence charSequence9 = G.n;
                        zs7Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((zs7) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            lqb lqbVar2 = (lqb) view;
                            if (TextUtils.isEmpty(G.m)) {
                                lqbVar2.setFixedSize(i4 == 8 ? nr7.w3 : 12);
                                lqbVar2.setText("");
                            } else {
                                lqbVar2.setFixedSize(0);
                                lqbVar2.setText(G.m);
                            }
                            if (G.r) {
                                lqbVar2.setTextGravity(17);
                                lqbVar2.getTextView().setWidth(Math.min(lj5.a(lqbVar2.getText(), lqbVar2.getTextView().getPaint()), gl.q.x - gl.M(60.0f)));
                                lqbVar2.getTextView().setPadding(0, gl.M(17.0f), 0, gl.M(17.0f));
                                lqbVar = lqbVar2;
                            } else {
                                lqbVar2.setTextGravity(8388611);
                                lqbVar2.getTextView().setMinWidth(0);
                                lqbVar2.getTextView().setMaxWidth(gl.q.x);
                                lqbVar2.getTextView().setPadding(0, gl.M(10.0f), 0, gl.M(17.0f));
                                lqbVar = lqbVar2;
                            }
                        } else if (i4 == 38) {
                            om2 om2Var = (om2) view;
                            CharSequence charSequence10 = G.p;
                            boolean z2 = G.f;
                            om2Var.a.setText(charSequence10);
                            View view5 = om2Var.b;
                            view5.animate().cancel();
                            view5.animate().rotation(z2 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(q53.h).start();
                            if (G.r) {
                                om2Var.setColor(ctb.q6);
                                lqbVar = om2Var;
                            } else if (G.s) {
                                om2Var.setColor(ctb.p7);
                                lqbVar = om2Var;
                            } else {
                                om2Var.setColor(ctb.G6);
                                lqbVar = om2Var;
                            }
                        } else {
                            lqbVar = null;
                        }
                        boolean z3 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z4 = (G2 == null || K(G2.a)) ? false : true;
                        if (!tb9Var.g1()) {
                            Drawable V0 = ctb.V0(this.e, z3 ? z4 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z4 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, ctb.v0(ctb.b7, ysbVar));
                            if (!this.n) {
                                lqbVar.setBackground(V0);
                                break;
                            } else {
                                int i10 = ctb.i5;
                                lqbVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == ctb.v0(i10, ysbVar) ? new nec(i10, ysbVar) : new ColorDrawable(I(i10)), V0}));
                                break;
                            }
                        } else {
                            lqbVar.setBackground(null);
                            break;
                        }
                        break;
                    case 10:
                        hh3 hh3Var = (hh3) view;
                        int i11 = hh3Var.a;
                        TextView textView = hh3Var.b;
                        TextView textView2 = hh3Var.c;
                        RadioButton radioButton = hh3Var.d;
                        if (i11 == G.d) {
                            radioButton.a(G.e, true);
                            hh3Var.a(G.g, true);
                        } else {
                            hh3Var.a(G.g, false);
                        }
                        boolean isEmpty3 = TextUtils.isEmpty(G.o);
                        CharSequence charSequence11 = G.m;
                        if (isEmpty3) {
                            boolean z5 = G.e;
                            textView2.setVisibility(8);
                            textView.setText(charSequence11);
                            radioButton.a(z5, false);
                            hh3Var.e = J;
                            hh3Var.b();
                            hh3Var.setWillNotDraw(!J);
                        } else {
                            CharSequence charSequence12 = G.o;
                            boolean z6 = G.e;
                            textView2.setVisibility(0);
                            textView2.setText(charSequence12);
                            textView.setText(charSequence11);
                            radioButton.a(z6, false);
                            hh3Var.e = J;
                            hh3Var.b();
                            hh3Var.setWillNotDraw(!J);
                        }
                        hh3Var.a = G.d;
                        break;
                    case 11:
                    case 12:
                        yfc yfcVar = (yfc) view;
                        yfcVar.g(i3, G, J);
                        if (i4 == 12) {
                            yfcVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        yfc yfcVar2 = (yfc) view;
                        yfcVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        yfcVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        yfcVar2.setAddButtonVisible(!G.e);
                        yfcVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        yra yraVar = (yra) view;
                        yraVar.b(G.A, null, G.q);
                        yraVar.setMinAllowedIndex((int) G.C);
                        yraVar.setCallback(new yxb(G, (byte) 5));
                        break;
                    case 15:
                        asa asaVar = (asa) view;
                        asaVar.d(G.A, (zra) G.H, G.D);
                        asaVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        m59 m59Var = (m59) view;
                        m59Var.d.a(G.e, false);
                        m59Var.setReorder(this.O);
                        Object obj3 = G.H;
                        if (obj3 instanceof q59) {
                            m59Var.a((q59) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        l59 l59Var = (l59) view;
                        l59Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof q59) {
                            q59 q59Var = (q59) obj4;
                            bc0 bc0Var = l59Var.a;
                            int[] iArr = l59Var.r;
                            TextView textView3 = l59Var.d;
                            ImageReceiver imageReceiver2 = l59Var.b;
                            int i12 = bgc.t0;
                            l59Var.c.setText(fg7.s1(i12).A1(bgc.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            a87 a87Var = q59Var.e;
                            if (a87Var != null) {
                                spannableStringBuilder.append(zw3.m(a87Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (q59Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = gl.q.x - gl.M(80.0f);
                                int a = q59Var.a() - 1;
                                int i13 = t0.d;
                                SpannableString spannableString = new SpannableString("+");
                                t0 t0Var = new t0(a);
                                iArr[0] = (int) (t0Var.c.c + gl.M(10.0f));
                                spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, textView3.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
                                if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                                    spannableStringBuilder2.append((CharSequence) "  ");
                                }
                                spannableStringBuilder2.append((CharSequence) spannableString);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            textView3.setText(spannableStringBuilder);
                            TLRPC.MessageMedia m1 = a87.m1(q59Var.e);
                            if (m1 != null) {
                                TLRPC.Photo photo = m1.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = vd4.x(photo.sizes, gl.M(36.0f), true, null, true);
                                    jq5 f = jq5.f(x, m1.photo);
                                    a87 a87Var2 = q59Var.e;
                                    imageReceiver2.c0(f, "36_36", a87Var2.I1, x == null ? 0L : x.size, null, a87Var2, 0);
                                    imageReceiver2.q0(gl.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = m1.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize x2 = vd4.x(document2.thumbs, gl.M(36.0f), true, null, true);
                                        TLRPC.Document document3 = m1.document;
                                        if (x2 == null) {
                                            jq5 b2 = jq5.b(document3);
                                            j = m1.document.size;
                                            str2 = "g";
                                            jq5Var = b2;
                                        } else {
                                            jq5 f2 = jq5.f(x2, document3);
                                            j = x2.size;
                                            jq5Var = f2;
                                            str2 = "36_36";
                                        }
                                        long j5 = j;
                                        a87 a87Var3 = q59Var.e;
                                        imageReceiver3.c0(jq5Var, str2, a87Var3.I1, j5, null, a87Var3, 0);
                                        imageReceiver3.q0(gl.M(6.0f));
                                    }
                                }
                                l59Var.s = J;
                                l59Var.invalidate();
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            bc0Var.q(bgc.h(i12).f());
                            imageReceiver.U(bgc.h(i12).f(), bc0Var, null);
                            imageReceiver.q0(gl.M(56.0f));
                            l59Var.s = J;
                            l59Var.invalidate();
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        t6b t6bVar = (t6b) view;
                        int i14 = G.A;
                        h6b h6bVar = (h6b) G.H;
                        jp1 jp1Var = new jp1(this, G, b);
                        t6bVar.y = i14;
                        t6bVar.E = jp1Var;
                        t6bVar.e(h6bVar, false);
                        break;
                    case 24:
                        ((uj1) view).set((tj1) G.H);
                        break;
                    case 25:
                        vj1 vj1Var = (vj1) view;
                        TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction = (TL_stats.BroadcastRevenueTransaction) G.H;
                        fm fmVar = vj1Var.b;
                        ysb ysbVar2 = vj1Var.a;
                        TextView textView4 = vj1Var.c;
                        TextView textView5 = vj1Var.d;
                        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal) {
                            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
                            textView4.setText(ve6.M0(2131748101, null));
                            if (tL_broadcastRevenueTransactionWithdrawal.pending) {
                                textView5.setText(ve6.M0(2131748104, null));
                                z = false;
                                fdcVar = G;
                            } else {
                                z = tL_broadcastRevenueTransactionWithdrawal.failed;
                                fdcVar = G;
                                textView5.setText(ve6.Q(tL_broadcastRevenueTransactionWithdrawal.date).concat(z ? " — ".concat(ve6.M0(2131748105, null)) : ""));
                            }
                            j2 = tL_broadcastRevenueTransactionWithdrawal.amount;
                            c = 65535;
                        } else {
                            fdcVar = G;
                            if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds)) {
                                if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                                    textView4.setText(ve6.M0(2131748102, null));
                                    textView5.setText(ve6.Q(r4.from_date));
                                    j2 = ((TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction).amount;
                                }
                                G = fdcVar;
                                break;
                            } else {
                                textView4.setText(ve6.M0(2131748103, null));
                                textView5.setText(ve6.Q(r4.from_date) + " - " + ve6.Q(r4.to_date));
                                j2 = ((TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction).amount;
                            }
                            z = false;
                            c = 1;
                        }
                        aub.X(textView5, z ? ctb.p7 : ctb.y6, ysbVar2);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) (c < 0 ? "-" : "+"));
                        spannableStringBuilder3.append((CharSequence) "TON ");
                        spannableStringBuilder3.append((CharSequence) vj1Var.e.format(Math.abs(j2) / 1.0E9d));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder3, ".");
                        if (indexOf >= 0) {
                            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.15f), 0, indexOf + 1, 33);
                        }
                        fmVar.setText(wj1.L(spannableStringBuilder3, fmVar.getPaint(), 1.1f, gl.M(0.33f), false));
                        aub.X(fmVar, c < 0 ? ctb.q7 : ctb.l8, ysbVar2);
                        vj1Var.f = J;
                        vj1Var.setWillNotDraw(!J);
                        G = fdcVar;
                    case 27:
                        xeb xebVar = (xeb) view;
                        long j6 = xebVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof TLRPC.User)) {
                            if (obj5 instanceof TLRPC.Chat) {
                                j3 = -((TLRPC.Chat) obj5).id;
                            }
                            boolean z7 = j6 != j4;
                            xebVar.d(false, true);
                            xebVar.set(G.H);
                            xebVar.f.setVisibility(8);
                            xebVar.h.setVisibility(0);
                            xebVar.c(G.e, z7);
                            xebVar.setDivider(J);
                            break;
                        } else {
                            j3 = ((TLRPC.User) obj5).id;
                        }
                        j4 = j3;
                        if (j6 != j4) {
                        }
                        xebVar.d(false, true);
                        xebVar.set(G.H);
                        xebVar.f.setVisibility(8);
                        xebVar.h.setVisibility(0);
                        xebVar.c(G.e, z7);
                        xebVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            aub.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            aub.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((mec) view).setHeight(G.A);
                        break;
                    case 29:
                        x41 x41Var = (x41) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof y41) {
                            dra draVar3 = x41Var.c;
                            rua ruaVar = x41Var.b;
                            x41Var.e = J;
                            TL_account.TL_businessChatLink tL_businessChatLink = ((y41) obj6).a;
                            x41Var.f = tL_businessChatLink;
                            boolean isEmpty4 = TextUtils.isEmpty(tL_businessChatLink.title);
                            dra draVar4 = x41Var.a;
                            TL_account.TL_businessChatLink tL_businessChatLink2 = x41Var.f;
                            if (isEmpty4) {
                                String str4 = tL_businessChatLink2.link;
                                d51[] d51VarArr = d51.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                draVar4.l(str4, false);
                            } else {
                                draVar4.l(tL_businessChatLink2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(x41Var.f.message);
                            TL_account.TL_businessChatLink tL_businessChatLink3 = x41Var.f;
                            ov6.h(tL_businessChatLink3.entities, tL_businessChatLink3.message, spannableStringBuilder4, -1);
                            CharSequence m = zw3.m(spannableStringBuilder4, ruaVar.getPaint().getFontMetricsInt(), false, null, 0);
                            a87.A5(m, x41Var.f.entities, ruaVar.getPaint().getFontMetricsInt(), false);
                            ruaVar.setText(m);
                            int i15 = x41Var.f.views;
                            if (i15 == 0) {
                                draVar3.l(ve6.a0(null, null, 2131747950, new Object[0]), false);
                            } else {
                                draVar3.l(ve6.G(i15, "Clicks", new Object[0]), false);
                            }
                            draVar3.requestLayout();
                            x41Var.invalidate();
                            break;
                        }
                        break;
                    case nr7.S /* 30 */:
                        arb arbVar = (arb) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        arbVar.b.l(charSequence14, false);
                        arbVar.a.setImageResource(i16);
                        arbVar.setDivider(J);
                        aub.h(ctb.h5, this.P, arbVar);
                        break;
                    case 31:
                        n85 n85Var = (n85) view;
                        if (!TextUtils.equals(n85Var.getText(), G.m)) {
                            n85Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            n85Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        tz8 tz8Var = (tz8) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof TLRPC.User) && (i2 = ((TLRPC.User) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = ve6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof TLRPC.Chat)) {
                                }
                                String str5 = str;
                                boolean z8 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof shc) {
                                }
                                tz8Var.D0 = z8;
                                tz8Var.E0 = r11;
                                tz8Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                tz8Var.y(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                tz8Var.x(G.e, false);
                                tz8Var.N = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str52 = str;
                            boolean z82 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof shc) {
                            }
                            tz8Var.D0 = z82;
                            tz8Var.E0 = r11;
                            tz8Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            tz8Var.y(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            tz8Var.x(G.e, false);
                            tz8Var.N = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof TLRPC.User ? ogc.p((TLRPC.User) obj7) : obj7 instanceof TLRPC.Chat ? ae2.K((TLRPC.Chat) obj7, false) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof TLRPC.Chat)) {
                                        TLRPC.Chat chat = (TLRPC.Chat) obj7;
                                        if (chat.participants_count != 0) {
                                            String H = (!ae2.T(chat) || chat.megagroup) ? ve6.H(' ', "Members", chat.participants_count) : ve6.H(' ', "Subscribers", chat.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str = chat.title;
                                    } else if (obj7 instanceof TLRPC.User) {
                                        str = ogc.r((TLRPC.User) obj7);
                                    }
                                    String str522 = str;
                                    boolean z822 = G.u;
                                    Object obj822 = G.I;
                                    shc shcVar = obj822 instanceof shc ? (shc) obj822 : null;
                                    tz8Var.D0 = z822;
                                    tz8Var.E0 = shcVar;
                                    tz8Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    tz8Var.y(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    tz8Var.x(G.e, false);
                                    tz8Var.N = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str5222 = str;
                            boolean z8222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof shc) {
                            }
                            tz8Var.D0 = z8222;
                            tz8Var.E0 = shcVar;
                            tz8Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            tz8Var.y(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            tz8Var.x(G.e, false);
                            tz8Var.N = J;
                        }
                        break;
                    case 33:
                        tg3 tg3Var = (tg3) view;
                        Object obj9 = G.H;
                        a87 a87Var4 = obj9 instanceof a87 ? (a87) obj9 : null;
                        tg3Var.t2 = J;
                        if (a87Var4 != null) {
                            tg3Var.e0(a87.B0(a87Var4.k), a87Var4, a87Var4.k.date, false, false);
                            break;
                        } else {
                            tg3Var.e0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((sm4) view).setViewType(G.A);
                        break;
                    case 35:
                    case 36:
                    case 41:
                        vh2 vh2Var = (vh2) view;
                        vh2Var.setPad(G.i);
                        vh2Var.e(G.m, "", G.e, J, vh2Var.a == G.d);
                        vh2Var.a = G.d;
                        vh2Var.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 36 || i4 == 41) {
                            boolean z9 = G.f;
                            CharSequence charSequence16 = G.p;
                            View.OnClickListener onClickListener = G.E;
                            uh2 uh2Var = vh2Var.w;
                            if (uh2Var != null) {
                                hn hnVar3 = (hn) uh2Var.c;
                                hnVar3.a();
                                hnVar3.setText(charSequence16);
                                View view6 = uh2Var.d;
                                view6.animate().cancel();
                                view6.animate().rotation(z9 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(q53.h).start();
                                if (onClickListener != null) {
                                    uh2Var.setOnClickListener(onClickListener);
                                    break;
                                }
                            }
                        }
                        break;
                    case 37:
                        vh2 vh2Var2 = (vh2) view;
                        vh2Var2.setPad(G.i);
                        vh2Var2.setUserOrChat((TLObject) G.H);
                        vh2Var2.c(G.e, vh2Var2.a == G.d);
                        vh2Var2.a = G.d;
                        vh2Var2.setNeedDivider(J);
                        break;
                    case 39:
                    case 40:
                        ypb ypbVar = (ypb) view;
                        ypbVar.d(G.m.toString(), G.e, J, ypbVar.a == G.d);
                        ypbVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = ypbVar.getCheckBox();
                        int i17 = G.A == 0 ? ctb.M6 : ctb.r7;
                        int i18 = ctb.N6;
                        int i19 = ctb.d6;
                        checkBox.d(i17, i18, i19, i19);
                        ypbVar.a = G.d;
                        ypbVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                ypbVar.a(new xbc(G, ypbVar, (byte) 6), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = ypbVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        mi5 mi5Var2 = (mi5) view;
                        mi5Var2.c(G.p, mi5Var2.a == G.d);
                        mi5Var2.a = G.d;
                        break;
                    case 43:
                        trb trbVar = (trb) view;
                        trbVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                trbVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                trbVar.b(charSequence17, J);
                            }
                        }
                        trbVar.setIcon(G.k);
                        break;
                    case 44:
                        ((x69) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                edc H2 = fdc.H(i4);
                if (H2 != null) {
                    H2.b(yc9Var.a, G, J, this, tb9Var instanceof tec ? (tec) tb9Var : null);
                }
            }
            shc shcVar2 = G.G;
            if (shcVar2 != null) {
                shcVar2.a(view);
            }
        }
    }

    @Override // bc9
    public yc9 x(ViewGroup viewGroup, int i) {
        View dd9Var;
        View mi5Var;
        View mi5Var2;
        zpb zpbVar;
        View view;
        int i2;
        boolean z = this.n;
        int i3 = z ? ctb.h5 : ctb.d6;
        tb9 tb9Var = this.d;
        ysb ysbVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            byte b = 21;
            int i4 = 8;
            switch (i) {
                case -5:
                    dd9Var = new dd9(context);
                    dd9Var.setTag(-33024);
                    mi5Var = dd9Var;
                    break;
                case -4:
                case -1:
                    dd9Var = new aw8(context, (byte) 20);
                    if (i == -4) {
                        dd9Var.setTag(-33024);
                    }
                    mi5Var = dd9Var;
                    break;
                case -3:
                    kec kecVar = new kec(context);
                    kecVar.a = 0;
                    mi5Var = kecVar;
                    break;
                case -2:
                    mi5Var = new aw8(context, b);
                    break;
                case 0:
                    if (!z) {
                        mi5Var = new mi5(context, ysbVar);
                        break;
                    } else {
                        mi5Var = new mi5(this.e, ctb.L6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    mi5Var2 = new mi5(this.e, ctb.G6, 17, 15, false, this.x);
                    mi5Var = mi5Var2;
                    break;
                case 2:
                    mi5Var = new u2c(context, ysbVar);
                    break;
                case 3:
                    vpb vpbVar = new vpb(context, ysbVar);
                    vpbVar.setCompactLayout(this.s);
                    mi5Var = vpbVar;
                    break;
                case 4:
                case 9:
                    zpb zpbVar2 = new zpb(context, ysbVar);
                    if (i == 9) {
                        zpbVar2.setDrawCheckRipple(true);
                        zpbVar = zpbVar2;
                        zpbVar.d(ctb.g6, ctb.O6, ctb.P6, ctb.Q6, ctb.R6);
                        zpbVar.setTypeface(gl.o());
                        zpbVar.setHeight(56);
                    } else {
                        zpbVar = zpbVar2;
                    }
                    mi5Var = zpbVar;
                    break;
                case 5:
                case 6:
                    mi5Var = new zs7(this.e, 21, 60, i == 6, this.x);
                    break;
                case 7:
                case 8:
                default:
                    mi5Var = new lqb(context, ysbVar);
                    break;
                case 10:
                    hh3 hh3Var = new hh3(context);
                    hh3Var.f = 23;
                    TextView textView = new TextView(context);
                    hh3Var.b = textView;
                    aub.X(textView, ctb.G6, null);
                    yo8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((ve6.a0 ? 5 : 3) | 16);
                    boolean z2 = ve6.a0;
                    hh3Var.addView(textView, uxe.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    hh3Var.c = textView2;
                    aub.X(textView2, ctb.I6, null);
                    yo8.w(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((ve6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    hh3Var.addView(textView2, uxe.d(-2, -1.0f, (ve6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    hh3Var.d = radioButton;
                    radioButton.setSize(gl.M(20.0f));
                    aub.O(radioButton, ctb.g7, ctb.h7, null);
                    hh3Var.addView(radioButton, uxe.d(22, 22.0f, (ve6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    hh3Var.b();
                    hh3Var.setHorizontalPadding(21);
                    mi5Var = hh3Var;
                    break;
                case 11:
                case 12:
                    yfc yfcVar = new yfc(context, 6, i != 12 ? 0 : 3, false);
                    yfcVar.setSelfAsSavedMessages(true);
                    mi5Var = yfcVar;
                    break;
                case 13:
                    mi5Var2 = new yfc(6, 0, null, this.e, false, true);
                    mi5Var = mi5Var2;
                    break;
                case 14:
                    mi5Var = new yra(context, ysbVar);
                    break;
                case 15:
                    mi5Var = new asa(context, ysbVar);
                    break;
                case 16:
                    mi5Var = new m59(ysbVar, context, this.N != null);
                    break;
                case 17:
                    mi5Var = new l59(context, ysbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new yf0((ysb) null);
                    }
                    view = new t6b(this.e, this.f, i - 18, this.F, this.h);
                    mi5Var = view;
                    break;
                case 24:
                    mi5Var = new uj1(context, ysbVar);
                    break;
                case 25:
                    mi5Var = new vj1(context, ysbVar);
                    break;
                case 26:
                    mi5 mi5Var3 = new mi5(this.e, ctb.G6, 23, 20, 0, false, false, this.x);
                    mi5Var3.setTextSize(20.0f);
                    mi5Var = mi5Var3;
                    break;
                case 27:
                    xeb xebVar = new xeb(context, ysbVar);
                    xebVar.d(false, false);
                    mi5Var = xebVar;
                    break;
                case 28:
                    dd9Var = new mec(context);
                    dd9Var.setTag(-33024);
                    mi5Var = dd9Var;
                    break;
                case 29:
                    mi5Var = new x41(context, ysbVar);
                    break;
                case nr7.S /* 30 */:
                    mi5Var = new arb(context, ysbVar);
                    break;
                case 31:
                    if (tb9Var != null && tb9Var.g1()) {
                        n85 n85Var = new n85(28, ysbVar, context);
                        n85Var.setNoBackground(true);
                        mi5Var = n85Var;
                        break;
                    } else {
                        mi5Var = new n85(context, ysbVar);
                        break;
                    }
                case 32:
                    mi5Var = new tz8(context, null);
                    break;
                case 33:
                    mi5Var = new tg3(context, true);
                    break;
                case 34:
                    sm4 sm4Var = new sm4(context, ysbVar);
                    sm4Var.setIsSingleCell(true);
                    mi5Var = sm4Var;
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
                        vh2 vh2Var = new vh2(this.e, i2, 21, true, this.x);
                        vh2Var.getCheckBoxRound().b(ctb.V6, ctb.g7, ctb.k7);
                        view = vh2Var;
                        mi5Var = view;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    vh2 vh2Var2 = new vh2(this.e, i2, 21, true, this.x);
                    vh2Var2.getCheckBoxRound().b(ctb.V6, ctb.g7, ctb.k7);
                    view = vh2Var2;
                    mi5Var = view;
                case 38:
                    mi5Var = new om2(context, ysbVar);
                    break;
                case 39:
                case 40:
                    mi5Var = new ypb(context);
                    break;
                case 42:
                    mi5Var = new mi5(this.e, ctb.L6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    mi5Var = new trb(0, ysbVar, context);
                    break;
                case 44:
                    mi5Var = new x69(context, false);
                    break;
            }
        } else {
            edc H = fdc.H(i);
            mi5Var = H != null ? H.d(context, tb9Var, this.f, ysbVar) : new View(context);
        }
        if (N(i)) {
            aub.h(i3, this.P, mi5Var);
        }
        return new db9(mi5Var);
    }

    @Override // bc9
    public void y(yc9 yc9Var) {
        R(yc9Var, this.O);
        P(yc9Var);
    }
}
