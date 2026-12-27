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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class kce extends oa {
    public fi0 I;
    public hce M;
    public hce N;
    public int O;
    public boolean P;
    public xfe Q;
    public boolean R;
    public final pn9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public xfe w;
    public final bqd x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList H = new ArrayList();
    public boolean J = false;
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final ze S = new ze(this, 5);

    public kce(pn9 pn9Var, Context context, int i, int i2, boolean z, xfe xfeVar, bqd bqdVar) {
        this.d = pn9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = xfeVar;
        this.x = bqdVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        yae I = zae.I(i);
        return I != null && I.g();
    }

    @Override // on9
    public boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        zae G = G(qo9Var.b());
        if (i >= 10000) {
            yae I = zae.I(i);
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
                hce hceVar = (hce) arrayList.get(i);
                this.Q.a(Integer.valueOf(i), new ArrayList(this.H.subList(hceVar.a, hceVar.b + 1)));
                this.P = false;
            }
        }
    }

    public final zae G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.H;
        if (i < arrayList.size()) {
            return (zae) arrayList.get(i);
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
            hce hceVar = (hce) arrayList.get(i2);
            if (i >= hceVar.a && i <= hceVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return fqd.u0(i, this.x);
    }

    public final boolean J(int i) {
        zae G = G(i);
        zae G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        hce hceVar = this.N;
        if (hceVar != null) {
            hceVar.b = Math.max(0, this.H.size() - 1);
        }
    }

    public final int M() {
        hce hceVar = new hce();
        this.N = hceVar;
        hceVar.a = this.H.size();
        hce hceVar2 = this.N;
        hceVar2.b = -1;
        this.L.add(hceVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        pn9 pn9Var = this.d;
        if (pn9Var != null && pn9Var.h1() && pn9Var.getSectionsDrawBackground()) {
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
            case q28.S /* 30 */:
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
        pn9 pn9Var = this.d;
        if (pn9Var == null || !pn9Var.g0()) {
            Q(z);
        } else {
            pn9Var.post(new hj8((byte) 20, (Object) this, z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(qo9 qo9Var) {
        View view = qo9Var.a;
        if (view instanceof ypd) {
            ((ypd) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = hrd.b;
            if (N(qo9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? fqd.b5 : fqd.X5));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        pn9 pn9Var = this.d;
        if (pn9Var == null || !pn9Var.g0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.H;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.M = null;
            this.K.clear();
            this.L.clear();
            xfe xfeVar = this.w;
            if (xfeVar != null) {
                xfeVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(qo9 qo9Var, boolean z) {
        if (qo9Var != null) {
            View view = qo9Var.a;
            int i = qo9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((lh9) view).setReorder(z);
            } else {
                yae I = zae.I(i);
                if (I != null) {
                    I.a(this.d, view, G(qo9Var.b()));
                }
            }
        }
    }

    public final void S() {
        pn9 pn9Var = this.d;
        if (pn9Var != null) {
            ArrayList arrayList = pn9Var.O2;
            if (arrayList == null) {
                pn9Var.O2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.K;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                hce hceVar = (hce) obj;
                pn9Var.O2.add(Long.valueOf(an.y2(hceVar.a, hceVar.b)));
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
        xfe xfeVar = this.w;
        if (xfeVar != null) {
            xfeVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        hce hceVar = this.M;
        if (hceVar != null) {
            hceVar.b = Math.max(0, (this.H.size() + (this.J ? 1 : 0)) - 1);
            hce hceVar2 = this.M;
            if (hceVar2.a == hceVar2.b) {
                this.K.remove(hceVar2);
            }
            this.M = null;
        }
    }

    public final void V() {
        hce hceVar = new hce();
        this.M = hceVar;
        hceVar.a = this.H.size() + (this.J ? 1 : 0);
        hce hceVar2 = this.M;
        hceVar2.b = -1;
        this.K.add(hceVar2);
    }

    @Override // un9
    public final int b() {
        return this.H.size();
    }

    @Override // un9
    public final int d(int i) {
        zae G = G(i);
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
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(qo9 qo9Var, int i) {
        String str;
        ond ondVar;
        ImageReceiver imageReceiver;
        long j;
        mz5 mz5Var;
        String str2;
        zae zaeVar;
        long j2;
        boolean z;
        char c;
        long j3;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        pn9 pn9Var = this.d;
        bqd bqdVar = this.x;
        zae G = G(i);
        zae G2 = G(i + 1);
        zae G3 = G(i - 1);
        if (G != null) {
            int i4 = qo9Var.f;
            View view = qo9Var.a;
            boolean J = J(i);
            P(qo9Var);
            if (i4 < 10000) {
                long j4 = 0;
                byte b = 2;
                str = "";
                switch (i4) {
                    case -5:
                        vo9 vo9Var = (vo9) view;
                        if (vo9Var.getChildCount() != (G.c == null ? 0 : 1) || vo9Var.getChildAt(0) != G.c) {
                            vo9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                an.F2(view2);
                                vo9Var.addView(G.c, hyg.c(-1.0f, -1));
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
                                an.F2(view3);
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? hyg.c(G.A, -1) : hyg.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        gce gceVar = (gce) view;
                        gceVar.setMinusHeight(G.A);
                        gceVar.setMinusPadding(wzf.a(G.z, 1));
                        if (gceVar.getChildCount() != (G.c == null ? 0 : 1) || gceVar.getChildAt(0) != G.c) {
                            gceVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                an.F2(view4);
                                gceVar.addView(G.c, hyg.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        mr5 mr5Var = (mr5) view;
                        mr5Var.setText(G.m);
                        mr5Var.b(G.g);
                        break;
                    case 2:
                        g0e g0eVar = (g0e) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                g0eVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            g0eVar.getClass();
                            c57.e0(aee.w0).g2(g0eVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            g0eVar.setEmojiStatic(i5);
                        } else {
                            g0eVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            g0eVar.a(charSequence3, G.p);
                            break;
                        } else {
                            g0eVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        ymd ymdVar = (ymd) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            ymdVar.y = ymdVar.getDefaultImageLeft();
                            ymdVar.s = ymdVar.c(false);
                            j4b j4bVar = ymdVar.a;
                            j4bVar.l(charSequence4, false);
                            j4bVar.i(null);
                            ip ipVar = ymdVar.c;
                            ymdVar.V = null;
                            ipVar.c(null, false, true);
                            ymdVar.h.setVisibility(8);
                            ipVar.setVisibility(8);
                            ymdVar.d.setVisibility(8);
                            ti9 ti9Var = ymdVar.e;
                            ti9Var.setVisibility(8);
                            ti9Var.setPadding(0, an.M(7.0f), 0, 0);
                            ymdVar.r = J;
                            ymdVar.setWillNotDraw(!J);
                            Switch r0 = ymdVar.f;
                            if (r0 != null) {
                                r0.setVisibility(8);
                            }
                            ymdVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            ymdVar.y = ymdVar.getDefaultImageLeft();
                            ymdVar.s = ymdVar.c(false);
                            j4b j4bVar2 = ymdVar.a;
                            j4bVar2.l(charSequence5, false);
                            j4bVar2.i(null);
                            ip ipVar2 = ymdVar.c;
                            ymdVar.V = null;
                            ipVar2.c(null, false, true);
                            ymdVar.h.setVisibility(8);
                            ipVar2.setVisibility(8);
                            ymdVar.d.setVisibility(8);
                            ti9 ti9Var2 = ymdVar.e;
                            ti9Var2.setVisibility(8);
                            ti9Var2.setPadding(0, an.M(7.0f), 0, 0);
                            ymdVar.r = J;
                            ymdVar.setWillNotDraw(!J);
                            Switch r02 = ymdVar.f;
                            if (r02 != null) {
                                r02.setVisibility(8);
                            }
                            ymdVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    ymdVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        ymdVar.k(charSequence6, J);
                                    } else {
                                        ymdVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                ymdVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    ymdVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    ymdVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = fqd.k6;
                            ymdVar.g(i9, i9);
                        } else if (G.s) {
                            ymdVar.g(fqd.k7, fqd.j7);
                        } else {
                            ymdVar.g(fqd.g6, fqd.A6);
                        }
                        ymdVar.h(45, G.u, true);
                        ymdVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        cnd cndVar = (cnd) view;
                        if (cndVar.b == G.d) {
                            cndVar.setChecked(G.e);
                        }
                        cndVar.e(null, G.g);
                        cndVar.f(G.m, G.e, J);
                        cndVar.b = G.d;
                        if (i4 == 9) {
                            hrd.h(G.e ? fqd.Z5 : fqd.Y5, null, view);
                            break;
                        }
                        break;
                    case 5:
                        b48 b48Var = (b48) view;
                        CharSequence charSequence9 = G.n;
                        b48Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((b48) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            ond ondVar2 = (ond) view;
                            if (TextUtils.isEmpty(G.m)) {
                                ondVar2.setFixedSize(i4 == 8 ? q28.w3 : 12);
                                ondVar2.setText("");
                            } else {
                                ondVar2.setFixedSize(0);
                                ondVar2.setText(G.m);
                            }
                            if (G.r) {
                                ondVar2.setTextGravity(17);
                                ondVar2.getTextView().setWidth(Math.min(ls5.a(ondVar2.getText(), ondVar2.getTextView().getPaint()), an.q.x - an.M(60.0f)));
                                ondVar2.getTextView().setPadding(0, an.M(17.0f), 0, an.M(17.0f));
                                ondVar = ondVar2;
                            } else {
                                ondVar2.setTextGravity(8388611);
                                ondVar2.getTextView().setMinWidth(0);
                                ondVar2.getTextView().setMaxWidth(an.q.x);
                                ondVar2.getTextView().setPadding(0, an.M(10.0f), 0, an.M(17.0f));
                                ondVar = ondVar2;
                            }
                        } else if (i4 == 38) {
                            tp2 tp2Var = (tp2) view;
                            CharSequence charSequence10 = G.p;
                            boolean z2 = G.f;
                            tp2Var.a.setText(charSequence10);
                            View view5 = tp2Var.b;
                            view5.animate().cancel();
                            view5.animate().rotation(z2 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(c93.h).start();
                            if (G.r) {
                                tp2Var.setColor(fqd.k6);
                                ondVar = tp2Var;
                            } else if (G.s) {
                                tp2Var.setColor(fqd.j7);
                                ondVar = tp2Var;
                            } else {
                                tp2Var.setColor(fqd.A6);
                                ondVar = tp2Var;
                            }
                        } else {
                            ondVar = null;
                        }
                        boolean z3 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z4 = (G2 == null || K(G2.a)) ? false : true;
                        if (!pn9Var.h1()) {
                            Drawable X0 = fqd.X0(this.e, z3 ? z4 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z4 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, fqd.u0(fqd.V6, bqdVar));
                            if (!this.n) {
                                ondVar.setBackground(X0);
                                break;
                            } else {
                                int i10 = fqd.c5;
                                ondVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == fqd.u0(i10, bqdVar) ? new jce(i10, bqdVar) : new ColorDrawable(I(i10)), X0}));
                                break;
                            }
                        } else {
                            ondVar.setBackground(null);
                            break;
                        }
                        break;
                    case 10:
                        im3 im3Var = (im3) view;
                        int i11 = im3Var.a;
                        TextView textView = im3Var.b;
                        TextView textView2 = im3Var.c;
                        RadioButton radioButton = im3Var.d;
                        if (i11 == G.d) {
                            radioButton.a(G.e, true);
                            im3Var.a(G.g, true);
                        } else {
                            im3Var.a(G.g, false);
                        }
                        boolean isEmpty3 = TextUtils.isEmpty(G.o);
                        CharSequence charSequence11 = G.m;
                        if (isEmpty3) {
                            boolean z5 = G.e;
                            textView2.setVisibility(8);
                            textView.setText(charSequence11);
                            radioButton.a(z5, false);
                            im3Var.e = J;
                            im3Var.b();
                            im3Var.setWillNotDraw(!J);
                        } else {
                            CharSequence charSequence12 = G.o;
                            boolean z6 = G.e;
                            textView2.setVisibility(0);
                            textView2.setText(charSequence12);
                            textView.setText(charSequence11);
                            radioButton.a(z6, false);
                            im3Var.e = J;
                            im3Var.b();
                            im3Var.setWillNotDraw(!J);
                        }
                        im3Var.a = G.d;
                        break;
                    case 11:
                    case 12:
                        xde xdeVar = (xde) view;
                        xdeVar.g(i3, G, J);
                        if (i4 == 12) {
                            xdeVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        xde xdeVar2 = (xde) view;
                        xdeVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        xdeVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        xdeVar2.setAddButtonVisible(!G.e);
                        xdeVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        f5b f5bVar = (f5b) view;
                        f5bVar.b(G.A, null, G.q);
                        f5bVar.setMinAllowedIndex((int) G.C);
                        f5bVar.setCallback(new tjd((Object) G, (byte) 14));
                        break;
                    case 15:
                        h5b h5bVar = (h5b) view;
                        h5bVar.d(G.A, (g5b) G.H, G.D);
                        h5bVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        lh9 lh9Var = (lh9) view;
                        lh9Var.d.a(G.e, false);
                        lh9Var.setReorder(this.R);
                        Object obj3 = G.H;
                        if (obj3 instanceof ph9) {
                            lh9Var.a((ph9) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        kh9 kh9Var = (kh9) view;
                        kh9Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof ph9) {
                            ph9 ph9Var = (ph9) obj4;
                            je0 je0Var = kh9Var.a;
                            int[] iArr = kh9Var.r;
                            TextView textView3 = kh9Var.d;
                            ImageReceiver imageReceiver2 = kh9Var.b;
                            int i12 = aee.w0;
                            kh9Var.c.setText(wp7.w1(i12).E1(aee.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            hh7 hh7Var = ph9Var.e;
                            if (hh7Var != null) {
                                spannableStringBuilder.append(o24.m(hh7Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (ph9Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = an.q.x - an.M(80.0f);
                                int a = ph9Var.a() - 1;
                                int i13 = s0.d;
                                SpannableString spannableString = new SpannableString("+");
                                s0 s0Var = new s0(a);
                                iArr[0] = (int) (s0Var.c.c + an.M(10.0f));
                                spannableString.setSpan(s0Var, 0, spannableString.length(), 33);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, textView3.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
                                if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                                    spannableStringBuilder2.append((CharSequence) "  ");
                                }
                                spannableStringBuilder2.append((CharSequence) spannableString);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            textView3.setText(spannableStringBuilder);
                            TLRPC.MessageMedia q1 = hh7.q1(ph9Var.e);
                            if (q1 != null) {
                                TLRPC.Photo photo = q1.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y = gk4.y(photo.sizes, an.M(36.0f), true, null, true);
                                    mz5 f = mz5.f(y, q1.photo);
                                    hh7 hh7Var2 = ph9Var.e;
                                    imageReceiver2.b0(f, "36_36", hh7Var2.I1, y == null ? 0L : y.size, null, hh7Var2, 0);
                                    imageReceiver2.p0(an.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = q1.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize y2 = gk4.y(document2.thumbs, an.M(36.0f), true, null, true);
                                        TLRPC.Document document3 = q1.document;
                                        if (y2 == null) {
                                            mz5 b2 = mz5.b(document3);
                                            j = q1.document.size;
                                            str2 = "g";
                                            mz5Var = b2;
                                        } else {
                                            mz5 f2 = mz5.f(y2, document3);
                                            j = y2.size;
                                            mz5Var = f2;
                                            str2 = "36_36";
                                        }
                                        long j5 = j;
                                        hh7 hh7Var3 = ph9Var.e;
                                        imageReceiver3.b0(mz5Var, str2, hh7Var3.I1, j5, null, hh7Var3, 0);
                                        imageReceiver3.p0(an.M(6.0f));
                                    }
                                }
                                kh9Var.s = J;
                                kh9Var.invalidate();
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            je0Var.q(aee.h(i12).f());
                            imageReceiver.T(aee.h(i12).f(), je0Var, null);
                            imageReceiver.p0(an.M(56.0f));
                            kh9Var.s = J;
                            kh9Var.invalidate();
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        ekb ekbVar = (ekb) view;
                        int i14 = G.A;
                        sjb sjbVar = (sjb) G.H;
                        rr1 rr1Var = new rr1(this, G, b);
                        ekbVar.y = i14;
                        ekbVar.H = rr1Var;
                        ekbVar.e(sjbVar, false);
                        break;
                    case 24:
                        ((gm1) view).set((fm1) G.H);
                        break;
                    case 25:
                        hm1 hm1Var = (hm1) view;
                        TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction = (TL_stats.BroadcastRevenueTransaction) G.H;
                        zn znVar = hm1Var.b;
                        bqd bqdVar2 = hm1Var.a;
                        TextView textView4 = hm1Var.c;
                        TextView textView5 = hm1Var.d;
                        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal) {
                            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
                            textView4.setText(oo6.M0(2131747989, null));
                            if (tL_broadcastRevenueTransactionWithdrawal.pending) {
                                textView5.setText(oo6.M0(2131747992, null));
                                z = false;
                                zaeVar = G;
                            } else {
                                z = tL_broadcastRevenueTransactionWithdrawal.failed;
                                zaeVar = G;
                                textView5.setText(oo6.Q(tL_broadcastRevenueTransactionWithdrawal.date).concat(z ? " — ".concat(oo6.M0(2131747993, null)) : ""));
                            }
                            j2 = tL_broadcastRevenueTransactionWithdrawal.amount;
                            c = 65535;
                        } else {
                            zaeVar = G;
                            if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds)) {
                                if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                                    textView4.setText(oo6.M0(2131747990, null));
                                    textView5.setText(oo6.Q(r4.from_date));
                                    j2 = ((TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction).amount;
                                }
                                G = zaeVar;
                                break;
                            } else {
                                textView4.setText(oo6.M0(2131747991, null));
                                textView5.setText(oo6.Q(r4.from_date) + " - " + oo6.Q(r4.to_date));
                                j2 = ((TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction).amount;
                            }
                            z = false;
                            c = 1;
                        }
                        hrd.X(textView5, z ? fqd.j7 : fqd.s6, bqdVar2);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) (c < 0 ? "-" : "+"));
                        spannableStringBuilder3.append((CharSequence) "TON ");
                        spannableStringBuilder3.append((CharSequence) hm1Var.e.format(Math.abs(j2) / 1.0E9d));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder3, ".");
                        if (indexOf >= 0) {
                            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.15f), 0, indexOf + 1, 33);
                        }
                        znVar.setText(im1.L(spannableStringBuilder3, znVar.getPaint(), 1.1f, an.M(0.33f), false));
                        hrd.X(znVar, c < 0 ? fqd.k7 : fqd.f8, bqdVar2);
                        hm1Var.f = J;
                        hm1Var.setWillNotDraw(!J);
                        G = zaeVar;
                    case 27:
                        psb psbVar = (psb) view;
                        long j6 = psbVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof TLRPC.User)) {
                            if (obj5 instanceof TLRPC.Chat) {
                                j3 = -((TLRPC.Chat) obj5).id;
                            }
                            boolean z7 = j6 != j4;
                            psbVar.d(false, true);
                            psbVar.set(G.H);
                            psbVar.f.setVisibility(8);
                            psbVar.h.setVisibility(0);
                            psbVar.c(G.e, z7);
                            psbVar.setDivider(J);
                            break;
                        } else {
                            j3 = ((TLRPC.User) obj5).id;
                        }
                        j4 = j3;
                        if (j6 != j4) {
                        }
                        psbVar.d(false, true);
                        psbVar.set(G.H);
                        psbVar.f.setVisibility(8);
                        psbVar.h.setVisibility(0);
                        psbVar.c(G.e, z7);
                        psbVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            hrd.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            hrd.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((ice) view).setHeight(G.A);
                        break;
                    case 29:
                        e71 e71Var = (e71) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof f71) {
                            j4b j4bVar3 = e71Var.c;
                            y7b y7bVar = e71Var.b;
                            e71Var.e = J;
                            TL_account.TL_businessChatLink tL_businessChatLink = ((f71) obj6).a;
                            e71Var.f = tL_businessChatLink;
                            boolean isEmpty4 = TextUtils.isEmpty(tL_businessChatLink.title);
                            j4b j4bVar4 = e71Var.a;
                            TL_account.TL_businessChatLink tL_businessChatLink2 = e71Var.f;
                            if (isEmpty4) {
                                String str4 = tL_businessChatLink2.link;
                                k71[] k71VarArr = k71.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                j4bVar4.l(str4, false);
                            } else {
                                j4bVar4.l(tL_businessChatLink2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(e71Var.f.message);
                            TL_account.TL_businessChatLink tL_businessChatLink3 = e71Var.f;
                            c57.i(tL_businessChatLink3.entities, tL_businessChatLink3.message, spannableStringBuilder4, -1);
                            CharSequence m = o24.m(spannableStringBuilder4, y7bVar.getPaint().getFontMetricsInt(), false, null, 0);
                            hh7.O5(m, e71Var.f.entities, y7bVar.getPaint().getFontMetricsInt(), false);
                            y7bVar.setText(m);
                            int i15 = e71Var.f.views;
                            if (i15 == 0) {
                                j4bVar3.l(oo6.a0(null, null, 2131747796, new Object[0]), false);
                            } else {
                                j4bVar3.l(oo6.G(i15, "Clicks", new Object[0]), false);
                            }
                            j4bVar3.requestLayout();
                            e71Var.invalidate();
                            break;
                        }
                        break;
                    case q28.S /* 30 */:
                        dod dodVar = (dod) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        dodVar.b.l(charSequence14, false);
                        dodVar.a.setImageResource(i16);
                        dodVar.setDivider(J);
                        hrd.h(fqd.b5, this.S, dodVar);
                        break;
                    case 31:
                        kh5 kh5Var = (kh5) view;
                        if (!TextUtils.equals(kh5Var.getText(), G.m)) {
                            kh5Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            kh5Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        qb9 qb9Var = (qb9) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof TLRPC.User) && (i2 = ((TLRPC.User) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = oo6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof TLRPC.Chat)) {
                                }
                                String str5 = str;
                                boolean z8 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof ege) {
                                }
                                qb9Var.F0 = z8;
                                qb9Var.G0 = r11;
                                qb9Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                qb9Var.t(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                qb9Var.s(G.e, false);
                                qb9Var.P = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str52 = str;
                            boolean z82 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof ege) {
                            }
                            qb9Var.F0 = z82;
                            qb9Var.G0 = r11;
                            qb9Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            qb9Var.t(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            qb9Var.s(G.e, false);
                            qb9Var.P = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof TLRPC.User ? nee.p((TLRPC.User) obj7) : obj7 instanceof TLRPC.Chat ? xg2.K((TLRPC.Chat) obj7, false) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof TLRPC.Chat)) {
                                        TLRPC.Chat chat = (TLRPC.Chat) obj7;
                                        if (chat.participants_count != 0) {
                                            String H = (!xg2.T(chat) || chat.megagroup) ? oo6.H(' ', "Members", chat.participants_count) : oo6.H(' ', "Subscribers", chat.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str = chat.title;
                                    } else if (obj7 instanceof TLRPC.User) {
                                        str = nee.r((TLRPC.User) obj7);
                                    }
                                    String str522 = str;
                                    boolean z822 = G.u;
                                    Object obj822 = G.I;
                                    ege egeVar = obj822 instanceof ege ? (ege) obj822 : null;
                                    qb9Var.F0 = z822;
                                    qb9Var.G0 = egeVar;
                                    qb9Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    qb9Var.t(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    qb9Var.s(G.e, false);
                                    qb9Var.P = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str5222 = str;
                            boolean z8222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof ege) {
                            }
                            qb9Var.F0 = z8222;
                            qb9Var.G0 = egeVar;
                            qb9Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            qb9Var.t(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            qb9Var.s(G.e, false);
                            qb9Var.P = J;
                        }
                        break;
                    case 33:
                        ul3 ul3Var = (ul3) view;
                        Object obj9 = G.H;
                        hh7 hh7Var4 = obj9 instanceof hh7 ? (hh7) obj9 : null;
                        ul3Var.w2 = J;
                        if (hh7Var4 != null) {
                            ul3Var.b0(hh7.E0(hh7Var4.k), hh7Var4, hh7Var4.k.date, false, false);
                            break;
                        } else {
                            ul3Var.b0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((ht4) view).setViewType(G.A);
                        break;
                    case 35:
                    case 36:
                    case 41:
                        zk2 zk2Var = (zk2) view;
                        zk2Var.setPad(G.i);
                        zk2Var.e(G.m, "", G.e, J, zk2Var.a == G.d);
                        zk2Var.a = G.d;
                        zk2Var.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 36 || i4 == 41) {
                            boolean z9 = G.f;
                            CharSequence charSequence16 = G.p;
                            View.OnClickListener onClickListener = G.E;
                            yk2 yk2Var = zk2Var.w;
                            if (yk2Var != null) {
                                ip ipVar3 = (ip) yk2Var.c;
                                ipVar3.a();
                                ipVar3.setText(charSequence16);
                                View view6 = yk2Var.d;
                                view6.animate().cancel();
                                view6.animate().rotation(z9 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(c93.h).start();
                                if (onClickListener != null) {
                                    yk2Var.setOnClickListener(onClickListener);
                                    break;
                                }
                            }
                        }
                        break;
                    case 37:
                        zk2 zk2Var2 = (zk2) view;
                        zk2Var2.setPad(G.i);
                        zk2Var2.setUserOrChat((TLObject) G.H);
                        zk2Var2.c(G.e, zk2Var2.a == G.d);
                        zk2Var2.a = G.d;
                        zk2Var2.setNeedDivider(J);
                        break;
                    case 39:
                    case 40:
                        bnd bndVar = (bnd) view;
                        bndVar.d(G.m.toString(), G.e, J, bndVar.a == G.d);
                        bndVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = bndVar.getCheckBox();
                        int i17 = G.A == 0 ? fqd.G6 : fqd.l7;
                        int i18 = fqd.H6;
                        int i19 = fqd.X5;
                        checkBox.d(i17, i18, i19, i19);
                        bndVar.a = G.d;
                        bndVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                bndVar.a(new vvd((Object) G, (Object) bndVar, (byte) 20), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = bndVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        mr5 mr5Var2 = (mr5) view;
                        mr5Var2.c(G.p, mr5Var2.a == G.d);
                        mr5Var2.a = G.d;
                        break;
                    case 43:
                        wod wodVar = (wod) view;
                        wodVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                wodVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                wodVar.b(charSequence17, J);
                            }
                        }
                        wodVar.setIcon(G.k);
                        break;
                    case 44:
                        ((wi9) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                yae I = zae.I(i4);
                if (I != null) {
                    I.b(qo9Var.a, G, J, this, pn9Var instanceof qce ? (qce) pn9Var : null);
                }
            }
            ege egeVar2 = G.G;
            if (egeVar2 != null) {
                egeVar2.a(view);
            }
        }
    }

    @Override // un9
    public qo9 x(ViewGroup viewGroup, int i) {
        View vo9Var;
        View mr5Var;
        View mr5Var2;
        cnd cndVar;
        View view;
        int i2;
        boolean z = this.n;
        int i3 = z ? fqd.b5 : fqd.X5;
        pn9 pn9Var = this.d;
        bqd bqdVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            byte b = 21;
            int i4 = 8;
            switch (i) {
                case -5:
                    vo9Var = new vo9(context);
                    vo9Var.setTag(-33024);
                    mr5Var = vo9Var;
                    break;
                case -4:
                case -1:
                    vo9Var = new l69(context, (byte) 20);
                    if (i == -4) {
                        vo9Var.setTag(-33024);
                    }
                    mr5Var = vo9Var;
                    break;
                case -3:
                    gce gceVar = new gce(context);
                    gceVar.a = 0;
                    mr5Var = gceVar;
                    break;
                case -2:
                    mr5Var = new l69(context, b);
                    break;
                case 0:
                    if (!z) {
                        mr5Var = new mr5(context, bqdVar);
                        break;
                    } else {
                        mr5Var = new mr5(this.e, fqd.F6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    mr5Var2 = new mr5(this.e, fqd.A6, 17, 15, false, this.x);
                    mr5Var = mr5Var2;
                    break;
                case 2:
                    mr5Var = new g0e(context, bqdVar);
                    break;
                case 3:
                    ymd ymdVar = new ymd(context, bqdVar);
                    ymdVar.setCompactLayout(this.s);
                    mr5Var = ymdVar;
                    break;
                case 4:
                case 9:
                    cnd cndVar2 = new cnd(context, bqdVar);
                    if (i == 9) {
                        cndVar2.setDrawCheckRipple(true);
                        cndVar = cndVar2;
                        cndVar.d(fqd.a6, fqd.I6, fqd.J6, fqd.K6, fqd.L6);
                        cndVar.setTypeface(an.o());
                        cndVar.setHeight(56);
                    } else {
                        cndVar = cndVar2;
                    }
                    mr5Var = cndVar;
                    break;
                case 5:
                case 6:
                    mr5Var = new b48(21, 60, this.x, this.e, i == 6);
                    break;
                case 7:
                case 8:
                default:
                    mr5Var = new ond(context, bqdVar);
                    break;
                case 10:
                    im3 im3Var = new im3(context);
                    im3Var.f = 23;
                    TextView textView = new TextView(context);
                    im3Var.b = textView;
                    hrd.X(textView, fqd.A6, null);
                    g09.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((oo6.a0 ? 5 : 3) | 16);
                    boolean z2 = oo6.a0;
                    im3Var.addView(textView, hyg.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    im3Var.c = textView2;
                    hrd.X(textView2, fqd.C6, null);
                    g09.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((oo6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    im3Var.addView(textView2, hyg.d(-2, -1.0f, (oo6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    im3Var.d = radioButton;
                    radioButton.setSize(an.M(20.0f));
                    hrd.O(radioButton, fqd.a7, fqd.b7, null);
                    im3Var.addView(radioButton, hyg.d(22, 22.0f, (oo6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    im3Var.b();
                    im3Var.setHorizontalPadding(21);
                    mr5Var = im3Var;
                    break;
                case 11:
                case 12:
                    xde xdeVar = new xde(context, 6, i != 12 ? 0 : 3, false);
                    xdeVar.setSelfAsSavedMessages(true);
                    mr5Var = xdeVar;
                    break;
                case 13:
                    mr5Var2 = new xde(6, 0, null, this.e, false, true);
                    mr5Var = mr5Var2;
                    break;
                case 14:
                    mr5Var = new f5b(context, bqdVar);
                    break;
                case 15:
                    mr5Var = new h5b(context, bqdVar);
                    break;
                case 16:
                    mr5Var = new lh9(bqdVar, context, this.Q != null);
                    break;
                case 17:
                    mr5Var = new kh9(context, bqdVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.I == null) {
                        this.I = new fi0((bqd) null);
                    }
                    view = new ekb(this.e, this.f, i - 18, this.I, this.h);
                    mr5Var = view;
                    break;
                case 24:
                    mr5Var = new gm1(context, bqdVar);
                    break;
                case 25:
                    mr5Var = new hm1(context, bqdVar);
                    break;
                case 26:
                    mr5 mr5Var3 = new mr5(this.e, fqd.A6, 23, 20, 0, false, false, this.x);
                    mr5Var3.setTextSize(20.0f);
                    mr5Var = mr5Var3;
                    break;
                case 27:
                    psb psbVar = new psb(context, bqdVar);
                    psbVar.d(false, false);
                    mr5Var = psbVar;
                    break;
                case 28:
                    vo9Var = new ice(context);
                    vo9Var.setTag(-33024);
                    mr5Var = vo9Var;
                    break;
                case 29:
                    mr5Var = new e71(context, bqdVar);
                    break;
                case q28.S /* 30 */:
                    mr5Var = new dod(context, bqdVar);
                    break;
                case 31:
                    if (pn9Var != null && pn9Var.h1()) {
                        kh5 kh5Var = new kh5(28, bqdVar, context);
                        kh5Var.setNoBackground(true);
                        mr5Var = kh5Var;
                        break;
                    } else {
                        mr5Var = new kh5(context, bqdVar);
                        break;
                    }
                case 32:
                    mr5Var = new qb9(context, null);
                    break;
                case 33:
                    mr5Var = new ul3(context, true);
                    break;
                case 34:
                    ht4 ht4Var = new ht4(context, bqdVar);
                    ht4Var.setIsSingleCell(true);
                    mr5Var = ht4Var;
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
                        zk2 zk2Var = new zk2(i2, 21, this.x, this.e, true);
                        zk2Var.getCheckBoxRound().b(fqd.P6, fqd.a7, fqd.e7);
                        view = zk2Var;
                        mr5Var = view;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    zk2 zk2Var2 = new zk2(i2, 21, this.x, this.e, true);
                    zk2Var2.getCheckBoxRound().b(fqd.P6, fqd.a7, fqd.e7);
                    view = zk2Var2;
                    mr5Var = view;
                case 38:
                    mr5Var = new tp2(context, bqdVar);
                    break;
                case 39:
                case 40:
                    mr5Var = new bnd(context);
                    break;
                case 42:
                    mr5Var = new mr5(this.e, fqd.F6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    mr5Var = new wod(0, bqdVar, context);
                    break;
                case 44:
                    mr5Var = new wi9(context, false);
                    break;
            }
        } else {
            yae I = zae.I(i);
            mr5Var = I != null ? I.d(context, pn9Var, this.f, bqdVar) : new View(context);
        }
        if (N(i)) {
            hrd.h(i3, this.S, mr5Var);
        }
        return new zm9(mr5Var);
    }

    @Override // un9
    public void y(qo9 qo9Var) {
        R(qo9Var, this.R);
        P(qo9Var);
    }
}
