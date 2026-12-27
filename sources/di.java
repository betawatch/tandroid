// default package

import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class di implements ege {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ di(int i, int i2, tj tjVar, vj vjVar, int i3, uj ujVar) {
        this.b = i;
        this.c = i2;
        this.e = tjVar;
        this.f = vjVar;
        this.d = i3;
        this.g = ujVar;
    }

    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.String, ve] */
    /* JADX WARN: Type inference failed for: r5v29 */
    @Override // ege
    public final void a(Object obj) {
        int i;
        int i2;
        ?? r5;
        AlertDialog$Builder alertDialog$Builder;
        AlertDialog$Builder alertDialog$Builder2;
        h1c h1cVar;
        byte b = this.a;
        Object obj2 = this.g;
        Object obj3 = this.f;
        int i3 = this.d;
        int i4 = this.c;
        int i5 = this.b;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                tj tjVar = (tj) callback;
                vj vjVar = (vj) obj3;
                uj ujVar = (uj) obj2;
                Boolean bool = (Boolean) obj;
                int i6 = i5 % 60;
                int i7 = (i5 - i6) / 60;
                int i8 = i4 % 60;
                int i9 = (i4 - i8) / 60;
                if (i8 == 0 && i9 > 0) {
                    i9--;
                    i8 = 59;
                }
                if (bool.booleanValue()) {
                    i2 = tjVar.getValue();
                    i = vjVar.getValue();
                } else {
                    i = i3 % 60;
                    i2 = (i3 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                tjVar.setMinValue(i7);
                tjVar.setMaxValue(i9);
                if (i2 > i9) {
                    tjVar.setValue(i9);
                    i2 = i9;
                } else if (i2 < i7) {
                    tjVar.setValue(i7);
                    i2 = i7;
                }
                if (i2 <= i7) {
                    vjVar.setMinValue(i6);
                    vjVar.setMaxValue(i7 == i9 ? i8 : 59);
                } else if (i2 >= i9) {
                    if (i7 != i9) {
                        i6 = 0;
                    }
                    vjVar.setMinValue(i6);
                    vjVar.setMaxValue(i8);
                } else if (i7 == i9) {
                    vjVar.setMinValue(i6);
                    vjVar.setMaxValue(i8);
                } else {
                    vjVar.setMinValue(0);
                    vjVar.setMaxValue(59);
                }
                if (i > vjVar.getMaxValue()) {
                    i = vjVar.getMaxValue();
                    vjVar.setValue(i);
                } else if (i < vjVar.getMinValue()) {
                    i = vjVar.getMinValue();
                    vjVar.setValue(i);
                }
                if (!bool.booleanValue()) {
                    tjVar.setValue(i2);
                    vjVar.setValue(i);
                }
                ujVar.invalidate();
                break;
            default:
                final hdb hdbVar = (hdb) callback;
                final a85[] a85VarArr = (a85[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    hxa hxaVar = new hxa(hdbVar, l, a85VarArr, (byte) 11);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull P0 = wp7.w1(hdbVar.a).P0(-l.longValue());
                        if (P0 == null) {
                            kxc kxcVar = new kxc();
                            kxcVar.channel = wp7.w1(hdbVar.a).j1(-l.longValue());
                            ConnectionsManager.getInstance(hdbVar.a).sendRequest(kxcVar, new z2b(hdbVar, hxaVar, (byte) 2));
                            break;
                        } else if (!P0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, hdbVar.K0, hdbVar.getContext());
                            String M0 = oo6.M0(2131750140, null);
                            df dfVar = alertDialog$Builder2.a;
                            dfVar.V = M0;
                            dfVar.X = oo6.M0(2131750141, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User b2 = wp7.w1(hdbVar.a).b2(l);
                        TLRPC.UserFull c2 = wp7.w1(hdbVar.a).c2(l.longValue());
                        if (c2 != null && (h1cVar = c2.disallowed_stargifts) != null && h1cVar.disallow_unique_stargifts) {
                            w50.w(oo6.a0(null, null, 2131743191, cm3.s(l.longValue())), new w51(a85VarArr[0].c, hdbVar.K0), R.raw.error, 36);
                            break;
                        } else if (c2 == null && b2 != null) {
                            hid hidVar = new hid();
                            hidVar.id = wp7.w1(hdbVar.a).u1(b2);
                            ConnectionsManager.getInstance(hdbVar.a).sendRequest(hidVar, new rw0((Object) hdbVar, (Object) a85VarArr, (Object) l, (Object) hxaVar, (byte) 21));
                            break;
                        }
                    }
                    hxaVar.run();
                    break;
                } else if (i5 >= i4) {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, hdbVar.K0, hdbVar.getContext());
                        String M02 = oo6.M0(2131749982, null);
                        df dfVar2 = alertDialog$Builder3.a;
                        dfVar2.V = M02;
                        dfVar2.X = oo6.M0(2131749981, null);
                        String A = c.F(hdbVar.a).A();
                        LinearLayout linearLayout = new LinearLayout(hdbVar.getContext());
                        linearLayout.setOrientation(1);
                        if (!TextUtils.isEmpty(A)) {
                            TextView textView = new TextView(hdbVar.getContext());
                            textView.setTypeface(an.r1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(an.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, an.M(14.0f), 0, an.M(14.0f));
                            int i10 = fqd.d5;
                            int u0 = fqd.u0(i10, hdbVar.K0);
                            ShapeDrawable Z = fqd.Z(an.M(20.0f), fqd.q1(0.045f, u0));
                            drd K = hrd.K(0.045f, i10);
                            bqd bqdVar = hdbVar.K0;
                            textView.setBackground(Z);
                            hrd.j(textView, Z, K, null, bqdVar);
                            int u02 = fqd.u0(fqd.l5, hdbVar.K0);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            int length = (A.length() + 3) / 4;
                            for (int i11 = 0; i11 < length; i11++) {
                                if (i11 > 0) {
                                    spannableStringBuilder.append((CharSequence) (i11 % 4 == 0 ? "\n" : " "));
                                }
                                int length2 = spannableStringBuilder.length();
                                int i12 = i11 << 2;
                                spannableStringBuilder.append((CharSequence) A, i12, Math.min(A.length(), i12 + 4));
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(((i11 / 4) + (i11 % 4)) % 2 == 0 ? u0 : u02), length2, spannableStringBuilder.length(), 33);
                            }
                            textView.setText(spannableStringBuilder);
                            linearLayout.addView(textView, hyg.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(hdbVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        hrd.X(textView2, fqd.d5, hdbVar.K0);
                        dd9.p(textView2, 17, null, 2131749986);
                        linearLayout.addView(textView2, hyg.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(hdbVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i13 = fqd.l5;
                        hdbVar.Y0(linearLayout2, R.drawable.msg_settings, 14, i13, oo6.M0(2131745051, null), true);
                        hdbVar.Y0(linearLayout2, R.drawable.mini_gram_14, 15, fqd.xi, oo6.M0(2131742638, null), true);
                        hdbVar.Y0(linearLayout2, R.drawable.menu_gift, 14, i13, oo6.M0(2131742613, null), false);
                        linearLayout.addView(linearLayout2, hyg.t(-2, -2, 1, 0, 7, 0, 3));
                        hdbVar.B3 = true;
                        zk2 zk2Var = new zk2(1, hdbVar.K0, hdbVar.getContext());
                        int i14 = fqd.c6;
                        f3a d0 = fqd.d0(fqd.u0(i14, hdbVar.K0), 7, an.M(12.0f));
                        drd M = hrd.M(i14);
                        bqd bqdVar2 = hdbVar.K0;
                        zk2Var.setBackground(d0);
                        hrd.j(zk2Var, d0, null, M, bqdVar2);
                        zk2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zk2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (oo6.a0 ? 5 : 3) | 16;
                        zk2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        zk2Var.e(oo6.M0(2131750016, null), "", true, false, false);
                        zk2Var.setPadding(oo6.a0 ? an.M(4.0f) : 0, an.M(12.0f), oo6.a0 ? 0 : an.M(4.0f), an.M(12.0f));
                        zk2Var.setOnClickListener(new o59(hdbVar, zk2Var, (byte) 21));
                        linearLayout.addView(zk2Var, hyg.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        dfVar2.K = (byte) 20;
                        r5 = 0;
                        final byte b3 = 0;
                        alertDialog$Builder3.j(oo6.M0(2131749987, null), new ve() { // from class: eab
                            @Override // ve
                            public final void o(df dfVar3, int i15) {
                                byte b4 = b3;
                                a85[] a85VarArr2 = a85VarArr;
                                hdb hdbVar2 = hdbVar;
                                switch (b4) {
                                    case 0:
                                        e31 h = dfVar3.h(i15, true, true);
                                        a85 a85Var = a85VarArr2[0];
                                        Objects.requireNonNull(a85Var);
                                        hdbVar2.C2(true, dfVar3, h, new p75(a85Var, (byte) 1));
                                        break;
                                    default:
                                        e31 h2 = dfVar3.h(i15, true, true);
                                        a85 a85Var2 = a85VarArr2[0];
                                        Objects.requireNonNull(a85Var2);
                                        hdbVar2.C2(false, dfVar3, h2, new p75(a85Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(hdbVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new icb(hdbVar.getContext(), tL_starGiftUnique), hyg.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(hdbVar.getContext());
                        int i15 = fqd.d5;
                        jl4.w(textView3, i15, hdbVar.K0, 1, 20.0f);
                        textView3.setText(oo6.M0(2131750090, null));
                        linearLayout3.addView(textView3, hyg.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(hdbVar.getContext());
                        hrd.X(textView4, i15, hdbVar.K0);
                        textView4.setTextSize(1, 16.0f);
                        dd9.q(null, null, 2131750091, new Object[]{hdbVar.r1()}, textView4);
                        linearLayout3.addView(textView4, hyg.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, hdbVar.K0, hdbVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r5 = 0;
                        final byte b4 = 1;
                        alertDialog$Builder4.j(oo6.M0(2131750092, null), new ve() { // from class: eab
                            @Override // ve
                            public final void o(df dfVar3, int i152) {
                                byte b42 = b4;
                                a85[] a85VarArr2 = a85VarArr;
                                hdb hdbVar2 = hdbVar;
                                switch (b42) {
                                    case 0:
                                        e31 h = dfVar3.h(i152, true, true);
                                        a85 a85Var = a85VarArr2[0];
                                        Objects.requireNonNull(a85Var);
                                        hdbVar2.C2(true, dfVar3, h, new p75(a85Var, (byte) 1));
                                        break;
                                    default:
                                        e31 h2 = dfVar3.h(i152, true, true);
                                        a85 a85Var2 = a85VarArr2[0];
                                        Objects.requireNonNull(a85Var2);
                                        hdbVar2.C2(false, dfVar3, h2, new p75(a85Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    g09.z(r5, 2131752532, alertDialog$Builder, r5);
                    break;
                } else {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, hdbVar.K0, hdbVar.getContext());
                    String M03 = oo6.M0(2131750085, null);
                    df dfVar3 = alertDialog$Builder2.a;
                    dfVar3.V = M03;
                    dfVar3.X = oo6.G(Math.max(1, i3), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                }
                w50.v(null, 2131747396, alertDialog$Builder2, null);
                break;
        }
    }

    public /* synthetic */ di(hdb hdbVar, int i, int i2, int i3, a85[] a85VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = hdbVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = a85VarArr;
        this.g = tL_starGiftUnique;
    }
}
