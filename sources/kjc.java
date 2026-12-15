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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class kjc extends oa {
    public wg0 F;
    public hjc J;
    public hjc K;
    public int L;
    public boolean M;
    public jmc N;
    public boolean O;
    public final ag9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public jmc w;
    public final rxb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final zd P = new zd(this, 5);

    public kjc(ag9 ag9Var, Context context, int i, int i2, boolean z, jmc jmcVar, rxb rxbVar) {
        this.d = ag9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = jmcVar;
        this.x = rxbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        yhc I = zhc.I(i);
        return I != null && I.g();
    }

    @Override // zf9
    public boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        zhc G = G(bh9Var.b());
        if (i >= 10000) {
            yhc I = zhc.I(i);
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
            ArrayList arrayList = this.I;
            if (i < arrayList.size()) {
                hjc hjcVar = (hjc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(hjcVar.a, hjcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final zhc G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (i < arrayList.size()) {
            return (zhc) arrayList.get(i);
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
            hjc hjcVar = (hjc) arrayList.get(i2);
            if (i >= hjcVar.a && i <= hjcVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return vxb.u0(i, this.x);
    }

    public final boolean J(int i) {
        zhc G = G(i);
        zhc G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        hjc hjcVar = this.K;
        if (hjcVar != null) {
            hjcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        hjc hjcVar = new hjc();
        this.K = hjcVar;
        hjcVar.a = this.E.size();
        hjc hjcVar2 = this.K;
        hjcVar2.b = -1;
        this.I.add(hjcVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        ag9 ag9Var = this.d;
        if (ag9Var != null && ag9Var.g1() && ag9Var.getSectionsDrawBackground()) {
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
            case ov7.S /* 30 */:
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
        ag9 ag9Var = this.d;
        if (ag9Var == null || !ag9Var.f0()) {
            Q(z);
        } else {
            ag9Var.post(new ec8((byte) 21, (Object) this, z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(bh9 bh9Var) {
        View view = bh9Var.a;
        if (view instanceof oxb) {
            ((oxb) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = xyb.b;
            if (N(bh9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? vxb.b5 : vxb.X5));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        ag9 ag9Var = this.d;
        if (ag9Var == null || !ag9Var.f0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            jmc jmcVar = this.w;
            if (jmcVar != null) {
                jmcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(bh9 bh9Var, boolean z) {
        if (bh9Var != null) {
            View view = bh9Var.a;
            int i = bh9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((v99) view).setReorder(z);
            } else {
                yhc I = zhc.I(i);
                if (I != null) {
                    I.a(this.d, view, G(bh9Var.b()));
                }
            }
        }
    }

    public final void S() {
        ag9 ag9Var = this.d;
        if (ag9Var != null) {
            ArrayList arrayList = ag9Var.L2;
            if (arrayList == null) {
                ag9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                hjc hjcVar = (hjc) obj;
                ag9Var.L2.add(Long.valueOf(bm.x2(hjcVar.a, hjcVar.b)));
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
        jmc jmcVar = this.w;
        if (jmcVar != null) {
            jmcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        hjc hjcVar = this.J;
        if (hjcVar != null) {
            hjcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            hjc hjcVar2 = this.J;
            if (hjcVar2.a == hjcVar2.b) {
                this.H.remove(hjcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        hjc hjcVar = new hjc();
        this.J = hjcVar;
        hjcVar.a = this.E.size() + (this.G ? 1 : 0);
        hjc hjcVar2 = this.J;
        hjcVar2.b = -1;
        this.H.add(hjcVar2);
    }

    @Override // fg9
    public final int b() {
        return this.E.size();
    }

    @Override // fg9
    public final int d(int i) {
        zhc G = G(i);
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
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(bh9 bh9Var, int i) {
        String str;
        fvb fvbVar;
        ImageReceiver imageReceiver;
        long j;
        qt5 qt5Var;
        String str2;
        zhc zhcVar;
        long j2;
        boolean z;
        char c;
        long j3;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        ag9 ag9Var = this.d;
        rxb rxbVar = this.x;
        zhc G = G(i);
        zhc G2 = G(i + 1);
        zhc G3 = G(i - 1);
        if (G != null) {
            int i4 = bh9Var.f;
            View view = bh9Var.a;
            boolean J = J(i);
            P(bh9Var);
            if (i4 < 10000) {
                long j4 = 0;
                byte b = 2;
                str = "";
                switch (i4) {
                    case -5:
                        gh9 gh9Var = (gh9) view;
                        if (gh9Var.getChildCount() != (G.c == null ? 0 : 1) || gh9Var.getChildAt(0) != G.c) {
                            gh9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                bm.E2(view2);
                                gh9Var.addView(G.c, x2f.c(-1.0f, -1));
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
                                bm.E2(view3);
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? x2f.c(G.A, -1) : x2f.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        gjc gjcVar = (gjc) view;
                        gjcVar.setMinusHeight(G.A);
                        gjcVar.setMinusPadding(z3e.a(G.z, 1));
                        if (gjcVar.getChildCount() != (G.c == null ? 0 : 1) || gjcVar.getChildAt(0) != G.c) {
                            gjcVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                bm.E2(view4);
                                gjcVar.addView(G.c, x2f.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        tl5 tl5Var = (tl5) view;
                        tl5Var.setText(G.m);
                        tl5Var.b(G.g);
                        break;
                    case 2:
                        r7c r7cVar = (r7c) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                r7cVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            r7cVar.getClass();
                            my6.d0(wkc.t0).f2(r7cVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            r7cVar.setEmojiStatic(i5);
                        } else {
                            r7cVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            r7cVar.a(charSequence3, G.p);
                            break;
                        } else {
                            r7cVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        pub pubVar = (pub) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            pubVar.y = pubVar.getDefaultImageLeft();
                            pubVar.s = pubVar.c(false);
                            sva svaVar = pubVar.a;
                            svaVar.l(charSequence4, false);
                            svaVar.i(null);
                            jo joVar = pubVar.c;
                            pubVar.S = null;
                            joVar.c(null, false, true);
                            pubVar.h.setVisibility(8);
                            joVar.setVisibility(8);
                            pubVar.d.setVisibility(8);
                            db9 db9Var = pubVar.e;
                            db9Var.setVisibility(8);
                            db9Var.setPadding(0, bm.M(7.0f), 0, 0);
                            pubVar.r = J;
                            pubVar.setWillNotDraw(!J);
                            Switch r0 = pubVar.f;
                            if (r0 != null) {
                                r0.setVisibility(8);
                            }
                            pubVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            pubVar.y = pubVar.getDefaultImageLeft();
                            pubVar.s = pubVar.c(false);
                            sva svaVar2 = pubVar.a;
                            svaVar2.l(charSequence5, false);
                            svaVar2.i(null);
                            jo joVar2 = pubVar.c;
                            pubVar.S = null;
                            joVar2.c(null, false, true);
                            pubVar.h.setVisibility(8);
                            joVar2.setVisibility(8);
                            pubVar.d.setVisibility(8);
                            db9 db9Var2 = pubVar.e;
                            db9Var2.setVisibility(8);
                            db9Var2.setPadding(0, bm.M(7.0f), 0, 0);
                            pubVar.r = J;
                            pubVar.setWillNotDraw(!J);
                            Switch r02 = pubVar.f;
                            if (r02 != null) {
                                r02.setVisibility(8);
                            }
                            pubVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    pubVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        pubVar.k(charSequence6, J);
                                    } else {
                                        pubVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                pubVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    pubVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    pubVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = vxb.k6;
                            pubVar.g(i9, i9);
                        } else if (G.s) {
                            pubVar.g(vxb.k7, vxb.j7);
                        } else {
                            pubVar.g(vxb.g6, vxb.A6);
                        }
                        pubVar.h(45, G.u, true);
                        pubVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        tub tubVar = (tub) view;
                        if (tubVar.b == G.d) {
                            tubVar.setChecked(G.e);
                        }
                        tubVar.e(null, G.g);
                        tubVar.f(G.m, G.e, J);
                        tubVar.b = G.d;
                        if (i4 == 9) {
                            xyb.h(G.e ? vxb.Z5 : vxb.Y5, null, view);
                            break;
                        }
                        break;
                    case 5:
                        zw7 zw7Var = (zw7) view;
                        CharSequence charSequence9 = G.n;
                        zw7Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((zw7) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            fvb fvbVar2 = (fvb) view;
                            if (TextUtils.isEmpty(G.m)) {
                                fvbVar2.setFixedSize(i4 == 8 ? ov7.w3 : 12);
                                fvbVar2.setText("");
                            } else {
                                fvbVar2.setFixedSize(0);
                                fvbVar2.setText(G.m);
                            }
                            if (G.r) {
                                fvbVar2.setTextGravity(17);
                                fvbVar2.getTextView().setWidth(Math.min(sm5.a(fvbVar2.getText(), fvbVar2.getTextView().getPaint()), bm.q.x - bm.M(60.0f)));
                                fvbVar2.getTextView().setPadding(0, bm.M(17.0f), 0, bm.M(17.0f));
                                fvbVar = fvbVar2;
                            } else {
                                fvbVar2.setTextGravity(8388611);
                                fvbVar2.getTextView().setMinWidth(0);
                                fvbVar2.getTextView().setMaxWidth(bm.q.x);
                                fvbVar2.getTextView().setPadding(0, bm.M(10.0f), 0, bm.M(17.0f));
                                fvbVar = fvbVar2;
                            }
                        } else if (i4 == 38) {
                            xn2 xn2Var = (xn2) view;
                            CharSequence charSequence10 = G.p;
                            boolean z2 = G.f;
                            xn2Var.a.setText(charSequence10);
                            View view5 = xn2Var.b;
                            view5.animate().cancel();
                            view5.animate().rotation(z2 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(f73.h).start();
                            if (G.r) {
                                xn2Var.setColor(vxb.k6);
                                fvbVar = xn2Var;
                            } else if (G.s) {
                                xn2Var.setColor(vxb.j7);
                                fvbVar = xn2Var;
                            } else {
                                xn2Var.setColor(vxb.A6);
                                fvbVar = xn2Var;
                            }
                        } else {
                            fvbVar = null;
                        }
                        boolean z3 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z4 = (G2 == null || K(G2.a)) ? false : true;
                        if (!ag9Var.g1()) {
                            Drawable V0 = vxb.V0(this.e, z3 ? z4 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z4 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, vxb.u0(vxb.V6, rxbVar));
                            if (!this.n) {
                                fvbVar.setBackground(V0);
                                break;
                            } else {
                                int i10 = vxb.c5;
                                fvbVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == vxb.u0(i10, rxbVar) ? new jjc(i10, rxbVar) : new ColorDrawable(I(i10)), V0}));
                                break;
                            }
                        } else {
                            fvbVar.setBackground(null);
                            break;
                        }
                        break;
                    case 10:
                        xi3 xi3Var = (xi3) view;
                        int i11 = xi3Var.a;
                        TextView textView = xi3Var.b;
                        TextView textView2 = xi3Var.c;
                        RadioButton radioButton = xi3Var.d;
                        if (i11 == G.d) {
                            radioButton.a(G.e, true);
                            xi3Var.a(G.g, true);
                        } else {
                            xi3Var.a(G.g, false);
                        }
                        boolean isEmpty3 = TextUtils.isEmpty(G.o);
                        CharSequence charSequence11 = G.m;
                        if (isEmpty3) {
                            boolean z5 = G.e;
                            textView2.setVisibility(8);
                            textView.setText(charSequence11);
                            radioButton.a(z5, false);
                            xi3Var.e = J;
                            xi3Var.b();
                            xi3Var.setWillNotDraw(!J);
                        } else {
                            CharSequence charSequence12 = G.o;
                            boolean z6 = G.e;
                            textView2.setVisibility(0);
                            textView2.setText(charSequence12);
                            textView.setText(charSequence11);
                            radioButton.a(z6, false);
                            xi3Var.e = J;
                            xi3Var.b();
                            xi3Var.setWillNotDraw(!J);
                        }
                        xi3Var.a = G.d;
                        break;
                    case 11:
                    case 12:
                        tkc tkcVar = (tkc) view;
                        tkcVar.g(i3, G, J);
                        if (i4 == 12) {
                            tkcVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        tkc tkcVar2 = (tkc) view;
                        tkcVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        tkcVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        tkcVar2.setAddButtonVisible(!G.e);
                        tkcVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        mwa mwaVar = (mwa) view;
                        mwaVar.b(G.A, null, G.q);
                        mwaVar.setMinAllowedIndex((int) G.C);
                        mwaVar.setCallback(new v2c(G, (byte) 5));
                        break;
                    case 15:
                        owa owaVar = (owa) view;
                        owaVar.d(G.A, (nwa) G.H, G.D);
                        owaVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        v99 v99Var = (v99) view;
                        v99Var.d.a(G.e, false);
                        v99Var.setReorder(this.O);
                        Object obj3 = G.H;
                        if (obj3 instanceof z99) {
                            v99Var.a((z99) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        u99 u99Var = (u99) view;
                        u99Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof z99) {
                            z99 z99Var = (z99) obj4;
                            ad0 ad0Var = u99Var.a;
                            int[] iArr = u99Var.r;
                            TextView textView3 = u99Var.d;
                            ImageReceiver imageReceiver2 = u99Var.b;
                            int i12 = wkc.t0;
                            u99Var.c.setText(ij7.s1(i12).A1(wkc.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            xa7 xa7Var = z99Var.e;
                            if (xa7Var != null) {
                                spannableStringBuilder.append(oy3.m(xa7Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (z99Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = bm.q.x - bm.M(80.0f);
                                int a = z99Var.a() - 1;
                                int i13 = t0.d;
                                SpannableString spannableString = new SpannableString("+");
                                t0 t0Var = new t0(a);
                                iArr[0] = (int) (t0Var.c.c + bm.M(10.0f));
                                spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, textView3.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
                                if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                                    spannableStringBuilder2.append((CharSequence) "  ");
                                }
                                spannableStringBuilder2.append((CharSequence) spannableString);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            textView3.setText(spannableStringBuilder);
                            TLRPC.MessageMedia n1 = xa7.n1(z99Var.e);
                            if (n1 != null) {
                                TLRPC.Photo photo = n1.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = uf4.x(photo.sizes, bm.M(36.0f), true, null, true);
                                    qt5 f = qt5.f(x, n1.photo);
                                    xa7 xa7Var2 = z99Var.e;
                                    imageReceiver2.c0(f, "36_36", xa7Var2.I1, x == null ? 0L : x.size, null, xa7Var2, 0);
                                    imageReceiver2.q0(bm.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = n1.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize x2 = uf4.x(document2.thumbs, bm.M(36.0f), true, null, true);
                                        TLRPC.Document document3 = n1.document;
                                        if (x2 == null) {
                                            qt5 b2 = qt5.b(document3);
                                            j = n1.document.size;
                                            str2 = "g";
                                            qt5Var = b2;
                                        } else {
                                            qt5 f2 = qt5.f(x2, document3);
                                            j = x2.size;
                                            qt5Var = f2;
                                            str2 = "36_36";
                                        }
                                        long j5 = j;
                                        xa7 xa7Var3 = z99Var.e;
                                        imageReceiver3.c0(qt5Var, str2, xa7Var3.I1, j5, null, xa7Var3, 0);
                                        imageReceiver3.q0(bm.M(6.0f));
                                    }
                                }
                                u99Var.s = J;
                                u99Var.invalidate();
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            ad0Var.q(wkc.h(i12).f());
                            imageReceiver.U(wkc.h(i12).f(), ad0Var, null);
                            imageReceiver.q0(bm.M(56.0f));
                            u99Var.s = J;
                            u99Var.invalidate();
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        nbb nbbVar = (nbb) view;
                        int i14 = G.A;
                        bbb bbbVar = (bbb) G.H;
                        eq1 eq1Var = new eq1(this, G, b);
                        nbbVar.y = i14;
                        nbbVar.E = eq1Var;
                        nbbVar.e(bbbVar, false);
                        break;
                    case 24:
                        ((tk1) view).set((sk1) G.H);
                        break;
                    case 25:
                        uk1 uk1Var = (uk1) view;
                        TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction = (TL_stats.BroadcastRevenueTransaction) G.H;
                        an anVar = uk1Var.b;
                        rxb rxbVar2 = uk1Var.a;
                        TextView textView4 = uk1Var.c;
                        TextView textView5 = uk1Var.d;
                        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal) {
                            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
                            textView4.setText(fi6.M0(2131748066, null));
                            if (tL_broadcastRevenueTransactionWithdrawal.pending) {
                                textView5.setText(fi6.M0(2131748069, null));
                                z = false;
                                zhcVar = G;
                            } else {
                                z = tL_broadcastRevenueTransactionWithdrawal.failed;
                                zhcVar = G;
                                textView5.setText(fi6.Q(tL_broadcastRevenueTransactionWithdrawal.date).concat(z ? " — ".concat(fi6.M0(2131748070, null)) : ""));
                            }
                            j2 = tL_broadcastRevenueTransactionWithdrawal.amount;
                            c = 65535;
                        } else {
                            zhcVar = G;
                            if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds)) {
                                if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                                    textView4.setText(fi6.M0(2131748067, null));
                                    textView5.setText(fi6.Q(r4.from_date));
                                    j2 = ((TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction).amount;
                                }
                                G = zhcVar;
                                break;
                            } else {
                                textView4.setText(fi6.M0(2131748068, null));
                                textView5.setText(fi6.Q(r4.from_date) + " - " + fi6.Q(r4.to_date));
                                j2 = ((TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction).amount;
                            }
                            z = false;
                            c = 1;
                        }
                        xyb.X(textView5, z ? vxb.j7 : vxb.s6, rxbVar2);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) (c < 0 ? "-" : "+"));
                        spannableStringBuilder3.append((CharSequence) "TON ");
                        spannableStringBuilder3.append((CharSequence) uk1Var.e.format(Math.abs(j2) / 1.0E9d));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder3, ".");
                        if (indexOf >= 0) {
                            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.15f), 0, indexOf + 1, 33);
                        }
                        anVar.setText(vk1.L(spannableStringBuilder3, anVar.getPaint(), 1.1f, bm.M(0.33f), false));
                        xyb.X(anVar, c < 0 ? vxb.k7 : vxb.f8, rxbVar2);
                        uk1Var.f = J;
                        uk1Var.setWillNotDraw(!J);
                        G = zhcVar;
                    case 27:
                        qjb qjbVar = (qjb) view;
                        long j6 = qjbVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof TLRPC.User)) {
                            if (obj5 instanceof TLRPC.Chat) {
                                j3 = -((TLRPC.Chat) obj5).id;
                            }
                            boolean z7 = j6 != j4;
                            qjbVar.d(false, true);
                            qjbVar.set(G.H);
                            qjbVar.f.setVisibility(8);
                            qjbVar.h.setVisibility(0);
                            qjbVar.c(G.e, z7);
                            qjbVar.setDivider(J);
                            break;
                        } else {
                            j3 = ((TLRPC.User) obj5).id;
                        }
                        j4 = j3;
                        if (j6 != j4) {
                        }
                        qjbVar.d(false, true);
                        qjbVar.set(G.H);
                        qjbVar.f.setVisibility(8);
                        qjbVar.h.setVisibility(0);
                        qjbVar.c(G.e, z7);
                        qjbVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            xyb.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            xyb.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((ijc) view).setHeight(G.A);
                        break;
                    case 29:
                        u51 u51Var = (u51) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof v51) {
                            sva svaVar3 = u51Var.c;
                            hza hzaVar = u51Var.b;
                            u51Var.e = J;
                            TL_account.TL_businessChatLink tL_businessChatLink = ((v51) obj6).a;
                            u51Var.f = tL_businessChatLink;
                            boolean isEmpty4 = TextUtils.isEmpty(tL_businessChatLink.title);
                            sva svaVar4 = u51Var.a;
                            TL_account.TL_businessChatLink tL_businessChatLink2 = u51Var.f;
                            if (isEmpty4) {
                                String str4 = tL_businessChatLink2.link;
                                a61[] a61VarArr = a61.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                svaVar4.l(str4, false);
                            } else {
                                svaVar4.l(tL_businessChatLink2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(u51Var.f.message);
                            TL_account.TL_businessChatLink tL_businessChatLink3 = u51Var.f;
                            my6.h(tL_businessChatLink3.entities, tL_businessChatLink3.message, spannableStringBuilder4, -1);
                            CharSequence m = oy3.m(spannableStringBuilder4, hzaVar.getPaint().getFontMetricsInt(), false, null, 0);
                            xa7.E5(m, u51Var.f.entities, hzaVar.getPaint().getFontMetricsInt(), false);
                            hzaVar.setText(m);
                            int i15 = u51Var.f.views;
                            if (i15 == 0) {
                                svaVar3.l(fi6.a0(null, null, 2131747873, new Object[0]), false);
                            } else {
                                svaVar3.l(fi6.G(i15, "Clicks", new Object[0]), false);
                            }
                            svaVar3.requestLayout();
                            u51Var.invalidate();
                            break;
                        }
                        break;
                    case ov7.S /* 30 */:
                        uvb uvbVar = (uvb) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        uvbVar.b.l(charSequence14, false);
                        uvbVar.a.setImageResource(i16);
                        uvbVar.setDivider(J);
                        xyb.h(vxb.b5, this.P, uvbVar);
                        break;
                    case 31:
                        sb5 sb5Var = (sb5) view;
                        if (!TextUtils.equals(sb5Var.getText(), G.m)) {
                            sb5Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            sb5Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        d49 d49Var = (d49) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof TLRPC.User) && (i2 = ((TLRPC.User) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = fi6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof TLRPC.Chat)) {
                                }
                                String str5 = str;
                                boolean z8 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof qmc) {
                                }
                                d49Var.C0 = z8;
                                d49Var.D0 = r11;
                                d49Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                d49Var.z(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                d49Var.y(G.e, false);
                                d49Var.M = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str52 = str;
                            boolean z82 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof qmc) {
                            }
                            d49Var.C0 = z82;
                            d49Var.D0 = r11;
                            d49Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            d49Var.z(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            d49Var.y(G.e, false);
                            d49Var.M = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof TLRPC.User ? klc.p((TLRPC.User) obj7) : obj7 instanceof TLRPC.Chat ? bf2.K((TLRPC.Chat) obj7, false) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof TLRPC.Chat)) {
                                        TLRPC.Chat chat = (TLRPC.Chat) obj7;
                                        if (chat.participants_count != 0) {
                                            String H = (!bf2.T(chat) || chat.megagroup) ? fi6.H(' ', "Members", chat.participants_count) : fi6.H(' ', "Subscribers", chat.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str = chat.title;
                                    } else if (obj7 instanceof TLRPC.User) {
                                        str = klc.r((TLRPC.User) obj7);
                                    }
                                    String str522 = str;
                                    boolean z822 = G.u;
                                    Object obj822 = G.I;
                                    qmc qmcVar = obj822 instanceof qmc ? (qmc) obj822 : null;
                                    d49Var.C0 = z822;
                                    d49Var.D0 = qmcVar;
                                    d49Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    d49Var.z(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    d49Var.y(G.e, false);
                                    d49Var.M = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str5222 = str;
                            boolean z8222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof qmc) {
                            }
                            d49Var.C0 = z8222;
                            d49Var.D0 = qmcVar;
                            d49Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            d49Var.z(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            d49Var.y(G.e, false);
                            d49Var.M = J;
                        }
                        break;
                    case 33:
                        ji3 ji3Var = (ji3) view;
                        Object obj9 = G.H;
                        xa7 xa7Var4 = obj9 instanceof xa7 ? (xa7) obj9 : null;
                        ji3Var.s2 = J;
                        if (xa7Var4 != null) {
                            ji3Var.d0(xa7.B0(xa7Var4.k), xa7Var4, xa7Var4.k.date, false, false);
                            break;
                        } else {
                            ji3Var.d0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((oo4) view).setViewType(G.A);
                        break;
                    case 35:
                    case 36:
                    case 41:
                        dj2 dj2Var = (dj2) view;
                        dj2Var.setPad(G.i);
                        dj2Var.e(G.m, "", G.e, J, dj2Var.a == G.d);
                        dj2Var.a = G.d;
                        dj2Var.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 36 || i4 == 41) {
                            boolean z9 = G.f;
                            CharSequence charSequence16 = G.p;
                            View.OnClickListener onClickListener = G.E;
                            cj2 cj2Var = dj2Var.w;
                            if (cj2Var != null) {
                                jo joVar3 = (jo) cj2Var.c;
                                joVar3.a();
                                joVar3.setText(charSequence16);
                                View view6 = cj2Var.d;
                                view6.animate().cancel();
                                view6.animate().rotation(z9 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(f73.h).start();
                                if (onClickListener != null) {
                                    cj2Var.setOnClickListener(onClickListener);
                                    break;
                                }
                            }
                        }
                        break;
                    case 37:
                        dj2 dj2Var2 = (dj2) view;
                        dj2Var2.setPad(G.i);
                        dj2Var2.setUserOrChat((TLObject) G.H);
                        dj2Var2.c(G.e, dj2Var2.a == G.d);
                        dj2Var2.a = G.d;
                        dj2Var2.setNeedDivider(J);
                        break;
                    case 39:
                    case 40:
                        sub subVar = (sub) view;
                        subVar.d(G.m.toString(), G.e, J, subVar.a == G.d);
                        subVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = subVar.getCheckBox();
                        int i17 = G.A == 0 ? vxb.G6 : vxb.l7;
                        int i18 = vxb.H6;
                        int i19 = vxb.X5;
                        checkBox.d(i17, i18, i19, i19);
                        subVar.a = G.d;
                        subVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                subVar.a(new zrb((Object) G, (Object) subVar, (byte) 28), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = subVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        tl5 tl5Var2 = (tl5) view;
                        tl5Var2.c(G.p, tl5Var2.a == G.d);
                        tl5Var2.a = G.d;
                        break;
                    case 43:
                        nwb nwbVar = (nwb) view;
                        nwbVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                nwbVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                nwbVar.b(charSequence17, J);
                            }
                        }
                        nwbVar.setIcon(G.k);
                        break;
                    case 44:
                        ((gb9) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                yhc I = zhc.I(i4);
                if (I != null) {
                    I.b(bh9Var.a, G, J, this, ag9Var instanceof pjc ? (pjc) ag9Var : null);
                }
            }
            qmc qmcVar2 = G.G;
            if (qmcVar2 != null) {
                qmcVar2.a(view);
            }
        }
    }

    @Override // fg9
    public bh9 x(ViewGroup viewGroup, int i) {
        View gh9Var;
        View tl5Var;
        View tl5Var2;
        tub tubVar;
        View view;
        int i2;
        boolean z = this.n;
        int i3 = z ? vxb.b5 : vxb.X5;
        ag9 ag9Var = this.d;
        rxb rxbVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            byte b = 21;
            int i4 = 8;
            switch (i) {
                case -5:
                    gh9Var = new gh9(context);
                    gh9Var.setTag(-33024);
                    tl5Var = gh9Var;
                    break;
                case -4:
                case -1:
                    gh9Var = new e09(context, (byte) 20);
                    if (i == -4) {
                        gh9Var.setTag(-33024);
                    }
                    tl5Var = gh9Var;
                    break;
                case -3:
                    gjc gjcVar = new gjc(context);
                    gjcVar.a = 0;
                    tl5Var = gjcVar;
                    break;
                case -2:
                    tl5Var = new e09(context, b);
                    break;
                case 0:
                    if (!z) {
                        tl5Var = new tl5(context, rxbVar);
                        break;
                    } else {
                        tl5Var = new tl5(this.e, vxb.F6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    tl5Var2 = new tl5(this.e, vxb.A6, 17, 15, false, this.x);
                    tl5Var = tl5Var2;
                    break;
                case 2:
                    tl5Var = new r7c(context, rxbVar);
                    break;
                case 3:
                    pub pubVar = new pub(context, rxbVar);
                    pubVar.setCompactLayout(this.s);
                    tl5Var = pubVar;
                    break;
                case 4:
                case 9:
                    tub tubVar2 = new tub(context, rxbVar);
                    if (i == 9) {
                        tubVar2.setDrawCheckRipple(true);
                        tubVar = tubVar2;
                        tubVar.d(vxb.a6, vxb.I6, vxb.J6, vxb.K6, vxb.L6);
                        tubVar.setTypeface(bm.o());
                        tubVar.setHeight(56);
                    } else {
                        tubVar = tubVar2;
                    }
                    tl5Var = tubVar;
                    break;
                case 5:
                case 6:
                    tl5Var = new zw7(this.e, 21, 60, i == 6, this.x);
                    break;
                case 7:
                case 8:
                default:
                    tl5Var = new fvb(context, rxbVar);
                    break;
                case 10:
                    xi3 xi3Var = new xi3(context);
                    xi3Var.f = 23;
                    TextView textView = new TextView(context);
                    xi3Var.b = textView;
                    xyb.X(textView, vxb.A6, null);
                    zs8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((fi6.a0 ? 5 : 3) | 16);
                    boolean z2 = fi6.a0;
                    xi3Var.addView(textView, x2f.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    xi3Var.c = textView2;
                    xyb.X(textView2, vxb.C6, null);
                    zs8.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((fi6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    xi3Var.addView(textView2, x2f.d(-2, -1.0f, (fi6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    xi3Var.d = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    xyb.O(radioButton, vxb.a7, vxb.b7, null);
                    xi3Var.addView(radioButton, x2f.d(22, 22.0f, (fi6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    xi3Var.b();
                    xi3Var.setHorizontalPadding(21);
                    tl5Var = xi3Var;
                    break;
                case 11:
                case 12:
                    tkc tkcVar = new tkc(context, 6, i != 12 ? 0 : 3, false);
                    tkcVar.setSelfAsSavedMessages(true);
                    tl5Var = tkcVar;
                    break;
                case 13:
                    tl5Var2 = new tkc(6, 0, null, this.e, false, true);
                    tl5Var = tl5Var2;
                    break;
                case 14:
                    tl5Var = new mwa(context, rxbVar);
                    break;
                case 15:
                    tl5Var = new owa(context, rxbVar);
                    break;
                case 16:
                    tl5Var = new v99(rxbVar, context, this.N != null);
                    break;
                case 17:
                    tl5Var = new u99(context, rxbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new wg0((rxb) null);
                    }
                    view = new nbb(this.e, this.f, i - 18, this.F, this.h);
                    tl5Var = view;
                    break;
                case 24:
                    tl5Var = new tk1(context, rxbVar);
                    break;
                case 25:
                    tl5Var = new uk1(context, rxbVar);
                    break;
                case 26:
                    tl5 tl5Var3 = new tl5(this.e, vxb.A6, 23, 20, 0, false, false, this.x);
                    tl5Var3.setTextSize(20.0f);
                    tl5Var = tl5Var3;
                    break;
                case 27:
                    qjb qjbVar = new qjb(context, rxbVar);
                    qjbVar.d(false, false);
                    tl5Var = qjbVar;
                    break;
                case 28:
                    gh9Var = new ijc(context);
                    gh9Var.setTag(-33024);
                    tl5Var = gh9Var;
                    break;
                case 29:
                    tl5Var = new u51(context, rxbVar);
                    break;
                case ov7.S /* 30 */:
                    tl5Var = new uvb(context, rxbVar);
                    break;
                case 31:
                    if (ag9Var != null && ag9Var.g1()) {
                        sb5 sb5Var = new sb5(28, rxbVar, context);
                        sb5Var.setNoBackground(true);
                        tl5Var = sb5Var;
                        break;
                    } else {
                        tl5Var = new sb5(context, rxbVar);
                        break;
                    }
                case 32:
                    tl5Var = new d49(context, null);
                    break;
                case 33:
                    tl5Var = new ji3(context, true);
                    break;
                case 34:
                    oo4 oo4Var = new oo4(context, rxbVar);
                    oo4Var.setIsSingleCell(true);
                    tl5Var = oo4Var;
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
                        dj2 dj2Var = new dj2(this.e, i2, 21, true, this.x);
                        dj2Var.getCheckBoxRound().b(vxb.P6, vxb.a7, vxb.e7);
                        view = dj2Var;
                        tl5Var = view;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    dj2 dj2Var2 = new dj2(this.e, i2, 21, true, this.x);
                    dj2Var2.getCheckBoxRound().b(vxb.P6, vxb.a7, vxb.e7);
                    view = dj2Var2;
                    tl5Var = view;
                case 38:
                    tl5Var = new xn2(context, rxbVar);
                    break;
                case 39:
                case 40:
                    tl5Var = new sub(context);
                    break;
                case 42:
                    tl5Var = new tl5(this.e, vxb.F6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    tl5Var = new nwb(0, rxbVar, context);
                    break;
                case 44:
                    tl5Var = new gb9(context, false);
                    break;
            }
        } else {
            yhc I = zhc.I(i);
            tl5Var = I != null ? I.d(context, ag9Var, this.f, rxbVar) : new View(context);
        }
        if (N(i)) {
            xyb.h(i3, this.P, tl5Var);
        }
        return new kf9(tl5Var);
    }

    @Override // fg9
    public void y(bh9 bh9Var) {
        R(bh9Var, this.O);
        P(bh9Var);
    }
}
