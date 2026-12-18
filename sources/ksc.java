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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class ksc extends oa {
    public hh0 I;
    public hsc M;
    public hsc N;
    public int O;
    public boolean P;
    public rvc Q;
    public boolean R;
    public final bn9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public rvc w;
    public final f6c x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList H = new ArrayList();
    public boolean J = false;
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final ae S = new ae(this, 5);

    public ksc(bn9 bn9Var, Context context, int i, int i2, boolean z, rvc rvcVar, f6c f6cVar) {
        this.d = bn9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = rvcVar;
        this.x = f6cVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        yqc I = zqc.I(i);
        return I != null && I.g();
    }

    @Override // an9
    public boolean D(co9 co9Var) {
        int i = co9Var.f;
        zqc G = G(co9Var.b());
        if (i >= 10000) {
            yqc I = zqc.I(i);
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
                hsc hscVar = (hsc) arrayList.get(i);
                this.Q.a(Integer.valueOf(i), new ArrayList(this.H.subList(hscVar.a, hscVar.b + 1)));
                this.P = false;
            }
        }
    }

    public final zqc G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.H;
        if (i < arrayList.size()) {
            return (zqc) arrayList.get(i);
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
            hsc hscVar = (hsc) arrayList.get(i2);
            if (i >= hscVar.a && i <= hscVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return j6c.u0(i, this.x);
    }

    public final boolean J(int i) {
        zqc G = G(i);
        zqc G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        hsc hscVar = this.N;
        if (hscVar != null) {
            hscVar.b = Math.max(0, this.H.size() - 1);
        }
    }

    public final int M() {
        hsc hscVar = new hsc();
        this.N = hscVar;
        hscVar.a = this.H.size();
        hsc hscVar2 = this.N;
        hscVar2.b = -1;
        this.L.add(hscVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        bn9 bn9Var = this.d;
        if (bn9Var != null && bn9Var.g1() && bn9Var.getSectionsDrawBackground()) {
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
            case v18.S /* 30 */:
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
        bn9 bn9Var = this.d;
        if (bn9Var == null || !bn9Var.g0()) {
            Q(z);
        } else {
            bn9Var.post(new lb8((byte) 21, (Object) this, z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof c6c) {
            ((c6c) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = m7c.b;
            if (N(co9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? j6c.b5 : j6c.X5));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        bn9 bn9Var = this.d;
        if (bn9Var == null || !bn9Var.g0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.H;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.M = null;
            this.K.clear();
            this.L.clear();
            rvc rvcVar = this.w;
            if (rvcVar != null) {
                rvcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(co9 co9Var, boolean z) {
        if (co9Var != null) {
            View view = co9Var.a;
            int i = co9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((wg9) view).setReorder(z);
            } else {
                yqc I = zqc.I(i);
                if (I != null) {
                    I.a(this.d, view, G(co9Var.b()));
                }
            }
        }
    }

    public final void S() {
        bn9 bn9Var = this.d;
        if (bn9Var != null) {
            ArrayList arrayList = bn9Var.O2;
            if (arrayList == null) {
                bn9Var.O2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.K;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                hsc hscVar = (hsc) obj;
                bn9Var.O2.add(Long.valueOf(cm.x2(hscVar.a, hscVar.b)));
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
        rvc rvcVar = this.w;
        if (rvcVar != null) {
            rvcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        hsc hscVar = this.M;
        if (hscVar != null) {
            hscVar.b = Math.max(0, (this.H.size() + (this.J ? 1 : 0)) - 1);
            hsc hscVar2 = this.M;
            if (hscVar2.a == hscVar2.b) {
                this.K.remove(hscVar2);
            }
            this.M = null;
        }
    }

    public final void V() {
        hsc hscVar = new hsc();
        this.M = hscVar;
        hscVar.a = this.H.size() + (this.J ? 1 : 0);
        hsc hscVar2 = this.M;
        hscVar2.b = -1;
        this.K.add(hscVar2);
    }

    @Override // gn9
    public final int b() {
        return this.H.size();
    }

    @Override // gn9
    public final int d(int i) {
        zqc G = G(i);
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
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(co9 co9Var, int i) {
        String str;
        r3c r3cVar;
        ImageReceiver imageReceiver;
        long j;
        qy5 qy5Var;
        String str2;
        zqc zqcVar;
        long j2;
        boolean z;
        char c;
        long j3;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        bn9 bn9Var = this.d;
        f6c f6cVar = this.x;
        zqc G = G(i);
        zqc G2 = G(i + 1);
        zqc G3 = G(i - 1);
        if (G != null) {
            int i4 = co9Var.f;
            View view = co9Var.a;
            boolean J = J(i);
            P(co9Var);
            if (i4 < 10000) {
                long j4 = 0;
                byte b = 2;
                str = "";
                switch (i4) {
                    case -5:
                        ho9 ho9Var = (ho9) view;
                        if (ho9Var.getChildCount() != (G.c == null ? 0 : 1) || ho9Var.getChildAt(0) != G.c) {
                            ho9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                cm.E2(view2);
                                ho9Var.addView(G.c, zdf.c(-1.0f, -1));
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
                                cm.E2(view3);
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? zdf.c(G.A, -1) : zdf.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        gsc gscVar = (gsc) view;
                        gscVar.setMinusHeight(G.A);
                        gscVar.setMinusPadding(dfe.a(G.z, 1));
                        if (gscVar.getChildCount() != (G.c == null ? 0 : 1) || gscVar.getChildAt(0) != G.c) {
                            gscVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                cm.E2(view4);
                                gscVar.addView(G.c, zdf.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        qq5 qq5Var = (qq5) view;
                        qq5Var.setText(G.m);
                        qq5Var.b(G.g);
                        break;
                    case 2:
                        jgc jgcVar = (jgc) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                jgcVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            jgcVar.getClass();
                            l47.d0(ztc.w0).f2(jgcVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            jgcVar.setEmojiStatic(i5);
                        } else {
                            jgcVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            jgcVar.a(charSequence3, G.p);
                            break;
                        } else {
                            jgcVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        b3c b3cVar = (b3c) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            b3cVar.y = b3cVar.getDefaultImageLeft();
                            b3cVar.s = b3cVar.c(false);
                            t3b t3bVar = b3cVar.a;
                            t3bVar.l(charSequence4, false);
                            t3bVar.i(null);
                            ko koVar = b3cVar.c;
                            b3cVar.V = null;
                            koVar.c(null, false, true);
                            b3cVar.h.setVisibility(8);
                            koVar.setVisibility(8);
                            b3cVar.d.setVisibility(8);
                            ei9 ei9Var = b3cVar.e;
                            ei9Var.setVisibility(8);
                            ei9Var.setPadding(0, cm.M(7.0f), 0, 0);
                            b3cVar.r = J;
                            b3cVar.setWillNotDraw(!J);
                            Switch r0 = b3cVar.f;
                            if (r0 != null) {
                                r0.setVisibility(8);
                            }
                            b3cVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            b3cVar.y = b3cVar.getDefaultImageLeft();
                            b3cVar.s = b3cVar.c(false);
                            t3b t3bVar2 = b3cVar.a;
                            t3bVar2.l(charSequence5, false);
                            t3bVar2.i(null);
                            ko koVar2 = b3cVar.c;
                            b3cVar.V = null;
                            koVar2.c(null, false, true);
                            b3cVar.h.setVisibility(8);
                            koVar2.setVisibility(8);
                            b3cVar.d.setVisibility(8);
                            ei9 ei9Var2 = b3cVar.e;
                            ei9Var2.setVisibility(8);
                            ei9Var2.setPadding(0, cm.M(7.0f), 0, 0);
                            b3cVar.r = J;
                            b3cVar.setWillNotDraw(!J);
                            Switch r02 = b3cVar.f;
                            if (r02 != null) {
                                r02.setVisibility(8);
                            }
                            b3cVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    b3cVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        b3cVar.k(charSequence6, J);
                                    } else {
                                        b3cVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                b3cVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    b3cVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    b3cVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = j6c.k6;
                            b3cVar.g(i9, i9);
                        } else if (G.s) {
                            b3cVar.g(j6c.k7, j6c.j7);
                        } else {
                            b3cVar.g(j6c.g6, j6c.A6);
                        }
                        b3cVar.h(45, G.u, true);
                        b3cVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        f3c f3cVar = (f3c) view;
                        if (f3cVar.b == G.d) {
                            f3cVar.setChecked(G.e);
                        }
                        f3cVar.e(null, G.g);
                        f3cVar.f(G.m, G.e, J);
                        f3cVar.b = G.d;
                        if (i4 == 9) {
                            m7c.h(G.e ? j6c.Z5 : j6c.Y5, null, view);
                            break;
                        }
                        break;
                    case 5:
                        g38 g38Var = (g38) view;
                        CharSequence charSequence9 = G.n;
                        g38Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((g38) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            r3c r3cVar2 = (r3c) view;
                            if (TextUtils.isEmpty(G.m)) {
                                r3cVar2.setFixedSize(i4 == 8 ? v18.w3 : 12);
                                r3cVar2.setText("");
                            } else {
                                r3cVar2.setFixedSize(0);
                                r3cVar2.setText(G.m);
                            }
                            if (G.r) {
                                r3cVar2.setTextGravity(17);
                                r3cVar2.getTextView().setWidth(Math.min(pr5.a(r3cVar2.getText(), r3cVar2.getTextView().getPaint()), cm.q.x - cm.M(60.0f)));
                                r3cVar2.getTextView().setPadding(0, cm.M(17.0f), 0, cm.M(17.0f));
                                r3cVar = r3cVar2;
                            } else {
                                r3cVar2.setTextGravity(8388611);
                                r3cVar2.getTextView().setMinWidth(0);
                                r3cVar2.getTextView().setMaxWidth(cm.q.x);
                                r3cVar2.getTextView().setPadding(0, cm.M(10.0f), 0, cm.M(17.0f));
                                r3cVar = r3cVar2;
                            }
                        } else if (i4 == 38) {
                            ap2 ap2Var = (ap2) view;
                            CharSequence charSequence10 = G.p;
                            boolean z2 = G.f;
                            ap2Var.a.setText(charSequence10);
                            View view5 = ap2Var.b;
                            view5.animate().cancel();
                            view5.animate().rotation(z2 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(i83.h).start();
                            if (G.r) {
                                ap2Var.setColor(j6c.k6);
                                r3cVar = ap2Var;
                            } else if (G.s) {
                                ap2Var.setColor(j6c.j7);
                                r3cVar = ap2Var;
                            } else {
                                ap2Var.setColor(j6c.A6);
                                r3cVar = ap2Var;
                            }
                        } else {
                            r3cVar = null;
                        }
                        boolean z3 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z4 = (G2 == null || K(G2.a)) ? false : true;
                        if (!bn9Var.g1()) {
                            Drawable V0 = j6c.V0(this.e, z3 ? z4 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z4 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, j6c.u0(j6c.V6, f6cVar));
                            if (!this.n) {
                                r3cVar.setBackground(V0);
                                break;
                            } else {
                                int i10 = j6c.c5;
                                r3cVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == j6c.u0(i10, f6cVar) ? new jsc(i10, f6cVar) : new ColorDrawable(I(i10)), V0}));
                                break;
                            }
                        } else {
                            r3cVar.setBackground(null);
                            break;
                        }
                        break;
                    case 10:
                        ml3 ml3Var = (ml3) view;
                        int i11 = ml3Var.a;
                        TextView textView = ml3Var.b;
                        TextView textView2 = ml3Var.c;
                        RadioButton radioButton = ml3Var.d;
                        if (i11 == G.d) {
                            radioButton.a(G.e, true);
                            ml3Var.a(G.g, true);
                        } else {
                            ml3Var.a(G.g, false);
                        }
                        boolean isEmpty3 = TextUtils.isEmpty(G.o);
                        CharSequence charSequence11 = G.m;
                        if (isEmpty3) {
                            boolean z5 = G.e;
                            textView2.setVisibility(8);
                            textView.setText(charSequence11);
                            radioButton.a(z5, false);
                            ml3Var.e = J;
                            ml3Var.b();
                            ml3Var.setWillNotDraw(!J);
                        } else {
                            CharSequence charSequence12 = G.o;
                            boolean z6 = G.e;
                            textView2.setVisibility(0);
                            textView2.setText(charSequence12);
                            textView.setText(charSequence11);
                            radioButton.a(z6, false);
                            ml3Var.e = J;
                            ml3Var.b();
                            ml3Var.setWillNotDraw(!J);
                        }
                        ml3Var.a = G.d;
                        break;
                    case 11:
                    case 12:
                        wtc wtcVar = (wtc) view;
                        wtcVar.g(i3, G, J);
                        if (i4 == 12) {
                            wtcVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        wtc wtcVar2 = (wtc) view;
                        wtcVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        wtcVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        wtcVar2.setAddButtonVisible(!G.e);
                        wtcVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        o4b o4bVar = (o4b) view;
                        o4bVar.b(G.A, null, G.q);
                        o4bVar.setMinAllowedIndex((int) G.C);
                        o4bVar.setCallback(new t6c((Object) G, (byte) 10));
                        break;
                    case 15:
                        q4b q4bVar = (q4b) view;
                        q4bVar.d(G.A, (p4b) G.H, G.D);
                        q4bVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        wg9 wg9Var = (wg9) view;
                        wg9Var.d.a(G.e, false);
                        wg9Var.setReorder(this.R);
                        Object obj3 = G.H;
                        if (obj3 instanceof ah9) {
                            wg9Var.a((ah9) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        vg9 vg9Var = (vg9) view;
                        vg9Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof ah9) {
                            ah9 ah9Var = (ah9) obj4;
                            ld0 ld0Var = vg9Var.a;
                            int[] iArr = vg9Var.r;
                            TextView textView3 = vg9Var.d;
                            ImageReceiver imageReceiver2 = vg9Var.b;
                            int i12 = ztc.w0;
                            vg9Var.c.setText(ep7.s1(i12).A1(ztc.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            ug7 ug7Var = ah9Var.e;
                            if (ug7Var != null) {
                                spannableStringBuilder.append(m14.m(ug7Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (ah9Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = cm.q.x - cm.M(80.0f);
                                int a = ah9Var.a() - 1;
                                int i13 = s0.d;
                                SpannableString spannableString = new SpannableString("+");
                                s0 s0Var = new s0(a);
                                iArr[0] = (int) (s0Var.c.c + cm.M(10.0f));
                                spannableString.setSpan(s0Var, 0, spannableString.length(), 33);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, textView3.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
                                if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                                    spannableStringBuilder2.append((CharSequence) "  ");
                                }
                                spannableStringBuilder2.append((CharSequence) spannableString);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            textView3.setText(spannableStringBuilder);
                            TLRPC.MessageMedia n1 = ug7.n1(ah9Var.e);
                            if (n1 != null) {
                                TLRPC.Photo photo = n1.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = kj4.x(photo.sizes, cm.M(36.0f), true, null, true);
                                    qy5 f = qy5.f(x, n1.photo);
                                    ug7 ug7Var2 = ah9Var.e;
                                    imageReceiver2.b0(f, "36_36", ug7Var2.I1, x == null ? 0L : x.size, null, ug7Var2, 0);
                                    imageReceiver2.p0(cm.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = n1.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize x2 = kj4.x(document2.thumbs, cm.M(36.0f), true, null, true);
                                        TLRPC.Document document3 = n1.document;
                                        if (x2 == null) {
                                            qy5 b2 = qy5.b(document3);
                                            j = n1.document.size;
                                            str2 = "g";
                                            qy5Var = b2;
                                        } else {
                                            qy5 f2 = qy5.f(x2, document3);
                                            j = x2.size;
                                            qy5Var = f2;
                                            str2 = "36_36";
                                        }
                                        long j5 = j;
                                        ug7 ug7Var3 = ah9Var.e;
                                        imageReceiver3.b0(qy5Var, str2, ug7Var3.I1, j5, null, ug7Var3, 0);
                                        imageReceiver3.p0(cm.M(6.0f));
                                    }
                                }
                                vg9Var.s = J;
                                vg9Var.invalidate();
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            ld0Var.q(ztc.h(i12).f());
                            imageReceiver.T(ztc.h(i12).f(), ld0Var, null);
                            imageReceiver.p0(cm.M(56.0f));
                            vg9Var.s = J;
                            vg9Var.invalidate();
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        mjb mjbVar = (mjb) view;
                        int i14 = G.A;
                        ajb ajbVar = (ajb) G.H;
                        ar1 ar1Var = new ar1(this, G, b);
                        mjbVar.y = i14;
                        mjbVar.H = ar1Var;
                        mjbVar.e(ajbVar, false);
                        break;
                    case 24:
                        ((pl1) view).set((ol1) G.H);
                        break;
                    case 25:
                        ql1 ql1Var = (ql1) view;
                        TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction = (TL_stats.BroadcastRevenueTransaction) G.H;
                        bn bnVar = ql1Var.b;
                        f6c f6cVar2 = ql1Var.a;
                        TextView textView4 = ql1Var.c;
                        TextView textView5 = ql1Var.d;
                        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal) {
                            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
                            textView4.setText(on6.M0(2131748030, null));
                            if (tL_broadcastRevenueTransactionWithdrawal.pending) {
                                textView5.setText(on6.M0(2131748033, null));
                                z = false;
                                zqcVar = G;
                            } else {
                                z = tL_broadcastRevenueTransactionWithdrawal.failed;
                                zqcVar = G;
                                textView5.setText(on6.Q(tL_broadcastRevenueTransactionWithdrawal.date).concat(z ? " — ".concat(on6.M0(2131748034, null)) : ""));
                            }
                            j2 = tL_broadcastRevenueTransactionWithdrawal.amount;
                            c = 65535;
                        } else {
                            zqcVar = G;
                            if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds)) {
                                if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                                    textView4.setText(on6.M0(2131748031, null));
                                    textView5.setText(on6.Q(r4.from_date));
                                    j2 = ((TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction).amount;
                                }
                                G = zqcVar;
                                break;
                            } else {
                                textView4.setText(on6.M0(2131748032, null));
                                textView5.setText(on6.Q(r4.from_date) + " - " + on6.Q(r4.to_date));
                                j2 = ((TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction).amount;
                            }
                            z = false;
                            c = 1;
                        }
                        m7c.X(textView5, z ? j6c.j7 : j6c.s6, f6cVar2);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) (c < 0 ? "-" : "+"));
                        spannableStringBuilder3.append((CharSequence) "TON ");
                        spannableStringBuilder3.append((CharSequence) ql1Var.e.format(Math.abs(j2) / 1.0E9d));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder3, ".");
                        if (indexOf >= 0) {
                            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.15f), 0, indexOf + 1, 33);
                        }
                        bnVar.setText(rl1.L(spannableStringBuilder3, bnVar.getPaint(), 1.1f, cm.M(0.33f), false));
                        m7c.X(bnVar, c < 0 ? j6c.k7 : j6c.f8, f6cVar2);
                        ql1Var.f = J;
                        ql1Var.setWillNotDraw(!J);
                        G = zqcVar;
                    case 27:
                        trb trbVar = (trb) view;
                        long j6 = trbVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof TLRPC.User)) {
                            if (obj5 instanceof TLRPC.Chat) {
                                j3 = -((TLRPC.Chat) obj5).id;
                            }
                            boolean z7 = j6 != j4;
                            trbVar.d(false, true);
                            trbVar.set(G.H);
                            trbVar.f.setVisibility(8);
                            trbVar.h.setVisibility(0);
                            trbVar.c(G.e, z7);
                            trbVar.setDivider(J);
                            break;
                        } else {
                            j3 = ((TLRPC.User) obj5).id;
                        }
                        j4 = j3;
                        if (j6 != j4) {
                        }
                        trbVar.d(false, true);
                        trbVar.set(G.H);
                        trbVar.f.setVisibility(8);
                        trbVar.h.setVisibility(0);
                        trbVar.c(G.e, z7);
                        trbVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            m7c.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            m7c.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((isc) view).setHeight(G.A);
                        break;
                    case 29:
                        l61 l61Var = (l61) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof m61) {
                            t3b t3bVar3 = l61Var.c;
                            h7b h7bVar = l61Var.b;
                            l61Var.e = J;
                            TL_account.TL_businessChatLink tL_businessChatLink = ((m61) obj6).a;
                            l61Var.f = tL_businessChatLink;
                            boolean isEmpty4 = TextUtils.isEmpty(tL_businessChatLink.title);
                            t3b t3bVar4 = l61Var.a;
                            TL_account.TL_businessChatLink tL_businessChatLink2 = l61Var.f;
                            if (isEmpty4) {
                                String str4 = tL_businessChatLink2.link;
                                r61[] r61VarArr = r61.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                t3bVar4.l(str4, false);
                            } else {
                                t3bVar4.l(tL_businessChatLink2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(l61Var.f.message);
                            TL_account.TL_businessChatLink tL_businessChatLink3 = l61Var.f;
                            l47.h(tL_businessChatLink3.entities, tL_businessChatLink3.message, spannableStringBuilder4, -1);
                            CharSequence m = m14.m(spannableStringBuilder4, h7bVar.getPaint().getFontMetricsInt(), false, null, 0);
                            ug7.H5(m, l61Var.f.entities, h7bVar.getPaint().getFontMetricsInt(), false);
                            h7bVar.setText(m);
                            int i15 = l61Var.f.views;
                            if (i15 == 0) {
                                t3bVar3.l(on6.a0(null, null, 2131747837, new Object[0]), false);
                            } else {
                                t3bVar3.l(on6.G(i15, "Clicks", new Object[0]), false);
                            }
                            t3bVar3.requestLayout();
                            l61Var.invalidate();
                            break;
                        }
                        break;
                    case v18.S /* 30 */:
                        g4c g4cVar = (g4c) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        g4cVar.b.l(charSequence14, false);
                        g4cVar.a.setImageResource(i16);
                        g4cVar.setDivider(J);
                        m7c.h(j6c.b5, this.S, g4cVar);
                        break;
                    case 31:
                        og5 og5Var = (og5) view;
                        if (!TextUtils.equals(og5Var.getText(), G.m)) {
                            og5Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            og5Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        cb9 cb9Var = (cb9) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof TLRPC.User) && (i2 = ((TLRPC.User) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = on6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof TLRPC.Chat)) {
                                }
                                String str5 = str;
                                boolean z8 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof yvc) {
                                }
                                cb9Var.F0 = z8;
                                cb9Var.G0 = r11;
                                cb9Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                cb9Var.x(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                cb9Var.w(G.e, false);
                                cb9Var.P = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str52 = str;
                            boolean z82 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof yvc) {
                            }
                            cb9Var.F0 = z82;
                            cb9Var.G0 = r11;
                            cb9Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            cb9Var.x(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            cb9Var.w(G.e, false);
                            cb9Var.P = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof TLRPC.User ? muc.p((TLRPC.User) obj7) : obj7 instanceof TLRPC.Chat ? dg2.K((TLRPC.Chat) obj7, false) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof TLRPC.Chat)) {
                                        TLRPC.Chat chat = (TLRPC.Chat) obj7;
                                        if (chat.participants_count != 0) {
                                            String H = (!dg2.T(chat) || chat.megagroup) ? on6.H(' ', "Members", chat.participants_count) : on6.H(' ', "Subscribers", chat.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str = chat.title;
                                    } else if (obj7 instanceof TLRPC.User) {
                                        str = muc.r((TLRPC.User) obj7);
                                    }
                                    String str522 = str;
                                    boolean z822 = G.u;
                                    Object obj822 = G.I;
                                    yvc yvcVar = obj822 instanceof yvc ? (yvc) obj822 : null;
                                    cb9Var.F0 = z822;
                                    cb9Var.G0 = yvcVar;
                                    cb9Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    cb9Var.x(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    cb9Var.w(G.e, false);
                                    cb9Var.P = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str5222 = str;
                            boolean z8222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof yvc) {
                            }
                            cb9Var.F0 = z8222;
                            cb9Var.G0 = yvcVar;
                            cb9Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            cb9Var.x(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            cb9Var.w(G.e, false);
                            cb9Var.P = J;
                        }
                        break;
                    case 33:
                        yk3 yk3Var = (yk3) view;
                        Object obj9 = G.H;
                        ug7 ug7Var4 = obj9 instanceof ug7 ? (ug7) obj9 : null;
                        yk3Var.v2 = J;
                        if (ug7Var4 != null) {
                            yk3Var.c0(ug7.B0(ug7Var4.k), ug7Var4, ug7Var4.k.date, false, false);
                            break;
                        } else {
                            yk3Var.c0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((js4) view).setViewType(G.A);
                        break;
                    case 35:
                    case 36:
                    case 41:
                        gk2 gk2Var = (gk2) view;
                        gk2Var.setPad(G.i);
                        gk2Var.e(G.m, "", G.e, J, gk2Var.a == G.d);
                        gk2Var.a = G.d;
                        gk2Var.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 36 || i4 == 41) {
                            boolean z9 = G.f;
                            CharSequence charSequence16 = G.p;
                            View.OnClickListener onClickListener = G.E;
                            fk2 fk2Var = gk2Var.w;
                            if (fk2Var != null) {
                                ko koVar3 = (ko) fk2Var.c;
                                koVar3.a();
                                koVar3.setText(charSequence16);
                                View view6 = fk2Var.d;
                                view6.animate().cancel();
                                view6.animate().rotation(z9 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(i83.h).start();
                                if (onClickListener != null) {
                                    fk2Var.setOnClickListener(onClickListener);
                                    break;
                                }
                            }
                        }
                        break;
                    case 37:
                        gk2 gk2Var2 = (gk2) view;
                        gk2Var2.setPad(G.i);
                        gk2Var2.setUserOrChat((TLObject) G.H);
                        gk2Var2.c(G.e, gk2Var2.a == G.d);
                        gk2Var2.a = G.d;
                        gk2Var2.setNeedDivider(J);
                        break;
                    case 39:
                    case 40:
                        e3c e3cVar = (e3c) view;
                        e3cVar.d(G.m.toString(), G.e, J, e3cVar.a == G.d);
                        e3cVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = e3cVar.getCheckBox();
                        int i17 = G.A == 0 ? j6c.G6 : j6c.l7;
                        int i18 = j6c.H6;
                        int i19 = j6c.X5;
                        checkBox.d(i17, i18, i19, i19);
                        e3cVar.a = G.d;
                        e3cVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                e3cVar.a(new nic((Object) G, (Object) e3cVar, (byte) 15), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = e3cVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        qq5 qq5Var2 = (qq5) view;
                        qq5Var2.c(G.p, qq5Var2.a == G.d);
                        qq5Var2.a = G.d;
                        break;
                    case 43:
                        z4c z4cVar = (z4c) view;
                        z4cVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                z4cVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                z4cVar.b(charSequence17, J);
                            }
                        }
                        z4cVar.setIcon(G.k);
                        break;
                    case 44:
                        ((hi9) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                yqc I = zqc.I(i4);
                if (I != null) {
                    I.b(co9Var.a, G, J, this, bn9Var instanceof qsc ? (qsc) bn9Var : null);
                }
            }
            yvc yvcVar2 = G.G;
            if (yvcVar2 != null) {
                yvcVar2.a(view);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gn9
    public co9 x(ViewGroup viewGroup, int i) {
        View ho9Var;
        View qq5Var;
        View qq5Var2;
        View g38Var;
        int i2;
        qq5 qq5Var3;
        boolean z = this.n;
        int i3 = z ? j6c.b5 : j6c.X5;
        bn9 bn9Var = this.d;
        f6c f6cVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            int i4 = 8;
            switch (i) {
                case -5:
                    ho9Var = new ho9(context);
                    ho9Var.setTag(-33024);
                    qq5Var = ho9Var;
                    break;
                case -4:
                case -1:
                    ho9Var = new d79(context, (byte) 19);
                    if (i == -4) {
                        ho9Var.setTag(-33024);
                    }
                    qq5Var = ho9Var;
                    break;
                case -3:
                    gsc gscVar = new gsc(context);
                    gscVar.a = 0;
                    qq5Var = gscVar;
                    break;
                case -2:
                    qq5Var = new d79(context, (byte) 20);
                    break;
                case 0:
                    if (!z) {
                        qq5Var = new qq5(context, f6cVar);
                        break;
                    } else {
                        qq5Var = new qq5(this.e, j6c.F6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    qq5Var2 = new qq5(this.e, j6c.A6, 17, 15, false, this.x);
                    qq5Var = qq5Var2;
                    break;
                case 2:
                    qq5Var = new jgc(context, f6cVar);
                    break;
                case 3:
                    b3c b3cVar = new b3c(context, f6cVar);
                    b3cVar.setCompactLayout(this.s);
                    qq5Var = b3cVar;
                    break;
                case 4:
                case 9:
                    f3c f3cVar = new f3c(context, f6cVar);
                    if (i == 9) {
                        f3cVar.setDrawCheckRipple(true);
                        f3cVar.d(j6c.a6, j6c.I6, j6c.J6, j6c.K6, j6c.L6);
                        f3cVar.setTypeface(cm.o());
                        f3cVar.setHeight(56);
                    }
                    qq5Var = f3cVar;
                    break;
                case 5:
                case 6:
                    g38Var = new g38(this.e, 21, 60, i == 6, this.x);
                    qq5Var = g38Var;
                    break;
                case 7:
                case 8:
                default:
                    qq5Var = new r3c(context, f6cVar);
                    break;
                case 10:
                    ml3 ml3Var = new ml3(context);
                    ml3Var.f = 23;
                    TextView textView = new TextView(context);
                    ml3Var.b = textView;
                    m7c.X(textView, j6c.A6, null);
                    wz8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((on6.a0 ? 5 : 3) | 16);
                    boolean z2 = on6.a0;
                    ml3Var.addView(textView, zdf.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    ml3Var.c = textView2;
                    m7c.X(textView2, j6c.C6, null);
                    wz8.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((on6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    ml3Var.addView(textView2, zdf.d(-2, -1.0f, (on6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    ml3Var.d = radioButton;
                    radioButton.setSize(cm.M(20.0f));
                    m7c.O(radioButton, j6c.a7, j6c.b7, null);
                    ml3Var.addView(radioButton, zdf.d(22, 22.0f, (on6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    ml3Var.b();
                    ml3Var.setHorizontalPadding(21);
                    qq5Var = ml3Var;
                    break;
                case 11:
                case 12:
                    wtc wtcVar = new wtc(context, 6, i != 12 ? 0 : 3, false);
                    wtcVar.setSelfAsSavedMessages(true);
                    qq5Var = wtcVar;
                    break;
                case 13:
                    qq5Var2 = new wtc(6, 0, null, this.e, false, true);
                    qq5Var = qq5Var2;
                    break;
                case 14:
                    qq5Var = new o4b(context, f6cVar);
                    break;
                case 15:
                    qq5Var = new q4b(context, f6cVar);
                    break;
                case 16:
                    qq5Var = new wg9(f6cVar, context, this.Q != null);
                    break;
                case 17:
                    qq5Var = new vg9(context, f6cVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.I == null) {
                        this.I = new hh0((f6c) null);
                    }
                    g38Var = new mjb(this.e, this.f, i - 18, this.I, this.h);
                    qq5Var = g38Var;
                    break;
                case 24:
                    qq5Var = new pl1(context, f6cVar);
                    break;
                case 25:
                    qq5Var = new ql1(context, f6cVar);
                    break;
                case 26:
                    qq5 qq5Var4 = new qq5(this.e, j6c.A6, 23, 20, 0, false, false, this.x);
                    qq5Var4.setTextSize(20.0f);
                    qq5Var3 = qq5Var4;
                    qq5Var = qq5Var3;
                    break;
                case 27:
                    trb trbVar = new trb(context, f6cVar);
                    trbVar.d(false, false);
                    qq5Var = trbVar;
                    break;
                case 28:
                    ho9Var = new isc(context);
                    ho9Var.setTag(-33024);
                    qq5Var = ho9Var;
                    break;
                case 29:
                    qq5Var = new l61(context, f6cVar);
                    break;
                case v18.S /* 30 */:
                    qq5Var = new g4c(context, f6cVar);
                    break;
                case 31:
                    if (bn9Var != null && bn9Var.g1()) {
                        og5 og5Var = new og5(28, f6cVar, context);
                        og5Var.setNoBackground(true);
                        qq5Var = og5Var;
                        break;
                    } else {
                        qq5Var = new og5(context, f6cVar);
                        break;
                    }
                    break;
                case 32:
                    qq5Var = new cb9(context, null);
                    break;
                case 33:
                    qq5Var = new yk3(context, true);
                    break;
                case 34:
                    js4 js4Var = new js4(context, f6cVar);
                    js4Var.setIsSingleCell(true);
                    qq5Var = js4Var;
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
                        gk2 gk2Var = new gk2(this.e, i2, 21, true, this.x);
                        gk2Var.getCheckBoxRound().b(j6c.P6, j6c.a7, j6c.e7);
                        qq5Var3 = gk2Var;
                        qq5Var = qq5Var3;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    gk2 gk2Var2 = new gk2(this.e, i2, 21, true, this.x);
                    gk2Var2.getCheckBoxRound().b(j6c.P6, j6c.a7, j6c.e7);
                    qq5Var3 = gk2Var2;
                    qq5Var = qq5Var3;
                case 38:
                    qq5Var = new ap2(context, f6cVar);
                    break;
                case 39:
                case 40:
                    qq5Var = new e3c(context);
                    break;
                case 42:
                    qq5Var3 = new qq5(this.e, j6c.F6, 21, 15, 0, false, true, this.x);
                    qq5Var = qq5Var3;
                    break;
                case 43:
                    qq5Var = new z4c(0, f6cVar, context);
                    break;
                case 44:
                    qq5Var = new hi9(context, false);
                    break;
            }
        } else {
            yqc I = zqc.I(i);
            qq5Var = I != null ? I.d(context, bn9Var, this.f, f6cVar) : new View(context);
        }
        if (N(i)) {
            m7c.h(i3, this.S, qq5Var);
        }
        return new lm9(qq5Var);
    }

    @Override // gn9
    public void y(co9 co9Var) {
        R(co9Var, this.R);
        P(co9Var);
    }
}
