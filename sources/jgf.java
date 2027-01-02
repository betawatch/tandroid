// default package

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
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
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class jgf extends oa {
    public fh0 I;
    public ggf M;
    public ggf N;
    public int O;
    public boolean P;
    public qjf Q;
    public boolean R;
    public final a89 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public qjf w;
    public final ave x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList H = new ArrayList();
    public boolean J = false;
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final xe S = new xe(this, 5);

    public jgf(a89 a89Var, Context context, int i, int i2, boolean z, qjf qjfVar, ave aveVar) {
        this.d = a89Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = qjfVar;
        this.x = aveVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        yef I = zef.I(i);
        return I != null && I.g();
    }

    @Override // z79
    public boolean D(z89 z89Var) {
        int i = z89Var.f;
        zef G = G(z89Var.b());
        if (i >= 10000) {
            yef I = zef.I(i);
            if (I == null || !I.f()) {
                return false;
            }
        } else if (i != 3 && i != 5 && i != 6 && i != 30 && i != 4 && i != 10 && i != 44 && i != 11 && i != 12 && i != 17 && i != 16 && i != 29 && i != 27 && i != 32 && i != 33 && i != 35 && i != 36 && i != 37 && i != 41 && i != 39 && i != 40 && i != 38) {
            return false;
        }
        return G == null || G.g;
    }

    public final void F(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.L;
            if (i < arrayList.size()) {
                ggf ggfVar = (ggf) arrayList.get(i);
                this.Q.a(Integer.valueOf(i), new ArrayList(this.H.subList(ggfVar.a, ggfVar.b + 1)));
                this.P = false;
            }
        }
    }

    public final zef G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.H;
        if (i < arrayList.size()) {
            return (zef) arrayList.get(i);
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
            ggf ggfVar = (ggf) arrayList.get(i2);
            if (i >= ggfVar.a && i <= ggfVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return eve.u0(i, this.x);
    }

    public final boolean J(int i) {
        zef G = G(i);
        zef G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        ggf ggfVar = this.N;
        if (ggfVar != null) {
            ggfVar.b = Math.max(0, this.H.size() - 1);
        }
    }

    public final int M() {
        ggf ggfVar = new ggf();
        this.N = ggfVar;
        ggfVar.a = this.H.size();
        ggf ggfVar2 = this.N;
        ggfVar2.b = -1;
        this.L.add(ggfVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        a89 a89Var = this.d;
        if (a89Var != null && a89Var.h1() && a89Var.getSectionsDrawBackground()) {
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
            case 27:
            case 28:
            case 29:
            case jq7.S /* 30 */:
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
            case 25:
            case 26:
            case 31:
            case 38:
            default:
                return false;
        }
    }

    public void O(boolean z) {
        a89 a89Var = this.d;
        if (a89Var == null || !a89Var.g0()) {
            Q(z);
        } else {
            a89Var.post(new hu7((Object) this, z, (byte) 22));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(z89 z89Var) {
        View view = z89Var.a;
        if (view instanceof xue) {
            ((xue) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = fwe.b;
            if (N(z89Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? eve.b5 : eve.X5));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        a89 a89Var = this.d;
        if (a89Var == null || !a89Var.g0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.H;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.M = null;
            this.K.clear();
            this.L.clear();
            qjf qjfVar = this.w;
            if (qjfVar != null) {
                qjfVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(z89 z89Var, boolean z) {
        if (z89Var != null) {
            View view = z89Var.a;
            int i = z89Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((k29) view).setReorder(z);
            } else {
                yef I = zef.I(i);
                if (I != null) {
                    I.a(this.d, view, G(z89Var.b()));
                }
            }
        }
    }

    public final void S() {
        a89 a89Var = this.d;
        if (a89Var != null) {
            ArrayList arrayList = a89Var.O2;
            if (arrayList == null) {
                a89Var.O2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.K;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ggf ggfVar = (ggf) obj;
                a89Var.O2.add(Long.valueOf(pm.y2(ggfVar.a, ggfVar.b)));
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
        qjf qjfVar = this.w;
        if (qjfVar != null) {
            qjfVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        ggf ggfVar = this.M;
        if (ggfVar != null) {
            ggfVar.b = Math.max(0, (this.H.size() + (this.J ? 1 : 0)) - 1);
            ggf ggfVar2 = this.M;
            if (ggfVar2.a == ggfVar2.b) {
                this.K.remove(ggfVar2);
            }
            this.M = null;
        }
    }

    public final void V() {
        ggf ggfVar = new ggf();
        this.M = ggfVar;
        ggfVar.a = this.H.size() + (this.J ? 1 : 0);
        ggf ggfVar2 = this.M;
        ggfVar2.b = -1;
        this.K.add(ggfVar2);
    }

    @Override // d89
    public final int b() {
        return this.H.size();
    }

    @Override // d89
    public final int d(int i) {
        zef G = G(i);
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
    /* JADX WARN: Removed duplicated region for block: B:160:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x022f  */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v32 */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(z89 z89Var, int i) {
        mse mseVar;
        ?? r6;
        ImageReceiver imageReceiver;
        long j;
        vo5 vo5Var;
        String str;
        long j2;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        a89 a89Var = this.d;
        ave aveVar = this.x;
        zef G = G(i);
        zef G2 = G(i + 1);
        zef G3 = G(i - 1);
        if (G != null) {
            int i4 = z89Var.f;
            View view = z89Var.a;
            boolean J = J(i);
            P(z89Var);
            if (i4 < 10000) {
                long j3 = 0;
                byte b = 2;
                String str2 = "";
                switch (i4) {
                    case -5:
                        e99 e99Var = (e99) view;
                        if (e99Var.getChildCount() != (G.c == null ? 0 : 1) || e99Var.getChildAt(0) != G.c) {
                            e99Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                pm.F2(view2);
                                e99Var.addView(G.c, f2i.c(-1.0f, -1));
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
                                pm.F2(view3);
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? f2i.c(G.A, -1) : f2i.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        fgf fgfVar = (fgf) view;
                        fgfVar.setMinusHeight(G.A);
                        fgfVar.setMinusPadding(h3h.a(G.z, 1));
                        if (fgfVar.getChildCount() != (G.c == null ? 0 : 1) || fgfVar.getChildAt(0) != G.c) {
                            fgfVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                pm.F2(view4);
                                fgfVar.addView(G.c, f2i.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        bh5 bh5Var = (bh5) view;
                        bh5Var.setText(G.m);
                        bh5Var.b(G.g);
                        break;
                    case 2:
                        u4f u4fVar = (u4f) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                u4fVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            u4fVar.getClass();
                            ut6.e0(yhf.w0).g2(u4fVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            u4fVar.setEmojiStatic(i5);
                        } else {
                            u4fVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            u4fVar.a(charSequence3, G.p);
                            break;
                        } else {
                            u4fVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        wre wreVar = (wre) view;
                        Object obj = G.H;
                        if (obj instanceof dsb) {
                            CharSequence charSequence4 = G.m;
                            dsb dsbVar = (dsb) obj;
                            wreVar.y = wreVar.getDefaultImageLeft();
                            wreVar.s = wreVar.c(false);
                            nka nkaVar = wreVar.a;
                            nkaVar.l(charSequence4, false);
                            nkaVar.i(null);
                            xo xoVar = wreVar.c;
                            wreVar.V = null;
                            xoVar.c(null, false, true);
                            wreVar.h.setVisibility(8);
                            xoVar.setVisibility(8);
                            wreVar.d.setVisibility(8);
                            p39 p39Var = wreVar.e;
                            p39Var.setVisibility(8);
                            p39Var.setPadding(0, pm.M(7.0f), 0, 0);
                            wreVar.r = J;
                            wreVar.setWillNotDraw(!J);
                            Switch r1 = wreVar.f;
                            if (r1 != null) {
                                r1.setVisibility(8);
                            }
                            wreVar.setValueSticker(dsbVar);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            wreVar.y = wreVar.getDefaultImageLeft();
                            wreVar.s = wreVar.c(false);
                            nka nkaVar2 = wreVar.a;
                            nkaVar2.l(charSequence5, false);
                            nkaVar2.i(null);
                            xo xoVar2 = wreVar.c;
                            wreVar.V = null;
                            xoVar2.c(null, false, true);
                            wreVar.h.setVisibility(8);
                            xoVar2.setVisibility(8);
                            wreVar.d.setVisibility(8);
                            p39 p39Var2 = wreVar.e;
                            p39Var2.setVisibility(8);
                            p39Var2.setPadding(0, pm.M(7.0f), 0, 0);
                            wreVar.r = J;
                            wreVar.setWillNotDraw(!J);
                            Switch r12 = wreVar.f;
                            if (r12 != null) {
                                r12.setVisibility(8);
                            }
                            wreVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    wreVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        wreVar.k(charSequence6, J);
                                    } else {
                                        wreVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                wreVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    wreVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    wreVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = eve.k6;
                            wreVar.g(i9, i9);
                        } else if (G.s) {
                            wreVar.g(eve.k7, eve.j7);
                        } else {
                            wreVar.g(eve.g6, eve.A6);
                        }
                        wreVar.h(45, G.u, true);
                        wreVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        ase aseVar = (ase) view;
                        if (aseVar.b == G.d) {
                            aseVar.setChecked(G.e);
                        }
                        aseVar.e(null, G.g);
                        aseVar.f(G.m, G.e, J);
                        aseVar.setCheckBoxIcon(G.u ? R.drawable.permission_locked : 0);
                        aseVar.b = G.d;
                        if (i4 == 9) {
                            fwe.h(G.e ? eve.Z5 : eve.Y5, null, view);
                            break;
                        }
                        break;
                    case 5:
                        vr7 vr7Var = (vr7) view;
                        CharSequence charSequence9 = G.n;
                        vr7Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((vr7) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            mse mseVar2 = (mse) view;
                            if (TextUtils.isEmpty(G.m)) {
                                mseVar2.setFixedSize(i4 == 8 ? jq7.w3 : 12);
                                mseVar2.setText("");
                            } else {
                                mseVar2.setFixedSize(0);
                                mseVar2.setText(G.m);
                            }
                            if (G.r) {
                                mseVar2.setTextGravity(17);
                                mseVar2.getTextView().setWidth(Math.min(yh5.a(mseVar2.getText(), mseVar2.getTextView().getPaint()), pm.q.x - pm.M(60.0f)));
                                mseVar2.getTextView().setPadding(0, pm.M(17.0f), 0, pm.M(17.0f));
                                mseVar = mseVar2;
                            } else {
                                mseVar2.setTextGravity(8388611);
                                mseVar2.getTextView().setMinWidth(0);
                                mseVar2.getTextView().setMaxWidth(pm.q.x);
                                mseVar2.getTextView().setPadding(0, pm.M(10.0f), 0, pm.M(17.0f));
                                mseVar = mseVar2;
                            }
                        } else if (i4 == 38) {
                            wk2 wk2Var = (wk2) view;
                            CharSequence charSequence10 = G.p;
                            boolean z = G.f;
                            wk2Var.a.setText(charSequence10);
                            View view5 = wk2Var.b;
                            view5.animate().cancel();
                            view5.animate().rotation(z ? 0.0f : 180.0f).setDuration(340L).setInterpolator(q33.h).start();
                            if (G.r) {
                                wk2Var.setColor(eve.k6);
                                mseVar = wk2Var;
                            } else if (G.s) {
                                wk2Var.setColor(eve.j7);
                                mseVar = wk2Var;
                            } else {
                                wk2Var.setColor(eve.A6);
                                mseVar = wk2Var;
                            }
                        } else {
                            mseVar = null;
                        }
                        boolean z2 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z3 = (G2 == null || K(G2.a)) ? false : true;
                        if (!a89Var.h1()) {
                            Drawable X0 = eve.X0(this.e, z2 ? z3 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z3 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, eve.u0(eve.V6, aveVar));
                            if (!this.n) {
                                mseVar.setBackground(X0);
                                break;
                            } else {
                                int i10 = eve.c5;
                                mseVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == eve.u0(i10, aveVar) ? new igf(i10, aveVar) : new ColorDrawable(I(i10)), X0}));
                                break;
                            }
                        } else {
                            mseVar.setBackground(null);
                            break;
                        }
                    case 10:
                        sg3 sg3Var = (sg3) view;
                        int i11 = sg3Var.a;
                        TextView textView = sg3Var.b;
                        TextView textView2 = sg3Var.c;
                        RadioButton radioButton = sg3Var.d;
                        if (i11 == G.d) {
                            radioButton.a(G.e, true);
                            sg3Var.a(G.g, true);
                            r6 = 0;
                        } else {
                            r6 = 0;
                            sg3Var.a(G.g, false);
                        }
                        boolean isEmpty3 = TextUtils.isEmpty(G.o);
                        CharSequence charSequence11 = G.m;
                        if (isEmpty3) {
                            boolean z4 = G.e;
                            textView2.setVisibility(8);
                            textView.setText(charSequence11);
                            radioButton.a(z4, r6);
                            sg3Var.e = J;
                            sg3Var.b();
                            sg3Var.setWillNotDraw(!J);
                        } else {
                            CharSequence charSequence12 = G.o;
                            boolean z5 = G.e;
                            textView2.setVisibility(r6);
                            textView2.setText(charSequence12);
                            textView.setText(charSequence11);
                            radioButton.a(z5, r6);
                            sg3Var.e = J;
                            sg3Var.b();
                            sg3Var.setWillNotDraw(!J);
                        }
                        sg3Var.a = G.d;
                        break;
                    case 11:
                    case 12:
                        vhf vhfVar = (vhf) view;
                        vhfVar.g(i3, G, J);
                        if (i4 == 12) {
                            vhfVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        vhf vhfVar2 = (vhf) view;
                        vhfVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        vhfVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        vhfVar2.setAddButtonVisible(!G.e);
                        vhfVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        jla jlaVar = (jla) view;
                        jlaVar.b(G.A, null, G.q);
                        jlaVar.setMinAllowedIndex((int) G.C);
                        jlaVar.setCallback(new d4b((Object) G, (byte) 20));
                        break;
                    case 15:
                        lla llaVar = (lla) view;
                        llaVar.d(G.A, (kla) G.H, G.D);
                        llaVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        k29 k29Var = (k29) view;
                        k29Var.d.a(G.e, false);
                        k29Var.setReorder(this.R);
                        Object obj3 = G.H;
                        if (obj3 instanceof o29) {
                            k29Var.a((o29) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        j29 j29Var = (j29) view;
                        j29Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof o29) {
                            o29 o29Var = (o29) obj4;
                            md0 md0Var = j29Var.a;
                            int[] iArr = j29Var.r;
                            TextView textView3 = j29Var.d;
                            ImageReceiver imageReceiver2 = j29Var.b;
                            int i12 = yhf.w0;
                            j29Var.c.setText(rd7.w1(i12).E1(yhf.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            n57 n57Var = o29Var.e;
                            if (n57Var != null) {
                                spannableStringBuilder.append(lw3.m(n57Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (o29Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = pm.q.x - pm.M(80.0f);
                                int a = o29Var.a() - 1;
                                int i13 = s0.d;
                                SpannableString spannableString = new SpannableString("+");
                                s0 s0Var = new s0(a);
                                iArr[0] = (int) (s0Var.c.c + pm.M(10.0f));
                                spannableString.setSpan(s0Var, 0, spannableString.length(), 33);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, textView3.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
                                if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                                    spannableStringBuilder2.append((CharSequence) "  ");
                                }
                                spannableStringBuilder2.append((CharSequence) spannableString);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            textView3.setText(spannableStringBuilder);
                            fec r13 = n57.r1(o29Var.e);
                            if (r13 != null) {
                                TLRPC.Photo photo = r13.photo;
                                if (photo != null) {
                                    qnc y = sc4.y(photo.sizes, pm.M(36.0f), true, null, true);
                                    vo5 f = vo5.f(y, r13.photo);
                                    n57 n57Var2 = o29Var.e;
                                    imageReceiver2.a0(f, "36_36", n57Var2.I1, y == null ? 0L : y.size, null, n57Var2, 0);
                                    imageReceiver2.o0(pm.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    dsb dsbVar2 = r13.document;
                                    imageReceiver = imageReceiver3;
                                    if (dsbVar2 != null) {
                                        qnc y2 = sc4.y(dsbVar2.thumbs, pm.M(36.0f), true, null, true);
                                        dsb dsbVar3 = r13.document;
                                        if (y2 == null) {
                                            vo5 b2 = vo5.b(dsbVar3);
                                            j = r13.document.size;
                                            str = "g";
                                            vo5Var = b2;
                                        } else {
                                            vo5 f2 = vo5.f(y2, dsbVar3);
                                            j = y2.size;
                                            vo5Var = f2;
                                            str = "36_36";
                                        }
                                        long j4 = j;
                                        n57 n57Var3 = o29Var.e;
                                        imageReceiver3.a0(vo5Var, str, n57Var3.I1, j4, null, n57Var3, 0);
                                        imageReceiver3.o0(pm.M(6.0f));
                                    }
                                }
                                j29Var.s = J;
                                j29Var.invalidate();
                                G = G;
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            md0Var.p(yhf.h(i12).f());
                            imageReceiver.S(yhf.h(i12).f(), md0Var, null);
                            imageReceiver.o0(pm.M(56.0f));
                            j29Var.s = J;
                            j29Var.invalidate();
                            G = G;
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        sza szaVar = (sza) view;
                        int i14 = G.A;
                        hza hzaVar = (hza) G.H;
                        jp1 jp1Var = new jp1(this, G, b);
                        szaVar.y = i14;
                        szaVar.H = jp1Var;
                        szaVar.e(hzaVar, false);
                        break;
                    case 24:
                        ((yj1) view).set((xj1) G.H);
                        break;
                    case 27:
                        i7b i7bVar = (i7b) view;
                        long j5 = i7bVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof w8d)) {
                            if (obj5 instanceof jlb) {
                                j2 = -((jlb) obj5).id;
                            }
                            boolean z6 = j5 != j3;
                            i7bVar.d(false, true);
                            i7bVar.set(G.H);
                            i7bVar.f.setVisibility(8);
                            i7bVar.h.setVisibility(0);
                            i7bVar.c(G.e, z6);
                            i7bVar.setDivider(J);
                            break;
                        } else {
                            j2 = ((w8d) obj5).id;
                        }
                        j3 = j2;
                        if (j5 != j3) {
                        }
                        i7bVar.d(false, true);
                        i7bVar.set(G.H);
                        i7bVar.f.setVisibility(8);
                        i7bVar.h.setVisibility(0);
                        i7bVar.c(G.e, z6);
                        i7bVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            fwe.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            fwe.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((hgf) view).setHeight(G.A);
                        break;
                    case 29:
                        l51 l51Var = (l51) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof m51) {
                            nka nkaVar3 = l51Var.c;
                            coa coaVar = l51Var.b;
                            l51Var.e = J;
                            cib cibVar = ((m51) obj6).a;
                            l51Var.f = cibVar;
                            boolean isEmpty4 = TextUtils.isEmpty(cibVar.title);
                            nka nkaVar4 = l51Var.a;
                            cib cibVar2 = l51Var.f;
                            if (isEmpty4) {
                                String str4 = cibVar2.link;
                                r51[] r51VarArr = r51.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                nkaVar4.l(str4, false);
                            } else {
                                nkaVar4.l(cibVar2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(l51Var.f.message);
                            cib cibVar3 = l51Var.f;
                            ut6.j(cibVar3.entities, cibVar3.message, spannableStringBuilder3, -1);
                            CharSequence m = lw3.m(spannableStringBuilder3, coaVar.getPaint().getFontMetricsInt(), false, null, 0);
                            n57.Q5(m, l51Var.f.entities, coaVar.getPaint().getFontMetricsInt(), false);
                            coaVar.setText(m);
                            int i15 = l51Var.f.views;
                            if (i15 == 0) {
                                nkaVar3.l(md6.a0(null, null, 2131747763, new Object[0]), false);
                            } else {
                                nkaVar3.l(md6.G(i15, "Clicks", new Object[0]), false);
                            }
                            nkaVar3.requestLayout();
                            l51Var.invalidate();
                            break;
                        }
                        break;
                    case jq7.S /* 30 */:
                        bte bteVar = (bte) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        bteVar.b.l(charSequence14, false);
                        bteVar.a.setImageResource(i16);
                        bteVar.setDivider(J);
                        fwe.h(eve.b5, this.S, bteVar);
                        break;
                    case 31:
                        u85 u85Var = (u85) view;
                        if (!TextUtils.equals(u85Var.getText(), G.m)) {
                            u85Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            u85Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        ww8 ww8Var = (ww8) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof w8d) && (i2 = ((w8d) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = md6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof jlb)) {
                                }
                                String str5 = str2;
                                boolean z7 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof xjf) {
                                }
                                ww8Var.F0 = z7;
                                ww8Var.G0 = r11;
                                ww8Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                ww8Var.v(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                ww8Var.u(G.e, false);
                                ww8Var.P = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof jlb)) {
                            }
                            String str52 = str2;
                            boolean z72 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof xjf) {
                            }
                            ww8Var.F0 = z72;
                            ww8Var.G0 = r11;
                            ww8Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            ww8Var.v(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            ww8Var.u(G.e, false);
                            ww8Var.P = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof w8d ? hif.p((w8d) obj7) : obj7 instanceof jlb ? lc2.K(false, (jlb) obj7) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof jlb)) {
                                        jlb jlbVar = (jlb) obj7;
                                        if (jlbVar.participants_count != 0) {
                                            String H = (!lc2.T(jlbVar) || jlbVar.megagroup) ? md6.H(' ', "Members", jlbVar.participants_count) : md6.H(' ', "Subscribers", jlbVar.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str2 = jlbVar.title;
                                    } else if (obj7 instanceof w8d) {
                                        str2 = hif.r((w8d) obj7);
                                    }
                                    String str522 = str2;
                                    boolean z722 = G.u;
                                    Object obj822 = G.I;
                                    xjf xjfVar = obj822 instanceof xjf ? (xjf) obj822 : null;
                                    ww8Var.F0 = z722;
                                    ww8Var.G0 = xjfVar;
                                    ww8Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    ww8Var.v(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    ww8Var.u(G.e, false);
                                    ww8Var.P = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof jlb)) {
                            }
                            String str5222 = str2;
                            boolean z7222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof xjf) {
                            }
                            ww8Var.F0 = z7222;
                            ww8Var.G0 = xjfVar;
                            ww8Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            ww8Var.v(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            ww8Var.u(G.e, false);
                            ww8Var.P = J;
                        }
                        break;
                    case 33:
                        fg3 fg3Var = (fg3) view;
                        Object obj9 = G.H;
                        n57 n57Var4 = obj9 instanceof n57 ? (n57) obj9 : null;
                        fg3Var.w2 = J;
                        if (n57Var4 != null) {
                            fg3Var.Z(n57.E0(n57Var4.k), n57Var4, n57Var4.k.date, false, false);
                            break;
                        } else {
                            fg3Var.Z(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((fl4) view).setViewType(G.A);
                        break;
                    case 35:
                    case 36:
                    case 41:
                        gg2 gg2Var = (gg2) view;
                        gg2Var.setPad(G.i);
                        gg2Var.e(G.m, "", G.e, J, gg2Var.a == G.d);
                        gg2Var.a = G.d;
                        gg2Var.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 36 || i4 == 41) {
                            boolean z8 = G.f;
                            CharSequence charSequence16 = G.p;
                            View.OnClickListener onClickListener = G.E;
                            fg2 fg2Var = gg2Var.w;
                            if (fg2Var != null) {
                                xo xoVar3 = (xo) fg2Var.c;
                                xoVar3.a();
                                xoVar3.setText(charSequence16);
                                View view6 = fg2Var.d;
                                view6.animate().cancel();
                                view6.animate().rotation(z8 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(q33.h).start();
                                if (onClickListener != null) {
                                    fg2Var.setOnClickListener(onClickListener);
                                    break;
                                }
                            }
                        }
                        break;
                    case 37:
                        gg2 gg2Var2 = (gg2) view;
                        gg2Var2.setPad(G.i);
                        gg2Var2.setUserOrChat((TLObject) G.H);
                        gg2Var2.c(G.e, gg2Var2.a == G.d);
                        gg2Var2.a = G.d;
                        gg2Var2.setNeedDivider(J);
                        break;
                    case 39:
                    case 40:
                        zre zreVar = (zre) view;
                        zreVar.d(G.m.toString(), G.e, J, zreVar.a == G.d);
                        zreVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = zreVar.getCheckBox();
                        int i17 = G.A == 0 ? eve.G6 : eve.l7;
                        int i18 = eve.H6;
                        int i19 = eve.X5;
                        checkBox.d(i17, i18, i19, i19);
                        zreVar.a = G.d;
                        zreVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                zreVar.a(new qwe((Object) G, (Object) zreVar, (byte) 26), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = zreVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        bh5 bh5Var2 = (bh5) view;
                        bh5Var2.c(G.p, bh5Var2.a == G.d);
                        bh5Var2.a = G.d;
                        break;
                    case 43:
                        tte tteVar = (tte) view;
                        tteVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                tteVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                tteVar.b(charSequence17, J);
                            }
                        }
                        tteVar.setIcon(G.k);
                        break;
                    case 44:
                        ((s39) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                yef I = zef.I(i4);
                if (I != null) {
                    I.b(z89Var.a, G, J, this, a89Var instanceof ogf ? (ogf) a89Var : null);
                }
            }
            xjf xjfVar2 = G.G;
            if (xjfVar2 != null) {
                xjfVar2.a(view);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d89
    public z89 x(ViewGroup viewGroup, int i) {
        View e99Var;
        View bh5Var;
        View bh5Var2;
        View vr7Var;
        int i2;
        bh5 bh5Var3;
        boolean z = this.n;
        int i3 = z ? eve.b5 : eve.X5;
        a89 a89Var = this.d;
        ave aveVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            int i4 = 8;
            switch (i) {
                case -5:
                    e99Var = new e99(context);
                    e99Var.setTag(-33024);
                    bh5Var = e99Var;
                    break;
                case -4:
                case -1:
                    e99Var = new eg8(context, (byte) 26);
                    if (i == -4) {
                        e99Var.setTag(-33024);
                    }
                    bh5Var = e99Var;
                    break;
                case -3:
                    fgf fgfVar = new fgf(context);
                    fgfVar.a = 0;
                    bh5Var = fgfVar;
                    break;
                case -2:
                    bh5Var = new eg8(context, (byte) 27);
                    break;
                case 0:
                    if (!z) {
                        bh5Var = new bh5(context, aveVar);
                        break;
                    } else {
                        bh5Var = new bh5(this.e, eve.F6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    bh5Var2 = new bh5(this.e, eve.A6, 17, 15, false, this.x);
                    bh5Var = bh5Var2;
                    break;
                case 2:
                    bh5Var = new u4f(context, aveVar);
                    break;
                case 3:
                    wre wreVar = new wre(context, aveVar);
                    wreVar.setCompactLayout(this.s);
                    bh5Var = wreVar;
                    break;
                case 4:
                case 9:
                    ase aseVar = new ase(context, aveVar);
                    if (i == 9) {
                        aseVar.setDrawCheckRipple(true);
                        aseVar.d(eve.a6, eve.I6, eve.J6, eve.K6, eve.L6);
                        aseVar.setTypeface(pm.o());
                        aseVar.setHeight(56);
                    }
                    bh5Var = aseVar;
                    break;
                case 5:
                case 6:
                    vr7Var = new vr7(21, 60, this.x, this.e, i == 6);
                    bh5Var = vr7Var;
                    break;
                case 7:
                case 8:
                case 25:
                default:
                    bh5Var = new mse(context, aveVar);
                    break;
                case 10:
                    sg3 sg3Var = new sg3(context);
                    sg3Var.f = 23;
                    TextView textView = new TextView(context);
                    sg3Var.b = textView;
                    fwe.X(textView, eve.A6, null);
                    qm8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((md6.a0 ? 5 : 3) | 16);
                    boolean z2 = md6.a0;
                    sg3Var.addView(textView, f2i.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    sg3Var.c = textView2;
                    fwe.X(textView2, eve.C6, null);
                    qm8.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((md6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    sg3Var.addView(textView2, f2i.d(-2, -1.0f, (md6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    sg3Var.d = radioButton;
                    radioButton.setSize(pm.M(20.0f));
                    fwe.O(radioButton, eve.a7, eve.b7, null);
                    sg3Var.addView(radioButton, f2i.d(22, 22.0f, (md6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    sg3Var.b();
                    sg3Var.setHorizontalPadding(21);
                    bh5Var = sg3Var;
                    break;
                case 11:
                case 12:
                    vhf vhfVar = new vhf(context, 6, i != 12 ? 0 : 3, false);
                    vhfVar.setSelfAsSavedMessages(true);
                    bh5Var = vhfVar;
                    break;
                case 13:
                    bh5Var2 = new vhf(6, 0, null, this.e, false, true);
                    bh5Var = bh5Var2;
                    break;
                case 14:
                    bh5Var = new jla(context, aveVar);
                    break;
                case 15:
                    bh5Var = new lla(context, aveVar);
                    break;
                case 16:
                    bh5Var = new k29(aveVar, context, this.Q != null);
                    break;
                case 17:
                    bh5Var = new j29(context, aveVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.I == null) {
                        this.I = new fh0((ave) null);
                    }
                    vr7Var = new sza(this.e, this.f, i - 18, this.I, this.h);
                    bh5Var = vr7Var;
                    break;
                case 24:
                    bh5Var = new yj1(context, aveVar);
                    break;
                case 26:
                    bh5 bh5Var4 = new bh5(this.e, eve.A6, 23, 20, 0, false, false, this.x);
                    bh5Var4.setTextSize(20.0f);
                    bh5Var3 = bh5Var4;
                    bh5Var = bh5Var3;
                    break;
                case 27:
                    i7b i7bVar = new i7b(context, aveVar);
                    i7bVar.d(false, false);
                    bh5Var = i7bVar;
                    break;
                case 28:
                    e99Var = new hgf(context);
                    e99Var.setTag(-33024);
                    bh5Var = e99Var;
                    break;
                case 29:
                    bh5Var = new l51(context, aveVar);
                    break;
                case jq7.S /* 30 */:
                    bh5Var = new bte(context, aveVar);
                    break;
                case 31:
                    if (a89Var != null && a89Var.h1()) {
                        u85 u85Var = new u85(28, aveVar, context);
                        u85Var.setNoBackground(true);
                        bh5Var = u85Var;
                        break;
                    } else {
                        bh5Var = new u85(context, aveVar);
                        break;
                    }
                    break;
                case 32:
                    bh5Var = new ww8(context, null);
                    break;
                case 33:
                    bh5Var = new fg3(context, true);
                    break;
                case 34:
                    fl4 fl4Var = new fl4(context, aveVar);
                    fl4Var.setIsSingleCell(true);
                    bh5Var = fl4Var;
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
                        gg2 gg2Var = new gg2(i2, 21, this.x, this.e, true);
                        gg2Var.getCheckBoxRound().b(eve.P6, eve.a7, eve.e7);
                        bh5Var3 = gg2Var;
                        bh5Var = bh5Var3;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    gg2 gg2Var2 = new gg2(i2, 21, this.x, this.e, true);
                    gg2Var2.getCheckBoxRound().b(eve.P6, eve.a7, eve.e7);
                    bh5Var3 = gg2Var2;
                    bh5Var = bh5Var3;
                case 38:
                    bh5Var = new wk2(context, aveVar);
                    break;
                case 39:
                case 40:
                    bh5Var = new zre(context);
                    break;
                case 42:
                    bh5Var3 = new bh5(this.e, eve.F6, 21, 15, 0, false, true, this.x);
                    bh5Var = bh5Var3;
                    break;
                case 43:
                    bh5Var = new tte(0, aveVar, context);
                    break;
                case 44:
                    bh5Var = new s39(context, false);
                    break;
            }
        } else {
            yef I = zef.I(i);
            bh5Var = I != null ? I.d(context, a89Var, this.f, aveVar) : new View(context);
        }
        if (N(i)) {
            fwe.h(i3, this.S, bh5Var);
        }
        return new k79(bh5Var);
    }

    @Override // d89
    public void y(z89 z89Var) {
        R(z89Var, this.R);
        P(z89Var);
    }
}
