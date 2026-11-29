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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class ncc extends la {
    public og0 F;
    public kcc J;
    public kcc K;
    public int L;
    public boolean M;
    public kfc N;
    public boolean O;
    public final u99 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public kfc w;
    public final wqb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final ge P = new ge(this, 5);

    public ncc(u99 u99Var, Context context, int i, int i2, boolean z, kfc kfcVar, wqb wqbVar) {
        this.d = u99Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = kfcVar;
        this.x = wqbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        dbc G = ebc.G(i);
        return G != null && G.g();
    }

    @Override // t99
    public boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        ebc G = G(xa9Var.b());
        if (i >= 10000) {
            dbc G2 = ebc.G(i);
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
                kcc kccVar = (kcc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(kccVar.a, kccVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final ebc G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (i < arrayList.size()) {
            return (ebc) arrayList.get(i);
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
            kcc kccVar = (kcc) arrayList.get(i2);
            if (i >= kccVar.a && i <= kccVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return brb.v0(i, this.x);
    }

    public final boolean J(int i) {
        ebc G = G(i);
        ebc G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        kcc kccVar = this.K;
        if (kccVar != null) {
            kccVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        kcc kccVar = new kcc();
        this.K = kccVar;
        kccVar.a = this.E.size();
        kcc kccVar2 = this.K;
        kccVar2.b = -1;
        this.I.add(kccVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        u99 u99Var = this.d;
        if (u99Var != null && u99Var.e1() && u99Var.getSectionsDrawBackground()) {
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
            case op7.S /* 30 */:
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
        u99 u99Var = this.d;
        if (u99Var == null || !u99Var.e0()) {
            Q(z);
        } else {
            u99Var.post(new z58((byte) 24, (Object) this, z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof tqb) {
            ((tqb) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = asb.b;
            if (N(xa9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? brb.h5 : brb.d6));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        u99 u99Var = this.d;
        if (u99Var == null || !u99Var.e0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            kfc kfcVar = this.w;
            if (kfcVar != null) {
                kfcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(xa9 xa9Var, boolean z) {
        if (xa9Var != null) {
            View view = xa9Var.a;
            int i = xa9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((l39) view).setReorder(z);
            } else {
                dbc G = ebc.G(i);
                if (G != null) {
                    G.a(this.d, view, G(xa9Var.b()));
                }
            }
        }
    }

    public final void S() {
        u99 u99Var = this.d;
        if (u99Var != null) {
            ArrayList arrayList = u99Var.L2;
            if (arrayList == null) {
                u99Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                kcc kccVar = (kcc) obj;
                u99Var.L2.add(Long.valueOf(hm.u2(kccVar.a, kccVar.b)));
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
        kfc kfcVar = this.w;
        if (kfcVar != null) {
            kfcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        kcc kccVar = this.J;
        if (kccVar != null) {
            kccVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            kcc kccVar2 = this.J;
            if (kccVar2.a == kccVar2.b) {
                this.H.remove(kccVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        kcc kccVar = new kcc();
        this.J = kccVar;
        kccVar.a = this.E.size() + (this.G ? 1 : 0);
        kcc kccVar2 = this.J;
        kccVar2.b = -1;
        this.H.add(kccVar2);
    }

    @Override // aa9
    public final int b() {
        return this.E.size();
    }

    @Override // aa9
    public final int d(int i) {
        ebc G = G(i);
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
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(xa9 xa9Var, int i) {
        String str;
        job jobVar;
        ImageReceiver imageReceiver;
        long j;
        ep5 ep5Var;
        String str2;
        ebc ebcVar;
        long j2;
        boolean z;
        char c;
        long j3;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        u99 u99Var = this.d;
        wqb wqbVar = this.x;
        ebc G = G(i);
        ebc G2 = G(i + 1);
        ebc G3 = G(i - 1);
        if (G != null) {
            int i4 = xa9Var.f;
            View view = xa9Var.a;
            boolean J = J(i);
            P(xa9Var);
            if (i4 < 10000) {
                long j4 = 0;
                byte b = 2;
                str = "";
                switch (i4) {
                    case -5:
                        cb9 cb9Var = (cb9) view;
                        if (cb9Var.getChildCount() != (G.c == null ? 0 : 1) || cb9Var.getChildAt(0) != G.c) {
                            cb9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                hm.B2(view2);
                                cb9Var.addView(G.c, dve.c(-1.0f, -1));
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
                                hm.B2(view3);
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? dve.c(G.A, -1) : dve.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        jcc jccVar = (jcc) view;
                        jccVar.setMinusHeight(G.A);
                        jccVar.setMinusPadding(nwd.a(G.z, 1));
                        if (jccVar.getChildCount() != (G.c == null ? 0 : 1) || jccVar.getChildAt(0) != G.c) {
                            jccVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                hm.B2(view4);
                                jccVar.addView(G.c, dve.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        fh5 fh5Var = (fh5) view;
                        fh5Var.setText(G.m);
                        fh5Var.b(G.g);
                        break;
                    case 2:
                        r0c r0cVar = (r0c) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                r0cVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            r0cVar.getClass();
                            iu6.d0(aec.t0).f2(r0cVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            r0cVar.setEmojiStatic(i5);
                        } else {
                            r0cVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            r0cVar.a(charSequence3, G.p);
                            break;
                        } else {
                            r0cVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        tnb tnbVar = (tnb) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            tnbVar.x = tnbVar.getDefaultImageLeft();
                            tnbVar.s = tnbVar.c(false);
                            yoa yoaVar = tnbVar.a;
                            yoaVar.l(charSequence4, false);
                            yoaVar.i(null);
                            jo joVar = tnbVar.c;
                            tnbVar.R = null;
                            joVar.c(null, false, true);
                            tnbVar.h.setVisibility(8);
                            joVar.setVisibility(8);
                            tnbVar.d.setVisibility(8);
                            t49 t49Var = tnbVar.e;
                            t49Var.setVisibility(8);
                            t49Var.setPadding(0, hm.L(7.0f), 0, 0);
                            tnbVar.r = J;
                            tnbVar.setWillNotDraw(!J);
                            Switch r0 = tnbVar.f;
                            if (r0 != null) {
                                r0.setVisibility(8);
                            }
                            tnbVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            tnbVar.x = tnbVar.getDefaultImageLeft();
                            tnbVar.s = tnbVar.c(false);
                            yoa yoaVar2 = tnbVar.a;
                            yoaVar2.l(charSequence5, false);
                            yoaVar2.i(null);
                            jo joVar2 = tnbVar.c;
                            tnbVar.R = null;
                            joVar2.c(null, false, true);
                            tnbVar.h.setVisibility(8);
                            joVar2.setVisibility(8);
                            tnbVar.d.setVisibility(8);
                            t49 t49Var2 = tnbVar.e;
                            t49Var2.setVisibility(8);
                            t49Var2.setPadding(0, hm.L(7.0f), 0, 0);
                            tnbVar.r = J;
                            tnbVar.setWillNotDraw(!J);
                            Switch r02 = tnbVar.f;
                            if (r02 != null) {
                                r02.setVisibility(8);
                            }
                            tnbVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    tnbVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        tnbVar.k(charSequence6, J);
                                    } else {
                                        tnbVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                tnbVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    tnbVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    tnbVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = brb.q6;
                            tnbVar.g(i9, i9);
                        } else if (G.s) {
                            tnbVar.g(brb.q7, brb.p7);
                        } else {
                            tnbVar.g(brb.m6, brb.G6);
                        }
                        tnbVar.h(45, G.u, true);
                        tnbVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        xnb xnbVar = (xnb) view;
                        if (xnbVar.b == G.d) {
                            xnbVar.setChecked(G.e);
                        }
                        xnbVar.e(null, G.g);
                        xnbVar.f(G.m, G.e, J);
                        xnbVar.b = G.d;
                        if (i4 == 9) {
                            asb.h(G.e ? brb.f6 : brb.e6, null, view);
                            break;
                        }
                        break;
                    case 5:
                        zq7 zq7Var = (zq7) view;
                        CharSequence charSequence9 = G.n;
                        zq7Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((zq7) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            job jobVar2 = (job) view;
                            if (TextUtils.isEmpty(G.m)) {
                                jobVar2.setFixedSize(i4 == 8 ? op7.w3 : 12);
                                jobVar2.setText("");
                            } else {
                                jobVar2.setFixedSize(0);
                                jobVar2.setText(G.m);
                            }
                            if (G.r) {
                                jobVar2.setTextGravity(17);
                                jobVar2.getTextView().setWidth(Math.min(ei5.a(jobVar2.getText(), jobVar2.getTextView().getPaint()), hm.q.x - hm.L(60.0f)));
                                jobVar2.getTextView().setPadding(0, hm.L(17.0f), 0, hm.L(17.0f));
                                jobVar = jobVar2;
                            } else {
                                jobVar2.setTextGravity(8388611);
                                jobVar2.getTextView().setMinWidth(0);
                                jobVar2.getTextView().setMaxWidth(hm.q.x);
                                jobVar2.getTextView().setPadding(0, hm.L(10.0f), 0, hm.L(17.0f));
                                jobVar = jobVar2;
                            }
                        } else if (i4 == 38) {
                            sm2 sm2Var = (sm2) view;
                            CharSequence charSequence10 = G.p;
                            boolean z2 = G.f;
                            sm2Var.a.setText(charSequence10);
                            View view5 = sm2Var.b;
                            view5.animate().cancel();
                            view5.animate().rotation(z2 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(r53.h).start();
                            if (G.r) {
                                sm2Var.setColor(brb.q6);
                                jobVar = sm2Var;
                            } else if (G.s) {
                                sm2Var.setColor(brb.p7);
                                jobVar = sm2Var;
                            } else {
                                sm2Var.setColor(brb.G6);
                                jobVar = sm2Var;
                            }
                        } else {
                            jobVar = null;
                        }
                        boolean z3 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z4 = (G2 == null || K(G2.a)) ? false : true;
                        if (!u99Var.e1()) {
                            Drawable V0 = brb.V0(this.e, z3 ? z4 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z4 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, brb.v0(brb.b7, wqbVar));
                            if (!this.n) {
                                jobVar.setBackground(V0);
                                break;
                            } else {
                                int i10 = brb.i5;
                                jobVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == brb.v0(i10, wqbVar) ? new mcc(i10, wqbVar) : new ColorDrawable(I(i10)), V0}));
                                break;
                            }
                        } else {
                            jobVar.setBackground(null);
                            break;
                        }
                        break;
                    case 10:
                        lh3 lh3Var = (lh3) view;
                        int i11 = lh3Var.a;
                        TextView textView = lh3Var.b;
                        TextView textView2 = lh3Var.c;
                        RadioButton radioButton = lh3Var.d;
                        if (i11 == G.d) {
                            radioButton.a(G.e, true);
                            lh3Var.a(G.g, true);
                        } else {
                            lh3Var.a(G.g, false);
                        }
                        boolean isEmpty3 = TextUtils.isEmpty(G.o);
                        CharSequence charSequence11 = G.m;
                        if (isEmpty3) {
                            boolean z5 = G.e;
                            textView2.setVisibility(8);
                            textView.setText(charSequence11);
                            radioButton.a(z5, false);
                            lh3Var.e = J;
                            lh3Var.b();
                            lh3Var.setWillNotDraw(!J);
                        } else {
                            CharSequence charSequence12 = G.o;
                            boolean z6 = G.e;
                            textView2.setVisibility(0);
                            textView2.setText(charSequence12);
                            textView.setText(charSequence11);
                            radioButton.a(z6, false);
                            lh3Var.e = J;
                            lh3Var.b();
                            lh3Var.setWillNotDraw(!J);
                        }
                        lh3Var.a = G.d;
                        break;
                    case 11:
                    case 12:
                        xdc xdcVar = (xdc) view;
                        xdcVar.g(i3, G, J);
                        if (i4 == 12) {
                            xdcVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        xdc xdcVar2 = (xdc) view;
                        xdcVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        xdcVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        xdcVar2.setAddButtonVisible(!G.e);
                        xdcVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        upa upaVar = (upa) view;
                        upaVar.b(G.A, null, G.q);
                        upaVar.setMinAllowedIndex((int) G.C);
                        upaVar.setCallback(new lrb(G, (byte) 7));
                        break;
                    case 15:
                        xpa xpaVar = (xpa) view;
                        xpaVar.d(G.A, (wpa) G.H, G.D);
                        xpaVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        l39 l39Var = (l39) view;
                        l39Var.d.a(G.e, false);
                        l39Var.setReorder(this.O);
                        Object obj3 = G.H;
                        if (obj3 instanceof p39) {
                            l39Var.a((p39) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        k39 k39Var = (k39) view;
                        k39Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof p39) {
                            p39 p39Var = (p39) obj4;
                            rc0 rc0Var = k39Var.a;
                            int[] iArr = k39Var.r;
                            TextView textView3 = k39Var.d;
                            ImageReceiver imageReceiver2 = k39Var.b;
                            int i12 = aec.t0;
                            k39Var.c.setText(ye7.t1(i12).B1(aec.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            s67 s67Var = p39Var.e;
                            if (s67Var != null) {
                                spannableStringBuilder.append(uw3.m(s67Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (p39Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int L = hm.q.x - hm.L(80.0f);
                                int a = p39Var.a() - 1;
                                int i13 = t0.d;
                                SpannableString spannableString = new SpannableString("+");
                                t0 t0Var = new t0(a);
                                iArr[0] = (int) (((qnb) t0Var.c).c + hm.L(10.0f));
                                spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, textView3.getPaint(), (L * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
                                if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                                    spannableStringBuilder2.append((CharSequence) "  ");
                                }
                                spannableStringBuilder2.append((CharSequence) spannableString);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            textView3.setText(spannableStringBuilder);
                            TLRPC.MessageMedia m1 = s67.m1(p39Var.e);
                            if (m1 != null) {
                                TLRPC.Photo photo = m1.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize w = ad4.w(photo.sizes, hm.L(36.0f), true, null, true);
                                    ep5 f = ep5.f(w, m1.photo);
                                    s67 s67Var2 = p39Var.e;
                                    imageReceiver2.c0(f, "36_36", s67Var2.I1, w == null ? 0L : w.size, null, s67Var2, 0);
                                    imageReceiver2.q0(hm.L(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = m1.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize w2 = ad4.w(document2.thumbs, hm.L(36.0f), true, null, true);
                                        TLRPC.Document document3 = m1.document;
                                        if (w2 == null) {
                                            ep5 b2 = ep5.b(document3);
                                            j = m1.document.size;
                                            str2 = "g";
                                            ep5Var = b2;
                                        } else {
                                            ep5 f2 = ep5.f(w2, document3);
                                            j = w2.size;
                                            ep5Var = f2;
                                            str2 = "36_36";
                                        }
                                        long j5 = j;
                                        s67 s67Var3 = p39Var.e;
                                        imageReceiver3.c0(ep5Var, str2, s67Var3.I1, j5, null, s67Var3, 0);
                                        imageReceiver3.q0(hm.L(6.0f));
                                    }
                                }
                                k39Var.s = J;
                                k39Var.invalidate();
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            rc0Var.q(aec.h(i12).f());
                            imageReceiver.U(aec.h(i12).f(), rc0Var, null);
                            imageReceiver.q0(hm.L(56.0f));
                            k39Var.s = J;
                            k39Var.invalidate();
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        o4b o4bVar = (o4b) view;
                        int i14 = G.A;
                        c4b c4bVar = (c4b) G.H;
                        vp1 vp1Var = new vp1(this, G, b);
                        o4bVar.y = i14;
                        o4bVar.E = vp1Var;
                        o4bVar.e(c4bVar, false);
                        break;
                    case 24:
                        ((hk1) view).set((gk1) G.H);
                        break;
                    case 25:
                        ik1 ik1Var = (ik1) view;
                        TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction = (TL_stats.BroadcastRevenueTransaction) G.H;
                        gn gnVar = ik1Var.b;
                        wqb wqbVar2 = ik1Var.a;
                        TextView textView4 = ik1Var.c;
                        TextView textView5 = ik1Var.d;
                        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal) {
                            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
                            textView4.setText(nd6.M0(2131748077, null));
                            if (tL_broadcastRevenueTransactionWithdrawal.pending) {
                                textView5.setText(nd6.M0(2131748080, null));
                                z = false;
                                ebcVar = G;
                            } else {
                                z = tL_broadcastRevenueTransactionWithdrawal.failed;
                                ebcVar = G;
                                textView5.setText(nd6.Q(tL_broadcastRevenueTransactionWithdrawal.date).concat(z ? " — ".concat(nd6.M0(2131748081, null)) : ""));
                            }
                            j2 = tL_broadcastRevenueTransactionWithdrawal.amount;
                            c = 65535;
                        } else {
                            ebcVar = G;
                            if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds)) {
                                if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                                    textView4.setText(nd6.M0(2131748078, null));
                                    textView5.setText(nd6.Q(r4.from_date));
                                    j2 = ((TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction).amount;
                                }
                                G = ebcVar;
                                break;
                            } else {
                                textView4.setText(nd6.M0(2131748079, null));
                                textView5.setText(nd6.Q(r4.from_date) + " - " + nd6.Q(r4.to_date));
                                j2 = ((TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction).amount;
                            }
                            z = false;
                            c = 1;
                        }
                        asb.X(textView5, z ? brb.p7 : brb.y6, wqbVar2);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) (c < 0 ? "-" : "+"));
                        spannableStringBuilder3.append((CharSequence) "TON ");
                        spannableStringBuilder3.append((CharSequence) ik1Var.e.format(Math.abs(j2) / 1.0E9d));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder3, ".");
                        if (indexOf >= 0) {
                            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.15f), 0, indexOf + 1, 33);
                        }
                        gnVar.setText(jk1.L(spannableStringBuilder3, gnVar.getPaint(), 1.1f, hm.L(0.33f), false));
                        asb.X(gnVar, c < 0 ? brb.q7 : brb.l8, wqbVar2);
                        ik1Var.f = J;
                        ik1Var.setWillNotDraw(!J);
                        G = ebcVar;
                    case 27:
                        vcb vcbVar = (vcb) view;
                        long j6 = vcbVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof TLRPC.User)) {
                            if (obj5 instanceof TLRPC.Chat) {
                                j3 = -((TLRPC.Chat) obj5).id;
                            }
                            boolean z7 = j6 != j4;
                            vcbVar.d(false, true);
                            vcbVar.set(G.H);
                            vcbVar.f.setVisibility(8);
                            vcbVar.h.setVisibility(0);
                            vcbVar.c(G.e, z7);
                            vcbVar.setDivider(J);
                            break;
                        } else {
                            j3 = ((TLRPC.User) obj5).id;
                        }
                        j4 = j3;
                        if (j6 != j4) {
                        }
                        vcbVar.d(false, true);
                        vcbVar.set(G.H);
                        vcbVar.f.setVisibility(8);
                        vcbVar.h.setVisibility(0);
                        vcbVar.c(G.e, z7);
                        vcbVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            asb.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            asb.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((lcc) view).setHeight(G.A);
                        break;
                    case 29:
                        l51 l51Var = (l51) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof m51) {
                            yoa yoaVar3 = l51Var.c;
                            osa osaVar = l51Var.b;
                            l51Var.e = J;
                            TL_account.TL_businessChatLink tL_businessChatLink = ((m51) obj6).a;
                            l51Var.f = tL_businessChatLink;
                            boolean isEmpty4 = TextUtils.isEmpty(tL_businessChatLink.title);
                            yoa yoaVar4 = l51Var.a;
                            TL_account.TL_businessChatLink tL_businessChatLink2 = l51Var.f;
                            if (isEmpty4) {
                                String str4 = tL_businessChatLink2.link;
                                r51[] r51VarArr = r51.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                yoaVar4.l(str4, false);
                            } else {
                                yoaVar4.l(tL_businessChatLink2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(l51Var.f.message);
                            TL_account.TL_businessChatLink tL_businessChatLink3 = l51Var.f;
                            iu6.h(tL_businessChatLink3.entities, tL_businessChatLink3.message, spannableStringBuilder4, -1);
                            CharSequence m = uw3.m(spannableStringBuilder4, osaVar.getPaint().getFontMetricsInt(), false, null, 0);
                            s67.A5(m, l51Var.f.entities, osaVar.getPaint().getFontMetricsInt(), false);
                            osaVar.setText(m);
                            int i15 = l51Var.f.views;
                            if (i15 == 0) {
                                yoaVar3.l(nd6.a0(null, null, 2131747926, new Object[0]), false);
                            } else {
                                yoaVar3.l(nd6.G(i15, "Clicks", new Object[0]), false);
                            }
                            yoaVar3.requestLayout();
                            l51Var.invalidate();
                            break;
                        }
                        break;
                    case op7.S /* 30 */:
                        yob yobVar = (yob) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        yobVar.b.l(charSequence14, false);
                        yobVar.a.setImageResource(i16);
                        yobVar.setDivider(J);
                        asb.h(brb.h5, this.P, yobVar);
                        break;
                    case 31:
                        h75 h75Var = (h75) view;
                        if (!TextUtils.equals(h75Var.getText(), G.m)) {
                            h75Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            h75Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        rx8 rx8Var = (rx8) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof TLRPC.User) && (i2 = ((TLRPC.User) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = nd6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof TLRPC.Chat)) {
                                }
                                String str5 = str;
                                boolean z8 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof rfc) {
                                }
                                rx8Var.D0 = z8;
                                rx8Var.E0 = r11;
                                rx8Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                rx8Var.z(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                rx8Var.y(G.e, false);
                                rx8Var.N = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str52 = str;
                            boolean z82 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof rfc) {
                            }
                            rx8Var.D0 = z82;
                            rx8Var.E0 = r11;
                            rx8Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            rx8Var.z(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            rx8Var.y(G.e, false);
                            rx8Var.N = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof TLRPC.User ? nec.p((TLRPC.User) obj7) : obj7 instanceof TLRPC.Chat ? de2.K((TLRPC.Chat) obj7, false) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof TLRPC.Chat)) {
                                        TLRPC.Chat chat = (TLRPC.Chat) obj7;
                                        if (chat.participants_count != 0) {
                                            String H = (!de2.T(chat) || chat.megagroup) ? nd6.H(' ', "Members", chat.participants_count) : nd6.H(' ', "Subscribers", chat.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str = chat.title;
                                    } else if (obj7 instanceof TLRPC.User) {
                                        str = nec.r((TLRPC.User) obj7);
                                    }
                                    String str522 = str;
                                    boolean z822 = G.u;
                                    Object obj822 = G.I;
                                    rfc rfcVar = obj822 instanceof rfc ? (rfc) obj822 : null;
                                    rx8Var.D0 = z822;
                                    rx8Var.E0 = rfcVar;
                                    rx8Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    rx8Var.z(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    rx8Var.y(G.e, false);
                                    rx8Var.N = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str5222 = str;
                            boolean z8222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof rfc) {
                            }
                            rx8Var.D0 = z8222;
                            rx8Var.E0 = rfcVar;
                            rx8Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            rx8Var.z(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            rx8Var.y(G.e, false);
                            rx8Var.N = J;
                        }
                        break;
                    case 33:
                        xg3 xg3Var = (xg3) view;
                        Object obj9 = G.H;
                        s67 s67Var4 = obj9 instanceof s67 ? (s67) obj9 : null;
                        xg3Var.t2 = J;
                        if (s67Var4 != null) {
                            xg3Var.f0(s67.B0(s67Var4.k), s67Var4, s67Var4.k.date, false, false);
                            break;
                        } else {
                            xg3Var.f0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((xl4) view).setViewType(G.A);
                        break;
                    case 35:
                    case 36:
                    case 41:
                        ai2 ai2Var = (ai2) view;
                        ai2Var.setPad(G.i);
                        ai2Var.e(G.m, "", G.e, J, ai2Var.a == G.d);
                        ai2Var.a = G.d;
                        ai2Var.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 36 || i4 == 41) {
                            boolean z9 = G.f;
                            CharSequence charSequence16 = G.p;
                            View.OnClickListener onClickListener = G.E;
                            zh2 zh2Var = ai2Var.w;
                            if (zh2Var != null) {
                                jo joVar3 = (jo) zh2Var.c;
                                joVar3.a();
                                joVar3.setText(charSequence16);
                                View view6 = zh2Var.d;
                                view6.animate().cancel();
                                view6.animate().rotation(z9 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(r53.h).start();
                                if (onClickListener != null) {
                                    zh2Var.setOnClickListener(onClickListener);
                                    break;
                                }
                            }
                        }
                        break;
                    case 37:
                        ai2 ai2Var2 = (ai2) view;
                        ai2Var2.setPad(G.i);
                        ai2Var2.setUserOrChat((TLObject) G.H);
                        ai2Var2.c(G.e, ai2Var2.a == G.d);
                        ai2Var2.a = G.d;
                        ai2Var2.setNeedDivider(J);
                        break;
                    case 39:
                    case 40:
                        wnb wnbVar = (wnb) view;
                        wnbVar.d(G.m.toString(), G.e, J, wnbVar.a == G.d);
                        wnbVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = wnbVar.getCheckBox();
                        int i17 = G.A == 0 ? brb.M6 : brb.r7;
                        int i18 = brb.N6;
                        int i19 = brb.d6;
                        checkBox.d(i17, i18, i19, i19);
                        wnbVar.a = G.d;
                        wnbVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                wnbVar.a(new mac(G, wnbVar, (byte) 3), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = wnbVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        fh5 fh5Var2 = (fh5) view;
                        fh5Var2.c(G.p, fh5Var2.a == G.d);
                        fh5Var2.a = G.d;
                        break;
                    case 43:
                        rpb rpbVar = (rpb) view;
                        rpbVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                rpbVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                rpbVar.b(charSequence17, J);
                            }
                        }
                        rpbVar.setIcon(G.k);
                        break;
                    case 44:
                        ((w49) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                dbc G4 = ebc.G(i4);
                if (G4 != null) {
                    G4.b(xa9Var.a, G, J, this, u99Var instanceof scc ? (scc) u99Var : null);
                }
            }
            rfc rfcVar2 = G.G;
            if (rfcVar2 != null) {
                rfcVar2.a(view);
            }
        }
    }

    @Override // aa9
    public xa9 x(ViewGroup viewGroup, int i) {
        View cb9Var;
        View fh5Var;
        View fh5Var2;
        xnb xnbVar;
        View view;
        int i2;
        boolean z = this.n;
        int i3 = z ? brb.h5 : brb.d6;
        u99 u99Var = this.d;
        wqb wqbVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            byte b = 21;
            int i4 = 8;
            switch (i) {
                case -5:
                    cb9Var = new cb9(context);
                    cb9Var.setTag(-33024);
                    fh5Var = cb9Var;
                    break;
                case -4:
                case -1:
                    cb9Var = new xt8(context, (byte) 20);
                    if (i == -4) {
                        cb9Var.setTag(-33024);
                    }
                    fh5Var = cb9Var;
                    break;
                case -3:
                    jcc jccVar = new jcc(context);
                    jccVar.a = 0;
                    fh5Var = jccVar;
                    break;
                case -2:
                    fh5Var = new xt8(context, b);
                    break;
                case 0:
                    if (!z) {
                        fh5Var = new fh5(context, wqbVar);
                        break;
                    } else {
                        fh5Var = new fh5(this.e, brb.L6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    fh5Var2 = new fh5(this.e, brb.G6, 17, 15, false, this.x);
                    fh5Var = fh5Var2;
                    break;
                case 2:
                    fh5Var = new r0c(context, wqbVar);
                    break;
                case 3:
                    tnb tnbVar = new tnb(context, wqbVar);
                    tnbVar.setCompactLayout(this.s);
                    fh5Var = tnbVar;
                    break;
                case 4:
                case 9:
                    xnb xnbVar2 = new xnb(context, wqbVar);
                    if (i == 9) {
                        xnbVar2.setDrawCheckRipple(true);
                        xnbVar = xnbVar2;
                        xnbVar.d(brb.g6, brb.O6, brb.P6, brb.Q6, brb.R6);
                        xnbVar.setTypeface(hm.o());
                        xnbVar.setHeight(56);
                    } else {
                        xnbVar = xnbVar2;
                    }
                    fh5Var = xnbVar;
                    break;
                case 5:
                case 6:
                    fh5Var = new zq7(this.e, 21, 60, i == 6, this.x);
                    break;
                case 7:
                case 8:
                default:
                    fh5Var = new job(context, wqbVar);
                    break;
                case 10:
                    lh3 lh3Var = new lh3(context);
                    lh3Var.f = 23;
                    TextView textView = new TextView(context);
                    lh3Var.b = textView;
                    asb.X(textView, brb.G6, null);
                    um8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((nd6.a0 ? 5 : 3) | 16);
                    boolean z2 = nd6.a0;
                    lh3Var.addView(textView, dve.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    lh3Var.c = textView2;
                    asb.X(textView2, brb.I6, null);
                    um8.w(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((nd6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    lh3Var.addView(textView2, dve.d(-2, -1.0f, (nd6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    lh3Var.d = radioButton;
                    radioButton.setSize(hm.L(20.0f));
                    asb.O(radioButton, brb.g7, brb.h7, null);
                    lh3Var.addView(radioButton, dve.d(22, 22.0f, (nd6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    lh3Var.b();
                    lh3Var.setHorizontalPadding(21);
                    fh5Var = lh3Var;
                    break;
                case 11:
                case 12:
                    xdc xdcVar = new xdc(context, 6, i != 12 ? 0 : 3, false);
                    xdcVar.setSelfAsSavedMessages(true);
                    fh5Var = xdcVar;
                    break;
                case 13:
                    fh5Var2 = new xdc(6, 0, null, this.e, false, true);
                    fh5Var = fh5Var2;
                    break;
                case 14:
                    fh5Var = new upa(context, wqbVar);
                    break;
                case 15:
                    fh5Var = new xpa(context, wqbVar);
                    break;
                case 16:
                    fh5Var = new l39(wqbVar, context, this.N != null);
                    break;
                case 17:
                    fh5Var = new k39(context, wqbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new og0((wqb) null);
                    }
                    view = new o4b(this.e, this.f, i - 18, this.F, this.h);
                    fh5Var = view;
                    break;
                case 24:
                    fh5Var = new hk1(context, wqbVar);
                    break;
                case 25:
                    fh5Var = new ik1(context, wqbVar);
                    break;
                case 26:
                    fh5 fh5Var3 = new fh5(this.e, brb.G6, 23, 20, 0, false, false, this.x);
                    fh5Var3.setTextSize(20.0f);
                    fh5Var = fh5Var3;
                    break;
                case 27:
                    vcb vcbVar = new vcb(context, wqbVar);
                    vcbVar.d(false, false);
                    fh5Var = vcbVar;
                    break;
                case 28:
                    cb9Var = new lcc(context);
                    cb9Var.setTag(-33024);
                    fh5Var = cb9Var;
                    break;
                case 29:
                    fh5Var = new l51(context, wqbVar);
                    break;
                case op7.S /* 30 */:
                    fh5Var = new yob(context, wqbVar);
                    break;
                case 31:
                    if (u99Var != null && u99Var.e1()) {
                        h75 h75Var = new h75(28, wqbVar, context);
                        h75Var.setNoBackground(true);
                        fh5Var = h75Var;
                        break;
                    } else {
                        fh5Var = new h75(context, wqbVar);
                        break;
                    }
                case 32:
                    fh5Var = new rx8(context, null);
                    break;
                case 33:
                    fh5Var = new xg3(context, true);
                    break;
                case 34:
                    xl4 xl4Var = new xl4(context, wqbVar);
                    xl4Var.setIsSingleCell(true);
                    fh5Var = xl4Var;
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
                        ai2 ai2Var = new ai2(this.e, i2, 21, true, this.x);
                        ai2Var.getCheckBoxRound().b(brb.V6, brb.g7, brb.k7);
                        view = ai2Var;
                        fh5Var = view;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    ai2 ai2Var2 = new ai2(this.e, i2, 21, true, this.x);
                    ai2Var2.getCheckBoxRound().b(brb.V6, brb.g7, brb.k7);
                    view = ai2Var2;
                    fh5Var = view;
                case 38:
                    fh5Var = new sm2(context, wqbVar);
                    break;
                case 39:
                case 40:
                    fh5Var = new wnb(context);
                    break;
                case 42:
                    fh5Var = new fh5(this.e, brb.L6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    fh5Var = new rpb(0, wqbVar, context);
                    break;
                case 44:
                    fh5Var = new w49(context, false);
                    break;
            }
        } else {
            dbc G = ebc.G(i);
            fh5Var = G != null ? G.d(context, u99Var, this.f, wqbVar) : new View(context);
        }
        if (N(i)) {
            asb.h(i3, this.P, fh5Var);
        }
        return new e99(fh5Var);
    }

    @Override // aa9
    public void y(xa9 xa9Var) {
        R(xa9Var, this.O);
        P(xa9Var);
    }
}
