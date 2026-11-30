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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class ccc extends ka {
    public of0 F;
    public zbc J;
    public zbc K;
    public int L;
    public boolean M;
    public zec N;
    public boolean O;
    public final l99 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public zec w;
    public final kqb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final fd P = new fd(this, 5);

    public ccc(l99 l99Var, Context context, int i, int i2, boolean z, zec zecVar, kqb kqbVar) {
        this.d = l99Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = zecVar;
        this.x = kqbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        sac G = tac.G(i);
        return G != null && G.g();
    }

    @Override // k99
    public boolean D(na9 na9Var) {
        int i = na9Var.f;
        tac G = G(na9Var.b());
        if (i >= 10000) {
            sac G2 = tac.G(i);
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
                zbc zbcVar = (zbc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(zbcVar.a, zbcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final tac G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (i < arrayList.size()) {
            return (tac) arrayList.get(i);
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
            zbc zbcVar = (zbc) arrayList.get(i2);
            if (i >= zbcVar.a && i <= zbcVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return pqb.v0(i, this.x);
    }

    public final boolean J(int i) {
        tac G = G(i);
        tac G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        zbc zbcVar = this.K;
        if (zbcVar != null) {
            zbcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        zbc zbcVar = new zbc();
        this.K = zbcVar;
        zbcVar.a = this.E.size();
        zbc zbcVar2 = this.K;
        zbcVar2.b = -1;
        this.I.add(zbcVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        l99 l99Var = this.d;
        if (l99Var != null && l99Var.f1() && l99Var.getSectionsDrawBackground()) {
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
            case ep7.S /* 30 */:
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
        l99 l99Var = this.d;
        if (l99Var == null || !l99Var.e0()) {
            Q(z);
        } else {
            l99Var.post(new q58((byte) 24, (Object) this, z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(na9 na9Var) {
        View view = na9Var.a;
        if (view instanceof hqb) {
            ((hqb) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = nrb.b;
            if (N(na9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? pqb.h5 : pqb.d6));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        l99 l99Var = this.d;
        if (l99Var == null || !l99Var.e0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            zec zecVar = this.w;
            if (zecVar != null) {
                zecVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(na9 na9Var, boolean z) {
        if (na9Var != null) {
            View view = na9Var.a;
            int i = na9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((e39) view).setReorder(z);
            } else {
                sac G = tac.G(i);
                if (G != null) {
                    G.a(this.d, view, G(na9Var.b()));
                }
            }
        }
    }

    public final void S() {
        l99 l99Var = this.d;
        if (l99Var != null) {
            ArrayList arrayList = l99Var.L2;
            if (arrayList == null) {
                l99Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                zbc zbcVar = (zbc) obj;
                l99Var.L2.add(Long.valueOf(gl.v2(zbcVar.a, zbcVar.b)));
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
        zec zecVar = this.w;
        if (zecVar != null) {
            zecVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        zbc zbcVar = this.J;
        if (zbcVar != null) {
            zbcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            zbc zbcVar2 = this.J;
            if (zbcVar2.a == zbcVar2.b) {
                this.H.remove(zbcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        zbc zbcVar = new zbc();
        this.J = zbcVar;
        zbcVar.a = this.E.size() + (this.G ? 1 : 0);
        zbc zbcVar2 = this.J;
        zbcVar2.b = -1;
        this.H.add(zbcVar2);
    }

    @Override // r99
    public final int b() {
        return this.E.size();
    }

    @Override // r99
    public final int d(int i) {
        tac G = G(i);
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
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(na9 na9Var, int i) {
        String str;
        xnb xnbVar;
        ImageReceiver imageReceiver;
        long j;
        io5 io5Var;
        String str2;
        tac tacVar;
        long j2;
        boolean z;
        char c;
        long j3;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        l99 l99Var = this.d;
        kqb kqbVar = this.x;
        tac G = G(i);
        tac G2 = G(i + 1);
        tac G3 = G(i - 1);
        if (G != null) {
            int i4 = na9Var.f;
            View view = na9Var.a;
            boolean J = J(i);
            P(na9Var);
            if (i4 < 10000) {
                long j4 = 0;
                byte b = 2;
                str = "";
                switch (i4) {
                    case -5:
                        sa9 sa9Var = (sa9) view;
                        if (sa9Var.getChildCount() != (G.c == null ? 0 : 1) || sa9Var.getChildAt(0) != G.c) {
                            sa9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                gl.C2(view2);
                                sa9Var.addView(G.c, que.c(-1.0f, -1));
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
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? que.c(G.A, -1) : que.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        ybc ybcVar = (ybc) view;
                        ybcVar.setMinusHeight(G.A);
                        ybcVar.setMinusPadding(svd.a(G.z, 1));
                        if (ybcVar.getChildCount() != (G.c == null ? 0 : 1) || ybcVar.getChildAt(0) != G.c) {
                            ybcVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                gl.C2(view4);
                                ybcVar.addView(G.c, que.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        kg5 kg5Var = (kg5) view;
                        kg5Var.setText(G.m);
                        kg5Var.b(G.g);
                        break;
                    case 2:
                        g0c g0cVar = (g0c) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                g0cVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            g0cVar.getClass();
                            ot6.d0(pdc.t0).f2(g0cVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            g0cVar.setEmojiStatic(i5);
                        } else {
                            g0cVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            g0cVar.a(charSequence3, G.p);
                            break;
                        } else {
                            g0cVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        hnb hnbVar = (hnb) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            hnbVar.x = hnbVar.getDefaultImageLeft();
                            hnbVar.s = hnbVar.c(false);
                            qoa qoaVar = hnbVar.a;
                            qoaVar.l(charSequence4, false);
                            qoaVar.i(null);
                            hn hnVar = hnbVar.c;
                            hnbVar.R = null;
                            hnVar.c(null, false, true);
                            hnbVar.h.setVisibility(8);
                            hnVar.setVisibility(8);
                            hnbVar.d.setVisibility(8);
                            m49 m49Var = hnbVar.e;
                            m49Var.setVisibility(8);
                            m49Var.setPadding(0, gl.M(7.0f), 0, 0);
                            hnbVar.r = J;
                            hnbVar.setWillNotDraw(!J);
                            Switch r0 = hnbVar.f;
                            if (r0 != null) {
                                r0.setVisibility(8);
                            }
                            hnbVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            hnbVar.x = hnbVar.getDefaultImageLeft();
                            hnbVar.s = hnbVar.c(false);
                            qoa qoaVar2 = hnbVar.a;
                            qoaVar2.l(charSequence5, false);
                            qoaVar2.i(null);
                            hn hnVar2 = hnbVar.c;
                            hnbVar.R = null;
                            hnVar2.c(null, false, true);
                            hnbVar.h.setVisibility(8);
                            hnVar2.setVisibility(8);
                            hnbVar.d.setVisibility(8);
                            m49 m49Var2 = hnbVar.e;
                            m49Var2.setVisibility(8);
                            m49Var2.setPadding(0, gl.M(7.0f), 0, 0);
                            hnbVar.r = J;
                            hnbVar.setWillNotDraw(!J);
                            Switch r02 = hnbVar.f;
                            if (r02 != null) {
                                r02.setVisibility(8);
                            }
                            hnbVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    hnbVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        hnbVar.k(charSequence6, J);
                                    } else {
                                        hnbVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                hnbVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    hnbVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    hnbVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = pqb.q6;
                            hnbVar.g(i9, i9);
                        } else if (G.s) {
                            hnbVar.g(pqb.q7, pqb.p7);
                        } else {
                            hnbVar.g(pqb.m6, pqb.G6);
                        }
                        hnbVar.h(45, G.u, true);
                        hnbVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        lnb lnbVar = (lnb) view;
                        if (lnbVar.b == G.d) {
                            lnbVar.setChecked(G.e);
                        }
                        lnbVar.e(null, G.g);
                        lnbVar.f(G.m, G.e, J);
                        lnbVar.b = G.d;
                        if (i4 == 9) {
                            nrb.h(G.e ? pqb.f6 : pqb.e6, null, view);
                            break;
                        }
                        break;
                    case 5:
                        pq7 pq7Var = (pq7) view;
                        CharSequence charSequence9 = G.n;
                        pq7Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((pq7) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            xnb xnbVar2 = (xnb) view;
                            if (TextUtils.isEmpty(G.m)) {
                                xnbVar2.setFixedSize(i4 == 8 ? ep7.w3 : 12);
                                xnbVar2.setText("");
                            } else {
                                xnbVar2.setFixedSize(0);
                                xnbVar2.setText(G.m);
                            }
                            if (G.r) {
                                xnbVar2.setTextGravity(17);
                                xnbVar2.getTextView().setWidth(Math.min(jh5.a(xnbVar2.getText(), xnbVar2.getTextView().getPaint()), gl.q.x - gl.M(60.0f)));
                                xnbVar2.getTextView().setPadding(0, gl.M(17.0f), 0, gl.M(17.0f));
                                xnbVar = xnbVar2;
                            } else {
                                xnbVar2.setTextGravity(8388611);
                                xnbVar2.getTextView().setMinWidth(0);
                                xnbVar2.getTextView().setMaxWidth(gl.q.x);
                                xnbVar2.getTextView().setPadding(0, gl.M(10.0f), 0, gl.M(17.0f));
                                xnbVar = xnbVar2;
                            }
                        } else if (i4 == 38) {
                            ul2 ul2Var = (ul2) view;
                            CharSequence charSequence10 = G.p;
                            boolean z2 = G.f;
                            ul2Var.a.setText(charSequence10);
                            View view5 = ul2Var.b;
                            view5.animate().cancel();
                            view5.animate().rotation(z2 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(t43.h).start();
                            if (G.r) {
                                ul2Var.setColor(pqb.q6);
                                xnbVar = ul2Var;
                            } else if (G.s) {
                                ul2Var.setColor(pqb.p7);
                                xnbVar = ul2Var;
                            } else {
                                ul2Var.setColor(pqb.G6);
                                xnbVar = ul2Var;
                            }
                        } else {
                            xnbVar = null;
                        }
                        boolean z3 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z4 = (G2 == null || K(G2.a)) ? false : true;
                        if (!l99Var.f1()) {
                            Drawable V0 = pqb.V0(this.e, z3 ? z4 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z4 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, pqb.v0(pqb.b7, kqbVar));
                            if (!this.n) {
                                xnbVar.setBackground(V0);
                                break;
                            } else {
                                int i10 = pqb.i5;
                                xnbVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == pqb.v0(i10, kqbVar) ? new bcc(i10, kqbVar) : new ColorDrawable(I(i10)), V0}));
                                break;
                            }
                        } else {
                            xnbVar.setBackground(null);
                            break;
                        }
                        break;
                    case 10:
                        lg3 lg3Var = (lg3) view;
                        int i11 = lg3Var.a;
                        TextView textView = lg3Var.b;
                        TextView textView2 = lg3Var.c;
                        RadioButton radioButton = lg3Var.d;
                        if (i11 == G.d) {
                            radioButton.a(G.e, true);
                            lg3Var.a(G.g, true);
                        } else {
                            lg3Var.a(G.g, false);
                        }
                        boolean isEmpty3 = TextUtils.isEmpty(G.o);
                        CharSequence charSequence11 = G.m;
                        if (isEmpty3) {
                            boolean z5 = G.e;
                            textView2.setVisibility(8);
                            textView.setText(charSequence11);
                            radioButton.a(z5, false);
                            lg3Var.e = J;
                            lg3Var.b();
                            lg3Var.setWillNotDraw(!J);
                        } else {
                            CharSequence charSequence12 = G.o;
                            boolean z6 = G.e;
                            textView2.setVisibility(0);
                            textView2.setText(charSequence12);
                            textView.setText(charSequence11);
                            radioButton.a(z6, false);
                            lg3Var.e = J;
                            lg3Var.b();
                            lg3Var.setWillNotDraw(!J);
                        }
                        lg3Var.a = G.d;
                        break;
                    case 11:
                    case 12:
                        mdc mdcVar = (mdc) view;
                        mdcVar.g(i3, G, J);
                        if (i4 == 12) {
                            mdcVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        mdc mdcVar2 = (mdc) view;
                        mdcVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        mdcVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        mdcVar2.setAddButtonVisible(!G.e);
                        mdcVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        mpa mpaVar = (mpa) view;
                        mpaVar.b(G.A, null, G.q);
                        mpaVar.setMinAllowedIndex((int) G.C);
                        mpaVar.setCallback(new lvb(G, (byte) 5));
                        break;
                    case 15:
                        opa opaVar = (opa) view;
                        opaVar.d(G.A, (npa) G.H, G.D);
                        opaVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        e39 e39Var = (e39) view;
                        e39Var.d.a(G.e, false);
                        e39Var.setReorder(this.O);
                        Object obj3 = G.H;
                        if (obj3 instanceof i39) {
                            e39Var.a((i39) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        d39 d39Var = (d39) view;
                        d39Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof i39) {
                            i39 i39Var = (i39) obj4;
                            rb0 rb0Var = d39Var.a;
                            int[] iArr = d39Var.r;
                            TextView textView3 = d39Var.d;
                            ImageReceiver imageReceiver2 = d39Var.b;
                            int i12 = pdc.t0;
                            d39Var.c.setText(ce7.s1(i12).A1(pdc.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            y57 y57Var = i39Var.e;
                            if (y57Var != null) {
                                spannableStringBuilder.append(yv3.m(y57Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (i39Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = gl.q.x - gl.M(80.0f);
                                int a = i39Var.a() - 1;
                                int i13 = t0.d;
                                SpannableString spannableString = new SpannableString("+");
                                t0 t0Var = new t0(a);
                                iArr[0] = (int) (((enb) t0Var.c).c + gl.M(10.0f));
                                spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, textView3.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
                                if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                                    spannableStringBuilder2.append((CharSequence) "  ");
                                }
                                spannableStringBuilder2.append((CharSequence) spannableString);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            textView3.setText(spannableStringBuilder);
                            TLRPC.MessageMedia m1 = y57.m1(i39Var.e);
                            if (m1 != null) {
                                TLRPC.Photo photo = m1.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = tc4.x(photo.sizes, gl.M(36.0f), true, null, true);
                                    io5 f = io5.f(x, m1.photo);
                                    y57 y57Var2 = i39Var.e;
                                    imageReceiver2.c0(f, "36_36", y57Var2.I1, x == null ? 0L : x.size, null, y57Var2, 0);
                                    imageReceiver2.q0(gl.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = m1.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize x2 = tc4.x(document2.thumbs, gl.M(36.0f), true, null, true);
                                        TLRPC.Document document3 = m1.document;
                                        if (x2 == null) {
                                            io5 b2 = io5.b(document3);
                                            j = m1.document.size;
                                            str2 = "g";
                                            io5Var = b2;
                                        } else {
                                            io5 f2 = io5.f(x2, document3);
                                            j = x2.size;
                                            io5Var = f2;
                                            str2 = "36_36";
                                        }
                                        long j5 = j;
                                        y57 y57Var3 = i39Var.e;
                                        imageReceiver3.c0(io5Var, str2, y57Var3.I1, j5, null, y57Var3, 0);
                                        imageReceiver3.q0(gl.M(6.0f));
                                    }
                                }
                                d39Var.s = J;
                                d39Var.invalidate();
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            rb0Var.q(pdc.h(i12).f());
                            imageReceiver.U(pdc.h(i12).f(), rb0Var, null);
                            imageReceiver.q0(gl.M(56.0f));
                            d39Var.s = J;
                            d39Var.invalidate();
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        i4b i4bVar = (i4b) view;
                        int i14 = G.A;
                        w3b w3bVar = (w3b) G.H;
                        xo1 xo1Var = new xo1(this, G, b);
                        i4bVar.y = i14;
                        i4bVar.E = xo1Var;
                        i4bVar.e(w3bVar, false);
                        break;
                    case 24:
                        ((ij1) view).set((hj1) G.H);
                        break;
                    case 25:
                        jj1 jj1Var = (jj1) view;
                        TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction = (TL_stats.BroadcastRevenueTransaction) G.H;
                        fm fmVar = jj1Var.b;
                        kqb kqbVar2 = jj1Var.a;
                        TextView textView4 = jj1Var.c;
                        TextView textView5 = jj1Var.d;
                        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal) {
                            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
                            textView4.setText(sc6.M0(2131748101, null));
                            if (tL_broadcastRevenueTransactionWithdrawal.pending) {
                                textView5.setText(sc6.M0(2131748104, null));
                                z = false;
                                tacVar = G;
                            } else {
                                z = tL_broadcastRevenueTransactionWithdrawal.failed;
                                tacVar = G;
                                textView5.setText(sc6.Q(tL_broadcastRevenueTransactionWithdrawal.date).concat(z ? " — ".concat(sc6.M0(2131748105, null)) : ""));
                            }
                            j2 = tL_broadcastRevenueTransactionWithdrawal.amount;
                            c = 65535;
                        } else {
                            tacVar = G;
                            if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds)) {
                                if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                                    textView4.setText(sc6.M0(2131748102, null));
                                    textView5.setText(sc6.Q(r4.from_date));
                                    j2 = ((TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction).amount;
                                }
                                G = tacVar;
                                break;
                            } else {
                                textView4.setText(sc6.M0(2131748103, null));
                                textView5.setText(sc6.Q(r4.from_date) + " - " + sc6.Q(r4.to_date));
                                j2 = ((TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction).amount;
                            }
                            z = false;
                            c = 1;
                        }
                        nrb.X(textView5, z ? pqb.p7 : pqb.y6, kqbVar2);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) (c < 0 ? "-" : "+"));
                        spannableStringBuilder3.append((CharSequence) "TON ");
                        spannableStringBuilder3.append((CharSequence) jj1Var.e.format(Math.abs(j2) / 1.0E9d));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder3, ".");
                        if (indexOf >= 0) {
                            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.15f), 0, indexOf + 1, 33);
                        }
                        fmVar.setText(kj1.L(spannableStringBuilder3, fmVar.getPaint(), 1.1f, gl.M(0.33f), false));
                        nrb.X(fmVar, c < 0 ? pqb.q7 : pqb.l8, kqbVar2);
                        jj1Var.f = J;
                        jj1Var.setWillNotDraw(!J);
                        G = tacVar;
                    case 27:
                        ncb ncbVar = (ncb) view;
                        long j6 = ncbVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof TLRPC.User)) {
                            if (obj5 instanceof TLRPC.Chat) {
                                j3 = -((TLRPC.Chat) obj5).id;
                            }
                            boolean z7 = j6 != j4;
                            ncbVar.d(false, true);
                            ncbVar.set(G.H);
                            ncbVar.f.setVisibility(8);
                            ncbVar.h.setVisibility(0);
                            ncbVar.c(G.e, z7);
                            ncbVar.setDivider(J);
                            break;
                        } else {
                            j3 = ((TLRPC.User) obj5).id;
                        }
                        j4 = j3;
                        if (j6 != j4) {
                        }
                        ncbVar.d(false, true);
                        ncbVar.set(G.H);
                        ncbVar.f.setVisibility(8);
                        ncbVar.h.setVisibility(0);
                        ncbVar.c(G.e, z7);
                        ncbVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            nrb.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            nrb.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((acc) view).setHeight(G.A);
                        break;
                    case 29:
                        m41 m41Var = (m41) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof n41) {
                            qoa qoaVar3 = m41Var.c;
                            fsa fsaVar = m41Var.b;
                            m41Var.e = J;
                            TL_account.TL_businessChatLink tL_businessChatLink = ((n41) obj6).a;
                            m41Var.f = tL_businessChatLink;
                            boolean isEmpty4 = TextUtils.isEmpty(tL_businessChatLink.title);
                            qoa qoaVar4 = m41Var.a;
                            TL_account.TL_businessChatLink tL_businessChatLink2 = m41Var.f;
                            if (isEmpty4) {
                                String str4 = tL_businessChatLink2.link;
                                s41[] s41VarArr = s41.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                qoaVar4.l(str4, false);
                            } else {
                                qoaVar4.l(tL_businessChatLink2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m41Var.f.message);
                            TL_account.TL_businessChatLink tL_businessChatLink3 = m41Var.f;
                            ot6.h(tL_businessChatLink3.entities, tL_businessChatLink3.message, spannableStringBuilder4, -1);
                            CharSequence m = yv3.m(spannableStringBuilder4, fsaVar.getPaint().getFontMetricsInt(), false, null, 0);
                            y57.A5(m, m41Var.f.entities, fsaVar.getPaint().getFontMetricsInt(), false);
                            fsaVar.setText(m);
                            int i15 = m41Var.f.views;
                            if (i15 == 0) {
                                qoaVar3.l(sc6.a0(null, null, 2131747950, new Object[0]), false);
                            } else {
                                qoaVar3.l(sc6.G(i15, "Clicks", new Object[0]), false);
                            }
                            qoaVar3.requestLayout();
                            m41Var.invalidate();
                            break;
                        }
                        break;
                    case ep7.S /* 30 */:
                        mob mobVar = (mob) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        mobVar.b.l(charSequence14, false);
                        mobVar.a.setImageResource(i16);
                        mobVar.setDivider(J);
                        nrb.h(pqb.h5, this.P, mobVar);
                        break;
                    case 31:
                        m65 m65Var = (m65) view;
                        if (!TextUtils.equals(m65Var.getText(), G.m)) {
                            m65Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            m65Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        hx8 hx8Var = (hx8) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof TLRPC.User) && (i2 = ((TLRPC.User) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = sc6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof TLRPC.Chat)) {
                                }
                                String str5 = str;
                                boolean z8 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof gfc) {
                                }
                                hx8Var.D0 = z8;
                                hx8Var.E0 = r11;
                                hx8Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                hx8Var.C(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                hx8Var.A(G.e, false);
                                hx8Var.N = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str52 = str;
                            boolean z82 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof gfc) {
                            }
                            hx8Var.D0 = z82;
                            hx8Var.E0 = r11;
                            hx8Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            hx8Var.C(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            hx8Var.A(G.e, false);
                            hx8Var.N = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof TLRPC.User ? cec.p((TLRPC.User) obj7) : obj7 instanceof TLRPC.Chat ? fd2.K((TLRPC.Chat) obj7, false) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof TLRPC.Chat)) {
                                        TLRPC.Chat chat = (TLRPC.Chat) obj7;
                                        if (chat.participants_count != 0) {
                                            String H = (!fd2.T(chat) || chat.megagroup) ? sc6.H(' ', "Members", chat.participants_count) : sc6.H(' ', "Subscribers", chat.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str = chat.title;
                                    } else if (obj7 instanceof TLRPC.User) {
                                        str = cec.r((TLRPC.User) obj7);
                                    }
                                    String str522 = str;
                                    boolean z822 = G.u;
                                    Object obj822 = G.I;
                                    gfc gfcVar = obj822 instanceof gfc ? (gfc) obj822 : null;
                                    hx8Var.D0 = z822;
                                    hx8Var.E0 = gfcVar;
                                    hx8Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    hx8Var.C(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    hx8Var.A(G.e, false);
                                    hx8Var.N = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str5222 = str;
                            boolean z8222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof gfc) {
                            }
                            hx8Var.D0 = z8222;
                            hx8Var.E0 = gfcVar;
                            hx8Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            hx8Var.C(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            hx8Var.A(G.e, false);
                            hx8Var.N = J;
                        }
                        break;
                    case 33:
                        xf3 xf3Var = (xf3) view;
                        Object obj9 = G.H;
                        y57 y57Var4 = obj9 instanceof y57 ? (y57) obj9 : null;
                        xf3Var.t2 = J;
                        if (y57Var4 != null) {
                            xf3Var.e0(y57.B0(y57Var4.k), y57Var4, y57Var4.k.date, false, false);
                            break;
                        } else {
                            xf3Var.e0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((pl4) view).setViewType(G.A);
                        break;
                    case 35:
                    case 36:
                    case 41:
                        bh2 bh2Var = (bh2) view;
                        bh2Var.setPad(G.i);
                        bh2Var.e(G.m, "", G.e, J, bh2Var.a == G.d);
                        bh2Var.a = G.d;
                        bh2Var.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 36 || i4 == 41) {
                            boolean z9 = G.f;
                            CharSequence charSequence16 = G.p;
                            View.OnClickListener onClickListener = G.E;
                            ah2 ah2Var = bh2Var.w;
                            if (ah2Var != null) {
                                hn hnVar3 = (hn) ah2Var.c;
                                hnVar3.a();
                                hnVar3.setText(charSequence16);
                                View view6 = ah2Var.d;
                                view6.animate().cancel();
                                view6.animate().rotation(z9 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(t43.h).start();
                                if (onClickListener != null) {
                                    ah2Var.setOnClickListener(onClickListener);
                                    break;
                                }
                            }
                        }
                        break;
                    case 37:
                        bh2 bh2Var2 = (bh2) view;
                        bh2Var2.setPad(G.i);
                        bh2Var2.setUserOrChat((TLObject) G.H);
                        bh2Var2.c(G.e, bh2Var2.a == G.d);
                        bh2Var2.a = G.d;
                        bh2Var2.setNeedDivider(J);
                        break;
                    case 39:
                    case 40:
                        knb knbVar = (knb) view;
                        knbVar.d(G.m.toString(), G.e, J, knbVar.a == G.d);
                        knbVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = knbVar.getCheckBox();
                        int i17 = G.A == 0 ? pqb.M6 : pqb.r7;
                        int i18 = pqb.N6;
                        int i19 = pqb.d6;
                        checkBox.d(i17, i18, i19, i19);
                        knbVar.a = G.d;
                        knbVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                knbVar.a(new n9c(G, knbVar, (byte) 5), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = knbVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        kg5 kg5Var2 = (kg5) view;
                        kg5Var2.c(G.p, kg5Var2.a == G.d);
                        kg5Var2.a = G.d;
                        break;
                    case 43:
                        gpb gpbVar = (gpb) view;
                        gpbVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                gpbVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                gpbVar.b(charSequence17, J);
                            }
                        }
                        gpbVar.setIcon(G.k);
                        break;
                    case 44:
                        ((p49) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                sac G4 = tac.G(i4);
                if (G4 != null) {
                    G4.b(na9Var.a, G, J, this, l99Var instanceof hcc ? (hcc) l99Var : null);
                }
            }
            gfc gfcVar2 = G.G;
            if (gfcVar2 != null) {
                gfcVar2.a(view);
            }
        }
    }

    @Override // r99
    public na9 x(ViewGroup viewGroup, int i) {
        View sa9Var;
        View kg5Var;
        View kg5Var2;
        lnb lnbVar;
        View view;
        int i2;
        boolean z = this.n;
        int i3 = z ? pqb.h5 : pqb.d6;
        l99 l99Var = this.d;
        kqb kqbVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            byte b = 21;
            int i4 = 8;
            switch (i) {
                case -5:
                    sa9Var = new sa9(context);
                    sa9Var.setTag(-33024);
                    kg5Var = sa9Var;
                    break;
                case -4:
                case -1:
                    sa9Var = new ot8(context, (byte) 20);
                    if (i == -4) {
                        sa9Var.setTag(-33024);
                    }
                    kg5Var = sa9Var;
                    break;
                case -3:
                    ybc ybcVar = new ybc(context);
                    ybcVar.a = 0;
                    kg5Var = ybcVar;
                    break;
                case -2:
                    kg5Var = new ot8(context, b);
                    break;
                case 0:
                    if (!z) {
                        kg5Var = new kg5(context, kqbVar);
                        break;
                    } else {
                        kg5Var = new kg5(this.e, pqb.L6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    kg5Var2 = new kg5(this.e, pqb.G6, 17, 15, false, this.x);
                    kg5Var = kg5Var2;
                    break;
                case 2:
                    kg5Var = new g0c(context, kqbVar);
                    break;
                case 3:
                    hnb hnbVar = new hnb(context, kqbVar);
                    hnbVar.setCompactLayout(this.s);
                    kg5Var = hnbVar;
                    break;
                case 4:
                case 9:
                    lnb lnbVar2 = new lnb(context, kqbVar);
                    if (i == 9) {
                        lnbVar2.setDrawCheckRipple(true);
                        lnbVar = lnbVar2;
                        lnbVar.d(pqb.g6, pqb.O6, pqb.P6, pqb.Q6, pqb.R6);
                        lnbVar.setTypeface(gl.o());
                        lnbVar.setHeight(56);
                    } else {
                        lnbVar = lnbVar2;
                    }
                    kg5Var = lnbVar;
                    break;
                case 5:
                case 6:
                    kg5Var = new pq7(this.e, 21, 60, i == 6, this.x);
                    break;
                case 7:
                case 8:
                default:
                    kg5Var = new xnb(context, kqbVar);
                    break;
                case 10:
                    lg3 lg3Var = new lg3(context);
                    lg3Var.f = 23;
                    TextView textView = new TextView(context);
                    lg3Var.b = textView;
                    nrb.X(textView, pqb.G6, null);
                    km8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((sc6.a0 ? 5 : 3) | 16);
                    boolean z2 = sc6.a0;
                    lg3Var.addView(textView, que.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    lg3Var.c = textView2;
                    nrb.X(textView2, pqb.I6, null);
                    km8.w(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((sc6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    lg3Var.addView(textView2, que.d(-2, -1.0f, (sc6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    lg3Var.d = radioButton;
                    radioButton.setSize(gl.M(20.0f));
                    nrb.O(radioButton, pqb.g7, pqb.h7, null);
                    lg3Var.addView(radioButton, que.d(22, 22.0f, (sc6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    lg3Var.b();
                    lg3Var.setHorizontalPadding(21);
                    kg5Var = lg3Var;
                    break;
                case 11:
                case 12:
                    mdc mdcVar = new mdc(context, 6, i != 12 ? 0 : 3, false);
                    mdcVar.setSelfAsSavedMessages(true);
                    kg5Var = mdcVar;
                    break;
                case 13:
                    kg5Var2 = new mdc(6, 0, null, this.e, false, true);
                    kg5Var = kg5Var2;
                    break;
                case 14:
                    kg5Var = new mpa(context, kqbVar);
                    break;
                case 15:
                    kg5Var = new opa(context, kqbVar);
                    break;
                case 16:
                    kg5Var = new e39(kqbVar, context, this.N != null);
                    break;
                case 17:
                    kg5Var = new d39(context, kqbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new of0((kqb) null);
                    }
                    view = new i4b(this.e, this.f, i - 18, this.F, this.h);
                    kg5Var = view;
                    break;
                case 24:
                    kg5Var = new ij1(context, kqbVar);
                    break;
                case 25:
                    kg5Var = new jj1(context, kqbVar);
                    break;
                case 26:
                    kg5 kg5Var3 = new kg5(this.e, pqb.G6, 23, 20, 0, false, false, this.x);
                    kg5Var3.setTextSize(20.0f);
                    kg5Var = kg5Var3;
                    break;
                case 27:
                    ncb ncbVar = new ncb(context, kqbVar);
                    ncbVar.d(false, false);
                    kg5Var = ncbVar;
                    break;
                case 28:
                    sa9Var = new acc(context);
                    sa9Var.setTag(-33024);
                    kg5Var = sa9Var;
                    break;
                case 29:
                    kg5Var = new m41(context, kqbVar);
                    break;
                case ep7.S /* 30 */:
                    kg5Var = new mob(context, kqbVar);
                    break;
                case 31:
                    if (l99Var != null && l99Var.f1()) {
                        m65 m65Var = new m65(28, kqbVar, context);
                        m65Var.setNoBackground(true);
                        kg5Var = m65Var;
                        break;
                    } else {
                        kg5Var = new m65(context, kqbVar);
                        break;
                    }
                case 32:
                    kg5Var = new hx8(context, null);
                    break;
                case 33:
                    kg5Var = new xf3(context, true);
                    break;
                case 34:
                    pl4 pl4Var = new pl4(context, kqbVar);
                    pl4Var.setIsSingleCell(true);
                    kg5Var = pl4Var;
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
                        bh2 bh2Var = new bh2(this.e, i2, 21, true, this.x);
                        bh2Var.getCheckBoxRound().b(pqb.V6, pqb.g7, pqb.k7);
                        view = bh2Var;
                        kg5Var = view;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    bh2 bh2Var2 = new bh2(this.e, i2, 21, true, this.x);
                    bh2Var2.getCheckBoxRound().b(pqb.V6, pqb.g7, pqb.k7);
                    view = bh2Var2;
                    kg5Var = view;
                case 38:
                    kg5Var = new ul2(context, kqbVar);
                    break;
                case 39:
                case 40:
                    kg5Var = new knb(context);
                    break;
                case 42:
                    kg5Var = new kg5(this.e, pqb.L6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    kg5Var = new gpb(0, kqbVar, context);
                    break;
                case 44:
                    kg5Var = new p49(context, false);
                    break;
            }
        } else {
            sac G = tac.G(i);
            kg5Var = G != null ? G.d(context, l99Var, this.f, kqbVar) : new View(context);
        }
        if (N(i)) {
            nrb.h(i3, this.P, kg5Var);
        }
        return new v89(kg5Var);
    }

    @Override // r99
    public void y(na9 na9Var) {
        R(na9Var, this.O);
        P(na9Var);
    }
}
