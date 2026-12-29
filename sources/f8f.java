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
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class f8f extends ma {
    public mh0 I;
    public c8f M;
    public c8f N;
    public int O;
    public boolean P;
    public nbf Q;
    public boolean R;
    public final ch9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public nbf w;
    public final ule x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList H = new ArrayList();
    public boolean J = false;
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final ve S = new ve(this, 5);

    public f8f(ch9 ch9Var, Context context, int i, int i2, boolean z, nbf nbfVar, ule uleVar) {
        this.d = ch9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = nbfVar;
        this.x = uleVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        u6f I = v6f.I(i);
        return I != null && I.g();
    }

    @Override // bh9
    public boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        v6f G = G(ci9Var.b());
        if (i >= 10000) {
            u6f I = v6f.I(i);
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
                c8f c8fVar = (c8f) arrayList.get(i);
                this.Q.a(Integer.valueOf(i), new ArrayList(this.H.subList(c8fVar.a, c8fVar.b + 1)));
                this.P = false;
            }
        }
    }

    public final v6f G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.H;
        if (i < arrayList.size()) {
            return (v6f) arrayList.get(i);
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
            c8f c8fVar = (c8f) arrayList.get(i2);
            if (i >= c8fVar.a && i <= c8fVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return yle.u0(i, this.x);
    }

    public final boolean J(int i) {
        v6f G = G(i);
        v6f G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        c8f c8fVar = this.N;
        if (c8fVar != null) {
            c8fVar.b = Math.max(0, this.H.size() - 1);
        }
    }

    public final int M() {
        c8f c8fVar = new c8f();
        this.N = c8fVar;
        c8fVar.a = this.H.size();
        c8f c8fVar2 = this.N;
        c8fVar2.b = -1;
        this.L.add(c8fVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        ch9 ch9Var = this.d;
        if (ch9Var != null && ch9Var.h1() && ch9Var.getSectionsDrawBackground()) {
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
            case ex7.S /* 30 */:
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
        ch9 ch9Var = this.d;
        if (ch9Var == null || !ch9Var.g0()) {
            Q(z);
        } else {
            ch9Var.post(new f18((Object) this, z, (byte) 22));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof rle) {
            ((rle) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = ane.b;
            if (N(ci9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? yle.b5 : yle.X5));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        ch9 ch9Var = this.d;
        if (ch9Var == null || !ch9Var.g0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.H;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.M = null;
            this.K.clear();
            this.L.clear();
            nbf nbfVar = this.w;
            if (nbfVar != null) {
                nbfVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(ci9 ci9Var, boolean z) {
        if (ci9Var != null) {
            View view = ci9Var.a;
            int i = ci9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((eb9) view).setReorder(z);
            } else {
                u6f I = v6f.I(i);
                if (I != null) {
                    I.a(this.d, view, G(ci9Var.b()));
                }
            }
        }
    }

    public final void S() {
        ch9 ch9Var = this.d;
        if (ch9Var != null) {
            ArrayList arrayList = ch9Var.O2;
            if (arrayList == null) {
                ch9Var.O2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.K;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                c8f c8fVar = (c8f) obj;
                ch9Var.O2.add(Long.valueOf(nm.y2(c8fVar.a, c8fVar.b)));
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
        nbf nbfVar = this.w;
        if (nbfVar != null) {
            nbfVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        c8f c8fVar = this.M;
        if (c8fVar != null) {
            c8fVar.b = Math.max(0, (this.H.size() + (this.J ? 1 : 0)) - 1);
            c8f c8fVar2 = this.M;
            if (c8fVar2.a == c8fVar2.b) {
                this.K.remove(c8fVar2);
            }
            this.M = null;
        }
    }

    public final void V() {
        c8f c8fVar = new c8f();
        this.M = c8fVar;
        c8fVar.a = this.H.size() + (this.J ? 1 : 0);
        c8f c8fVar2 = this.M;
        c8fVar2.b = -1;
        this.K.add(c8fVar2);
    }

    @Override // gh9
    public final int b() {
        return this.H.size();
    }

    @Override // gh9
    public final int d(int i) {
        v6f G = G(i);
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
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(ci9 ci9Var, int i) {
        String str;
        fje fjeVar;
        ImageReceiver imageReceiver;
        long j;
        au5 au5Var;
        String str2;
        v6f v6fVar;
        long j2;
        boolean z;
        char c;
        long j3;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        ch9 ch9Var = this.d;
        ule uleVar = this.x;
        v6f G = G(i);
        v6f G2 = G(i + 1);
        v6f G3 = G(i - 1);
        if (G != null) {
            int i4 = ci9Var.f;
            View view = ci9Var.a;
            boolean J = J(i);
            P(ci9Var);
            if (i4 < 10000) {
                long j4 = 0;
                byte b = 2;
                str = "";
                switch (i4) {
                    case -5:
                        hi9 hi9Var = (hi9) view;
                        if (hi9Var.getChildCount() != (G.c == null ? 0 : 1) || hi9Var.getChildAt(0) != G.c) {
                            hi9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                nm.F2(view2);
                                hi9Var.addView(G.c, euh.c(-1.0f, -1));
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
                                nm.F2(view3);
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? euh.c(G.A, -1) : euh.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        b8f b8fVar = (b8f) view;
                        b8fVar.setMinusHeight(G.A);
                        b8fVar.setMinusPadding(uvg.a(G.z, 1));
                        if (b8fVar.getChildCount() != (G.c == null ? 0 : 1) || b8fVar.getChildAt(0) != G.c) {
                            b8fVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                nm.F2(view4);
                                b8fVar.addView(G.c, euh.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        bm5 bm5Var = (bm5) view;
                        bm5Var.setText(G.m);
                        bm5Var.b(G.g);
                        break;
                    case 2:
                        uve uveVar = (uve) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                uveVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            uveVar.getClass();
                            zz6.e0(t9f.w0).g2(uveVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            uveVar.setEmojiStatic(i5);
                        } else {
                            uveVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            uveVar.a(charSequence3, G.p);
                            break;
                        } else {
                            uveVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        pie pieVar = (pie) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            pieVar.y = pieVar.getDefaultImageLeft();
                            pieVar.s = pieVar.c(false);
                            bwa bwaVar = pieVar.a;
                            bwaVar.l(charSequence4, false);
                            bwaVar.i(null);
                            vo voVar = pieVar.c;
                            pieVar.V = null;
                            voVar.c(null, false, true);
                            pieVar.h.setVisibility(8);
                            voVar.setVisibility(8);
                            pieVar.d.setVisibility(8);
                            lc9 lc9Var = pieVar.e;
                            lc9Var.setVisibility(8);
                            lc9Var.setPadding(0, nm.M(7.0f), 0, 0);
                            pieVar.r = J;
                            pieVar.setWillNotDraw(!J);
                            Switch r0 = pieVar.f;
                            if (r0 != null) {
                                r0.setVisibility(8);
                            }
                            pieVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            pieVar.y = pieVar.getDefaultImageLeft();
                            pieVar.s = pieVar.c(false);
                            bwa bwaVar2 = pieVar.a;
                            bwaVar2.l(charSequence5, false);
                            bwaVar2.i(null);
                            vo voVar2 = pieVar.c;
                            pieVar.V = null;
                            voVar2.c(null, false, true);
                            pieVar.h.setVisibility(8);
                            voVar2.setVisibility(8);
                            pieVar.d.setVisibility(8);
                            lc9 lc9Var2 = pieVar.e;
                            lc9Var2.setVisibility(8);
                            lc9Var2.setPadding(0, nm.M(7.0f), 0, 0);
                            pieVar.r = J;
                            pieVar.setWillNotDraw(!J);
                            Switch r02 = pieVar.f;
                            if (r02 != null) {
                                r02.setVisibility(8);
                            }
                            pieVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    pieVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        pieVar.k(charSequence6, J);
                                    } else {
                                        pieVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                pieVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    pieVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    pieVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = yle.k6;
                            pieVar.g(i9, i9);
                        } else if (G.s) {
                            pieVar.g(yle.k7, yle.j7);
                        } else {
                            pieVar.g(yle.g6, yle.A6);
                        }
                        pieVar.h(45, G.u, true);
                        pieVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        tie tieVar = (tie) view;
                        if (tieVar.b == G.d) {
                            tieVar.setChecked(G.e);
                        }
                        tieVar.e(null, G.g);
                        tieVar.f(G.m, G.e, J);
                        tieVar.setCheckBoxIcon(G.u ? R.drawable.permission_locked : 0);
                        tieVar.b = G.d;
                        if (i4 == 9) {
                            ane.h(G.e ? yle.Z5 : yle.Y5, null, view);
                            break;
                        }
                        break;
                    case 5:
                        qy7 qy7Var = (qy7) view;
                        CharSequence charSequence9 = G.n;
                        qy7Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((qy7) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            fje fjeVar2 = (fje) view;
                            if (TextUtils.isEmpty(G.m)) {
                                fjeVar2.setFixedSize(i4 == 8 ? ex7.w3 : 12);
                                fjeVar2.setText("");
                            } else {
                                fjeVar2.setFixedSize(0);
                                fjeVar2.setText(G.m);
                            }
                            if (G.r) {
                                fjeVar2.setTextGravity(17);
                                fjeVar2.getTextView().setWidth(Math.min(an5.a(fjeVar2.getText(), fjeVar2.getTextView().getPaint()), nm.q.x - nm.M(60.0f)));
                                fjeVar2.getTextView().setPadding(0, nm.M(17.0f), 0, nm.M(17.0f));
                                fjeVar = fjeVar2;
                            } else {
                                fjeVar2.setTextGravity(8388611);
                                fjeVar2.getTextView().setMinWidth(0);
                                fjeVar2.getTextView().setMaxWidth(nm.q.x);
                                fjeVar2.getTextView().setPadding(0, nm.M(10.0f), 0, nm.M(17.0f));
                                fjeVar = fjeVar2;
                            }
                        } else if (i4 == 38) {
                            gn2 gn2Var = (gn2) view;
                            CharSequence charSequence10 = G.p;
                            boolean z2 = G.f;
                            gn2Var.a.setText(charSequence10);
                            View view5 = gn2Var.b;
                            view5.animate().cancel();
                            view5.animate().rotation(z2 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(i63.h).start();
                            if (G.r) {
                                gn2Var.setColor(yle.k6);
                                fjeVar = gn2Var;
                            } else if (G.s) {
                                gn2Var.setColor(yle.j7);
                                fjeVar = gn2Var;
                            } else {
                                gn2Var.setColor(yle.A6);
                                fjeVar = gn2Var;
                            }
                        } else {
                            fjeVar = null;
                        }
                        boolean z3 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z4 = (G2 == null || K(G2.a)) ? false : true;
                        if (!ch9Var.h1()) {
                            Drawable X0 = yle.X0(this.e, z3 ? z4 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z4 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, yle.u0(yle.V6, uleVar));
                            if (!this.n) {
                                fjeVar.setBackground(X0);
                                break;
                            } else {
                                int i10 = yle.c5;
                                fjeVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == yle.u0(i10, uleVar) ? new e8f(i10, uleVar) : new ColorDrawable(I(i10)), X0}));
                                break;
                            }
                        } else {
                            fjeVar.setBackground(null);
                            break;
                        }
                        break;
                    case 10:
                        mj3 mj3Var = (mj3) view;
                        int i11 = mj3Var.a;
                        TextView textView = mj3Var.b;
                        TextView textView2 = mj3Var.c;
                        RadioButton radioButton = mj3Var.d;
                        if (i11 == G.d) {
                            radioButton.a(G.e, true);
                            mj3Var.a(G.g, true);
                        } else {
                            mj3Var.a(G.g, false);
                        }
                        boolean isEmpty3 = TextUtils.isEmpty(G.o);
                        CharSequence charSequence11 = G.m;
                        if (isEmpty3) {
                            boolean z5 = G.e;
                            textView2.setVisibility(8);
                            textView.setText(charSequence11);
                            radioButton.a(z5, false);
                            mj3Var.e = J;
                            mj3Var.b();
                            mj3Var.setWillNotDraw(!J);
                        } else {
                            CharSequence charSequence12 = G.o;
                            boolean z6 = G.e;
                            textView2.setVisibility(0);
                            textView2.setText(charSequence12);
                            textView.setText(charSequence11);
                            radioButton.a(z6, false);
                            mj3Var.e = J;
                            mj3Var.b();
                            mj3Var.setWillNotDraw(!J);
                        }
                        mj3Var.a = G.d;
                        break;
                    case 11:
                    case 12:
                        q9f q9fVar = (q9f) view;
                        q9fVar.g(i3, G, J);
                        if (i4 == 12) {
                            q9fVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        q9f q9fVar2 = (q9f) view;
                        q9fVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        q9fVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        q9fVar2.setAddButtonVisible(!G.e);
                        q9fVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        xwa xwaVar = (xwa) view;
                        xwaVar.b(G.A, null, G.q);
                        xwaVar.setMinAllowedIndex((int) G.C);
                        xwaVar.setCallback(new tlb((Object) G, (byte) 19));
                        break;
                    case 15:
                        zwa zwaVar = (zwa) view;
                        zwaVar.d(G.A, (ywa) G.H, G.D);
                        zwaVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        eb9 eb9Var = (eb9) view;
                        eb9Var.d.a(G.e, false);
                        eb9Var.setReorder(this.R);
                        Object obj3 = G.H;
                        if (obj3 instanceof ib9) {
                            eb9Var.a((ib9) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        db9 db9Var = (db9) view;
                        db9Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof ib9) {
                            ib9 ib9Var = (ib9) obj4;
                            sd0 sd0Var = db9Var.a;
                            int[] iArr = db9Var.r;
                            TextView textView3 = db9Var.d;
                            ImageReceiver imageReceiver2 = db9Var.b;
                            int i12 = t9f.w0;
                            db9Var.c.setText(mk7.w1(i12).E1(t9f.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            dc7 dc7Var = ib9Var.e;
                            if (dc7Var != null) {
                                spannableStringBuilder.append(oz3.m(dc7Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (ib9Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = nm.q.x - nm.M(80.0f);
                                int a = ib9Var.a() - 1;
                                int i13 = s0.d;
                                SpannableString spannableString = new SpannableString("+");
                                s0 s0Var = new s0(a);
                                iArr[0] = (int) (s0Var.c.c + nm.M(10.0f));
                                spannableString.setSpan(s0Var, 0, spannableString.length(), 33);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, textView3.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
                                if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                                    spannableStringBuilder2.append((CharSequence) "  ");
                                }
                                spannableStringBuilder2.append((CharSequence) spannableString);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            textView3.setText(spannableStringBuilder);
                            TLRPC.MessageMedia r1 = dc7.r1(ib9Var.e);
                            if (r1 != null) {
                                TLRPC.Photo photo = r1.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y = pg4.y(photo.sizes, nm.M(36.0f), true, null, true);
                                    au5 f = au5.f(y, r1.photo);
                                    dc7 dc7Var2 = ib9Var.e;
                                    imageReceiver2.a0(f, "36_36", dc7Var2.I1, y == null ? 0L : y.size, null, dc7Var2, 0);
                                    imageReceiver2.o0(nm.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = r1.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize y2 = pg4.y(document2.thumbs, nm.M(36.0f), true, null, true);
                                        TLRPC.Document document3 = r1.document;
                                        if (y2 == null) {
                                            au5 b2 = au5.b(document3);
                                            j = r1.document.size;
                                            str2 = "g";
                                            au5Var = b2;
                                        } else {
                                            au5 f2 = au5.f(y2, document3);
                                            j = y2.size;
                                            au5Var = f2;
                                            str2 = "36_36";
                                        }
                                        long j5 = j;
                                        dc7 dc7Var3 = ib9Var.e;
                                        imageReceiver3.a0(au5Var, str2, dc7Var3.I1, j5, null, dc7Var3, 0);
                                        imageReceiver3.o0(nm.M(6.0f));
                                    }
                                }
                                db9Var.s = J;
                                db9Var.invalidate();
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            sd0Var.p(t9f.h(i12).f());
                            imageReceiver.S(t9f.h(i12).f(), sd0Var, null);
                            imageReceiver.o0(nm.M(56.0f));
                            db9Var.s = J;
                            db9Var.invalidate();
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        rbb rbbVar = (rbb) view;
                        int i14 = G.A;
                        fbb fbbVar = (fbb) G.H;
                        jq1 jq1Var = new jq1(this, G, b);
                        rbbVar.y = i14;
                        rbbVar.H = jq1Var;
                        rbbVar.e(fbbVar, false);
                        break;
                    case 24:
                        ((xk1) view).set((wk1) G.H);
                        break;
                    case 25:
                        yk1 yk1Var = (yk1) view;
                        TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction = (TL_stats.BroadcastRevenueTransaction) G.H;
                        mn mnVar = yk1Var.b;
                        ule uleVar2 = yk1Var.a;
                        TextView textView4 = yk1Var.c;
                        TextView textView5 = yk1Var.d;
                        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal) {
                            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
                            textView4.setText(fj6.M0(2131747956, null));
                            if (tL_broadcastRevenueTransactionWithdrawal.pending) {
                                textView5.setText(fj6.M0(2131747959, null));
                                z = false;
                                v6fVar = G;
                            } else {
                                z = tL_broadcastRevenueTransactionWithdrawal.failed;
                                v6fVar = G;
                                textView5.setText(fj6.Q(tL_broadcastRevenueTransactionWithdrawal.date).concat(z ? " — ".concat(fj6.M0(2131747960, null)) : ""));
                            }
                            j2 = tL_broadcastRevenueTransactionWithdrawal.amount;
                            c = 65535;
                        } else {
                            v6fVar = G;
                            if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds)) {
                                if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                                    textView4.setText(fj6.M0(2131747957, null));
                                    textView5.setText(fj6.Q(r4.from_date));
                                    j2 = ((TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction).amount;
                                }
                                G = v6fVar;
                                break;
                            } else {
                                textView4.setText(fj6.M0(2131747958, null));
                                textView5.setText(fj6.Q(r4.from_date) + " - " + fj6.Q(r4.to_date));
                                j2 = ((TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction).amount;
                            }
                            z = false;
                            c = 1;
                        }
                        ane.X(textView5, z ? yle.j7 : yle.s6, uleVar2);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) (c < 0 ? "-" : "+"));
                        spannableStringBuilder3.append((CharSequence) "TON ");
                        spannableStringBuilder3.append((CharSequence) yk1Var.e.format(Math.abs(j2) / 1.0E9d));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder3, ".");
                        if (indexOf >= 0) {
                            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.15f), 0, indexOf + 1, 33);
                        }
                        mnVar.setText(zk1.L(spannableStringBuilder3, mnVar.getPaint(), 1.1f, nm.M(0.33f), false));
                        ane.X(mnVar, c < 0 ? yle.k7 : yle.f8, uleVar2);
                        yk1Var.f = J;
                        yk1Var.setWillNotDraw(!J);
                        G = v6fVar;
                    case 27:
                        wjb wjbVar = (wjb) view;
                        long j6 = wjbVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof k2d)) {
                            if (obj5 instanceof bxb) {
                                j3 = -((bxb) obj5).id;
                            }
                            boolean z7 = j6 != j4;
                            wjbVar.d(false, true);
                            wjbVar.set(G.H);
                            wjbVar.f.setVisibility(8);
                            wjbVar.h.setVisibility(0);
                            wjbVar.c(G.e, z7);
                            wjbVar.setDivider(J);
                            break;
                        } else {
                            j3 = ((k2d) obj5).id;
                        }
                        j4 = j3;
                        if (j6 != j4) {
                        }
                        wjbVar.d(false, true);
                        wjbVar.set(G.H);
                        wjbVar.f.setVisibility(8);
                        wjbVar.h.setVisibility(0);
                        wjbVar.c(G.e, z7);
                        wjbVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            ane.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            ane.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((d8f) view).setHeight(G.A);
                        break;
                    case 29:
                        d61 d61Var = (d61) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof e61) {
                            bwa bwaVar3 = d61Var.c;
                            qza qzaVar = d61Var.b;
                            d61Var.e = J;
                            eub eubVar = ((e61) obj6).a;
                            d61Var.f = eubVar;
                            boolean isEmpty4 = TextUtils.isEmpty(eubVar.title);
                            bwa bwaVar4 = d61Var.a;
                            eub eubVar2 = d61Var.f;
                            if (isEmpty4) {
                                String str4 = eubVar2.link;
                                j61[] j61VarArr = j61.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                bwaVar4.l(str4, false);
                            } else {
                                bwaVar4.l(eubVar2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(d61Var.f.message);
                            eub eubVar3 = d61Var.f;
                            zz6.j(eubVar3.entities, eubVar3.message, spannableStringBuilder4, -1);
                            CharSequence m = oz3.m(spannableStringBuilder4, qzaVar.getPaint().getFontMetricsInt(), false, null, 0);
                            dc7.Q5(m, d61Var.f.entities, qzaVar.getPaint().getFontMetricsInt(), false);
                            qzaVar.setText(m);
                            int i15 = d61Var.f.views;
                            if (i15 == 0) {
                                bwaVar3.l(fj6.a0(null, null, 2131747763, new Object[0]), false);
                            } else {
                                bwaVar3.l(fj6.G(i15, "Clicks", new Object[0]), false);
                            }
                            bwaVar3.requestLayout();
                            d61Var.invalidate();
                            break;
                        }
                        break;
                    case ex7.S /* 30 */:
                        uje ujeVar = (uje) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        ujeVar.b.l(charSequence14, false);
                        ujeVar.a.setImageResource(i16);
                        ujeVar.setDivider(J);
                        ane.h(yle.b5, this.S, ujeVar);
                        break;
                    case 31:
                        kd5 kd5Var = (kd5) view;
                        if (!TextUtils.equals(kd5Var.getText(), G.m)) {
                            kd5Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            kd5Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        l59 l59Var = (l59) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof k2d) && (i2 = ((k2d) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = fj6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof bxb)) {
                                }
                                String str5 = str;
                                boolean z8 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof ubf) {
                                }
                                l59Var.F0 = z8;
                                l59Var.G0 = r11;
                                l59Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                l59Var.w(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                l59Var.v(G.e, false);
                                l59Var.P = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof bxb)) {
                            }
                            String str52 = str;
                            boolean z82 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof ubf) {
                            }
                            l59Var.F0 = z82;
                            l59Var.G0 = r11;
                            l59Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            l59Var.w(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            l59Var.v(G.e, false);
                            l59Var.P = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof k2d ? faf.p((k2d) obj7) : obj7 instanceof bxb ? qe2.K((bxb) obj7, false) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof bxb)) {
                                        bxb bxbVar = (bxb) obj7;
                                        if (bxbVar.participants_count != 0) {
                                            String H = (!qe2.T(bxbVar) || bxbVar.megagroup) ? fj6.H(' ', "Members", bxbVar.participants_count) : fj6.H(' ', "Subscribers", bxbVar.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str = bxbVar.title;
                                    } else if (obj7 instanceof k2d) {
                                        str = faf.r((k2d) obj7);
                                    }
                                    String str522 = str;
                                    boolean z822 = G.u;
                                    Object obj822 = G.I;
                                    ubf ubfVar = obj822 instanceof ubf ? (ubf) obj822 : null;
                                    l59Var.F0 = z822;
                                    l59Var.G0 = ubfVar;
                                    l59Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    l59Var.w(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    l59Var.v(G.e, false);
                                    l59Var.P = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof bxb)) {
                            }
                            String str5222 = str;
                            boolean z8222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof ubf) {
                            }
                            l59Var.F0 = z8222;
                            l59Var.G0 = ubfVar;
                            l59Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            l59Var.w(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            l59Var.v(G.e, false);
                            l59Var.P = J;
                        }
                        break;
                    case 33:
                        yi3 yi3Var = (yi3) view;
                        Object obj9 = G.H;
                        dc7 dc7Var4 = obj9 instanceof dc7 ? (dc7) obj9 : null;
                        yi3Var.w2 = J;
                        if (dc7Var4 != null) {
                            yi3Var.d0(dc7.E0(dc7Var4.k), dc7Var4, dc7Var4.k.date, false, false);
                            break;
                        } else {
                            yi3Var.d0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((lp4) view).setViewType(G.A);
                        break;
                    case 35:
                    case 36:
                    case 41:
                        oi2 oi2Var = (oi2) view;
                        oi2Var.setPad(G.i);
                        oi2Var.e(G.m, "", G.e, J, oi2Var.a == G.d);
                        oi2Var.a = G.d;
                        oi2Var.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 36 || i4 == 41) {
                            boolean z9 = G.f;
                            CharSequence charSequence16 = G.p;
                            View.OnClickListener onClickListener = G.E;
                            ni2 ni2Var = oi2Var.w;
                            if (ni2Var != null) {
                                vo voVar3 = (vo) ni2Var.c;
                                voVar3.a();
                                voVar3.setText(charSequence16);
                                View view6 = ni2Var.d;
                                view6.animate().cancel();
                                view6.animate().rotation(z9 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(i63.h).start();
                                if (onClickListener != null) {
                                    ni2Var.setOnClickListener(onClickListener);
                                    break;
                                }
                            }
                        }
                        break;
                    case 37:
                        oi2 oi2Var2 = (oi2) view;
                        oi2Var2.setPad(G.i);
                        oi2Var2.setUserOrChat((TLObject) G.H);
                        oi2Var2.c(G.e, oi2Var2.a == G.d);
                        oi2Var2.a = G.d;
                        oi2Var2.setNeedDivider(J);
                        break;
                    case 39:
                    case 40:
                        sie sieVar = (sie) view;
                        sieVar.d(G.m.toString(), G.e, J, sieVar.a == G.d);
                        sieVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = sieVar.getCheckBox();
                        int i17 = G.A == 0 ? yle.G6 : yle.l7;
                        int i18 = yle.H6;
                        int i19 = yle.X5;
                        checkBox.d(i17, i18, i19, i19);
                        sieVar.a = G.d;
                        sieVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                sieVar.a(new lne((Object) G, (Object) sieVar, (byte) 26), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = sieVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        bm5 bm5Var2 = (bm5) view;
                        bm5Var2.c(G.p, bm5Var2.a == G.d);
                        bm5Var2.a = G.d;
                        break;
                    case 43:
                        nke nkeVar = (nke) view;
                        nkeVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                nkeVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                nkeVar.b(charSequence17, J);
                            }
                        }
                        nkeVar.setIcon(G.k);
                        break;
                    case 44:
                        ((oc9) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                u6f I = v6f.I(i4);
                if (I != null) {
                    I.b(ci9Var.a, G, J, this, ch9Var instanceof l8f ? (l8f) ch9Var : null);
                }
            }
            ubf ubfVar2 = G.G;
            if (ubfVar2 != null) {
                ubfVar2.a(view);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gh9
    public ci9 x(ViewGroup viewGroup, int i) {
        View hi9Var;
        View bm5Var;
        View bm5Var2;
        View qy7Var;
        int i2;
        bm5 bm5Var3;
        boolean z = this.n;
        int i3 = z ? yle.b5 : yle.X5;
        ch9 ch9Var = this.d;
        ule uleVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            int i4 = 8;
            switch (i) {
                case -5:
                    hi9Var = new hi9(context);
                    hi9Var.setTag(-33024);
                    bm5Var = hi9Var;
                    break;
                case -4:
                case -1:
                    hi9Var = new sn8(context, (byte) 26);
                    if (i == -4) {
                        hi9Var.setTag(-33024);
                    }
                    bm5Var = hi9Var;
                    break;
                case -3:
                    b8f b8fVar = new b8f(context);
                    b8fVar.a = 0;
                    bm5Var = b8fVar;
                    break;
                case -2:
                    bm5Var = new sn8(context, (byte) 27);
                    break;
                case 0:
                    if (!z) {
                        bm5Var = new bm5(context, uleVar);
                        break;
                    } else {
                        bm5Var = new bm5(this.e, yle.F6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    bm5Var2 = new bm5(this.e, yle.A6, 17, 15, false, this.x);
                    bm5Var = bm5Var2;
                    break;
                case 2:
                    bm5Var = new uve(context, uleVar);
                    break;
                case 3:
                    pie pieVar = new pie(context, uleVar);
                    pieVar.setCompactLayout(this.s);
                    bm5Var = pieVar;
                    break;
                case 4:
                case 9:
                    tie tieVar = new tie(context, uleVar);
                    if (i == 9) {
                        tieVar.setDrawCheckRipple(true);
                        tieVar.d(yle.a6, yle.I6, yle.J6, yle.K6, yle.L6);
                        tieVar.setTypeface(nm.o());
                        tieVar.setHeight(56);
                    }
                    bm5Var = tieVar;
                    break;
                case 5:
                case 6:
                    qy7Var = new qy7(21, 60, this.x, this.e, i == 6);
                    bm5Var = qy7Var;
                    break;
                case 7:
                case 8:
                default:
                    bm5Var = new fje(context, uleVar);
                    break;
                case 10:
                    mj3 mj3Var = new mj3(context);
                    mj3Var.f = 23;
                    TextView textView = new TextView(context);
                    mj3Var.b = textView;
                    ane.X(textView, yle.A6, null);
                    nu8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((fj6.a0 ? 5 : 3) | 16);
                    boolean z2 = fj6.a0;
                    mj3Var.addView(textView, euh.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    mj3Var.c = textView2;
                    ane.X(textView2, yle.C6, null);
                    nu8.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((fj6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    mj3Var.addView(textView2, euh.d(-2, -1.0f, (fj6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    mj3Var.d = radioButton;
                    radioButton.setSize(nm.M(20.0f));
                    ane.O(radioButton, yle.a7, yle.b7, null);
                    mj3Var.addView(radioButton, euh.d(22, 22.0f, (fj6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    mj3Var.b();
                    mj3Var.setHorizontalPadding(21);
                    bm5Var = mj3Var;
                    break;
                case 11:
                case 12:
                    q9f q9fVar = new q9f(context, 6, i != 12 ? 0 : 3, false);
                    q9fVar.setSelfAsSavedMessages(true);
                    bm5Var = q9fVar;
                    break;
                case 13:
                    bm5Var2 = new q9f(6, 0, null, this.e, false, true);
                    bm5Var = bm5Var2;
                    break;
                case 14:
                    bm5Var = new xwa(context, uleVar);
                    break;
                case 15:
                    bm5Var = new zwa(context, uleVar);
                    break;
                case 16:
                    bm5Var = new eb9(uleVar, context, this.Q != null);
                    break;
                case 17:
                    bm5Var = new db9(context, uleVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.I == null) {
                        this.I = new mh0((ule) null);
                    }
                    qy7Var = new rbb(this.e, this.f, i - 18, this.I, this.h);
                    bm5Var = qy7Var;
                    break;
                case 24:
                    bm5Var = new xk1(context, uleVar);
                    break;
                case 25:
                    bm5Var = new yk1(context, uleVar);
                    break;
                case 26:
                    bm5 bm5Var4 = new bm5(this.e, yle.A6, 23, 20, 0, false, false, this.x);
                    bm5Var4.setTextSize(20.0f);
                    bm5Var3 = bm5Var4;
                    bm5Var = bm5Var3;
                    break;
                case 27:
                    wjb wjbVar = new wjb(context, uleVar);
                    wjbVar.d(false, false);
                    bm5Var = wjbVar;
                    break;
                case 28:
                    hi9Var = new d8f(context);
                    hi9Var.setTag(-33024);
                    bm5Var = hi9Var;
                    break;
                case 29:
                    bm5Var = new d61(context, uleVar);
                    break;
                case ex7.S /* 30 */:
                    bm5Var = new uje(context, uleVar);
                    break;
                case 31:
                    if (ch9Var != null && ch9Var.h1()) {
                        kd5 kd5Var = new kd5(28, uleVar, context);
                        kd5Var.setNoBackground(true);
                        bm5Var = kd5Var;
                        break;
                    } else {
                        bm5Var = new kd5(context, uleVar);
                        break;
                    }
                    break;
                case 32:
                    bm5Var = new l59(context, null);
                    break;
                case 33:
                    bm5Var = new yi3(context, true);
                    break;
                case 34:
                    lp4 lp4Var = new lp4(context, uleVar);
                    lp4Var.setIsSingleCell(true);
                    bm5Var = lp4Var;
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
                        oi2 oi2Var = new oi2(i2, 21, this.x, this.e, true);
                        oi2Var.getCheckBoxRound().b(yle.P6, yle.a7, yle.e7);
                        bm5Var3 = oi2Var;
                        bm5Var = bm5Var3;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    oi2 oi2Var2 = new oi2(i2, 21, this.x, this.e, true);
                    oi2Var2.getCheckBoxRound().b(yle.P6, yle.a7, yle.e7);
                    bm5Var3 = oi2Var2;
                    bm5Var = bm5Var3;
                case 38:
                    bm5Var = new gn2(context, uleVar);
                    break;
                case 39:
                case 40:
                    bm5Var = new sie(context);
                    break;
                case 42:
                    bm5Var3 = new bm5(this.e, yle.F6, 21, 15, 0, false, true, this.x);
                    bm5Var = bm5Var3;
                    break;
                case 43:
                    bm5Var = new nke(0, uleVar, context);
                    break;
                case 44:
                    bm5Var = new oc9(context, false);
                    break;
            }
        } else {
            u6f I = v6f.I(i);
            bm5Var = I != null ? I.d(context, ch9Var, this.f, uleVar) : new View(context);
        }
        if (N(i)) {
            ane.h(i3, this.S, bm5Var);
        }
        return new mg9(bm5Var);
    }

    @Override // gh9
    public void y(ci9 ci9Var) {
        R(ci9Var, this.R);
        P(ci9Var);
    }
}
