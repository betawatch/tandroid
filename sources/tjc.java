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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class tjc extends oa {
    public wg0 F;
    public qjc J;
    public qjc K;
    public int L;
    public boolean M;
    public smc N;
    public boolean O;
    public final eg9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public smc w;
    public final ayb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final zd P = new zd(this, 5);

    public tjc(eg9 eg9Var, Context context, int i, int i2, boolean z, smc smcVar, ayb aybVar) {
        this.d = eg9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = smcVar;
        this.x = aybVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        hic I = iic.I(i);
        return I != null && I.g();
    }

    @Override // dg9
    public boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        iic G = G(fh9Var.b());
        if (i >= 10000) {
            hic I = iic.I(i);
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
                qjc qjcVar = (qjc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(qjcVar.a, qjcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final iic G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (i < arrayList.size()) {
            return (iic) arrayList.get(i);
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
            qjc qjcVar = (qjc) arrayList.get(i2);
            if (i >= qjcVar.a && i <= qjcVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return eyb.u0(i, this.x);
    }

    public final boolean J(int i) {
        iic G = G(i);
        iic G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        qjc qjcVar = this.K;
        if (qjcVar != null) {
            qjcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        qjc qjcVar = new qjc();
        this.K = qjcVar;
        qjcVar.a = this.E.size();
        qjc qjcVar2 = this.K;
        qjcVar2.b = -1;
        this.I.add(qjcVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        eg9 eg9Var = this.d;
        if (eg9Var != null && eg9Var.g1() && eg9Var.getSectionsDrawBackground()) {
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
            case sv7.S /* 30 */:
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
        eg9 eg9Var = this.d;
        if (eg9Var == null || !eg9Var.f0()) {
            Q(z);
        } else {
            eg9Var.post(new ic8((byte) 21, (Object) this, z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(fh9 fh9Var) {
        View view = fh9Var.a;
        if (view instanceof xxb) {
            ((xxb) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = gzb.b;
            if (N(fh9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? eyb.b5 : eyb.X5));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        eg9 eg9Var = this.d;
        if (eg9Var == null || !eg9Var.f0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            smc smcVar = this.w;
            if (smcVar != null) {
                smcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(fh9 fh9Var, boolean z) {
        if (fh9Var != null) {
            View view = fh9Var.a;
            int i = fh9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((z99) view).setReorder(z);
            } else {
                hic I = iic.I(i);
                if (I != null) {
                    I.a(this.d, view, G(fh9Var.b()));
                }
            }
        }
    }

    public final void S() {
        eg9 eg9Var = this.d;
        if (eg9Var != null) {
            ArrayList arrayList = eg9Var.L2;
            if (arrayList == null) {
                eg9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                qjc qjcVar = (qjc) obj;
                eg9Var.L2.add(Long.valueOf(bm.x2(qjcVar.a, qjcVar.b)));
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
        smc smcVar = this.w;
        if (smcVar != null) {
            smcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        qjc qjcVar = this.J;
        if (qjcVar != null) {
            qjcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            qjc qjcVar2 = this.J;
            if (qjcVar2.a == qjcVar2.b) {
                this.H.remove(qjcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        qjc qjcVar = new qjc();
        this.J = qjcVar;
        qjcVar.a = this.E.size() + (this.G ? 1 : 0);
        qjc qjcVar2 = this.J;
        qjcVar2.b = -1;
        this.H.add(qjcVar2);
    }

    @Override // jg9
    public final int b() {
        return this.E.size();
    }

    @Override // jg9
    public final int d(int i) {
        iic G = G(i);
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
    @Override // jg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(fh9 fh9Var, int i) {
        String str;
        ovb ovbVar;
        ImageReceiver imageReceiver;
        long j;
        tt5 tt5Var;
        String str2;
        iic iicVar;
        long j2;
        boolean z;
        char c;
        long j3;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        eg9 eg9Var = this.d;
        ayb aybVar = this.x;
        iic G = G(i);
        iic G2 = G(i + 1);
        iic G3 = G(i - 1);
        if (G != null) {
            int i4 = fh9Var.f;
            View view = fh9Var.a;
            boolean J = J(i);
            P(fh9Var);
            if (i4 < 10000) {
                long j4 = 0;
                byte b = 2;
                str = "";
                switch (i4) {
                    case -5:
                        kh9 kh9Var = (kh9) view;
                        if (kh9Var.getChildCount() != (G.c == null ? 0 : 1) || kh9Var.getChildAt(0) != G.c) {
                            kh9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                bm.E2(view2);
                                kh9Var.addView(G.c, j3f.c(-1.0f, -1));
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
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? j3f.c(G.A, -1) : j3f.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        pjc pjcVar = (pjc) view;
                        pjcVar.setMinusHeight(G.A);
                        pjcVar.setMinusPadding(l4e.a(G.z, 1));
                        if (pjcVar.getChildCount() != (G.c == null ? 0 : 1) || pjcVar.getChildAt(0) != G.c) {
                            pjcVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                bm.E2(view4);
                                pjcVar.addView(G.c, j3f.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        wl5 wl5Var = (wl5) view;
                        wl5Var.setText(G.m);
                        wl5Var.b(G.g);
                        break;
                    case 2:
                        a8c a8cVar = (a8c) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                a8cVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            a8cVar.getClass();
                            qy6.d0(glc.t0).f2(a8cVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            a8cVar.setEmojiStatic(i5);
                        } else {
                            a8cVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            a8cVar.a(charSequence3, G.p);
                            break;
                        } else {
                            a8cVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        yub yubVar = (yub) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            yubVar.y = yubVar.getDefaultImageLeft();
                            yubVar.s = yubVar.c(false);
                            wva wvaVar = yubVar.a;
                            wvaVar.l(charSequence4, false);
                            wvaVar.i(null);
                            jo joVar = yubVar.c;
                            yubVar.S = null;
                            joVar.c(null, false, true);
                            yubVar.h.setVisibility(8);
                            joVar.setVisibility(8);
                            yubVar.d.setVisibility(8);
                            hb9 hb9Var = yubVar.e;
                            hb9Var.setVisibility(8);
                            hb9Var.setPadding(0, bm.M(7.0f), 0, 0);
                            yubVar.r = J;
                            yubVar.setWillNotDraw(!J);
                            Switch r0 = yubVar.f;
                            if (r0 != null) {
                                r0.setVisibility(8);
                            }
                            yubVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            yubVar.y = yubVar.getDefaultImageLeft();
                            yubVar.s = yubVar.c(false);
                            wva wvaVar2 = yubVar.a;
                            wvaVar2.l(charSequence5, false);
                            wvaVar2.i(null);
                            jo joVar2 = yubVar.c;
                            yubVar.S = null;
                            joVar2.c(null, false, true);
                            yubVar.h.setVisibility(8);
                            joVar2.setVisibility(8);
                            yubVar.d.setVisibility(8);
                            hb9 hb9Var2 = yubVar.e;
                            hb9Var2.setVisibility(8);
                            hb9Var2.setPadding(0, bm.M(7.0f), 0, 0);
                            yubVar.r = J;
                            yubVar.setWillNotDraw(!J);
                            Switch r02 = yubVar.f;
                            if (r02 != null) {
                                r02.setVisibility(8);
                            }
                            yubVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    yubVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        yubVar.k(charSequence6, J);
                                    } else {
                                        yubVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                yubVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    yubVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    yubVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = eyb.k6;
                            yubVar.g(i9, i9);
                        } else if (G.s) {
                            yubVar.g(eyb.k7, eyb.j7);
                        } else {
                            yubVar.g(eyb.g6, eyb.A6);
                        }
                        yubVar.h(45, G.u, true);
                        yubVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        cvb cvbVar = (cvb) view;
                        if (cvbVar.b == G.d) {
                            cvbVar.setChecked(G.e);
                        }
                        cvbVar.e(null, G.g);
                        cvbVar.f(G.m, G.e, J);
                        cvbVar.b = G.d;
                        if (i4 == 9) {
                            gzb.h(G.e ? eyb.Z5 : eyb.Y5, null, view);
                            break;
                        }
                        break;
                    case 5:
                        dx7 dx7Var = (dx7) view;
                        CharSequence charSequence9 = G.n;
                        dx7Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((dx7) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            ovb ovbVar2 = (ovb) view;
                            if (TextUtils.isEmpty(G.m)) {
                                ovbVar2.setFixedSize(i4 == 8 ? sv7.w3 : 12);
                                ovbVar2.setText("");
                            } else {
                                ovbVar2.setFixedSize(0);
                                ovbVar2.setText(G.m);
                            }
                            if (G.r) {
                                ovbVar2.setTextGravity(17);
                                ovbVar2.getTextView().setWidth(Math.min(vm5.a(ovbVar2.getText(), ovbVar2.getTextView().getPaint()), bm.q.x - bm.M(60.0f)));
                                ovbVar2.getTextView().setPadding(0, bm.M(17.0f), 0, bm.M(17.0f));
                                ovbVar = ovbVar2;
                            } else {
                                ovbVar2.setTextGravity(8388611);
                                ovbVar2.getTextView().setMinWidth(0);
                                ovbVar2.getTextView().setMaxWidth(bm.q.x);
                                ovbVar2.getTextView().setPadding(0, bm.M(10.0f), 0, bm.M(17.0f));
                                ovbVar = ovbVar2;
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
                                xn2Var.setColor(eyb.k6);
                                ovbVar = xn2Var;
                            } else if (G.s) {
                                xn2Var.setColor(eyb.j7);
                                ovbVar = xn2Var;
                            } else {
                                xn2Var.setColor(eyb.A6);
                                ovbVar = xn2Var;
                            }
                        } else {
                            ovbVar = null;
                        }
                        boolean z3 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z4 = (G2 == null || K(G2.a)) ? false : true;
                        if (!eg9Var.g1()) {
                            Drawable V0 = eyb.V0(this.e, z3 ? z4 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z4 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, eyb.u0(eyb.V6, aybVar));
                            if (!this.n) {
                                ovbVar.setBackground(V0);
                                break;
                            } else {
                                int i10 = eyb.c5;
                                ovbVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == eyb.u0(i10, aybVar) ? new sjc(i10, aybVar) : new ColorDrawable(I(i10)), V0}));
                                break;
                            }
                        } else {
                            ovbVar.setBackground(null);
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
                        clc clcVar = (clc) view;
                        clcVar.g(i3, G, J);
                        if (i4 == 12) {
                            clcVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        clc clcVar2 = (clc) view;
                        clcVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        clcVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        clcVar2.setAddButtonVisible(!G.e);
                        clcVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        qwa qwaVar = (qwa) view;
                        qwaVar.b(G.A, null, G.q);
                        qwaVar.setMinAllowedIndex((int) G.C);
                        qwaVar.setCallback(new f3c(G, (byte) 5));
                        break;
                    case 15:
                        swa swaVar = (swa) view;
                        swaVar.d(G.A, (rwa) G.H, G.D);
                        swaVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        z99 z99Var = (z99) view;
                        z99Var.d.a(G.e, false);
                        z99Var.setReorder(this.O);
                        Object obj3 = G.H;
                        if (obj3 instanceof da9) {
                            z99Var.a((da9) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        y99 y99Var = (y99) view;
                        y99Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof da9) {
                            da9 da9Var = (da9) obj4;
                            ad0 ad0Var = y99Var.a;
                            int[] iArr = y99Var.r;
                            TextView textView3 = y99Var.d;
                            ImageReceiver imageReceiver2 = y99Var.b;
                            int i12 = glc.t0;
                            y99Var.c.setText(mj7.s1(i12).A1(glc.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            bb7 bb7Var = da9Var.e;
                            if (bb7Var != null) {
                                spannableStringBuilder.append(ry3.m(bb7Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (da9Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = bm.q.x - bm.M(80.0f);
                                int a = da9Var.a() - 1;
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
                            TLRPC.MessageMedia n1 = bb7.n1(da9Var.e);
                            if (n1 != null) {
                                TLRPC.Photo photo = n1.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = xf4.x(photo.sizes, bm.M(36.0f), true, null, true);
                                    tt5 f = tt5.f(x, n1.photo);
                                    bb7 bb7Var2 = da9Var.e;
                                    imageReceiver2.c0(f, "36_36", bb7Var2.I1, x == null ? 0L : x.size, null, bb7Var2, 0);
                                    imageReceiver2.q0(bm.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = n1.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize x2 = xf4.x(document2.thumbs, bm.M(36.0f), true, null, true);
                                        TLRPC.Document document3 = n1.document;
                                        if (x2 == null) {
                                            tt5 b2 = tt5.b(document3);
                                            j = n1.document.size;
                                            str2 = "g";
                                            tt5Var = b2;
                                        } else {
                                            tt5 f2 = tt5.f(x2, document3);
                                            j = x2.size;
                                            tt5Var = f2;
                                            str2 = "36_36";
                                        }
                                        long j5 = j;
                                        bb7 bb7Var3 = da9Var.e;
                                        imageReceiver3.c0(tt5Var, str2, bb7Var3.I1, j5, null, bb7Var3, 0);
                                        imageReceiver3.q0(bm.M(6.0f));
                                    }
                                }
                                y99Var.s = J;
                                y99Var.invalidate();
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            ad0Var.q(glc.h(i12).f());
                            imageReceiver.U(glc.h(i12).f(), ad0Var, null);
                            imageReceiver.q0(bm.M(56.0f));
                            y99Var.s = J;
                            y99Var.invalidate();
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
                        eq1 eq1Var = new eq1(this, G, b);
                        rbbVar.y = i14;
                        rbbVar.E = eq1Var;
                        rbbVar.e(fbbVar, false);
                        break;
                    case 24:
                        ((tk1) view).set((sk1) G.H);
                        break;
                    case 25:
                        uk1 uk1Var = (uk1) view;
                        TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction = (TL_stats.BroadcastRevenueTransaction) G.H;
                        an anVar = uk1Var.b;
                        ayb aybVar2 = uk1Var.a;
                        TextView textView4 = uk1Var.c;
                        TextView textView5 = uk1Var.d;
                        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal) {
                            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
                            textView4.setText(ii6.M0(2131748066, null));
                            if (tL_broadcastRevenueTransactionWithdrawal.pending) {
                                textView5.setText(ii6.M0(2131748069, null));
                                z = false;
                                iicVar = G;
                            } else {
                                z = tL_broadcastRevenueTransactionWithdrawal.failed;
                                iicVar = G;
                                textView5.setText(ii6.Q(tL_broadcastRevenueTransactionWithdrawal.date).concat(z ? " — ".concat(ii6.M0(2131748070, null)) : ""));
                            }
                            j2 = tL_broadcastRevenueTransactionWithdrawal.amount;
                            c = 65535;
                        } else {
                            iicVar = G;
                            if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds)) {
                                if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                                    textView4.setText(ii6.M0(2131748067, null));
                                    textView5.setText(ii6.Q(r4.from_date));
                                    j2 = ((TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction).amount;
                                }
                                G = iicVar;
                                break;
                            } else {
                                textView4.setText(ii6.M0(2131748068, null));
                                textView5.setText(ii6.Q(r4.from_date) + " - " + ii6.Q(r4.to_date));
                                j2 = ((TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction).amount;
                            }
                            z = false;
                            c = 1;
                        }
                        gzb.X(textView5, z ? eyb.j7 : eyb.s6, aybVar2);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) (c < 0 ? "-" : "+"));
                        spannableStringBuilder3.append((CharSequence) "TON ");
                        spannableStringBuilder3.append((CharSequence) uk1Var.e.format(Math.abs(j2) / 1.0E9d));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder3, ".");
                        if (indexOf >= 0) {
                            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.15f), 0, indexOf + 1, 33);
                        }
                        anVar.setText(vk1.L(spannableStringBuilder3, anVar.getPaint(), 1.1f, bm.M(0.33f), false));
                        gzb.X(anVar, c < 0 ? eyb.k7 : eyb.f8, aybVar2);
                        uk1Var.f = J;
                        uk1Var.setWillNotDraw(!J);
                        G = iicVar;
                    case 27:
                        akb akbVar = (akb) view;
                        long j6 = akbVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof TLRPC.User)) {
                            if (obj5 instanceof TLRPC.Chat) {
                                j3 = -((TLRPC.Chat) obj5).id;
                            }
                            boolean z7 = j6 != j4;
                            akbVar.d(false, true);
                            akbVar.set(G.H);
                            akbVar.f.setVisibility(8);
                            akbVar.h.setVisibility(0);
                            akbVar.c(G.e, z7);
                            akbVar.setDivider(J);
                            break;
                        } else {
                            j3 = ((TLRPC.User) obj5).id;
                        }
                        j4 = j3;
                        if (j6 != j4) {
                        }
                        akbVar.d(false, true);
                        akbVar.set(G.H);
                        akbVar.f.setVisibility(8);
                        akbVar.h.setVisibility(0);
                        akbVar.c(G.e, z7);
                        akbVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            gzb.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            gzb.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((rjc) view).setHeight(G.A);
                        break;
                    case 29:
                        u51 u51Var = (u51) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof v51) {
                            wva wvaVar3 = u51Var.c;
                            lza lzaVar = u51Var.b;
                            u51Var.e = J;
                            TL_account.TL_businessChatLink tL_businessChatLink = ((v51) obj6).a;
                            u51Var.f = tL_businessChatLink;
                            boolean isEmpty4 = TextUtils.isEmpty(tL_businessChatLink.title);
                            wva wvaVar4 = u51Var.a;
                            TL_account.TL_businessChatLink tL_businessChatLink2 = u51Var.f;
                            if (isEmpty4) {
                                String str4 = tL_businessChatLink2.link;
                                a61[] a61VarArr = a61.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                wvaVar4.l(str4, false);
                            } else {
                                wvaVar4.l(tL_businessChatLink2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(u51Var.f.message);
                            TL_account.TL_businessChatLink tL_businessChatLink3 = u51Var.f;
                            qy6.h(tL_businessChatLink3.entities, tL_businessChatLink3.message, spannableStringBuilder4, -1);
                            CharSequence m = ry3.m(spannableStringBuilder4, lzaVar.getPaint().getFontMetricsInt(), false, null, 0);
                            bb7.E5(m, u51Var.f.entities, lzaVar.getPaint().getFontMetricsInt(), false);
                            lzaVar.setText(m);
                            int i15 = u51Var.f.views;
                            if (i15 == 0) {
                                wvaVar3.l(ii6.a0(null, null, 2131747873, new Object[0]), false);
                            } else {
                                wvaVar3.l(ii6.G(i15, "Clicks", new Object[0]), false);
                            }
                            wvaVar3.requestLayout();
                            u51Var.invalidate();
                            break;
                        }
                        break;
                    case sv7.S /* 30 */:
                        dwb dwbVar = (dwb) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        dwbVar.b.l(charSequence14, false);
                        dwbVar.a.setImageResource(i16);
                        dwbVar.setDivider(J);
                        gzb.h(eyb.b5, this.P, dwbVar);
                        break;
                    case 31:
                        vb5 vb5Var = (vb5) view;
                        if (!TextUtils.equals(vb5Var.getText(), G.m)) {
                            vb5Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            vb5Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        h49 h49Var = (h49) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof TLRPC.User) && (i2 = ((TLRPC.User) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = ii6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof TLRPC.Chat)) {
                                }
                                String str5 = str;
                                boolean z8 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof zmc) {
                                }
                                h49Var.C0 = z8;
                                h49Var.D0 = r11;
                                h49Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                h49Var.z(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                h49Var.y(G.e, false);
                                h49Var.M = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str52 = str;
                            boolean z82 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof zmc) {
                            }
                            h49Var.C0 = z82;
                            h49Var.D0 = r11;
                            h49Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            h49Var.z(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            h49Var.y(G.e, false);
                            h49Var.M = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof TLRPC.User ? tlc.p((TLRPC.User) obj7) : obj7 instanceof TLRPC.Chat ? bf2.K((TLRPC.Chat) obj7, false) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof TLRPC.Chat)) {
                                        TLRPC.Chat chat = (TLRPC.Chat) obj7;
                                        if (chat.participants_count != 0) {
                                            String H = (!bf2.T(chat) || chat.megagroup) ? ii6.H(' ', "Members", chat.participants_count) : ii6.H(' ', "Subscribers", chat.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str = chat.title;
                                    } else if (obj7 instanceof TLRPC.User) {
                                        str = tlc.r((TLRPC.User) obj7);
                                    }
                                    String str522 = str;
                                    boolean z822 = G.u;
                                    Object obj822 = G.I;
                                    zmc zmcVar = obj822 instanceof zmc ? (zmc) obj822 : null;
                                    h49Var.C0 = z822;
                                    h49Var.D0 = zmcVar;
                                    h49Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    h49Var.z(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    h49Var.y(G.e, false);
                                    h49Var.M = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str5222 = str;
                            boolean z8222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof zmc) {
                            }
                            h49Var.C0 = z8222;
                            h49Var.D0 = zmcVar;
                            h49Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            h49Var.z(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            h49Var.y(G.e, false);
                            h49Var.M = J;
                        }
                        break;
                    case 33:
                        ki3 ki3Var = (ki3) view;
                        Object obj9 = G.H;
                        bb7 bb7Var4 = obj9 instanceof bb7 ? (bb7) obj9 : null;
                        ki3Var.s2 = J;
                        if (bb7Var4 != null) {
                            ki3Var.d0(bb7.B0(bb7Var4.k), bb7Var4, bb7Var4.k.date, false, false);
                            break;
                        } else {
                            ki3Var.d0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((ro4) view).setViewType(G.A);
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
                        bvb bvbVar = (bvb) view;
                        bvbVar.d(G.m.toString(), G.e, J, bvbVar.a == G.d);
                        bvbVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = bvbVar.getCheckBox();
                        int i17 = G.A == 0 ? eyb.G6 : eyb.l7;
                        int i18 = eyb.H6;
                        int i19 = eyb.X5;
                        checkBox.d(i17, i18, i19, i19);
                        bvbVar.a = G.d;
                        bvbVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                bvbVar.a(new apb((Object) G, (Object) bvbVar, (byte) 29), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = bvbVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        wl5 wl5Var2 = (wl5) view;
                        wl5Var2.c(G.p, wl5Var2.a == G.d);
                        wl5Var2.a = G.d;
                        break;
                    case 43:
                        wwb wwbVar = (wwb) view;
                        wwbVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                wwbVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                wwbVar.b(charSequence17, J);
                            }
                        }
                        wwbVar.setIcon(G.k);
                        break;
                    case 44:
                        ((kb9) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                hic I = iic.I(i4);
                if (I != null) {
                    I.b(fh9Var.a, G, J, this, eg9Var instanceof yjc ? (yjc) eg9Var : null);
                }
            }
            zmc zmcVar2 = G.G;
            if (zmcVar2 != null) {
                zmcVar2.a(view);
            }
        }
    }

    @Override // jg9
    public fh9 x(ViewGroup viewGroup, int i) {
        View kh9Var;
        View wl5Var;
        View wl5Var2;
        cvb cvbVar;
        View view;
        int i2;
        boolean z = this.n;
        int i3 = z ? eyb.b5 : eyb.X5;
        eg9 eg9Var = this.d;
        ayb aybVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            byte b = 21;
            int i4 = 8;
            switch (i) {
                case -5:
                    kh9Var = new kh9(context);
                    kh9Var.setTag(-33024);
                    wl5Var = kh9Var;
                    break;
                case -4:
                case -1:
                    kh9Var = new k09(context, (byte) 20);
                    if (i == -4) {
                        kh9Var.setTag(-33024);
                    }
                    wl5Var = kh9Var;
                    break;
                case -3:
                    pjc pjcVar = new pjc(context);
                    pjcVar.a = 0;
                    wl5Var = pjcVar;
                    break;
                case -2:
                    wl5Var = new k09(context, b);
                    break;
                case 0:
                    if (!z) {
                        wl5Var = new wl5(context, aybVar);
                        break;
                    } else {
                        wl5Var = new wl5(this.e, eyb.F6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    wl5Var2 = new wl5(this.e, eyb.A6, 17, 15, false, this.x);
                    wl5Var = wl5Var2;
                    break;
                case 2:
                    wl5Var = new a8c(context, aybVar);
                    break;
                case 3:
                    yub yubVar = new yub(context, aybVar);
                    yubVar.setCompactLayout(this.s);
                    wl5Var = yubVar;
                    break;
                case 4:
                case 9:
                    cvb cvbVar2 = new cvb(context, aybVar);
                    if (i == 9) {
                        cvbVar2.setDrawCheckRipple(true);
                        cvbVar = cvbVar2;
                        cvbVar.d(eyb.a6, eyb.I6, eyb.J6, eyb.K6, eyb.L6);
                        cvbVar.setTypeface(bm.o());
                        cvbVar.setHeight(56);
                    } else {
                        cvbVar = cvbVar2;
                    }
                    wl5Var = cvbVar;
                    break;
                case 5:
                case 6:
                    wl5Var = new dx7(this.e, 21, 60, i == 6, this.x);
                    break;
                case 7:
                case 8:
                default:
                    wl5Var = new ovb(context, aybVar);
                    break;
                case 10:
                    yi3 yi3Var = new yi3(context);
                    yi3Var.f = 23;
                    TextView textView = new TextView(context);
                    yi3Var.b = textView;
                    gzb.X(textView, eyb.A6, null);
                    dt8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((ii6.a0 ? 5 : 3) | 16);
                    boolean z2 = ii6.a0;
                    yi3Var.addView(textView, j3f.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    yi3Var.c = textView2;
                    gzb.X(textView2, eyb.C6, null);
                    dt8.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((ii6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    yi3Var.addView(textView2, j3f.d(-2, -1.0f, (ii6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    yi3Var.d = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    gzb.O(radioButton, eyb.a7, eyb.b7, null);
                    yi3Var.addView(radioButton, j3f.d(22, 22.0f, (ii6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    yi3Var.b();
                    yi3Var.setHorizontalPadding(21);
                    wl5Var = yi3Var;
                    break;
                case 11:
                case 12:
                    clc clcVar = new clc(context, 6, i != 12 ? 0 : 3, false);
                    clcVar.setSelfAsSavedMessages(true);
                    wl5Var = clcVar;
                    break;
                case 13:
                    wl5Var2 = new clc(6, 0, null, this.e, false, true);
                    wl5Var = wl5Var2;
                    break;
                case 14:
                    wl5Var = new qwa(context, aybVar);
                    break;
                case 15:
                    wl5Var = new swa(context, aybVar);
                    break;
                case 16:
                    wl5Var = new z99(aybVar, context, this.N != null);
                    break;
                case 17:
                    wl5Var = new y99(context, aybVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new wg0((ayb) null);
                    }
                    view = new rbb(this.e, this.f, i - 18, this.F, this.h);
                    wl5Var = view;
                    break;
                case 24:
                    wl5Var = new tk1(context, aybVar);
                    break;
                case 25:
                    wl5Var = new uk1(context, aybVar);
                    break;
                case 26:
                    wl5 wl5Var3 = new wl5(this.e, eyb.A6, 23, 20, 0, false, false, this.x);
                    wl5Var3.setTextSize(20.0f);
                    wl5Var = wl5Var3;
                    break;
                case 27:
                    akb akbVar = new akb(context, aybVar);
                    akbVar.d(false, false);
                    wl5Var = akbVar;
                    break;
                case 28:
                    kh9Var = new rjc(context);
                    kh9Var.setTag(-33024);
                    wl5Var = kh9Var;
                    break;
                case 29:
                    wl5Var = new u51(context, aybVar);
                    break;
                case sv7.S /* 30 */:
                    wl5Var = new dwb(context, aybVar);
                    break;
                case 31:
                    if (eg9Var != null && eg9Var.g1()) {
                        vb5 vb5Var = new vb5(28, aybVar, context);
                        vb5Var.setNoBackground(true);
                        wl5Var = vb5Var;
                        break;
                    } else {
                        wl5Var = new vb5(context, aybVar);
                        break;
                    }
                case 32:
                    wl5Var = new h49(context, null);
                    break;
                case 33:
                    wl5Var = new ki3(context, true);
                    break;
                case 34:
                    ro4 ro4Var = new ro4(context, aybVar);
                    ro4Var.setIsSingleCell(true);
                    wl5Var = ro4Var;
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
                        dj2Var.getCheckBoxRound().b(eyb.P6, eyb.a7, eyb.e7);
                        view = dj2Var;
                        wl5Var = view;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    dj2 dj2Var2 = new dj2(this.e, i2, 21, true, this.x);
                    dj2Var2.getCheckBoxRound().b(eyb.P6, eyb.a7, eyb.e7);
                    view = dj2Var2;
                    wl5Var = view;
                case 38:
                    wl5Var = new xn2(context, aybVar);
                    break;
                case 39:
                case 40:
                    wl5Var = new bvb(context);
                    break;
                case 42:
                    wl5Var = new wl5(this.e, eyb.F6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    wl5Var = new wwb(0, aybVar, context);
                    break;
                case 44:
                    wl5Var = new kb9(context, false);
                    break;
            }
        } else {
            hic I = iic.I(i);
            wl5Var = I != null ? I.d(context, eg9Var, this.f, aybVar) : new View(context);
        }
        if (N(i)) {
            gzb.h(i3, this.P, wl5Var);
        }
        return new of9(wl5Var);
    }

    @Override // jg9
    public void y(fh9 fh9Var) {
        R(fh9Var, this.O);
        P(fh9Var);
    }
}
