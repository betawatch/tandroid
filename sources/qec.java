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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class qec extends ka {
    public yf0 F;
    public nec J;
    public nec K;
    public int L;
    public boolean M;
    public ohc N;
    public boolean O;
    public final ub9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public ohc w;
    public final atb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final fd P = new fd(this, 5);

    public qec(ub9 ub9Var, Context context, int i, int i2, boolean z, ohc ohcVar, atb atbVar) {
        this.d = ub9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = ohcVar;
        this.x = atbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        gdc H = hdc.H(i);
        return H != null && H.g();
    }

    @Override // tb9
    public boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        hdc G = G(zc9Var.b());
        if (i >= 10000) {
            gdc H = hdc.H(i);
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
                nec necVar = (nec) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(necVar.a, necVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final hdc G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (i < arrayList.size()) {
            return (hdc) arrayList.get(i);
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
            nec necVar = (nec) arrayList.get(i2);
            if (i >= necVar.a && i <= necVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return etb.v0(i, this.x);
    }

    public final boolean J(int i) {
        hdc G = G(i);
        hdc G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        nec necVar = this.K;
        if (necVar != null) {
            necVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        nec necVar = new nec();
        this.K = necVar;
        necVar.a = this.E.size();
        nec necVar2 = this.K;
        necVar2.b = -1;
        this.I.add(necVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        ub9 ub9Var = this.d;
        if (ub9Var != null && ub9Var.g1() && ub9Var.getSectionsDrawBackground()) {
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
            case or7.S /* 30 */:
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
        ub9 ub9Var = this.d;
        if (ub9Var == null || !ub9Var.e0()) {
            Q(z);
        } else {
            ub9Var.post(new b88((byte) 24, (Object) this, z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(zc9 zc9Var) {
        View view = zc9Var.a;
        if (view instanceof xsb) {
            ((xsb) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = cub.b;
            if (N(zc9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? etb.h5 : etb.d6));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        ub9 ub9Var = this.d;
        if (ub9Var == null || !ub9Var.e0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            ohc ohcVar = this.w;
            if (ohcVar != null) {
                ohcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(zc9 zc9Var, boolean z) {
        if (zc9Var != null) {
            View view = zc9Var.a;
            int i = zc9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((o59) view).setReorder(z);
            } else {
                gdc H = hdc.H(i);
                if (H != null) {
                    H.a(this.d, view, G(zc9Var.b()));
                }
            }
        }
    }

    public final void S() {
        ub9 ub9Var = this.d;
        if (ub9Var != null) {
            ArrayList arrayList = ub9Var.L2;
            if (arrayList == null) {
                ub9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                nec necVar = (nec) obj;
                ub9Var.L2.add(Long.valueOf(gl.v2(necVar.a, necVar.b)));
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
        ohc ohcVar = this.w;
        if (ohcVar != null) {
            ohcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        nec necVar = this.J;
        if (necVar != null) {
            necVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            nec necVar2 = this.J;
            if (necVar2.a == necVar2.b) {
                this.H.remove(necVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        nec necVar = new nec();
        this.J = necVar;
        necVar.a = this.E.size() + (this.G ? 1 : 0);
        nec necVar2 = this.J;
        necVar2.b = -1;
        this.H.add(necVar2);
    }

    @Override // cc9
    public final int b() {
        return this.E.size();
    }

    @Override // cc9
    public final int d(int i) {
        hdc G = G(i);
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
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(zc9 zc9Var, int i) {
        String str;
        nqb nqbVar;
        ImageReceiver imageReceiver;
        long j;
        iq5 iq5Var;
        String str2;
        hdc hdcVar;
        long j2;
        boolean z;
        char c;
        long j3;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        ub9 ub9Var = this.d;
        atb atbVar = this.x;
        hdc G = G(i);
        hdc G2 = G(i + 1);
        hdc G3 = G(i - 1);
        if (G != null) {
            int i4 = zc9Var.f;
            View view = zc9Var.a;
            boolean J = J(i);
            P(zc9Var);
            if (i4 < 10000) {
                long j4 = 0;
                byte b = 2;
                str = "";
                switch (i4) {
                    case -5:
                        ed9 ed9Var = (ed9) view;
                        if (ed9Var.getChildCount() != (G.c == null ? 0 : 1) || ed9Var.getChildAt(0) != G.c) {
                            ed9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                gl.C2(view2);
                                ed9Var.addView(G.c, vxe.c(-1.0f, -1));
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
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? vxe.c(G.A, -1) : vxe.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        mec mecVar = (mec) view;
                        mecVar.setMinusHeight(G.A);
                        mecVar.setMinusPadding(bzd.a(G.z, 1));
                        if (mecVar.getChildCount() != (G.c == null ? 0 : 1) || mecVar.getChildAt(0) != G.c) {
                            mecVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                gl.C2(view4);
                                mecVar.addView(G.c, vxe.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        li5 li5Var = (li5) view;
                        li5Var.setText(G.m);
                        li5Var.b(G.g);
                        break;
                    case 2:
                        w2c w2cVar = (w2c) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                w2cVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            w2cVar.getClass();
                            nv6.d0(dgc.t0).f2(w2cVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            w2cVar.setEmojiStatic(i5);
                        } else {
                            w2cVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            w2cVar.a(charSequence3, G.p);
                            break;
                        } else {
                            w2cVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        xpb xpbVar = (xpb) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            xpbVar.x = xpbVar.getDefaultImageLeft();
                            xpbVar.s = xpbVar.c(false);
                            era eraVar = xpbVar.a;
                            eraVar.l(charSequence4, false);
                            eraVar.i(null);
                            hn hnVar = xpbVar.c;
                            xpbVar.R = null;
                            hnVar.c(null, false, true);
                            xpbVar.h.setVisibility(8);
                            hnVar.setVisibility(8);
                            xpbVar.d.setVisibility(8);
                            w69 w69Var = xpbVar.e;
                            w69Var.setVisibility(8);
                            w69Var.setPadding(0, gl.M(7.0f), 0, 0);
                            xpbVar.r = J;
                            xpbVar.setWillNotDraw(!J);
                            Switch r0 = xpbVar.f;
                            if (r0 != null) {
                                r0.setVisibility(8);
                            }
                            xpbVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            xpbVar.x = xpbVar.getDefaultImageLeft();
                            xpbVar.s = xpbVar.c(false);
                            era eraVar2 = xpbVar.a;
                            eraVar2.l(charSequence5, false);
                            eraVar2.i(null);
                            hn hnVar2 = xpbVar.c;
                            xpbVar.R = null;
                            hnVar2.c(null, false, true);
                            xpbVar.h.setVisibility(8);
                            hnVar2.setVisibility(8);
                            xpbVar.d.setVisibility(8);
                            w69 w69Var2 = xpbVar.e;
                            w69Var2.setVisibility(8);
                            w69Var2.setPadding(0, gl.M(7.0f), 0, 0);
                            xpbVar.r = J;
                            xpbVar.setWillNotDraw(!J);
                            Switch r02 = xpbVar.f;
                            if (r02 != null) {
                                r02.setVisibility(8);
                            }
                            xpbVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    xpbVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        xpbVar.k(charSequence6, J);
                                    } else {
                                        xpbVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                xpbVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    xpbVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    xpbVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = etb.q6;
                            xpbVar.g(i9, i9);
                        } else if (G.s) {
                            xpbVar.g(etb.q7, etb.p7);
                        } else {
                            xpbVar.g(etb.m6, etb.G6);
                        }
                        xpbVar.h(45, G.u, true);
                        xpbVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        bqb bqbVar = (bqb) view;
                        if (bqbVar.b == G.d) {
                            bqbVar.setChecked(G.e);
                        }
                        bqbVar.e(null, G.g);
                        bqbVar.f(G.m, G.e, J);
                        bqbVar.b = G.d;
                        if (i4 == 9) {
                            cub.h(G.e ? etb.f6 : etb.e6, null, view);
                            break;
                        }
                        break;
                    case 5:
                        at7 at7Var = (at7) view;
                        CharSequence charSequence9 = G.n;
                        at7Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((at7) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            nqb nqbVar2 = (nqb) view;
                            if (TextUtils.isEmpty(G.m)) {
                                nqbVar2.setFixedSize(i4 == 8 ? or7.w3 : 12);
                                nqbVar2.setText("");
                            } else {
                                nqbVar2.setFixedSize(0);
                                nqbVar2.setText(G.m);
                            }
                            if (G.r) {
                                nqbVar2.setTextGravity(17);
                                nqbVar2.getTextView().setWidth(Math.min(kj5.a(nqbVar2.getText(), nqbVar2.getTextView().getPaint()), gl.q.x - gl.M(60.0f)));
                                nqbVar2.getTextView().setPadding(0, gl.M(17.0f), 0, gl.M(17.0f));
                                nqbVar = nqbVar2;
                            } else {
                                nqbVar2.setTextGravity(8388611);
                                nqbVar2.getTextView().setMinWidth(0);
                                nqbVar2.getTextView().setMaxWidth(gl.q.x);
                                nqbVar2.getTextView().setPadding(0, gl.M(10.0f), 0, gl.M(17.0f));
                                nqbVar = nqbVar2;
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
                                om2Var.setColor(etb.q6);
                                nqbVar = om2Var;
                            } else if (G.s) {
                                om2Var.setColor(etb.p7);
                                nqbVar = om2Var;
                            } else {
                                om2Var.setColor(etb.G6);
                                nqbVar = om2Var;
                            }
                        } else {
                            nqbVar = null;
                        }
                        boolean z3 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z4 = (G2 == null || K(G2.a)) ? false : true;
                        if (!ub9Var.g1()) {
                            Drawable V0 = etb.V0(this.e, z3 ? z4 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z4 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, etb.v0(etb.b7, atbVar));
                            if (!this.n) {
                                nqbVar.setBackground(V0);
                                break;
                            } else {
                                int i10 = etb.i5;
                                nqbVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == etb.v0(i10, atbVar) ? new pec(i10, atbVar) : new ColorDrawable(I(i10)), V0}));
                                break;
                            }
                        } else {
                            nqbVar.setBackground(null);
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
                        agc agcVar = (agc) view;
                        agcVar.g(i3, G, J);
                        if (i4 == 12) {
                            agcVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        agc agcVar2 = (agc) view;
                        agcVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        agcVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        agcVar2.setAddButtonVisible(!G.e);
                        agcVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        zra zraVar = (zra) view;
                        zraVar.b(G.A, null, G.q);
                        zraVar.setMinAllowedIndex((int) G.C);
                        zraVar.setCallback(new lyb(G, (byte) 4));
                        break;
                    case 15:
                        bsa bsaVar = (bsa) view;
                        bsaVar.d(G.A, (asa) G.H, G.D);
                        bsaVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        o59 o59Var = (o59) view;
                        o59Var.d.a(G.e, false);
                        o59Var.setReorder(this.O);
                        Object obj3 = G.H;
                        if (obj3 instanceof s59) {
                            o59Var.a((s59) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        n59 n59Var = (n59) view;
                        n59Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof s59) {
                            s59 s59Var = (s59) obj4;
                            bc0 bc0Var = n59Var.a;
                            int[] iArr = n59Var.r;
                            TextView textView3 = n59Var.d;
                            ImageReceiver imageReceiver2 = n59Var.b;
                            int i12 = dgc.t0;
                            n59Var.c.setText(fg7.s1(i12).A1(dgc.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            z77 z77Var = s59Var.e;
                            if (z77Var != null) {
                                spannableStringBuilder.append(yw3.m(z77Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (s59Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = gl.q.x - gl.M(80.0f);
                                int a = s59Var.a() - 1;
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
                            TLRPC.MessageMedia m1 = z77.m1(s59Var.e);
                            if (m1 != null) {
                                TLRPC.Photo photo = m1.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = ud4.x(photo.sizes, gl.M(36.0f), true, null, true);
                                    iq5 f = iq5.f(x, m1.photo);
                                    z77 z77Var2 = s59Var.e;
                                    imageReceiver2.c0(f, "36_36", z77Var2.I1, x == null ? 0L : x.size, null, z77Var2, 0);
                                    imageReceiver2.q0(gl.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = m1.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize x2 = ud4.x(document2.thumbs, gl.M(36.0f), true, null, true);
                                        TLRPC.Document document3 = m1.document;
                                        if (x2 == null) {
                                            iq5 b2 = iq5.b(document3);
                                            j = m1.document.size;
                                            str2 = "g";
                                            iq5Var = b2;
                                        } else {
                                            iq5 f2 = iq5.f(x2, document3);
                                            j = x2.size;
                                            iq5Var = f2;
                                            str2 = "36_36";
                                        }
                                        long j5 = j;
                                        z77 z77Var3 = s59Var.e;
                                        imageReceiver3.c0(iq5Var, str2, z77Var3.I1, j5, null, z77Var3, 0);
                                        imageReceiver3.q0(gl.M(6.0f));
                                    }
                                }
                                n59Var.s = J;
                                n59Var.invalidate();
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            bc0Var.q(dgc.h(i12).f());
                            imageReceiver.U(dgc.h(i12).f(), bc0Var, null);
                            imageReceiver.q0(gl.M(56.0f));
                            n59Var.s = J;
                            n59Var.invalidate();
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        u6b u6bVar = (u6b) view;
                        int i14 = G.A;
                        i6b i6bVar = (i6b) G.H;
                        jp1 jp1Var = new jp1(this, G, b);
                        u6bVar.y = i14;
                        u6bVar.E = jp1Var;
                        u6bVar.e(i6bVar, false);
                        break;
                    case 24:
                        ((uj1) view).set((tj1) G.H);
                        break;
                    case 25:
                        vj1 vj1Var = (vj1) view;
                        TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction = (TL_stats.BroadcastRevenueTransaction) G.H;
                        fm fmVar = vj1Var.b;
                        atb atbVar2 = vj1Var.a;
                        TextView textView4 = vj1Var.c;
                        TextView textView5 = vj1Var.d;
                        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal) {
                            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
                            textView4.setText(ue6.M0(2131748098, null));
                            if (tL_broadcastRevenueTransactionWithdrawal.pending) {
                                textView5.setText(ue6.M0(2131748101, null));
                                z = false;
                                hdcVar = G;
                            } else {
                                z = tL_broadcastRevenueTransactionWithdrawal.failed;
                                hdcVar = G;
                                textView5.setText(ue6.Q(tL_broadcastRevenueTransactionWithdrawal.date).concat(z ? " — ".concat(ue6.M0(2131748102, null)) : ""));
                            }
                            j2 = tL_broadcastRevenueTransactionWithdrawal.amount;
                            c = 65535;
                        } else {
                            hdcVar = G;
                            if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds)) {
                                if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                                    textView4.setText(ue6.M0(2131748099, null));
                                    textView5.setText(ue6.Q(r4.from_date));
                                    j2 = ((TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction).amount;
                                }
                                G = hdcVar;
                                break;
                            } else {
                                textView4.setText(ue6.M0(2131748100, null));
                                textView5.setText(ue6.Q(r4.from_date) + " - " + ue6.Q(r4.to_date));
                                j2 = ((TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction).amount;
                            }
                            z = false;
                            c = 1;
                        }
                        cub.X(textView5, z ? etb.p7 : etb.y6, atbVar2);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) (c < 0 ? "-" : "+"));
                        spannableStringBuilder3.append((CharSequence) "TON ");
                        spannableStringBuilder3.append((CharSequence) vj1Var.e.format(Math.abs(j2) / 1.0E9d));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder3, ".");
                        if (indexOf >= 0) {
                            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.15f), 0, indexOf + 1, 33);
                        }
                        fmVar.setText(wj1.L(spannableStringBuilder3, fmVar.getPaint(), 1.1f, gl.M(0.33f), false));
                        cub.X(fmVar, c < 0 ? etb.q7 : etb.l8, atbVar2);
                        vj1Var.f = J;
                        vj1Var.setWillNotDraw(!J);
                        G = hdcVar;
                    case 27:
                        yeb yebVar = (yeb) view;
                        long j6 = yebVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof TLRPC.User)) {
                            if (obj5 instanceof TLRPC.Chat) {
                                j3 = -((TLRPC.Chat) obj5).id;
                            }
                            boolean z7 = j6 != j4;
                            yebVar.d(false, true);
                            yebVar.set(G.H);
                            yebVar.f.setVisibility(8);
                            yebVar.h.setVisibility(0);
                            yebVar.c(G.e, z7);
                            yebVar.setDivider(J);
                            break;
                        } else {
                            j3 = ((TLRPC.User) obj5).id;
                        }
                        j4 = j3;
                        if (j6 != j4) {
                        }
                        yebVar.d(false, true);
                        yebVar.set(G.H);
                        yebVar.f.setVisibility(8);
                        yebVar.h.setVisibility(0);
                        yebVar.c(G.e, z7);
                        yebVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            cub.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            cub.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((oec) view).setHeight(G.A);
                        break;
                    case 29:
                        x41 x41Var = (x41) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof y41) {
                            era eraVar3 = x41Var.c;
                            sua suaVar = x41Var.b;
                            x41Var.e = J;
                            TL_account.TL_businessChatLink tL_businessChatLink = ((y41) obj6).a;
                            x41Var.f = tL_businessChatLink;
                            boolean isEmpty4 = TextUtils.isEmpty(tL_businessChatLink.title);
                            era eraVar4 = x41Var.a;
                            TL_account.TL_businessChatLink tL_businessChatLink2 = x41Var.f;
                            if (isEmpty4) {
                                String str4 = tL_businessChatLink2.link;
                                d51[] d51VarArr = d51.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                eraVar4.l(str4, false);
                            } else {
                                eraVar4.l(tL_businessChatLink2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(x41Var.f.message);
                            TL_account.TL_businessChatLink tL_businessChatLink3 = x41Var.f;
                            nv6.h(tL_businessChatLink3.entities, tL_businessChatLink3.message, spannableStringBuilder4, -1);
                            CharSequence m = yw3.m(spannableStringBuilder4, suaVar.getPaint().getFontMetricsInt(), false, null, 0);
                            z77.A5(m, x41Var.f.entities, suaVar.getPaint().getFontMetricsInt(), false);
                            suaVar.setText(m);
                            int i15 = x41Var.f.views;
                            if (i15 == 0) {
                                eraVar3.l(ue6.a0(null, null, 2131747945, new Object[0]), false);
                            } else {
                                eraVar3.l(ue6.G(i15, "Clicks", new Object[0]), false);
                            }
                            eraVar3.requestLayout();
                            x41Var.invalidate();
                            break;
                        }
                        break;
                    case or7.S /* 30 */:
                        crb crbVar = (crb) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        crbVar.b.l(charSequence14, false);
                        crbVar.a.setImageResource(i16);
                        crbVar.setDivider(J);
                        cub.h(etb.h5, this.P, crbVar);
                        break;
                    case 31:
                        m85 m85Var = (m85) view;
                        if (!TextUtils.equals(m85Var.getText(), G.m)) {
                            m85Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            m85Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        uz8 uz8Var = (uz8) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof TLRPC.User) && (i2 = ((TLRPC.User) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = ue6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof TLRPC.Chat)) {
                                }
                                String str5 = str;
                                boolean z8 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof vhc) {
                                }
                                uz8Var.D0 = z8;
                                uz8Var.E0 = r11;
                                uz8Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                uz8Var.y(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                uz8Var.x(G.e, false);
                                uz8Var.N = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str52 = str;
                            boolean z82 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof vhc) {
                            }
                            uz8Var.D0 = z82;
                            uz8Var.E0 = r11;
                            uz8Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            uz8Var.y(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            uz8Var.x(G.e, false);
                            uz8Var.N = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof TLRPC.User ? rgc.p((TLRPC.User) obj7) : obj7 instanceof TLRPC.Chat ? ae2.K((TLRPC.Chat) obj7, false) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof TLRPC.Chat)) {
                                        TLRPC.Chat chat = (TLRPC.Chat) obj7;
                                        if (chat.participants_count != 0) {
                                            String H = (!ae2.T(chat) || chat.megagroup) ? ue6.H(' ', "Members", chat.participants_count) : ue6.H(' ', "Subscribers", chat.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str = chat.title;
                                    } else if (obj7 instanceof TLRPC.User) {
                                        str = rgc.r((TLRPC.User) obj7);
                                    }
                                    String str522 = str;
                                    boolean z822 = G.u;
                                    Object obj822 = G.I;
                                    vhc vhcVar = obj822 instanceof vhc ? (vhc) obj822 : null;
                                    uz8Var.D0 = z822;
                                    uz8Var.E0 = vhcVar;
                                    uz8Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    uz8Var.y(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    uz8Var.x(G.e, false);
                                    uz8Var.N = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str5222 = str;
                            boolean z8222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof vhc) {
                            }
                            uz8Var.D0 = z8222;
                            uz8Var.E0 = vhcVar;
                            uz8Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            uz8Var.y(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            uz8Var.x(G.e, false);
                            uz8Var.N = J;
                        }
                        break;
                    case 33:
                        tg3 tg3Var = (tg3) view;
                        Object obj9 = G.H;
                        z77 z77Var4 = obj9 instanceof z77 ? (z77) obj9 : null;
                        tg3Var.t2 = J;
                        if (z77Var4 != null) {
                            tg3Var.e0(z77.B0(z77Var4.k), z77Var4, z77Var4.k.date, false, false);
                            break;
                        } else {
                            tg3Var.e0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((rm4) view).setViewType(G.A);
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
                        aqb aqbVar = (aqb) view;
                        aqbVar.d(G.m.toString(), G.e, J, aqbVar.a == G.d);
                        aqbVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = aqbVar.getCheckBox();
                        int i17 = G.A == 0 ? etb.M6 : etb.r7;
                        int i18 = etb.N6;
                        int i19 = etb.d6;
                        checkBox.d(i17, i18, i19, i19);
                        aqbVar.a = G.d;
                        aqbVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                aqbVar.a(new j9c(G, aqbVar, (byte) 7), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = aqbVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        li5 li5Var2 = (li5) view;
                        li5Var2.c(G.p, li5Var2.a == G.d);
                        li5Var2.a = G.d;
                        break;
                    case 43:
                        vrb vrbVar = (vrb) view;
                        vrbVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                vrbVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                vrbVar.b(charSequence17, J);
                            }
                        }
                        vrbVar.setIcon(G.k);
                        break;
                    case 44:
                        ((z69) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                gdc H2 = hdc.H(i4);
                if (H2 != null) {
                    H2.b(zc9Var.a, G, J, this, ub9Var instanceof vec ? (vec) ub9Var : null);
                }
            }
            vhc vhcVar2 = G.G;
            if (vhcVar2 != null) {
                vhcVar2.a(view);
            }
        }
    }

    @Override // cc9
    public zc9 x(ViewGroup viewGroup, int i) {
        View ed9Var;
        View li5Var;
        View li5Var2;
        bqb bqbVar;
        View view;
        int i2;
        boolean z = this.n;
        int i3 = z ? etb.h5 : etb.d6;
        ub9 ub9Var = this.d;
        atb atbVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            byte b = 21;
            int i4 = 8;
            switch (i) {
                case -5:
                    ed9Var = new ed9(context);
                    ed9Var.setTag(-33024);
                    li5Var = ed9Var;
                    break;
                case -4:
                case -1:
                    ed9Var = new bw8(context, (byte) 20);
                    if (i == -4) {
                        ed9Var.setTag(-33024);
                    }
                    li5Var = ed9Var;
                    break;
                case -3:
                    mec mecVar = new mec(context);
                    mecVar.a = 0;
                    li5Var = mecVar;
                    break;
                case -2:
                    li5Var = new bw8(context, b);
                    break;
                case 0:
                    if (!z) {
                        li5Var = new li5(context, atbVar);
                        break;
                    } else {
                        li5Var = new li5(this.e, etb.L6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    li5Var2 = new li5(this.e, etb.G6, 17, 15, false, this.x);
                    li5Var = li5Var2;
                    break;
                case 2:
                    li5Var = new w2c(context, atbVar);
                    break;
                case 3:
                    xpb xpbVar = new xpb(context, atbVar);
                    xpbVar.setCompactLayout(this.s);
                    li5Var = xpbVar;
                    break;
                case 4:
                case 9:
                    bqb bqbVar2 = new bqb(context, atbVar);
                    if (i == 9) {
                        bqbVar2.setDrawCheckRipple(true);
                        bqbVar = bqbVar2;
                        bqbVar.d(etb.g6, etb.O6, etb.P6, etb.Q6, etb.R6);
                        bqbVar.setTypeface(gl.o());
                        bqbVar.setHeight(56);
                    } else {
                        bqbVar = bqbVar2;
                    }
                    li5Var = bqbVar;
                    break;
                case 5:
                case 6:
                    li5Var = new at7(this.e, 21, 60, i == 6, this.x);
                    break;
                case 7:
                case 8:
                default:
                    li5Var = new nqb(context, atbVar);
                    break;
                case 10:
                    hh3 hh3Var = new hh3(context);
                    hh3Var.f = 23;
                    TextView textView = new TextView(context);
                    hh3Var.b = textView;
                    cub.X(textView, etb.G6, null);
                    zo8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((ue6.a0 ? 5 : 3) | 16);
                    boolean z2 = ue6.a0;
                    hh3Var.addView(textView, vxe.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    hh3Var.c = textView2;
                    cub.X(textView2, etb.I6, null);
                    zo8.w(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((ue6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    hh3Var.addView(textView2, vxe.d(-2, -1.0f, (ue6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    hh3Var.d = radioButton;
                    radioButton.setSize(gl.M(20.0f));
                    cub.O(radioButton, etb.g7, etb.h7, null);
                    hh3Var.addView(radioButton, vxe.d(22, 22.0f, (ue6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    hh3Var.b();
                    hh3Var.setHorizontalPadding(21);
                    li5Var = hh3Var;
                    break;
                case 11:
                case 12:
                    agc agcVar = new agc(context, 6, i != 12 ? 0 : 3, false);
                    agcVar.setSelfAsSavedMessages(true);
                    li5Var = agcVar;
                    break;
                case 13:
                    li5Var2 = new agc(6, 0, null, this.e, false, true);
                    li5Var = li5Var2;
                    break;
                case 14:
                    li5Var = new zra(context, atbVar);
                    break;
                case 15:
                    li5Var = new bsa(context, atbVar);
                    break;
                case 16:
                    li5Var = new o59(atbVar, context, this.N != null);
                    break;
                case 17:
                    li5Var = new n59(context, atbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new yf0((atb) null);
                    }
                    view = new u6b(this.e, this.f, i - 18, this.F, this.h);
                    li5Var = view;
                    break;
                case 24:
                    li5Var = new uj1(context, atbVar);
                    break;
                case 25:
                    li5Var = new vj1(context, atbVar);
                    break;
                case 26:
                    li5 li5Var3 = new li5(this.e, etb.G6, 23, 20, 0, false, false, this.x);
                    li5Var3.setTextSize(20.0f);
                    li5Var = li5Var3;
                    break;
                case 27:
                    yeb yebVar = new yeb(context, atbVar);
                    yebVar.d(false, false);
                    li5Var = yebVar;
                    break;
                case 28:
                    ed9Var = new oec(context);
                    ed9Var.setTag(-33024);
                    li5Var = ed9Var;
                    break;
                case 29:
                    li5Var = new x41(context, atbVar);
                    break;
                case or7.S /* 30 */:
                    li5Var = new crb(context, atbVar);
                    break;
                case 31:
                    if (ub9Var != null && ub9Var.g1()) {
                        m85 m85Var = new m85(28, atbVar, context);
                        m85Var.setNoBackground(true);
                        li5Var = m85Var;
                        break;
                    } else {
                        li5Var = new m85(context, atbVar);
                        break;
                    }
                case 32:
                    li5Var = new uz8(context, null);
                    break;
                case 33:
                    li5Var = new tg3(context, true);
                    break;
                case 34:
                    rm4 rm4Var = new rm4(context, atbVar);
                    rm4Var.setIsSingleCell(true);
                    li5Var = rm4Var;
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
                        vh2Var.getCheckBoxRound().b(etb.V6, etb.g7, etb.k7);
                        view = vh2Var;
                        li5Var = view;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    vh2 vh2Var2 = new vh2(this.e, i2, 21, true, this.x);
                    vh2Var2.getCheckBoxRound().b(etb.V6, etb.g7, etb.k7);
                    view = vh2Var2;
                    li5Var = view;
                case 38:
                    li5Var = new om2(context, atbVar);
                    break;
                case 39:
                case 40:
                    li5Var = new aqb(context);
                    break;
                case 42:
                    li5Var = new li5(this.e, etb.L6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    li5Var = new vrb(0, atbVar, context);
                    break;
                case 44:
                    li5Var = new z69(context, false);
                    break;
            }
        } else {
            gdc H = hdc.H(i);
            li5Var = H != null ? H.d(context, ub9Var, this.f, atbVar) : new View(context);
        }
        if (N(i)) {
            cub.h(i3, this.P, li5Var);
        }
        return new eb9(li5Var);
    }

    @Override // cc9
    public void y(zc9 zc9Var) {
        R(zc9Var, this.O);
        P(zc9Var);
    }
}
