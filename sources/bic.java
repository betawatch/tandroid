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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class bic extends oa {
    public wg0 F;
    public yhc J;
    public yhc K;
    public int L;
    public boolean M;
    public zkc N;
    public boolean O;
    public final hf9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public zkc w;
    public final iwb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final zd P = new zd(this, 5);

    public bic(hf9 hf9Var, Context context, int i, int i2, boolean z, zkc zkcVar, iwb iwbVar) {
        this.d = hf9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = zkcVar;
        this.x = iwbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        rgc H = sgc.H(i);
        return H != null && H.g();
    }

    @Override // gf9
    public boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        sgc G = G(ig9Var.b());
        if (i >= 10000) {
            rgc H = sgc.H(i);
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
                yhc yhcVar = (yhc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(yhcVar.a, yhcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final sgc G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (i < arrayList.size()) {
            return (sgc) arrayList.get(i);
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
            yhc yhcVar = (yhc) arrayList.get(i2);
            if (i >= yhcVar.a && i <= yhcVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return nwb.w0(i, this.x);
    }

    public final boolean J(int i) {
        sgc G = G(i);
        sgc G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        yhc yhcVar = this.K;
        if (yhcVar != null) {
            yhcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        yhc yhcVar = new yhc();
        this.K = yhcVar;
        yhcVar.a = this.E.size();
        yhc yhcVar2 = this.K;
        yhcVar2.b = -1;
        this.I.add(yhcVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        hf9 hf9Var = this.d;
        if (hf9Var != null && hf9Var.g1() && hf9Var.getSectionsDrawBackground()) {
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
            case dv7.S /* 30 */:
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
        hf9 hf9Var = this.d;
        if (hf9Var == null || !hf9Var.e0()) {
            Q(z);
        } else {
            hf9Var.post(new lb8((byte) 21, (Object) this, z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(ig9 ig9Var) {
        View view = ig9Var.a;
        if (view instanceof fwb) {
            ((fwb) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = lxb.b;
            if (N(ig9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? nwb.h5 : nwb.d6));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        hf9 hf9Var = this.d;
        if (hf9Var == null || !hf9Var.e0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            zkc zkcVar = this.w;
            if (zkcVar != null) {
                zkcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(ig9 ig9Var, boolean z) {
        if (ig9Var != null) {
            View view = ig9Var.a;
            int i = ig9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((d99) view).setReorder(z);
            } else {
                rgc H = sgc.H(i);
                if (H != null) {
                    H.a(this.d, view, G(ig9Var.b()));
                }
            }
        }
    }

    public final void S() {
        hf9 hf9Var = this.d;
        if (hf9Var != null) {
            ArrayList arrayList = hf9Var.L2;
            if (arrayList == null) {
                hf9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                yhc yhcVar = (yhc) obj;
                hf9Var.L2.add(Long.valueOf(bm.x2(yhcVar.a, yhcVar.b)));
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
        zkc zkcVar = this.w;
        if (zkcVar != null) {
            zkcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        yhc yhcVar = this.J;
        if (yhcVar != null) {
            yhcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            yhc yhcVar2 = this.J;
            if (yhcVar2.a == yhcVar2.b) {
                this.H.remove(yhcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        yhc yhcVar = new yhc();
        this.J = yhcVar;
        yhcVar.a = this.E.size() + (this.G ? 1 : 0);
        yhc yhcVar2 = this.J;
        yhcVar2.b = -1;
        this.H.add(yhcVar2);
    }

    @Override // mf9
    public final int b() {
        return this.E.size();
    }

    @Override // mf9
    public final int d(int i) {
        sgc G = G(i);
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
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(ig9 ig9Var, int i) {
        String str;
        wtb wtbVar;
        ImageReceiver imageReceiver;
        long j;
        ws5 ws5Var;
        String str2;
        sgc sgcVar;
        long j2;
        boolean z;
        char c;
        long j3;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        hf9 hf9Var = this.d;
        iwb iwbVar = this.x;
        sgc G = G(i);
        sgc G2 = G(i + 1);
        sgc G3 = G(i - 1);
        if (G != null) {
            int i4 = ig9Var.f;
            View view = ig9Var.a;
            boolean J = J(i);
            P(ig9Var);
            if (i4 < 10000) {
                long j4 = 0;
                byte b = 2;
                str = "";
                switch (i4) {
                    case -5:
                        ng9 ng9Var = (ng9) view;
                        if (ng9Var.getChildCount() != (G.c == null ? 0 : 1) || ng9Var.getChildAt(0) != G.c) {
                            ng9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                bm.E2(view2);
                                ng9Var.addView(G.c, k1f.c(-1.0f, -1));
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
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? k1f.c(G.A, -1) : k1f.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        xhc xhcVar = (xhc) view;
                        xhcVar.setMinusHeight(G.A);
                        xhcVar.setMinusPadding(o2e.a(G.z, 1));
                        if (xhcVar.getChildCount() != (G.c == null ? 0 : 1) || xhcVar.getChildAt(0) != G.c) {
                            xhcVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                bm.E2(view4);
                                xhcVar.addView(G.c, k1f.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        zk5 zk5Var = (zk5) view;
                        zk5Var.setText(G.m);
                        zk5Var.b(G.g);
                        break;
                    case 2:
                        e6c e6cVar = (e6c) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                e6cVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            e6cVar.getClass();
                            dy6.d0(njc.t0).f2(e6cVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            e6cVar.setEmojiStatic(i5);
                        } else {
                            e6cVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            e6cVar.a(charSequence3, G.p);
                            break;
                        } else {
                            e6cVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        gtb gtbVar = (gtb) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            gtbVar.x = gtbVar.getDefaultImageLeft();
                            gtbVar.s = gtbVar.c(false);
                            qua quaVar = gtbVar.a;
                            quaVar.l(charSequence4, false);
                            quaVar.i(null);
                            io ioVar = gtbVar.c;
                            gtbVar.R = null;
                            ioVar.c(null, false, true);
                            gtbVar.h.setVisibility(8);
                            ioVar.setVisibility(8);
                            gtbVar.d.setVisibility(8);
                            la9 la9Var = gtbVar.e;
                            la9Var.setVisibility(8);
                            la9Var.setPadding(0, bm.M(7.0f), 0, 0);
                            gtbVar.r = J;
                            gtbVar.setWillNotDraw(!J);
                            Switch r0 = gtbVar.f;
                            if (r0 != null) {
                                r0.setVisibility(8);
                            }
                            gtbVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            gtbVar.x = gtbVar.getDefaultImageLeft();
                            gtbVar.s = gtbVar.c(false);
                            qua quaVar2 = gtbVar.a;
                            quaVar2.l(charSequence5, false);
                            quaVar2.i(null);
                            io ioVar2 = gtbVar.c;
                            gtbVar.R = null;
                            ioVar2.c(null, false, true);
                            gtbVar.h.setVisibility(8);
                            ioVar2.setVisibility(8);
                            gtbVar.d.setVisibility(8);
                            la9 la9Var2 = gtbVar.e;
                            la9Var2.setVisibility(8);
                            la9Var2.setPadding(0, bm.M(7.0f), 0, 0);
                            gtbVar.r = J;
                            gtbVar.setWillNotDraw(!J);
                            Switch r02 = gtbVar.f;
                            if (r02 != null) {
                                r02.setVisibility(8);
                            }
                            gtbVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    gtbVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        gtbVar.k(charSequence6, J);
                                    } else {
                                        gtbVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                gtbVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    gtbVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    gtbVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = nwb.q6;
                            gtbVar.g(i9, i9);
                        } else if (G.s) {
                            gtbVar.g(nwb.q7, nwb.p7);
                        } else {
                            gtbVar.g(nwb.m6, nwb.G6);
                        }
                        gtbVar.h(45, G.u, true);
                        gtbVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        ktb ktbVar = (ktb) view;
                        if (ktbVar.b == G.d) {
                            ktbVar.setChecked(G.e);
                        }
                        ktbVar.e(null, G.g);
                        ktbVar.f(G.m, G.e, J);
                        ktbVar.b = G.d;
                        if (i4 == 9) {
                            lxb.h(G.e ? nwb.f6 : nwb.e6, null, view);
                            break;
                        }
                        break;
                    case 5:
                        ow7 ow7Var = (ow7) view;
                        CharSequence charSequence9 = G.n;
                        ow7Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((ow7) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            wtb wtbVar2 = (wtb) view;
                            if (TextUtils.isEmpty(G.m)) {
                                wtbVar2.setFixedSize(i4 == 8 ? dv7.w3 : 12);
                                wtbVar2.setText("");
                            } else {
                                wtbVar2.setFixedSize(0);
                                wtbVar2.setText(G.m);
                            }
                            if (G.r) {
                                wtbVar2.setTextGravity(17);
                                wtbVar2.getTextView().setWidth(Math.min(yl5.a(wtbVar2.getText(), wtbVar2.getTextView().getPaint()), bm.q.x - bm.M(60.0f)));
                                wtbVar2.getTextView().setPadding(0, bm.M(17.0f), 0, bm.M(17.0f));
                                wtbVar = wtbVar2;
                            } else {
                                wtbVar2.setTextGravity(8388611);
                                wtbVar2.getTextView().setMinWidth(0);
                                wtbVar2.getTextView().setMaxWidth(bm.q.x);
                                wtbVar2.getTextView().setPadding(0, bm.M(10.0f), 0, bm.M(17.0f));
                                wtbVar = wtbVar2;
                            }
                        } else if (i4 == 38) {
                            ln2 ln2Var = (ln2) view;
                            CharSequence charSequence10 = G.p;
                            boolean z2 = G.f;
                            ln2Var.a.setText(charSequence10);
                            View view5 = ln2Var.b;
                            view5.animate().cancel();
                            view5.animate().rotation(z2 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(t63.h).start();
                            if (G.r) {
                                ln2Var.setColor(nwb.q6);
                                wtbVar = ln2Var;
                            } else if (G.s) {
                                ln2Var.setColor(nwb.p7);
                                wtbVar = ln2Var;
                            } else {
                                ln2Var.setColor(nwb.G6);
                                wtbVar = ln2Var;
                            }
                        } else {
                            wtbVar = null;
                        }
                        boolean z3 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z4 = (G2 == null || K(G2.a)) ? false : true;
                        if (!hf9Var.g1()) {
                            Drawable W0 = nwb.W0(this.e, z3 ? z4 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z4 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, nwb.w0(nwb.b7, iwbVar));
                            if (!this.n) {
                                wtbVar.setBackground(W0);
                                break;
                            } else {
                                int i10 = nwb.i5;
                                wtbVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == nwb.w0(i10, iwbVar) ? new aic(i10, iwbVar) : new ColorDrawable(I(i10)), W0}));
                                break;
                            }
                        } else {
                            wtbVar.setBackground(null);
                            break;
                        }
                        break;
                    case 10:
                        mi3 mi3Var = (mi3) view;
                        int i11 = mi3Var.a;
                        TextView textView = mi3Var.b;
                        TextView textView2 = mi3Var.c;
                        RadioButton radioButton = mi3Var.d;
                        if (i11 == G.d) {
                            radioButton.a(G.e, true);
                            mi3Var.a(G.g, true);
                        } else {
                            mi3Var.a(G.g, false);
                        }
                        boolean isEmpty3 = TextUtils.isEmpty(G.o);
                        CharSequence charSequence11 = G.m;
                        if (isEmpty3) {
                            boolean z5 = G.e;
                            textView2.setVisibility(8);
                            textView.setText(charSequence11);
                            radioButton.a(z5, false);
                            mi3Var.e = J;
                            mi3Var.b();
                            mi3Var.setWillNotDraw(!J);
                        } else {
                            CharSequence charSequence12 = G.o;
                            boolean z6 = G.e;
                            textView2.setVisibility(0);
                            textView2.setText(charSequence12);
                            textView.setText(charSequence11);
                            radioButton.a(z6, false);
                            mi3Var.e = J;
                            mi3Var.b();
                            mi3Var.setWillNotDraw(!J);
                        }
                        mi3Var.a = G.d;
                        break;
                    case 11:
                    case 12:
                        kjc kjcVar = (kjc) view;
                        kjcVar.g(i3, G, J);
                        if (i4 == 12) {
                            kjcVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        kjc kjcVar2 = (kjc) view;
                        kjcVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        kjcVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        kjcVar2.setAddButtonVisible(!G.e);
                        kjcVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        kva kvaVar = (kva) view;
                        kvaVar.b(G.A, null, G.q);
                        kvaVar.setMinAllowedIndex((int) G.C);
                        kvaVar.setCallback(new j1c(G, (byte) 5));
                        break;
                    case 15:
                        mva mvaVar = (mva) view;
                        mvaVar.d(G.A, (lva) G.H, G.D);
                        mvaVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        d99 d99Var = (d99) view;
                        d99Var.d.a(G.e, false);
                        d99Var.setReorder(this.O);
                        Object obj3 = G.H;
                        if (obj3 instanceof h99) {
                            d99Var.a((h99) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        c99 c99Var = (c99) view;
                        c99Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof h99) {
                            h99 h99Var = (h99) obj4;
                            zc0 zc0Var = c99Var.a;
                            int[] iArr = c99Var.r;
                            TextView textView3 = c99Var.d;
                            ImageReceiver imageReceiver2 = c99Var.b;
                            int i12 = njc.t0;
                            c99Var.c.setText(xi7.s1(i12).A1(njc.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            pa7 pa7Var = h99Var.e;
                            if (pa7Var != null) {
                                spannableStringBuilder.append(dy3.m(pa7Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (h99Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = bm.q.x - bm.M(80.0f);
                                int a = h99Var.a() - 1;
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
                            TLRPC.MessageMedia n1 = pa7.n1(h99Var.e);
                            if (n1 != null) {
                                TLRPC.Photo photo = n1.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = hf4.x(photo.sizes, bm.M(36.0f), true, null, true);
                                    ws5 f = ws5.f(x, n1.photo);
                                    pa7 pa7Var2 = h99Var.e;
                                    imageReceiver2.c0(f, "36_36", pa7Var2.I1, x == null ? 0L : x.size, null, pa7Var2, 0);
                                    imageReceiver2.q0(bm.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = n1.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize x2 = hf4.x(document2.thumbs, bm.M(36.0f), true, null, true);
                                        TLRPC.Document document3 = n1.document;
                                        if (x2 == null) {
                                            ws5 b2 = ws5.b(document3);
                                            j = n1.document.size;
                                            str2 = "g";
                                            ws5Var = b2;
                                        } else {
                                            ws5 f2 = ws5.f(x2, document3);
                                            j = x2.size;
                                            ws5Var = f2;
                                            str2 = "36_36";
                                        }
                                        long j5 = j;
                                        pa7 pa7Var3 = h99Var.e;
                                        imageReceiver3.c0(ws5Var, str2, pa7Var3.I1, j5, null, pa7Var3, 0);
                                        imageReceiver3.q0(bm.M(6.0f));
                                    }
                                }
                                c99Var.s = J;
                                c99Var.invalidate();
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            zc0Var.q(njc.h(i12).f());
                            imageReceiver.U(njc.h(i12).f(), zc0Var, null);
                            imageReceiver.q0(bm.M(56.0f));
                            c99Var.s = J;
                            c99Var.invalidate();
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        fab fabVar = (fab) view;
                        int i14 = G.A;
                        t9b t9bVar = (t9b) G.H;
                        iq1 iq1Var = new iq1(this, G, b);
                        fabVar.y = i14;
                        fabVar.E = iq1Var;
                        fabVar.e(t9bVar, false);
                        break;
                    case 24:
                        ((tk1) view).set((sk1) G.H);
                        break;
                    case 25:
                        uk1 uk1Var = (uk1) view;
                        TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction = (TL_stats.BroadcastRevenueTransaction) G.H;
                        an anVar = uk1Var.b;
                        iwb iwbVar2 = uk1Var.a;
                        TextView textView4 = uk1Var.c;
                        TextView textView5 = uk1Var.d;
                        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal) {
                            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
                            textView4.setText(kh6.M0(2131748090, null));
                            if (tL_broadcastRevenueTransactionWithdrawal.pending) {
                                textView5.setText(kh6.M0(2131748093, null));
                                z = false;
                                sgcVar = G;
                            } else {
                                z = tL_broadcastRevenueTransactionWithdrawal.failed;
                                sgcVar = G;
                                textView5.setText(kh6.Q(tL_broadcastRevenueTransactionWithdrawal.date).concat(z ? " — ".concat(kh6.M0(2131748094, null)) : ""));
                            }
                            j2 = tL_broadcastRevenueTransactionWithdrawal.amount;
                            c = 65535;
                        } else {
                            sgcVar = G;
                            if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds)) {
                                if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                                    textView4.setText(kh6.M0(2131748091, null));
                                    textView5.setText(kh6.Q(r4.from_date));
                                    j2 = ((TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction).amount;
                                }
                                G = sgcVar;
                                break;
                            } else {
                                textView4.setText(kh6.M0(2131748092, null));
                                textView5.setText(kh6.Q(r4.from_date) + " - " + kh6.Q(r4.to_date));
                                j2 = ((TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction).amount;
                            }
                            z = false;
                            c = 1;
                        }
                        lxb.X(textView5, z ? nwb.p7 : nwb.y6, iwbVar2);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) (c < 0 ? "-" : "+"));
                        spannableStringBuilder3.append((CharSequence) "TON ");
                        spannableStringBuilder3.append((CharSequence) uk1Var.e.format(Math.abs(j2) / 1.0E9d));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder3, ".");
                        if (indexOf >= 0) {
                            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.15f), 0, indexOf + 1, 33);
                        }
                        anVar.setText(vk1.L(spannableStringBuilder3, anVar.getPaint(), 1.1f, bm.M(0.33f), false));
                        lxb.X(anVar, c < 0 ? nwb.q7 : nwb.l8, iwbVar2);
                        uk1Var.f = J;
                        uk1Var.setWillNotDraw(!J);
                        G = sgcVar;
                    case 27:
                        jib jibVar = (jib) view;
                        long j6 = jibVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof TLRPC.User)) {
                            if (obj5 instanceof TLRPC.Chat) {
                                j3 = -((TLRPC.Chat) obj5).id;
                            }
                            boolean z7 = j6 != j4;
                            jibVar.d(false, true);
                            jibVar.set(G.H);
                            jibVar.f.setVisibility(8);
                            jibVar.h.setVisibility(0);
                            jibVar.c(G.e, z7);
                            jibVar.setDivider(J);
                            break;
                        } else {
                            j3 = ((TLRPC.User) obj5).id;
                        }
                        j4 = j3;
                        if (j6 != j4) {
                        }
                        jibVar.d(false, true);
                        jibVar.set(G.H);
                        jibVar.f.setVisibility(8);
                        jibVar.h.setVisibility(0);
                        jibVar.c(G.e, z7);
                        jibVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            lxb.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            lxb.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((zhc) view).setHeight(G.A);
                        break;
                    case 29:
                        u51 u51Var = (u51) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof v51) {
                            qua quaVar3 = u51Var.c;
                            dya dyaVar = u51Var.b;
                            u51Var.e = J;
                            TL_account.TL_businessChatLink tL_businessChatLink = ((v51) obj6).a;
                            u51Var.f = tL_businessChatLink;
                            boolean isEmpty4 = TextUtils.isEmpty(tL_businessChatLink.title);
                            qua quaVar4 = u51Var.a;
                            TL_account.TL_businessChatLink tL_businessChatLink2 = u51Var.f;
                            if (isEmpty4) {
                                String str4 = tL_businessChatLink2.link;
                                a61[] a61VarArr = a61.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                quaVar4.l(str4, false);
                            } else {
                                quaVar4.l(tL_businessChatLink2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(u51Var.f.message);
                            TL_account.TL_businessChatLink tL_businessChatLink3 = u51Var.f;
                            dy6.h(tL_businessChatLink3.entities, tL_businessChatLink3.message, spannableStringBuilder4, -1);
                            CharSequence m = dy3.m(spannableStringBuilder4, dyaVar.getPaint().getFontMetricsInt(), false, null, 0);
                            pa7.C5(m, u51Var.f.entities, dyaVar.getPaint().getFontMetricsInt(), false);
                            dyaVar.setText(m);
                            int i15 = u51Var.f.views;
                            if (i15 == 0) {
                                quaVar3.l(kh6.a0(null, null, 2131747897, new Object[0]), false);
                            } else {
                                quaVar3.l(kh6.G(i15, "Clicks", new Object[0]), false);
                            }
                            quaVar3.requestLayout();
                            u51Var.invalidate();
                            break;
                        }
                        break;
                    case dv7.S /* 30 */:
                        lub lubVar = (lub) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        lubVar.b.l(charSequence14, false);
                        lubVar.a.setImageResource(i16);
                        lubVar.setDivider(J);
                        lxb.h(nwb.h5, this.P, lubVar);
                        break;
                    case 31:
                        bb5 bb5Var = (bb5) view;
                        if (!TextUtils.equals(bb5Var.getText(), G.m)) {
                            bb5Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            bb5Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        m39 m39Var = (m39) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof TLRPC.User) && (i2 = ((TLRPC.User) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = kh6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof TLRPC.Chat)) {
                                }
                                String str5 = str;
                                boolean z8 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof glc) {
                                }
                                m39Var.C0 = z8;
                                m39Var.D0 = r11;
                                m39Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                m39Var.x(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                m39Var.w(G.e, false);
                                m39Var.M = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str52 = str;
                            boolean z82 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof glc) {
                            }
                            m39Var.C0 = z82;
                            m39Var.D0 = r11;
                            m39Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            m39Var.x(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            m39Var.w(G.e, false);
                            m39Var.M = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof TLRPC.User ? bkc.p((TLRPC.User) obj7) : obj7 instanceof TLRPC.Chat ? we2.K((TLRPC.Chat) obj7, false) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof TLRPC.Chat)) {
                                        TLRPC.Chat chat = (TLRPC.Chat) obj7;
                                        if (chat.participants_count != 0) {
                                            String H = (!we2.T(chat) || chat.megagroup) ? kh6.H(' ', "Members", chat.participants_count) : kh6.H(' ', "Subscribers", chat.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str = chat.title;
                                    } else if (obj7 instanceof TLRPC.User) {
                                        str = bkc.r((TLRPC.User) obj7);
                                    }
                                    String str522 = str;
                                    boolean z822 = G.u;
                                    Object obj822 = G.I;
                                    glc glcVar = obj822 instanceof glc ? (glc) obj822 : null;
                                    m39Var.C0 = z822;
                                    m39Var.D0 = glcVar;
                                    m39Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    m39Var.x(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    m39Var.w(G.e, false);
                                    m39Var.M = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str5222 = str;
                            boolean z8222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof glc) {
                            }
                            m39Var.C0 = z8222;
                            m39Var.D0 = glcVar;
                            m39Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            m39Var.x(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            m39Var.w(G.e, false);
                            m39Var.M = J;
                        }
                        break;
                    case 33:
                        yh3 yh3Var = (yh3) view;
                        Object obj9 = G.H;
                        pa7 pa7Var4 = obj9 instanceof pa7 ? (pa7) obj9 : null;
                        yh3Var.s2 = J;
                        if (pa7Var4 != null) {
                            yh3Var.d0(pa7.B0(pa7Var4.k), pa7Var4, pa7Var4.k.date, false, false);
                            break;
                        } else {
                            yh3Var.d0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((bo4) view).setViewType(G.A);
                        break;
                    case 35:
                    case 36:
                    case 41:
                        ri2 ri2Var = (ri2) view;
                        ri2Var.setPad(G.i);
                        ri2Var.e(G.m, "", G.e, J, ri2Var.a == G.d);
                        ri2Var.a = G.d;
                        ri2Var.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 36 || i4 == 41) {
                            boolean z9 = G.f;
                            CharSequence charSequence16 = G.p;
                            View.OnClickListener onClickListener = G.E;
                            qi2 qi2Var = ri2Var.w;
                            if (qi2Var != null) {
                                io ioVar3 = (io) qi2Var.c;
                                ioVar3.a();
                                ioVar3.setText(charSequence16);
                                View view6 = qi2Var.d;
                                view6.animate().cancel();
                                view6.animate().rotation(z9 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(t63.h).start();
                                if (onClickListener != null) {
                                    qi2Var.setOnClickListener(onClickListener);
                                    break;
                                }
                            }
                        }
                        break;
                    case 37:
                        ri2 ri2Var2 = (ri2) view;
                        ri2Var2.setPad(G.i);
                        ri2Var2.setUserOrChat((TLObject) G.H);
                        ri2Var2.c(G.e, ri2Var2.a == G.d);
                        ri2Var2.a = G.d;
                        ri2Var2.setNeedDivider(J);
                        break;
                    case 39:
                    case 40:
                        jtb jtbVar = (jtb) view;
                        jtbVar.d(G.m.toString(), G.e, J, jtbVar.a == G.d);
                        jtbVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = jtbVar.getCheckBox();
                        int i17 = G.A == 0 ? nwb.M6 : nwb.r7;
                        int i18 = nwb.N6;
                        int i19 = nwb.d6;
                        checkBox.d(i17, i18, i19, i19);
                        jtbVar.a = G.d;
                        jtbVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                jtbVar.a(new rqb((Object) G, (Object) jtbVar, (byte) 28), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = jtbVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        zk5 zk5Var2 = (zk5) view;
                        zk5Var2.c(G.p, zk5Var2.a == G.d);
                        zk5Var2.a = G.d;
                        break;
                    case 43:
                        evb evbVar = (evb) view;
                        evbVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                evbVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                evbVar.b(charSequence17, J);
                            }
                        }
                        evbVar.setIcon(G.k);
                        break;
                    case 44:
                        ((oa9) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                rgc H2 = sgc.H(i4);
                if (H2 != null) {
                    H2.b(ig9Var.a, G, J, this, hf9Var instanceof gic ? (gic) hf9Var : null);
                }
            }
            glc glcVar2 = G.G;
            if (glcVar2 != null) {
                glcVar2.a(view);
            }
        }
    }

    @Override // mf9
    public ig9 x(ViewGroup viewGroup, int i) {
        View ng9Var;
        View zk5Var;
        View zk5Var2;
        ktb ktbVar;
        View view;
        int i2;
        boolean z = this.n;
        int i3 = z ? nwb.h5 : nwb.d6;
        hf9 hf9Var = this.d;
        iwb iwbVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            byte b = 21;
            int i4 = 8;
            switch (i) {
                case -5:
                    ng9Var = new ng9(context);
                    ng9Var.setTag(-33024);
                    zk5Var = ng9Var;
                    break;
                case -4:
                case -1:
                    ng9Var = new mz8(context, (byte) 20);
                    if (i == -4) {
                        ng9Var.setTag(-33024);
                    }
                    zk5Var = ng9Var;
                    break;
                case -3:
                    xhc xhcVar = new xhc(context);
                    xhcVar.a = 0;
                    zk5Var = xhcVar;
                    break;
                case -2:
                    zk5Var = new mz8(context, b);
                    break;
                case 0:
                    if (!z) {
                        zk5Var = new zk5(context, iwbVar);
                        break;
                    } else {
                        zk5Var = new zk5(this.e, nwb.L6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    zk5Var2 = new zk5(this.e, nwb.G6, 17, 15, false, this.x);
                    zk5Var = zk5Var2;
                    break;
                case 2:
                    zk5Var = new e6c(context, iwbVar);
                    break;
                case 3:
                    gtb gtbVar = new gtb(context, iwbVar);
                    gtbVar.setCompactLayout(this.s);
                    zk5Var = gtbVar;
                    break;
                case 4:
                case 9:
                    ktb ktbVar2 = new ktb(context, iwbVar);
                    if (i == 9) {
                        ktbVar2.setDrawCheckRipple(true);
                        ktbVar = ktbVar2;
                        ktbVar.d(nwb.g6, nwb.O6, nwb.P6, nwb.Q6, nwb.R6);
                        ktbVar.setTypeface(bm.o());
                        ktbVar.setHeight(56);
                    } else {
                        ktbVar = ktbVar2;
                    }
                    zk5Var = ktbVar;
                    break;
                case 5:
                case 6:
                    zk5Var = new ow7(this.e, 21, 60, i == 6, this.x);
                    break;
                case 7:
                case 8:
                default:
                    zk5Var = new wtb(context, iwbVar);
                    break;
                case 10:
                    mi3 mi3Var = new mi3(context);
                    mi3Var.f = 23;
                    TextView textView = new TextView(context);
                    mi3Var.b = textView;
                    lxb.X(textView, nwb.G6, null);
                    js8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((kh6.a0 ? 5 : 3) | 16);
                    boolean z2 = kh6.a0;
                    mi3Var.addView(textView, k1f.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    mi3Var.c = textView2;
                    lxb.X(textView2, nwb.I6, null);
                    js8.w(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((kh6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    mi3Var.addView(textView2, k1f.d(-2, -1.0f, (kh6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    mi3Var.d = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    lxb.O(radioButton, nwb.g7, nwb.h7, null);
                    mi3Var.addView(radioButton, k1f.d(22, 22.0f, (kh6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    mi3Var.b();
                    mi3Var.setHorizontalPadding(21);
                    zk5Var = mi3Var;
                    break;
                case 11:
                case 12:
                    kjc kjcVar = new kjc(context, 6, i != 12 ? 0 : 3, false);
                    kjcVar.setSelfAsSavedMessages(true);
                    zk5Var = kjcVar;
                    break;
                case 13:
                    zk5Var2 = new kjc(6, 0, null, this.e, false, true);
                    zk5Var = zk5Var2;
                    break;
                case 14:
                    zk5Var = new kva(context, iwbVar);
                    break;
                case 15:
                    zk5Var = new mva(context, iwbVar);
                    break;
                case 16:
                    zk5Var = new d99(iwbVar, context, this.N != null);
                    break;
                case 17:
                    zk5Var = new c99(context, iwbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new wg0((iwb) null);
                    }
                    view = new fab(this.e, this.f, i - 18, this.F, this.h);
                    zk5Var = view;
                    break;
                case 24:
                    zk5Var = new tk1(context, iwbVar);
                    break;
                case 25:
                    zk5Var = new uk1(context, iwbVar);
                    break;
                case 26:
                    zk5 zk5Var3 = new zk5(this.e, nwb.G6, 23, 20, 0, false, false, this.x);
                    zk5Var3.setTextSize(20.0f);
                    zk5Var = zk5Var3;
                    break;
                case 27:
                    jib jibVar = new jib(context, iwbVar);
                    jibVar.d(false, false);
                    zk5Var = jibVar;
                    break;
                case 28:
                    ng9Var = new zhc(context);
                    ng9Var.setTag(-33024);
                    zk5Var = ng9Var;
                    break;
                case 29:
                    zk5Var = new u51(context, iwbVar);
                    break;
                case dv7.S /* 30 */:
                    zk5Var = new lub(context, iwbVar);
                    break;
                case 31:
                    if (hf9Var != null && hf9Var.g1()) {
                        bb5 bb5Var = new bb5(28, iwbVar, context);
                        bb5Var.setNoBackground(true);
                        zk5Var = bb5Var;
                        break;
                    } else {
                        zk5Var = new bb5(context, iwbVar);
                        break;
                    }
                case 32:
                    zk5Var = new m39(context, null);
                    break;
                case 33:
                    zk5Var = new yh3(context, true);
                    break;
                case 34:
                    bo4 bo4Var = new bo4(context, iwbVar);
                    bo4Var.setIsSingleCell(true);
                    zk5Var = bo4Var;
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
                        ri2 ri2Var = new ri2(this.e, i2, 21, true, this.x);
                        ri2Var.getCheckBoxRound().b(nwb.V6, nwb.g7, nwb.k7);
                        view = ri2Var;
                        zk5Var = view;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    ri2 ri2Var2 = new ri2(this.e, i2, 21, true, this.x);
                    ri2Var2.getCheckBoxRound().b(nwb.V6, nwb.g7, nwb.k7);
                    view = ri2Var2;
                    zk5Var = view;
                case 38:
                    zk5Var = new ln2(context, iwbVar);
                    break;
                case 39:
                case 40:
                    zk5Var = new jtb(context);
                    break;
                case 42:
                    zk5Var = new zk5(this.e, nwb.L6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    zk5Var = new evb(0, iwbVar, context);
                    break;
                case 44:
                    zk5Var = new oa9(context, false);
                    break;
            }
        } else {
            rgc H = sgc.H(i);
            zk5Var = H != null ? H.d(context, hf9Var, this.f, iwbVar) : new View(context);
        }
        if (N(i)) {
            lxb.h(i3, this.P, zk5Var);
        }
        return new re9(zk5Var);
    }

    @Override // mf9
    public void y(ig9 ig9Var) {
        R(ig9Var, this.O);
        P(ig9Var);
    }
}
