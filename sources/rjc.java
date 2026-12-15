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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class rjc extends oa {
    public wg0 F;
    public ojc J;
    public ojc K;
    public int L;
    public boolean M;
    public qmc N;
    public boolean O;
    public final dg9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public qmc w;
    public final yxb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final zd P = new zd(this, 5);

    public rjc(dg9 dg9Var, Context context, int i, int i2, boolean z, qmc qmcVar, yxb yxbVar) {
        this.d = dg9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = qmcVar;
        this.x = yxbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        fic I = gic.I(i);
        return I != null && I.g();
    }

    @Override // cg9
    public boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        gic G = G(eh9Var.b());
        if (i >= 10000) {
            fic I = gic.I(i);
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
                ojc ojcVar = (ojc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(ojcVar.a, ojcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final gic G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (i < arrayList.size()) {
            return (gic) arrayList.get(i);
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
            ojc ojcVar = (ojc) arrayList.get(i2);
            if (i >= ojcVar.a && i <= ojcVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return cyb.u0(i, this.x);
    }

    public final boolean J(int i) {
        gic G = G(i);
        gic G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        ojc ojcVar = this.K;
        if (ojcVar != null) {
            ojcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        ojc ojcVar = new ojc();
        this.K = ojcVar;
        ojcVar.a = this.E.size();
        ojc ojcVar2 = this.K;
        ojcVar2.b = -1;
        this.I.add(ojcVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        dg9 dg9Var = this.d;
        if (dg9Var != null && dg9Var.g1() && dg9Var.getSectionsDrawBackground()) {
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
            case rv7.S /* 30 */:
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
        dg9 dg9Var = this.d;
        if (dg9Var == null || !dg9Var.f0()) {
            Q(z);
        } else {
            dg9Var.post(new hc8((byte) 21, (Object) this, z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(eh9 eh9Var) {
        View view = eh9Var.a;
        if (view instanceof vxb) {
            ((vxb) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = ezb.b;
            if (N(eh9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? cyb.b5 : cyb.X5));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        dg9 dg9Var = this.d;
        if (dg9Var == null || !dg9Var.f0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            qmc qmcVar = this.w;
            if (qmcVar != null) {
                qmcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(eh9 eh9Var, boolean z) {
        if (eh9Var != null) {
            View view = eh9Var.a;
            int i = eh9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((y99) view).setReorder(z);
            } else {
                fic I = gic.I(i);
                if (I != null) {
                    I.a(this.d, view, G(eh9Var.b()));
                }
            }
        }
    }

    public final void S() {
        dg9 dg9Var = this.d;
        if (dg9Var != null) {
            ArrayList arrayList = dg9Var.L2;
            if (arrayList == null) {
                dg9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ojc ojcVar = (ojc) obj;
                dg9Var.L2.add(Long.valueOf(bm.x2(ojcVar.a, ojcVar.b)));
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
        qmc qmcVar = this.w;
        if (qmcVar != null) {
            qmcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        ojc ojcVar = this.J;
        if (ojcVar != null) {
            ojcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            ojc ojcVar2 = this.J;
            if (ojcVar2.a == ojcVar2.b) {
                this.H.remove(ojcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        ojc ojcVar = new ojc();
        this.J = ojcVar;
        ojcVar.a = this.E.size() + (this.G ? 1 : 0);
        ojc ojcVar2 = this.J;
        ojcVar2.b = -1;
        this.H.add(ojcVar2);
    }

    @Override // ig9
    public final int b() {
        return this.E.size();
    }

    @Override // ig9
    public final int d(int i) {
        gic G = G(i);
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
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(eh9 eh9Var, int i) {
        String str;
        mvb mvbVar;
        ImageReceiver imageReceiver;
        long j;
        st5 st5Var;
        String str2;
        gic gicVar;
        long j2;
        boolean z;
        char c;
        long j3;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        dg9 dg9Var = this.d;
        yxb yxbVar = this.x;
        gic G = G(i);
        gic G2 = G(i + 1);
        gic G3 = G(i - 1);
        if (G != null) {
            int i4 = eh9Var.f;
            View view = eh9Var.a;
            boolean J = J(i);
            P(eh9Var);
            if (i4 < 10000) {
                long j4 = 0;
                byte b = 2;
                str = "";
                switch (i4) {
                    case -5:
                        jh9 jh9Var = (jh9) view;
                        if (jh9Var.getChildCount() != (G.c == null ? 0 : 1) || jh9Var.getChildAt(0) != G.c) {
                            jh9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                bm.E2(view2);
                                jh9Var.addView(G.c, h3f.c(-1.0f, -1));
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
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? h3f.c(G.A, -1) : h3f.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        njc njcVar = (njc) view;
                        njcVar.setMinusHeight(G.A);
                        njcVar.setMinusPadding(j4e.a(G.z, 1));
                        if (njcVar.getChildCount() != (G.c == null ? 0 : 1) || njcVar.getChildAt(0) != G.c) {
                            njcVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                bm.E2(view4);
                                njcVar.addView(G.c, h3f.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        vl5 vl5Var = (vl5) view;
                        vl5Var.setText(G.m);
                        vl5Var.b(G.g);
                        break;
                    case 2:
                        y7c y7cVar = (y7c) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                y7cVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            y7cVar.getClass();
                            py6.d0(dlc.t0).f2(y7cVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            y7cVar.setEmojiStatic(i5);
                        } else {
                            y7cVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            y7cVar.a(charSequence3, G.p);
                            break;
                        } else {
                            y7cVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        wub wubVar = (wub) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            wubVar.y = wubVar.getDefaultImageLeft();
                            wubVar.s = wubVar.c(false);
                            vva vvaVar = wubVar.a;
                            vvaVar.l(charSequence4, false);
                            vvaVar.i(null);
                            jo joVar = wubVar.c;
                            wubVar.S = null;
                            joVar.c(null, false, true);
                            wubVar.h.setVisibility(8);
                            joVar.setVisibility(8);
                            wubVar.d.setVisibility(8);
                            gb9 gb9Var = wubVar.e;
                            gb9Var.setVisibility(8);
                            gb9Var.setPadding(0, bm.M(7.0f), 0, 0);
                            wubVar.r = J;
                            wubVar.setWillNotDraw(!J);
                            Switch r0 = wubVar.f;
                            if (r0 != null) {
                                r0.setVisibility(8);
                            }
                            wubVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            wubVar.y = wubVar.getDefaultImageLeft();
                            wubVar.s = wubVar.c(false);
                            vva vvaVar2 = wubVar.a;
                            vvaVar2.l(charSequence5, false);
                            vvaVar2.i(null);
                            jo joVar2 = wubVar.c;
                            wubVar.S = null;
                            joVar2.c(null, false, true);
                            wubVar.h.setVisibility(8);
                            joVar2.setVisibility(8);
                            wubVar.d.setVisibility(8);
                            gb9 gb9Var2 = wubVar.e;
                            gb9Var2.setVisibility(8);
                            gb9Var2.setPadding(0, bm.M(7.0f), 0, 0);
                            wubVar.r = J;
                            wubVar.setWillNotDraw(!J);
                            Switch r02 = wubVar.f;
                            if (r02 != null) {
                                r02.setVisibility(8);
                            }
                            wubVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    wubVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        wubVar.k(charSequence6, J);
                                    } else {
                                        wubVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                wubVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    wubVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    wubVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = cyb.k6;
                            wubVar.g(i9, i9);
                        } else if (G.s) {
                            wubVar.g(cyb.k7, cyb.j7);
                        } else {
                            wubVar.g(cyb.g6, cyb.A6);
                        }
                        wubVar.h(45, G.u, true);
                        wubVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        avb avbVar = (avb) view;
                        if (avbVar.b == G.d) {
                            avbVar.setChecked(G.e);
                        }
                        avbVar.e(null, G.g);
                        avbVar.f(G.m, G.e, J);
                        avbVar.b = G.d;
                        if (i4 == 9) {
                            ezb.h(G.e ? cyb.Z5 : cyb.Y5, null, view);
                            break;
                        }
                        break;
                    case 5:
                        cx7 cx7Var = (cx7) view;
                        CharSequence charSequence9 = G.n;
                        cx7Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((cx7) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            mvb mvbVar2 = (mvb) view;
                            if (TextUtils.isEmpty(G.m)) {
                                mvbVar2.setFixedSize(i4 == 8 ? rv7.w3 : 12);
                                mvbVar2.setText("");
                            } else {
                                mvbVar2.setFixedSize(0);
                                mvbVar2.setText(G.m);
                            }
                            if (G.r) {
                                mvbVar2.setTextGravity(17);
                                mvbVar2.getTextView().setWidth(Math.min(um5.a(mvbVar2.getText(), mvbVar2.getTextView().getPaint()), bm.q.x - bm.M(60.0f)));
                                mvbVar2.getTextView().setPadding(0, bm.M(17.0f), 0, bm.M(17.0f));
                                mvbVar = mvbVar2;
                            } else {
                                mvbVar2.setTextGravity(8388611);
                                mvbVar2.getTextView().setMinWidth(0);
                                mvbVar2.getTextView().setMaxWidth(bm.q.x);
                                mvbVar2.getTextView().setPadding(0, bm.M(10.0f), 0, bm.M(17.0f));
                                mvbVar = mvbVar2;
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
                                xn2Var.setColor(cyb.k6);
                                mvbVar = xn2Var;
                            } else if (G.s) {
                                xn2Var.setColor(cyb.j7);
                                mvbVar = xn2Var;
                            } else {
                                xn2Var.setColor(cyb.A6);
                                mvbVar = xn2Var;
                            }
                        } else {
                            mvbVar = null;
                        }
                        boolean z3 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z4 = (G2 == null || K(G2.a)) ? false : true;
                        if (!dg9Var.g1()) {
                            Drawable V0 = cyb.V0(this.e, z3 ? z4 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z4 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, cyb.u0(cyb.V6, yxbVar));
                            if (!this.n) {
                                mvbVar.setBackground(V0);
                                break;
                            } else {
                                int i10 = cyb.c5;
                                mvbVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == cyb.u0(i10, yxbVar) ? new qjc(i10, yxbVar) : new ColorDrawable(I(i10)), V0}));
                                break;
                            }
                        } else {
                            mvbVar.setBackground(null);
                            break;
                        }
                        break;
                    case 10:
                        yi3 yi3Var = (yi3) view;
                        int i11 = yi3Var.a;
                        TextView textView = yi3Var.b;
                        TextView textView2 = yi3Var.c;
                        RadioButton radioButton = yi3Var.d;
                        if (i11 == G.d) {
                            radioButton.a(G.e, true);
                            yi3Var.a(G.g, true);
                        } else {
                            yi3Var.a(G.g, false);
                        }
                        boolean isEmpty3 = TextUtils.isEmpty(G.o);
                        CharSequence charSequence11 = G.m;
                        if (isEmpty3) {
                            boolean z5 = G.e;
                            textView2.setVisibility(8);
                            textView.setText(charSequence11);
                            radioButton.a(z5, false);
                            yi3Var.e = J;
                            yi3Var.b();
                            yi3Var.setWillNotDraw(!J);
                        } else {
                            CharSequence charSequence12 = G.o;
                            boolean z6 = G.e;
                            textView2.setVisibility(0);
                            textView2.setText(charSequence12);
                            textView.setText(charSequence11);
                            radioButton.a(z6, false);
                            yi3Var.e = J;
                            yi3Var.b();
                            yi3Var.setWillNotDraw(!J);
                        }
                        yi3Var.a = G.d;
                        break;
                    case 11:
                    case 12:
                        alc alcVar = (alc) view;
                        alcVar.g(i3, G, J);
                        if (i4 == 12) {
                            alcVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        alc alcVar2 = (alc) view;
                        alcVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        alcVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        alcVar2.setAddButtonVisible(!G.e);
                        alcVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        pwa pwaVar = (pwa) view;
                        pwaVar.b(G.A, null, G.q);
                        pwaVar.setMinAllowedIndex((int) G.C);
                        pwaVar.setCallback(new d3c(G, (byte) 5));
                        break;
                    case 15:
                        rwa rwaVar = (rwa) view;
                        rwaVar.d(G.A, (qwa) G.H, G.D);
                        rwaVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        y99 y99Var = (y99) view;
                        y99Var.d.a(G.e, false);
                        y99Var.setReorder(this.O);
                        Object obj3 = G.H;
                        if (obj3 instanceof ca9) {
                            y99Var.a((ca9) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        x99 x99Var = (x99) view;
                        x99Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof ca9) {
                            ca9 ca9Var = (ca9) obj4;
                            ad0 ad0Var = x99Var.a;
                            int[] iArr = x99Var.r;
                            TextView textView3 = x99Var.d;
                            ImageReceiver imageReceiver2 = x99Var.b;
                            int i12 = dlc.t0;
                            x99Var.c.setText(lj7.s1(i12).A1(dlc.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            ab7 ab7Var = ca9Var.e;
                            if (ab7Var != null) {
                                spannableStringBuilder.append(qy3.m(ab7Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (ca9Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = bm.q.x - bm.M(80.0f);
                                int a = ca9Var.a() - 1;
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
                            TLRPC.MessageMedia n1 = ab7.n1(ca9Var.e);
                            if (n1 != null) {
                                TLRPC.Photo photo = n1.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = wf4.x(photo.sizes, bm.M(36.0f), true, null, true);
                                    st5 f = st5.f(x, n1.photo);
                                    ab7 ab7Var2 = ca9Var.e;
                                    imageReceiver2.c0(f, "36_36", ab7Var2.I1, x == null ? 0L : x.size, null, ab7Var2, 0);
                                    imageReceiver2.q0(bm.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = n1.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize x2 = wf4.x(document2.thumbs, bm.M(36.0f), true, null, true);
                                        TLRPC.Document document3 = n1.document;
                                        if (x2 == null) {
                                            st5 b2 = st5.b(document3);
                                            j = n1.document.size;
                                            str2 = "g";
                                            st5Var = b2;
                                        } else {
                                            st5 f2 = st5.f(x2, document3);
                                            j = x2.size;
                                            st5Var = f2;
                                            str2 = "36_36";
                                        }
                                        long j5 = j;
                                        ab7 ab7Var3 = ca9Var.e;
                                        imageReceiver3.c0(st5Var, str2, ab7Var3.I1, j5, null, ab7Var3, 0);
                                        imageReceiver3.q0(bm.M(6.0f));
                                    }
                                }
                                x99Var.s = J;
                                x99Var.invalidate();
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            ad0Var.q(dlc.h(i12).f());
                            imageReceiver.U(dlc.h(i12).f(), ad0Var, null);
                            imageReceiver.q0(bm.M(56.0f));
                            x99Var.s = J;
                            x99Var.invalidate();
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        qbb qbbVar = (qbb) view;
                        int i14 = G.A;
                        ebb ebbVar = (ebb) G.H;
                        eq1 eq1Var = new eq1(this, G, b);
                        qbbVar.y = i14;
                        qbbVar.E = eq1Var;
                        qbbVar.e(ebbVar, false);
                        break;
                    case 24:
                        ((tk1) view).set((sk1) G.H);
                        break;
                    case 25:
                        uk1 uk1Var = (uk1) view;
                        TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction = (TL_stats.BroadcastRevenueTransaction) G.H;
                        an anVar = uk1Var.b;
                        yxb yxbVar2 = uk1Var.a;
                        TextView textView4 = uk1Var.c;
                        TextView textView5 = uk1Var.d;
                        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal) {
                            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
                            textView4.setText(hi6.M0(2131748066, null));
                            if (tL_broadcastRevenueTransactionWithdrawal.pending) {
                                textView5.setText(hi6.M0(2131748069, null));
                                z = false;
                                gicVar = G;
                            } else {
                                z = tL_broadcastRevenueTransactionWithdrawal.failed;
                                gicVar = G;
                                textView5.setText(hi6.Q(tL_broadcastRevenueTransactionWithdrawal.date).concat(z ? " — ".concat(hi6.M0(2131748070, null)) : ""));
                            }
                            j2 = tL_broadcastRevenueTransactionWithdrawal.amount;
                            c = 65535;
                        } else {
                            gicVar = G;
                            if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds)) {
                                if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                                    textView4.setText(hi6.M0(2131748067, null));
                                    textView5.setText(hi6.Q(r4.from_date));
                                    j2 = ((TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction).amount;
                                }
                                G = gicVar;
                                break;
                            } else {
                                textView4.setText(hi6.M0(2131748068, null));
                                textView5.setText(hi6.Q(r4.from_date) + " - " + hi6.Q(r4.to_date));
                                j2 = ((TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction).amount;
                            }
                            z = false;
                            c = 1;
                        }
                        ezb.X(textView5, z ? cyb.j7 : cyb.s6, yxbVar2);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) (c < 0 ? "-" : "+"));
                        spannableStringBuilder3.append((CharSequence) "TON ");
                        spannableStringBuilder3.append((CharSequence) uk1Var.e.format(Math.abs(j2) / 1.0E9d));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder3, ".");
                        if (indexOf >= 0) {
                            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.15f), 0, indexOf + 1, 33);
                        }
                        anVar.setText(vk1.L(spannableStringBuilder3, anVar.getPaint(), 1.1f, bm.M(0.33f), false));
                        ezb.X(anVar, c < 0 ? cyb.k7 : cyb.f8, yxbVar2);
                        uk1Var.f = J;
                        uk1Var.setWillNotDraw(!J);
                        G = gicVar;
                    case 27:
                        xjb xjbVar = (xjb) view;
                        long j6 = xjbVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof TLRPC.User)) {
                            if (obj5 instanceof TLRPC.Chat) {
                                j3 = -((TLRPC.Chat) obj5).id;
                            }
                            boolean z7 = j6 != j4;
                            xjbVar.d(false, true);
                            xjbVar.set(G.H);
                            xjbVar.f.setVisibility(8);
                            xjbVar.h.setVisibility(0);
                            xjbVar.c(G.e, z7);
                            xjbVar.setDivider(J);
                            break;
                        } else {
                            j3 = ((TLRPC.User) obj5).id;
                        }
                        j4 = j3;
                        if (j6 != j4) {
                        }
                        xjbVar.d(false, true);
                        xjbVar.set(G.H);
                        xjbVar.f.setVisibility(8);
                        xjbVar.h.setVisibility(0);
                        xjbVar.c(G.e, z7);
                        xjbVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            ezb.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            ezb.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((pjc) view).setHeight(G.A);
                        break;
                    case 29:
                        u51 u51Var = (u51) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof v51) {
                            vva vvaVar3 = u51Var.c;
                            kza kzaVar = u51Var.b;
                            u51Var.e = J;
                            TL_account.TL_businessChatLink tL_businessChatLink = ((v51) obj6).a;
                            u51Var.f = tL_businessChatLink;
                            boolean isEmpty4 = TextUtils.isEmpty(tL_businessChatLink.title);
                            vva vvaVar4 = u51Var.a;
                            TL_account.TL_businessChatLink tL_businessChatLink2 = u51Var.f;
                            if (isEmpty4) {
                                String str4 = tL_businessChatLink2.link;
                                a61[] a61VarArr = a61.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                vvaVar4.l(str4, false);
                            } else {
                                vvaVar4.l(tL_businessChatLink2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(u51Var.f.message);
                            TL_account.TL_businessChatLink tL_businessChatLink3 = u51Var.f;
                            py6.h(tL_businessChatLink3.entities, tL_businessChatLink3.message, spannableStringBuilder4, -1);
                            CharSequence m = qy3.m(spannableStringBuilder4, kzaVar.getPaint().getFontMetricsInt(), false, null, 0);
                            ab7.E5(m, u51Var.f.entities, kzaVar.getPaint().getFontMetricsInt(), false);
                            kzaVar.setText(m);
                            int i15 = u51Var.f.views;
                            if (i15 == 0) {
                                vvaVar3.l(hi6.a0(null, null, 2131747873, new Object[0]), false);
                            } else {
                                vvaVar3.l(hi6.G(i15, "Clicks", new Object[0]), false);
                            }
                            vvaVar3.requestLayout();
                            u51Var.invalidate();
                            break;
                        }
                        break;
                    case rv7.S /* 30 */:
                        bwb bwbVar = (bwb) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        bwbVar.b.l(charSequence14, false);
                        bwbVar.a.setImageResource(i16);
                        bwbVar.setDivider(J);
                        ezb.h(cyb.b5, this.P, bwbVar);
                        break;
                    case 31:
                        ub5 ub5Var = (ub5) view;
                        if (!TextUtils.equals(ub5Var.getText(), G.m)) {
                            ub5Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            ub5Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        g49 g49Var = (g49) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof TLRPC.User) && (i2 = ((TLRPC.User) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = hi6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof TLRPC.Chat)) {
                                }
                                String str5 = str;
                                boolean z8 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof xmc) {
                                }
                                g49Var.C0 = z8;
                                g49Var.D0 = r11;
                                g49Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                g49Var.z(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                g49Var.y(G.e, false);
                                g49Var.M = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str52 = str;
                            boolean z82 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof xmc) {
                            }
                            g49Var.C0 = z82;
                            g49Var.D0 = r11;
                            g49Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            g49Var.z(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            g49Var.y(G.e, false);
                            g49Var.M = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof TLRPC.User ? rlc.p((TLRPC.User) obj7) : obj7 instanceof TLRPC.Chat ? bf2.K((TLRPC.Chat) obj7, false) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof TLRPC.Chat)) {
                                        TLRPC.Chat chat = (TLRPC.Chat) obj7;
                                        if (chat.participants_count != 0) {
                                            String H = (!bf2.T(chat) || chat.megagroup) ? hi6.H(' ', "Members", chat.participants_count) : hi6.H(' ', "Subscribers", chat.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str = chat.title;
                                    } else if (obj7 instanceof TLRPC.User) {
                                        str = rlc.r((TLRPC.User) obj7);
                                    }
                                    String str522 = str;
                                    boolean z822 = G.u;
                                    Object obj822 = G.I;
                                    xmc xmcVar = obj822 instanceof xmc ? (xmc) obj822 : null;
                                    g49Var.C0 = z822;
                                    g49Var.D0 = xmcVar;
                                    g49Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    g49Var.z(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    g49Var.y(G.e, false);
                                    g49Var.M = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str5222 = str;
                            boolean z8222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof xmc) {
                            }
                            g49Var.C0 = z8222;
                            g49Var.D0 = xmcVar;
                            g49Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            g49Var.z(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            g49Var.y(G.e, false);
                            g49Var.M = J;
                        }
                        break;
                    case 33:
                        ki3 ki3Var = (ki3) view;
                        Object obj9 = G.H;
                        ab7 ab7Var4 = obj9 instanceof ab7 ? (ab7) obj9 : null;
                        ki3Var.s2 = J;
                        if (ab7Var4 != null) {
                            ki3Var.d0(ab7.B0(ab7Var4.k), ab7Var4, ab7Var4.k.date, false, false);
                            break;
                        } else {
                            ki3Var.d0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((qo4) view).setViewType(G.A);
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
                        zub zubVar = (zub) view;
                        zubVar.d(G.m.toString(), G.e, J, zubVar.a == G.d);
                        zubVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = zubVar.getCheckBox();
                        int i17 = G.A == 0 ? cyb.G6 : cyb.l7;
                        int i18 = cyb.H6;
                        int i19 = cyb.X5;
                        checkBox.d(i17, i18, i19, i19);
                        zubVar.a = G.d;
                        zubVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                zubVar.a(new gsb((Object) G, (Object) zubVar, (byte) 28), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = zubVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        vl5 vl5Var2 = (vl5) view;
                        vl5Var2.c(G.p, vl5Var2.a == G.d);
                        vl5Var2.a = G.d;
                        break;
                    case 43:
                        uwb uwbVar = (uwb) view;
                        uwbVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                uwbVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                uwbVar.b(charSequence17, J);
                            }
                        }
                        uwbVar.setIcon(G.k);
                        break;
                    case 44:
                        ((jb9) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                fic I = gic.I(i4);
                if (I != null) {
                    I.b(eh9Var.a, G, J, this, dg9Var instanceof wjc ? (wjc) dg9Var : null);
                }
            }
            xmc xmcVar2 = G.G;
            if (xmcVar2 != null) {
                xmcVar2.a(view);
            }
        }
    }

    @Override // ig9
    public eh9 x(ViewGroup viewGroup, int i) {
        View jh9Var;
        View vl5Var;
        View vl5Var2;
        avb avbVar;
        View view;
        int i2;
        boolean z = this.n;
        int i3 = z ? cyb.b5 : cyb.X5;
        dg9 dg9Var = this.d;
        yxb yxbVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            byte b = 21;
            int i4 = 8;
            switch (i) {
                case -5:
                    jh9Var = new jh9(context);
                    jh9Var.setTag(-33024);
                    vl5Var = jh9Var;
                    break;
                case -4:
                case -1:
                    jh9Var = new j09(context, (byte) 20);
                    if (i == -4) {
                        jh9Var.setTag(-33024);
                    }
                    vl5Var = jh9Var;
                    break;
                case -3:
                    njc njcVar = new njc(context);
                    njcVar.a = 0;
                    vl5Var = njcVar;
                    break;
                case -2:
                    vl5Var = new j09(context, b);
                    break;
                case 0:
                    if (!z) {
                        vl5Var = new vl5(context, yxbVar);
                        break;
                    } else {
                        vl5Var = new vl5(this.e, cyb.F6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    vl5Var2 = new vl5(this.e, cyb.A6, 17, 15, false, this.x);
                    vl5Var = vl5Var2;
                    break;
                case 2:
                    vl5Var = new y7c(context, yxbVar);
                    break;
                case 3:
                    wub wubVar = new wub(context, yxbVar);
                    wubVar.setCompactLayout(this.s);
                    vl5Var = wubVar;
                    break;
                case 4:
                case 9:
                    avb avbVar2 = new avb(context, yxbVar);
                    if (i == 9) {
                        avbVar2.setDrawCheckRipple(true);
                        avbVar = avbVar2;
                        avbVar.d(cyb.a6, cyb.I6, cyb.J6, cyb.K6, cyb.L6);
                        avbVar.setTypeface(bm.o());
                        avbVar.setHeight(56);
                    } else {
                        avbVar = avbVar2;
                    }
                    vl5Var = avbVar;
                    break;
                case 5:
                case 6:
                    vl5Var = new cx7(this.e, 21, 60, i == 6, this.x);
                    break;
                case 7:
                case 8:
                default:
                    vl5Var = new mvb(context, yxbVar);
                    break;
                case 10:
                    yi3 yi3Var = new yi3(context);
                    yi3Var.f = 23;
                    TextView textView = new TextView(context);
                    yi3Var.b = textView;
                    ezb.X(textView, cyb.A6, null);
                    ct8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((hi6.a0 ? 5 : 3) | 16);
                    boolean z2 = hi6.a0;
                    yi3Var.addView(textView, h3f.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    yi3Var.c = textView2;
                    ezb.X(textView2, cyb.C6, null);
                    ct8.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((hi6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    yi3Var.addView(textView2, h3f.d(-2, -1.0f, (hi6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    yi3Var.d = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    ezb.O(radioButton, cyb.a7, cyb.b7, null);
                    yi3Var.addView(radioButton, h3f.d(22, 22.0f, (hi6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    yi3Var.b();
                    yi3Var.setHorizontalPadding(21);
                    vl5Var = yi3Var;
                    break;
                case 11:
                case 12:
                    alc alcVar = new alc(context, 6, i != 12 ? 0 : 3, false);
                    alcVar.setSelfAsSavedMessages(true);
                    vl5Var = alcVar;
                    break;
                case 13:
                    vl5Var2 = new alc(6, 0, null, this.e, false, true);
                    vl5Var = vl5Var2;
                    break;
                case 14:
                    vl5Var = new pwa(context, yxbVar);
                    break;
                case 15:
                    vl5Var = new rwa(context, yxbVar);
                    break;
                case 16:
                    vl5Var = new y99(yxbVar, context, this.N != null);
                    break;
                case 17:
                    vl5Var = new x99(context, yxbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new wg0((yxb) null);
                    }
                    view = new qbb(this.e, this.f, i - 18, this.F, this.h);
                    vl5Var = view;
                    break;
                case 24:
                    vl5Var = new tk1(context, yxbVar);
                    break;
                case 25:
                    vl5Var = new uk1(context, yxbVar);
                    break;
                case 26:
                    vl5 vl5Var3 = new vl5(this.e, cyb.A6, 23, 20, 0, false, false, this.x);
                    vl5Var3.setTextSize(20.0f);
                    vl5Var = vl5Var3;
                    break;
                case 27:
                    xjb xjbVar = new xjb(context, yxbVar);
                    xjbVar.d(false, false);
                    vl5Var = xjbVar;
                    break;
                case 28:
                    jh9Var = new pjc(context);
                    jh9Var.setTag(-33024);
                    vl5Var = jh9Var;
                    break;
                case 29:
                    vl5Var = new u51(context, yxbVar);
                    break;
                case rv7.S /* 30 */:
                    vl5Var = new bwb(context, yxbVar);
                    break;
                case 31:
                    if (dg9Var != null && dg9Var.g1()) {
                        ub5 ub5Var = new ub5(28, yxbVar, context);
                        ub5Var.setNoBackground(true);
                        vl5Var = ub5Var;
                        break;
                    } else {
                        vl5Var = new ub5(context, yxbVar);
                        break;
                    }
                case 32:
                    vl5Var = new g49(context, null);
                    break;
                case 33:
                    vl5Var = new ki3(context, true);
                    break;
                case 34:
                    qo4 qo4Var = new qo4(context, yxbVar);
                    qo4Var.setIsSingleCell(true);
                    vl5Var = qo4Var;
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
                        dj2Var.getCheckBoxRound().b(cyb.P6, cyb.a7, cyb.e7);
                        view = dj2Var;
                        vl5Var = view;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    dj2 dj2Var2 = new dj2(this.e, i2, 21, true, this.x);
                    dj2Var2.getCheckBoxRound().b(cyb.P6, cyb.a7, cyb.e7);
                    view = dj2Var2;
                    vl5Var = view;
                case 38:
                    vl5Var = new xn2(context, yxbVar);
                    break;
                case 39:
                case 40:
                    vl5Var = new zub(context);
                    break;
                case 42:
                    vl5Var = new vl5(this.e, cyb.F6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    vl5Var = new uwb(0, yxbVar, context);
                    break;
                case 44:
                    vl5Var = new jb9(context, false);
                    break;
            }
        } else {
            fic I = gic.I(i);
            vl5Var = I != null ? I.d(context, dg9Var, this.f, yxbVar) : new View(context);
        }
        if (N(i)) {
            ezb.h(i3, this.P, vl5Var);
        }
        return new nf9(vl5Var);
    }

    @Override // ig9
    public void y(eh9 eh9Var) {
        R(eh9Var, this.O);
        P(eh9Var);
    }
}
