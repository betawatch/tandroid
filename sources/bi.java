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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi implements yjf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ bi(int i, int i2, mj mjVar, oj ojVar, int i3, nj njVar) {
        this.b = i;
        this.c = i2;
        this.e = mjVar;
        this.f = ojVar;
        this.d = i3;
        this.g = njVar;
    }

    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.String, te] */
    /* JADX WARN: Type inference failed for: r5v29 */
    @Override // yjf
    public final void a(Object obj) {
        int i;
        int i2;
        ?? r5;
        AlertDialog$Builder alertDialog$Builder;
        AlertDialog$Builder alertDialog$Builder2;
        ivb ivbVar;
        byte b = this.a;
        Object obj2 = this.g;
        Object obj3 = this.f;
        int i3 = this.d;
        int i4 = this.c;
        int i5 = this.b;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                mj mjVar = (mj) callback;
                oj ojVar = (oj) obj3;
                nj njVar = (nj) obj2;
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
                    i2 = mjVar.getValue();
                    i = ojVar.getValue();
                } else {
                    i = i3 % 60;
                    i2 = (i3 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                mjVar.setMinValue(i7);
                mjVar.setMaxValue(i9);
                if (i2 > i9) {
                    mjVar.setValue(i9);
                    i2 = i9;
                } else if (i2 < i7) {
                    mjVar.setValue(i7);
                    i2 = i7;
                }
                if (i2 <= i7) {
                    ojVar.setMinValue(i6);
                    ojVar.setMaxValue(i7 == i9 ? i8 : 59);
                } else if (i2 >= i9) {
                    if (i7 != i9) {
                        i6 = 0;
                    }
                    ojVar.setMinValue(i6);
                    ojVar.setMaxValue(i8);
                } else if (i7 == i9) {
                    ojVar.setMinValue(i6);
                    ojVar.setMaxValue(i8);
                } else {
                    ojVar.setMinValue(0);
                    ojVar.setMaxValue(59);
                }
                if (i > ojVar.getMaxValue()) {
                    i = ojVar.getMaxValue();
                    ojVar.setValue(i);
                } else if (i < ojVar.getMinValue()) {
                    i = ojVar.getMinValue();
                    ojVar.setValue(i);
                }
                if (!bool.booleanValue()) {
                    mjVar.setValue(i2);
                    ojVar.setValue(i);
                }
                njVar.invalidate();
                break;
            default:
                final zxa zxaVar = (zxa) callback;
                final i15[] i15VarArr = (i15[]) obj3;
                nxc nxcVar = (nxc) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    lea leaVar = new lea(zxaVar, l, i15VarArr, (byte) 13);
                    if (l.longValue() < 0) {
                        lqb P0 = gg7.w1(zxaVar.a).P0(-l.longValue());
                        if (P0 == null) {
                            s2e s2eVar = new s2e();
                            s2eVar.channel = gg7.w1(zxaVar.a).j1(-l.longValue());
                            ConnectionsManager.getInstance(zxaVar.a).sendRequest(s2eVar, new boa(zxaVar, leaVar, (byte) 2));
                            break;
                        } else if (!P0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, zxaVar.K0, zxaVar.getContext());
                            String M0 = rf6.M0(2131750140, null);
                            bf bfVar = alertDialog$Builder2.a;
                            bfVar.V = M0;
                            bfVar.X = rf6.M0(2131750141, null);
                        }
                    } else if (l.longValue() >= 0) {
                        s8d b2 = gg7.w1(zxaVar.a).b2(l);
                        t8d c2 = gg7.w1(zxaVar.a).c2(l.longValue());
                        if (c2 != null && (ivbVar = c2.disallowed_stargifts) != null && ivbVar.disallow_unique_stargifts) {
                            c50.w(rf6.a0(null, null, 2131743155, nth.s(l.longValue())), new j41(i15VarArr[0].c, zxaVar.K0), R.raw.error, 36);
                            break;
                        } else if (c2 == null && b2 != null) {
                            lne lneVar = new lne();
                            lneVar.id = gg7.w1(zxaVar.a).u1(b2);
                            ConnectionsManager.getInstance(zxaVar.a).sendRequest(lneVar, new gv0((Object) zxaVar, (Object) i15VarArr, (Object) l, (Object) leaVar, (byte) 20));
                            break;
                        }
                    }
                    leaVar.run();
                    break;
                } else if (i5 >= i4) {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, zxaVar.K0, zxaVar.getContext());
                        String M02 = rf6.M0(2131749982, null);
                        bf bfVar2 = alertDialog$Builder3.a;
                        bfVar2.V = M02;
                        bfVar2.X = rf6.M0(2131749981, null);
                        String A = c.F(zxaVar.a).A();
                        LinearLayout linearLayout = new LinearLayout(zxaVar.getContext());
                        linearLayout.setOrientation(1);
                        if (!TextUtils.isEmpty(A)) {
                            TextView textView = new TextView(zxaVar.getContext());
                            textView.setTypeface(pm.r1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(pm.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, pm.M(14.0f), 0, pm.M(14.0f));
                            int i10 = ave.d5;
                            int u0 = ave.u0(i10, zxaVar.K0);
                            ShapeDrawable Z = ave.Z(pm.M(20.0f), ave.q1(0.045f, u0));
                            xve K = bwe.K(0.045f, i10);
                            wue wueVar = zxaVar.K0;
                            textView.setBackground(Z);
                            bwe.j(textView, Z, K, null, wueVar);
                            int u02 = ave.u0(ave.l5, zxaVar.K0);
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
                            linearLayout.addView(textView, g2i.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(zxaVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        bwe.X(textView2, ave.d5, zxaVar.K0);
                        dd8.o(textView2, 17, null, 2131749986);
                        linearLayout.addView(textView2, g2i.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(zxaVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i13 = ave.l5;
                        zxaVar.Y0(linearLayout2, R.drawable.msg_settings, 14, i13, rf6.M0(2131745018, null), true);
                        zxaVar.Y0(linearLayout2, R.drawable.mini_gram_14, 15, ave.xi, rf6.M0(2131742601, null), true);
                        zxaVar.Y0(linearLayout2, R.drawable.menu_gift, 14, i13, rf6.M0(2131742576, null), false);
                        linearLayout.addView(linearLayout2, g2i.t(-2, -2, 1, 0, 7, 0, 3));
                        zxaVar.B3 = true;
                        bh2 bh2Var = new bh2(1, zxaVar.K0, zxaVar.getContext());
                        int i14 = ave.c6;
                        rq9 d0 = ave.d0(ave.u0(i14, zxaVar.K0), 7, pm.M(12.0f));
                        xve M = bwe.M(i14);
                        wue wueVar2 = zxaVar.K0;
                        bh2Var.setBackground(d0);
                        bwe.j(bh2Var, d0, null, M, wueVar2);
                        bh2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bh2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (rf6.a0 ? 5 : 3) | 16;
                        bh2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        bh2Var.e(rf6.M0(2131750016, null), "", true, false, false);
                        bh2Var.setPadding(rf6.a0 ? pm.M(4.0f) : 0, pm.M(12.0f), rf6.a0 ? 0 : pm.M(4.0f), pm.M(12.0f));
                        bh2Var.setOnClickListener(new su8(zxaVar, bh2Var, (byte) 19));
                        linearLayout.addView(bh2Var, g2i.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        bfVar2.K = (byte) 20;
                        r5 = 0;
                        final byte b3 = 0;
                        alertDialog$Builder3.j(rf6.M0(2131749987, null), new te() { // from class: fva
                            @Override // te
                            public final void q(bf bfVar3, int i15) {
                                byte b4 = b3;
                                i15[] i15VarArr2 = i15VarArr;
                                zxa zxaVar2 = zxaVar;
                                switch (b4) {
                                    case 0:
                                        t11 h = bfVar3.h(i15, true, true);
                                        i15 i15Var = i15VarArr2[0];
                                        Objects.requireNonNull(i15Var);
                                        zxaVar2.D2(true, bfVar3, h, new z05(i15Var, (byte) 2));
                                        break;
                                    default:
                                        t11 h2 = bfVar3.h(i15, true, true);
                                        i15 i15Var2 = i15VarArr2[0];
                                        Objects.requireNonNull(i15Var2);
                                        zxaVar2.D2(false, bfVar3, h2, new z05(i15Var2, (byte) 2));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(zxaVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new bxa(zxaVar.getContext(), nxcVar), g2i.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(zxaVar.getContext());
                        int i15 = ave.d5;
                        of4.x(textView3, i15, zxaVar.K0, 1, 20.0f);
                        textView3.setText(rf6.M0(2131750090, null));
                        linearLayout3.addView(textView3, g2i.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(zxaVar.getContext());
                        bwe.X(textView4, i15, zxaVar.K0);
                        textView4.setTextSize(1, 16.0f);
                        dd8.p(null, null, 2131750091, new Object[]{zxaVar.s1()}, textView4);
                        linearLayout3.addView(textView4, g2i.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, zxaVar.K0, zxaVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r5 = 0;
                        final byte b4 = 1;
                        alertDialog$Builder4.j(rf6.M0(2131750092, null), new te() { // from class: fva
                            @Override // te
                            public final void q(bf bfVar3, int i152) {
                                byte b42 = b4;
                                i15[] i15VarArr2 = i15VarArr;
                                zxa zxaVar2 = zxaVar;
                                switch (b42) {
                                    case 0:
                                        t11 h = bfVar3.h(i152, true, true);
                                        i15 i15Var = i15VarArr2[0];
                                        Objects.requireNonNull(i15Var);
                                        zxaVar2.D2(true, bfVar3, h, new z05(i15Var, (byte) 2));
                                        break;
                                    default:
                                        t11 h2 = bfVar3.h(i152, true, true);
                                        i15 i15Var2 = i15VarArr2[0];
                                        Objects.requireNonNull(i15Var2);
                                        zxaVar2.D2(false, bfVar3, h2, new z05(i15Var2, (byte) 2));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    qp8.z(r5, 2131752532, alertDialog$Builder, r5);
                    break;
                } else {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, zxaVar.K0, zxaVar.getContext());
                    String M03 = rf6.M0(2131750085, null);
                    bf bfVar3 = alertDialog$Builder2.a;
                    bfVar3.V = M03;
                    bfVar3.X = rf6.G(Math.max(1, i3), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                }
                c50.v(null, 2131747363, alertDialog$Builder2, null);
                break;
        }
    }

    public /* synthetic */ bi(zxa zxaVar, int i, int i2, int i3, i15[] i15VarArr, nxc nxcVar) {
        this.e = zxaVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = i15VarArr;
        this.g = nxcVar;
    }
}
