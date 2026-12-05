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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class ahc extends la {
    public mg0 F;
    public xgc J;
    public xgc K;
    public int L;
    public boolean M;
    public yjc N;
    public boolean O;
    public final td9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public yjc w;
    public final hvb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final od P = new od(this, 5);

    public ahc(td9 td9Var, Context context, int i, int i2, boolean z, yjc yjcVar, hvb hvbVar) {
        this.d = td9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = yjcVar;
        this.x = hvbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        qfc H = rfc.H(i);
        return H != null && H.g();
    }

    @Override // sd9
    public boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        rfc G = G(ue9Var.b());
        if (i >= 10000) {
            qfc H = rfc.H(i);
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
                xgc xgcVar = (xgc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(xgcVar.a, xgcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final rfc G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (i < arrayList.size()) {
            return (rfc) arrayList.get(i);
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
            xgc xgcVar = (xgc) arrayList.get(i2);
            if (i >= xgcVar.a && i <= xgcVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return lvb.v0(i, this.x);
    }

    public final boolean J(int i) {
        rfc G = G(i);
        rfc G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        xgc xgcVar = this.K;
        if (xgcVar != null) {
            xgcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        xgc xgcVar = new xgc();
        this.K = xgcVar;
        xgcVar.a = this.E.size();
        xgc xgcVar2 = this.K;
        xgcVar2.b = -1;
        this.I.add(xgcVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        td9 td9Var = this.d;
        if (td9Var != null && td9Var.f1() && td9Var.getSectionsDrawBackground()) {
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
            case rt7.S /* 30 */:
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
        td9 td9Var = this.d;
        if (td9Var == null || !td9Var.e0()) {
            Q(z);
        } else {
            td9Var.post(new z98((byte) 21, (Object) this, z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(ue9 ue9Var) {
        View view = ue9Var.a;
        if (view instanceof evb) {
            ((evb) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = jwb.b;
            if (N(ue9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? lvb.h5 : lvb.d6));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        td9 td9Var = this.d;
        if (td9Var == null || !td9Var.e0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            yjc yjcVar = this.w;
            if (yjcVar != null) {
                yjcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(ue9 ue9Var, boolean z) {
        if (ue9Var != null) {
            View view = ue9Var.a;
            int i = ue9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((p79) view).setReorder(z);
            } else {
                qfc H = rfc.H(i);
                if (H != null) {
                    H.a(this.d, view, G(ue9Var.b()));
                }
            }
        }
    }

    public final void S() {
        td9 td9Var = this.d;
        if (td9Var != null) {
            ArrayList arrayList = td9Var.L2;
            if (arrayList == null) {
                td9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                xgc xgcVar = (xgc) obj;
                td9Var.L2.add(Long.valueOf(pl.w2(xgcVar.a, xgcVar.b)));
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
        yjc yjcVar = this.w;
        if (yjcVar != null) {
            yjcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        xgc xgcVar = this.J;
        if (xgcVar != null) {
            xgcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            xgc xgcVar2 = this.J;
            if (xgcVar2.a == xgcVar2.b) {
                this.H.remove(xgcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        xgc xgcVar = new xgc();
        this.J = xgcVar;
        xgcVar.a = this.E.size() + (this.G ? 1 : 0);
        xgc xgcVar2 = this.J;
        xgcVar2.b = -1;
        this.H.add(xgcVar2);
    }

    @Override // yd9
    public final int b() {
        return this.E.size();
    }

    @Override // yd9
    public final int d(int i) {
        rfc G = G(i);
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
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(ue9 ue9Var, int i) {
        String str;
        tsb tsbVar;
        ImageReceiver imageReceiver;
        long j;
        lr5 lr5Var;
        String str2;
        rfc rfcVar;
        long j2;
        boolean z;
        char c;
        long j3;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        td9 td9Var = this.d;
        hvb hvbVar = this.x;
        rfc G = G(i);
        rfc G2 = G(i + 1);
        rfc G3 = G(i - 1);
        if (G != null) {
            int i4 = ue9Var.f;
            View view = ue9Var.a;
            boolean J = J(i);
            P(ue9Var);
            if (i4 < 10000) {
                long j4 = 0;
                byte b = 2;
                str = "";
                switch (i4) {
                    case -5:
                        ze9 ze9Var = (ze9) view;
                        if (ze9Var.getChildCount() != (G.c == null ? 0 : 1) || ze9Var.getChildAt(0) != G.c) {
                            ze9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                pl.D2(view2);
                                ze9Var.addView(G.c, j0f.c(-1.0f, -1));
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
                                pl.D2(view3);
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? j0f.c(G.A, -1) : j0f.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        wgc wgcVar = (wgc) view;
                        wgcVar.setMinusHeight(G.A);
                        wgcVar.setMinusPadding(q1e.a(G.z, 1));
                        if (wgcVar.getChildCount() != (G.c == null ? 0 : 1) || wgcVar.getChildAt(0) != G.c) {
                            wgcVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                pl.D2(view4);
                                wgcVar.addView(G.c, j0f.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        pj5 pj5Var = (pj5) view;
                        pj5Var.setText(G.m);
                        pj5Var.b(G.g);
                        break;
                    case 2:
                        d5c d5cVar = (d5c) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                d5cVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            d5cVar.getClass();
                            sw6.d0(nic.t0).f2(d5cVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            d5cVar.setEmojiStatic(i5);
                        } else {
                            d5cVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            d5cVar.a(charSequence3, G.p);
                            break;
                        } else {
                            d5cVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        dsb dsbVar = (dsb) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            dsbVar.x = dsbVar.getDefaultImageLeft();
                            dsbVar.s = dsbVar.c(false);
                            gta gtaVar = dsbVar.a;
                            gtaVar.l(charSequence4, false);
                            gtaVar.i(null);
                            vn vnVar = dsbVar.c;
                            dsbVar.R = null;
                            vnVar.c(null, false, true);
                            dsbVar.h.setVisibility(8);
                            vnVar.setVisibility(8);
                            dsbVar.d.setVisibility(8);
                            x89 x89Var = dsbVar.e;
                            x89Var.setVisibility(8);
                            x89Var.setPadding(0, pl.M(7.0f), 0, 0);
                            dsbVar.r = J;
                            dsbVar.setWillNotDraw(!J);
                            Switch r0 = dsbVar.f;
                            if (r0 != null) {
                                r0.setVisibility(8);
                            }
                            dsbVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            dsbVar.x = dsbVar.getDefaultImageLeft();
                            dsbVar.s = dsbVar.c(false);
                            gta gtaVar2 = dsbVar.a;
                            gtaVar2.l(charSequence5, false);
                            gtaVar2.i(null);
                            vn vnVar2 = dsbVar.c;
                            dsbVar.R = null;
                            vnVar2.c(null, false, true);
                            dsbVar.h.setVisibility(8);
                            vnVar2.setVisibility(8);
                            dsbVar.d.setVisibility(8);
                            x89 x89Var2 = dsbVar.e;
                            x89Var2.setVisibility(8);
                            x89Var2.setPadding(0, pl.M(7.0f), 0, 0);
                            dsbVar.r = J;
                            dsbVar.setWillNotDraw(!J);
                            Switch r02 = dsbVar.f;
                            if (r02 != null) {
                                r02.setVisibility(8);
                            }
                            dsbVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    dsbVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        dsbVar.k(charSequence6, J);
                                    } else {
                                        dsbVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                dsbVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    dsbVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    dsbVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = lvb.q6;
                            dsbVar.g(i9, i9);
                        } else if (G.s) {
                            dsbVar.g(lvb.q7, lvb.p7);
                        } else {
                            dsbVar.g(lvb.m6, lvb.G6);
                        }
                        dsbVar.h(45, G.u, true);
                        dsbVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        hsb hsbVar = (hsb) view;
                        if (hsbVar.b == G.d) {
                            hsbVar.setChecked(G.e);
                        }
                        hsbVar.e(null, G.g);
                        hsbVar.f(G.m, G.e, J);
                        hsbVar.b = G.d;
                        if (i4 == 9) {
                            jwb.h(G.e ? lvb.f6 : lvb.e6, null, view);
                            break;
                        }
                        break;
                    case 5:
                        cv7 cv7Var = (cv7) view;
                        CharSequence charSequence9 = G.n;
                        cv7Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((cv7) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            tsb tsbVar2 = (tsb) view;
                            if (TextUtils.isEmpty(G.m)) {
                                tsbVar2.setFixedSize(i4 == 8 ? rt7.w3 : 12);
                                tsbVar2.setText("");
                            } else {
                                tsbVar2.setFixedSize(0);
                                tsbVar2.setText(G.m);
                            }
                            if (G.r) {
                                tsbVar2.setTextGravity(17);
                                tsbVar2.getTextView().setWidth(Math.min(ok5.a(tsbVar2.getText(), tsbVar2.getTextView().getPaint()), pl.q.x - pl.M(60.0f)));
                                tsbVar2.getTextView().setPadding(0, pl.M(17.0f), 0, pl.M(17.0f));
                                tsbVar = tsbVar2;
                            } else {
                                tsbVar2.setTextGravity(8388611);
                                tsbVar2.getTextView().setMinWidth(0);
                                tsbVar2.getTextView().setMaxWidth(pl.q.x);
                                tsbVar2.getTextView().setPadding(0, pl.M(10.0f), 0, pl.M(17.0f));
                                tsbVar = tsbVar2;
                            }
                        } else if (i4 == 38) {
                            cn2 cn2Var = (cn2) view;
                            CharSequence charSequence10 = G.p;
                            boolean z2 = G.f;
                            cn2Var.a.setText(charSequence10);
                            View view5 = cn2Var.b;
                            view5.animate().cancel();
                            view5.animate().rotation(z2 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(j63.h).start();
                            if (G.r) {
                                cn2Var.setColor(lvb.q6);
                                tsbVar = cn2Var;
                            } else if (G.s) {
                                cn2Var.setColor(lvb.p7);
                                tsbVar = cn2Var;
                            } else {
                                cn2Var.setColor(lvb.G6);
                                tsbVar = cn2Var;
                            }
                        } else {
                            tsbVar = null;
                        }
                        boolean z3 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z4 = (G2 == null || K(G2.a)) ? false : true;
                        if (!td9Var.f1()) {
                            Drawable V0 = lvb.V0(this.e, z3 ? z4 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z4 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, lvb.v0(lvb.b7, hvbVar));
                            if (!this.n) {
                                tsbVar.setBackground(V0);
                                break;
                            } else {
                                int i10 = lvb.i5;
                                tsbVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == lvb.v0(i10, hvbVar) ? new zgc(i10, hvbVar) : new ColorDrawable(I(i10)), V0}));
                                break;
                            }
                        } else {
                            tsbVar.setBackground(null);
                            break;
                        }
                        break;
                    case 10:
                        ai3 ai3Var = (ai3) view;
                        int i11 = ai3Var.a;
                        TextView textView = ai3Var.b;
                        TextView textView2 = ai3Var.c;
                        RadioButton radioButton = ai3Var.d;
                        if (i11 == G.d) {
                            radioButton.a(G.e, true);
                            ai3Var.a(G.g, true);
                        } else {
                            ai3Var.a(G.g, false);
                        }
                        boolean isEmpty3 = TextUtils.isEmpty(G.o);
                        CharSequence charSequence11 = G.m;
                        if (isEmpty3) {
                            boolean z5 = G.e;
                            textView2.setVisibility(8);
                            textView.setText(charSequence11);
                            radioButton.a(z5, false);
                            ai3Var.e = J;
                            ai3Var.b();
                            ai3Var.setWillNotDraw(!J);
                        } else {
                            CharSequence charSequence12 = G.o;
                            boolean z6 = G.e;
                            textView2.setVisibility(0);
                            textView2.setText(charSequence12);
                            textView.setText(charSequence11);
                            radioButton.a(z6, false);
                            ai3Var.e = J;
                            ai3Var.b();
                            ai3Var.setWillNotDraw(!J);
                        }
                        ai3Var.a = G.d;
                        break;
                    case 11:
                    case 12:
                        kic kicVar = (kic) view;
                        kicVar.g(i3, G, J);
                        if (i4 == 12) {
                            kicVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        kic kicVar2 = (kic) view;
                        kicVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        kicVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        kicVar2.setAddButtonVisible(!G.e);
                        kicVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        eua euaVar = (eua) view;
                        euaVar.b(G.A, null, G.q);
                        euaVar.setMinAllowedIndex((int) G.C);
                        euaVar.setCallback(new t0c(G, (byte) 4));
                        break;
                    case 15:
                        gua guaVar = (gua) view;
                        guaVar.d(G.A, (fua) G.H, G.D);
                        guaVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        p79 p79Var = (p79) view;
                        p79Var.d.a(G.e, false);
                        p79Var.setReorder(this.O);
                        Object obj3 = G.H;
                        if (obj3 instanceof t79) {
                            p79Var.a((t79) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        o79 o79Var = (o79) view;
                        o79Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof t79) {
                            t79 t79Var = (t79) obj4;
                            pc0 pc0Var = o79Var.a;
                            int[] iArr = o79Var.r;
                            TextView textView3 = o79Var.d;
                            ImageReceiver imageReceiver2 = o79Var.b;
                            int i12 = nic.t0;
                            o79Var.c.setText(kh7.s1(i12).A1(nic.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            e97 e97Var = t79Var.e;
                            if (e97Var != null) {
                                spannableStringBuilder.append(ux3.m(e97Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (t79Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = pl.q.x - pl.M(80.0f);
                                int a = t79Var.a() - 1;
                                int i13 = t0.d;
                                SpannableString spannableString = new SpannableString("+");
                                t0 t0Var = new t0(a);
                                iArr[0] = (int) (t0Var.c.c + pl.M(10.0f));
                                spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, textView3.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
                                if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                                    spannableStringBuilder2.append((CharSequence) "  ");
                                }
                                spannableStringBuilder2.append((CharSequence) spannableString);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            textView3.setText(spannableStringBuilder);
                            TLRPC.MessageMedia n1 = e97.n1(t79Var.e);
                            if (n1 != null) {
                                TLRPC.Photo photo = n1.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = ze4.x(photo.sizes, pl.M(36.0f), true, null, true);
                                    lr5 f = lr5.f(x, n1.photo);
                                    e97 e97Var2 = t79Var.e;
                                    imageReceiver2.c0(f, "36_36", e97Var2.I1, x == null ? 0L : x.size, null, e97Var2, 0);
                                    imageReceiver2.q0(pl.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = n1.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize x2 = ze4.x(document2.thumbs, pl.M(36.0f), true, null, true);
                                        TLRPC.Document document3 = n1.document;
                                        if (x2 == null) {
                                            lr5 b2 = lr5.b(document3);
                                            j = n1.document.size;
                                            str2 = "g";
                                            lr5Var = b2;
                                        } else {
                                            lr5 f2 = lr5.f(x2, document3);
                                            j = x2.size;
                                            lr5Var = f2;
                                            str2 = "36_36";
                                        }
                                        long j5 = j;
                                        e97 e97Var3 = t79Var.e;
                                        imageReceiver3.c0(lr5Var, str2, e97Var3.I1, j5, null, e97Var3, 0);
                                        imageReceiver3.q0(pl.M(6.0f));
                                    }
                                }
                                o79Var.s = J;
                                o79Var.invalidate();
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            pc0Var.q(nic.h(i12).f());
                            imageReceiver.U(nic.h(i12).f(), pc0Var, null);
                            imageReceiver.q0(pl.M(56.0f));
                            o79Var.s = J;
                            o79Var.invalidate();
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        a9b a9bVar = (a9b) view;
                        int i14 = G.A;
                        o8b o8bVar = (o8b) G.H;
                        xp1 xp1Var = new xp1(this, G, b);
                        a9bVar.y = i14;
                        a9bVar.E = xp1Var;
                        a9bVar.e(o8bVar, false);
                        break;
                    case 24:
                        ((hk1) view).set((gk1) G.H);
                        break;
                    case 25:
                        ik1 ik1Var = (ik1) view;
                        TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction = (TL_stats.BroadcastRevenueTransaction) G.H;
                        om omVar = ik1Var.b;
                        hvb hvbVar2 = ik1Var.a;
                        TextView textView4 = ik1Var.c;
                        TextView textView5 = ik1Var.d;
                        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal) {
                            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
                            textView4.setText(ag6.M0(2131748098, null));
                            if (tL_broadcastRevenueTransactionWithdrawal.pending) {
                                textView5.setText(ag6.M0(2131748101, null));
                                z = false;
                                rfcVar = G;
                            } else {
                                z = tL_broadcastRevenueTransactionWithdrawal.failed;
                                rfcVar = G;
                                textView5.setText(ag6.Q(tL_broadcastRevenueTransactionWithdrawal.date).concat(z ? " — ".concat(ag6.M0(2131748102, null)) : ""));
                            }
                            j2 = tL_broadcastRevenueTransactionWithdrawal.amount;
                            c = 65535;
                        } else {
                            rfcVar = G;
                            if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds)) {
                                if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                                    textView4.setText(ag6.M0(2131748099, null));
                                    textView5.setText(ag6.Q(r4.from_date));
                                    j2 = ((TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction).amount;
                                }
                                G = rfcVar;
                                break;
                            } else {
                                textView4.setText(ag6.M0(2131748100, null));
                                textView5.setText(ag6.Q(r4.from_date) + " - " + ag6.Q(r4.to_date));
                                j2 = ((TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction).amount;
                            }
                            z = false;
                            c = 1;
                        }
                        jwb.X(textView5, z ? lvb.p7 : lvb.y6, hvbVar2);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) (c < 0 ? "-" : "+"));
                        spannableStringBuilder3.append((CharSequence) "TON ");
                        spannableStringBuilder3.append((CharSequence) ik1Var.e.format(Math.abs(j2) / 1.0E9d));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder3, ".");
                        if (indexOf >= 0) {
                            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.15f), 0, indexOf + 1, 33);
                        }
                        omVar.setText(jk1.L(spannableStringBuilder3, omVar.getPaint(), 1.1f, pl.M(0.33f), false));
                        jwb.X(omVar, c < 0 ? lvb.q7 : lvb.l8, hvbVar2);
                        ik1Var.f = J;
                        ik1Var.setWillNotDraw(!J);
                        G = rfcVar;
                    case 27:
                        ehb ehbVar = (ehb) view;
                        long j6 = ehbVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof TLRPC.User)) {
                            if (obj5 instanceof TLRPC.Chat) {
                                j3 = -((TLRPC.Chat) obj5).id;
                            }
                            boolean z7 = j6 != j4;
                            ehbVar.d(false, true);
                            ehbVar.set(G.H);
                            ehbVar.f.setVisibility(8);
                            ehbVar.h.setVisibility(0);
                            ehbVar.c(G.e, z7);
                            ehbVar.setDivider(J);
                            break;
                        } else {
                            j3 = ((TLRPC.User) obj5).id;
                        }
                        j4 = j3;
                        if (j6 != j4) {
                        }
                        ehbVar.d(false, true);
                        ehbVar.set(G.H);
                        ehbVar.f.setVisibility(8);
                        ehbVar.h.setVisibility(0);
                        ehbVar.c(G.e, z7);
                        ehbVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            jwb.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            jwb.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((ygc) view).setHeight(G.A);
                        break;
                    case 29:
                        k51 k51Var = (k51) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof l51) {
                            gta gtaVar3 = k51Var.c;
                            ywa ywaVar = k51Var.b;
                            k51Var.e = J;
                            TL_account.TL_businessChatLink tL_businessChatLink = ((l51) obj6).a;
                            k51Var.f = tL_businessChatLink;
                            boolean isEmpty4 = TextUtils.isEmpty(tL_businessChatLink.title);
                            gta gtaVar4 = k51Var.a;
                            TL_account.TL_businessChatLink tL_businessChatLink2 = k51Var.f;
                            if (isEmpty4) {
                                String str4 = tL_businessChatLink2.link;
                                q51[] q51VarArr = q51.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                gtaVar4.l(str4, false);
                            } else {
                                gtaVar4.l(tL_businessChatLink2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(k51Var.f.message);
                            TL_account.TL_businessChatLink tL_businessChatLink3 = k51Var.f;
                            sw6.h(tL_businessChatLink3.entities, tL_businessChatLink3.message, spannableStringBuilder4, -1);
                            CharSequence m = ux3.m(spannableStringBuilder4, ywaVar.getPaint().getFontMetricsInt(), false, null, 0);
                            e97.C5(m, k51Var.f.entities, ywaVar.getPaint().getFontMetricsInt(), false);
                            ywaVar.setText(m);
                            int i15 = k51Var.f.views;
                            if (i15 == 0) {
                                gtaVar3.l(ag6.a0(null, null, 2131747905, new Object[0]), false);
                            } else {
                                gtaVar3.l(ag6.G(i15, "Clicks", new Object[0]), false);
                            }
                            gtaVar3.requestLayout();
                            k51Var.invalidate();
                            break;
                        }
                        break;
                    case rt7.S /* 30 */:
                        itb itbVar = (itb) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        itbVar.b.l(charSequence14, false);
                        itbVar.a.setImageResource(i16);
                        itbVar.setDivider(J);
                        jwb.h(lvb.h5, this.P, itbVar);
                        break;
                    case 31:
                        q95 q95Var = (q95) view;
                        if (!TextUtils.equals(q95Var.getText(), G.m)) {
                            q95Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            q95Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        t19 t19Var = (t19) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof TLRPC.User) && (i2 = ((TLRPC.User) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = ag6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof TLRPC.Chat)) {
                                }
                                String str5 = str;
                                boolean z8 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof fkc) {
                                }
                                t19Var.D0 = z8;
                                t19Var.E0 = r11;
                                t19Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                t19Var.x(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                t19Var.w(G.e, false);
                                t19Var.N = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str52 = str;
                            boolean z82 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof fkc) {
                            }
                            t19Var.D0 = z82;
                            t19Var.E0 = r11;
                            t19Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            t19Var.x(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            t19Var.w(G.e, false);
                            t19Var.N = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof TLRPC.User ? bjc.p((TLRPC.User) obj7) : obj7 instanceof TLRPC.Chat ? ne2.K((TLRPC.Chat) obj7, false) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof TLRPC.Chat)) {
                                        TLRPC.Chat chat = (TLRPC.Chat) obj7;
                                        if (chat.participants_count != 0) {
                                            String H = (!ne2.T(chat) || chat.megagroup) ? ag6.H(' ', "Members", chat.participants_count) : ag6.H(' ', "Subscribers", chat.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str = chat.title;
                                    } else if (obj7 instanceof TLRPC.User) {
                                        str = bjc.r((TLRPC.User) obj7);
                                    }
                                    String str522 = str;
                                    boolean z822 = G.u;
                                    Object obj822 = G.I;
                                    fkc fkcVar = obj822 instanceof fkc ? (fkc) obj822 : null;
                                    t19Var.D0 = z822;
                                    t19Var.E0 = fkcVar;
                                    t19Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    t19Var.x(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    t19Var.w(G.e, false);
                                    t19Var.N = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str5222 = str;
                            boolean z8222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof fkc) {
                            }
                            t19Var.D0 = z8222;
                            t19Var.E0 = fkcVar;
                            t19Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            t19Var.x(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            t19Var.w(G.e, false);
                            t19Var.N = J;
                        }
                        break;
                    case 33:
                        mh3 mh3Var = (mh3) view;
                        Object obj9 = G.H;
                        e97 e97Var4 = obj9 instanceof e97 ? (e97) obj9 : null;
                        mh3Var.t2 = J;
                        if (e97Var4 != null) {
                            mh3Var.e0(e97.B0(e97Var4.k), e97Var4, e97Var4.k.date, false, false);
                            break;
                        } else {
                            mh3Var.e0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((vn4) view).setViewType(G.A);
                        break;
                    case 35:
                    case 36:
                    case 41:
                        ii2 ii2Var = (ii2) view;
                        ii2Var.setPad(G.i);
                        ii2Var.e(G.m, "", G.e, J, ii2Var.a == G.d);
                        ii2Var.a = G.d;
                        ii2Var.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 36 || i4 == 41) {
                            boolean z9 = G.f;
                            CharSequence charSequence16 = G.p;
                            View.OnClickListener onClickListener = G.E;
                            hi2 hi2Var = ii2Var.w;
                            if (hi2Var != null) {
                                vn vnVar3 = (vn) hi2Var.c;
                                vnVar3.a();
                                vnVar3.setText(charSequence16);
                                View view6 = hi2Var.d;
                                view6.animate().cancel();
                                view6.animate().rotation(z9 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(j63.h).start();
                                if (onClickListener != null) {
                                    hi2Var.setOnClickListener(onClickListener);
                                    break;
                                }
                            }
                        }
                        break;
                    case 37:
                        ii2 ii2Var2 = (ii2) view;
                        ii2Var2.setPad(G.i);
                        ii2Var2.setUserOrChat((TLObject) G.H);
                        ii2Var2.c(G.e, ii2Var2.a == G.d);
                        ii2Var2.a = G.d;
                        ii2Var2.setNeedDivider(J);
                        break;
                    case 39:
                    case 40:
                        gsb gsbVar = (gsb) view;
                        gsbVar.d(G.m.toString(), G.e, J, gsbVar.a == G.d);
                        gsbVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = gsbVar.getCheckBox();
                        int i17 = G.A == 0 ? lvb.M6 : lvb.r7;
                        int i18 = lvb.N6;
                        int i19 = lvb.d6;
                        checkBox.d(i17, i18, i19, i19);
                        gsbVar.a = G.d;
                        gsbVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                gsbVar.a(new q0c((Object) G, (Object) gsbVar, (byte) 18), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = gsbVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        pj5 pj5Var2 = (pj5) view;
                        pj5Var2.c(G.p, pj5Var2.a == G.d);
                        pj5Var2.a = G.d;
                        break;
                    case 43:
                        bub bubVar = (bub) view;
                        bubVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                bubVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                bubVar.b(charSequence17, J);
                            }
                        }
                        bubVar.setIcon(G.k);
                        break;
                    case 44:
                        ((a99) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                qfc H2 = rfc.H(i4);
                if (H2 != null) {
                    H2.b(ue9Var.a, G, J, this, td9Var instanceof fhc ? (fhc) td9Var : null);
                }
            }
            fkc fkcVar2 = G.G;
            if (fkcVar2 != null) {
                fkcVar2.a(view);
            }
        }
    }

    @Override // yd9
    public ue9 x(ViewGroup viewGroup, int i) {
        View ze9Var;
        View pj5Var;
        View pj5Var2;
        hsb hsbVar;
        View view;
        int i2;
        boolean z = this.n;
        int i3 = z ? lvb.h5 : lvb.d6;
        td9 td9Var = this.d;
        hvb hvbVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            byte b = 21;
            int i4 = 8;
            switch (i) {
                case -5:
                    ze9Var = new ze9(context);
                    ze9Var.setTag(-33024);
                    pj5Var = ze9Var;
                    break;
                case -4:
                case -1:
                    ze9Var = new yx8(context, (byte) 20);
                    if (i == -4) {
                        ze9Var.setTag(-33024);
                    }
                    pj5Var = ze9Var;
                    break;
                case -3:
                    wgc wgcVar = new wgc(context);
                    wgcVar.a = 0;
                    pj5Var = wgcVar;
                    break;
                case -2:
                    pj5Var = new yx8(context, b);
                    break;
                case 0:
                    if (!z) {
                        pj5Var = new pj5(context, hvbVar);
                        break;
                    } else {
                        pj5Var = new pj5(this.e, lvb.L6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    pj5Var2 = new pj5(this.e, lvb.G6, 17, 15, false, this.x);
                    pj5Var = pj5Var2;
                    break;
                case 2:
                    pj5Var = new d5c(context, hvbVar);
                    break;
                case 3:
                    dsb dsbVar = new dsb(context, hvbVar);
                    dsbVar.setCompactLayout(this.s);
                    pj5Var = dsbVar;
                    break;
                case 4:
                case 9:
                    hsb hsbVar2 = new hsb(context, hvbVar);
                    if (i == 9) {
                        hsbVar2.setDrawCheckRipple(true);
                        hsbVar = hsbVar2;
                        hsbVar.d(lvb.g6, lvb.O6, lvb.P6, lvb.Q6, lvb.R6);
                        hsbVar.setTypeface(pl.o());
                        hsbVar.setHeight(56);
                    } else {
                        hsbVar = hsbVar2;
                    }
                    pj5Var = hsbVar;
                    break;
                case 5:
                case 6:
                    pj5Var = new cv7(this.e, 21, 60, i == 6, this.x);
                    break;
                case 7:
                case 8:
                default:
                    pj5Var = new tsb(context, hvbVar);
                    break;
                case 10:
                    ai3 ai3Var = new ai3(context);
                    ai3Var.f = 23;
                    TextView textView = new TextView(context);
                    ai3Var.b = textView;
                    jwb.X(textView, lvb.G6, null);
                    xq8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((ag6.a0 ? 5 : 3) | 16);
                    boolean z2 = ag6.a0;
                    ai3Var.addView(textView, j0f.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    ai3Var.c = textView2;
                    jwb.X(textView2, lvb.I6, null);
                    xq8.w(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((ag6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    ai3Var.addView(textView2, j0f.d(-2, -1.0f, (ag6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    ai3Var.d = radioButton;
                    radioButton.setSize(pl.M(20.0f));
                    jwb.O(radioButton, lvb.g7, lvb.h7, null);
                    ai3Var.addView(radioButton, j0f.d(22, 22.0f, (ag6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    ai3Var.b();
                    ai3Var.setHorizontalPadding(21);
                    pj5Var = ai3Var;
                    break;
                case 11:
                case 12:
                    kic kicVar = new kic(context, 6, i != 12 ? 0 : 3, false);
                    kicVar.setSelfAsSavedMessages(true);
                    pj5Var = kicVar;
                    break;
                case 13:
                    pj5Var2 = new kic(6, 0, null, this.e, false, true);
                    pj5Var = pj5Var2;
                    break;
                case 14:
                    pj5Var = new eua(context, hvbVar);
                    break;
                case 15:
                    pj5Var = new gua(context, hvbVar);
                    break;
                case 16:
                    pj5Var = new p79(hvbVar, context, this.N != null);
                    break;
                case 17:
                    pj5Var = new o79(context, hvbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new mg0((hvb) null);
                    }
                    view = new a9b(this.e, this.f, i - 18, this.F, this.h);
                    pj5Var = view;
                    break;
                case 24:
                    pj5Var = new hk1(context, hvbVar);
                    break;
                case 25:
                    pj5Var = new ik1(context, hvbVar);
                    break;
                case 26:
                    pj5 pj5Var3 = new pj5(this.e, lvb.G6, 23, 20, 0, false, false, this.x);
                    pj5Var3.setTextSize(20.0f);
                    pj5Var = pj5Var3;
                    break;
                case 27:
                    ehb ehbVar = new ehb(context, hvbVar);
                    ehbVar.d(false, false);
                    pj5Var = ehbVar;
                    break;
                case 28:
                    ze9Var = new ygc(context);
                    ze9Var.setTag(-33024);
                    pj5Var = ze9Var;
                    break;
                case 29:
                    pj5Var = new k51(context, hvbVar);
                    break;
                case rt7.S /* 30 */:
                    pj5Var = new itb(context, hvbVar);
                    break;
                case 31:
                    if (td9Var != null && td9Var.f1()) {
                        q95 q95Var = new q95(28, hvbVar, context);
                        q95Var.setNoBackground(true);
                        pj5Var = q95Var;
                        break;
                    } else {
                        pj5Var = new q95(context, hvbVar);
                        break;
                    }
                case 32:
                    pj5Var = new t19(context, null);
                    break;
                case 33:
                    pj5Var = new mh3(context, true);
                    break;
                case 34:
                    vn4 vn4Var = new vn4(context, hvbVar);
                    vn4Var.setIsSingleCell(true);
                    pj5Var = vn4Var;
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
                        ii2 ii2Var = new ii2(this.e, i2, 21, true, this.x);
                        ii2Var.getCheckBoxRound().b(lvb.V6, lvb.g7, lvb.k7);
                        view = ii2Var;
                        pj5Var = view;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    ii2 ii2Var2 = new ii2(this.e, i2, 21, true, this.x);
                    ii2Var2.getCheckBoxRound().b(lvb.V6, lvb.g7, lvb.k7);
                    view = ii2Var2;
                    pj5Var = view;
                case 38:
                    pj5Var = new cn2(context, hvbVar);
                    break;
                case 39:
                case 40:
                    pj5Var = new gsb(context);
                    break;
                case 42:
                    pj5Var = new pj5(this.e, lvb.L6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    pj5Var = new bub(0, hvbVar, context);
                    break;
                case 44:
                    pj5Var = new a99(context, false);
                    break;
            }
        } else {
            qfc H = rfc.H(i);
            pj5Var = H != null ? H.d(context, td9Var, this.f, hvbVar) : new View(context);
        }
        if (N(i)) {
            jwb.h(i3, this.P, pj5Var);
        }
        return new dd9(pj5Var);
    }

    @Override // yd9
    public void y(ue9 ue9Var) {
        R(ue9Var, this.O);
        P(ue9Var);
    }
}
