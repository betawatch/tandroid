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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci implements xjf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ci(int i, int i2, mj mjVar, oj ojVar, int i3, nj njVar) {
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
    @Override // xjf
    public final void a(Object obj) {
        int i;
        int i2;
        ?? r5;
        AlertDialog$Builder alertDialog$Builder;
        AlertDialog$Builder alertDialog$Builder2;
        csb csbVar;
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
                final bta btaVar = (bta) callback;
                final mz4[] mz4VarArr = (mz4[]) obj3;
                kxc kxcVar = (kxc) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    y9a y9aVar = new y9a(btaVar, l, mz4VarArr, (byte) 12);
                    if (l.longValue() < 0) {
                        nlb P0 = rd7.w1(btaVar.a).P0(-l.longValue());
                        if (P0 == null) {
                            x2e x2eVar = new x2e();
                            x2eVar.channel = rd7.w1(btaVar.a).j1(-l.longValue());
                            ConnectionsManager.getInstance(btaVar.a).sendRequest(x2eVar, new fja(btaVar, y9aVar, (byte) 2));
                            break;
                        } else if (!P0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, btaVar.K0, btaVar.getContext());
                            String M0 = md6.M0(2131750140, null);
                            bf bfVar = alertDialog$Builder2.a;
                            bfVar.V = M0;
                            bfVar.X = md6.M0(2131750141, null);
                        }
                    } else if (l.longValue() >= 0) {
                        w8d b2 = rd7.w1(btaVar.a).b2(l);
                        x8d c2 = rd7.w1(btaVar.a).c2(l.longValue());
                        if (c2 != null && (csbVar = c2.disallowed_stargifts) != null && csbVar.disallow_unique_stargifts) {
                            b50.w(md6.a0(null, null, 2131743093, pth.s(l.longValue())), new d41(mz4VarArr[0].c, btaVar.K0), R.raw.error, 36);
                            break;
                        } else if (c2 == null && b2 != null) {
                            tne tneVar = new tne();
                            tneVar.id = rd7.w1(btaVar.a).u1(b2);
                            ConnectionsManager.getInstance(btaVar.a).sendRequest(tneVar, new cv0((Object) btaVar, (Object) mz4VarArr, (Object) l, (Object) y9aVar, (byte) 19));
                            break;
                        }
                    }
                    y9aVar.run();
                    break;
                } else if (i5 >= i4) {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, btaVar.K0, btaVar.getContext());
                        String M02 = md6.M0(2131749982, null);
                        bf bfVar2 = alertDialog$Builder3.a;
                        bfVar2.V = M02;
                        bfVar2.X = md6.M0(2131749981, null);
                        String A = c.F(btaVar.a).A();
                        LinearLayout linearLayout = new LinearLayout(btaVar.getContext());
                        linearLayout.setOrientation(1);
                        if (!TextUtils.isEmpty(A)) {
                            TextView textView = new TextView(btaVar.getContext());
                            textView.setTypeface(pm.r1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(pm.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, pm.M(14.0f), 0, pm.M(14.0f));
                            int i10 = eve.d5;
                            int u0 = eve.u0(i10, btaVar.K0);
                            ShapeDrawable Z = eve.Z(pm.M(20.0f), eve.q1(0.045f, u0));
                            bwe K = fwe.K(0.045f, i10);
                            ave aveVar = btaVar.K0;
                            textView.setBackground(Z);
                            fwe.j(textView, Z, K, null, aveVar);
                            int u02 = eve.u0(eve.l5, btaVar.K0);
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
                            linearLayout.addView(textView, f2i.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(btaVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        fwe.X(textView2, eve.d5, btaVar.K0);
                        s98.o(textView2, 17, null, 2131749986);
                        linearLayout.addView(textView2, f2i.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(btaVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i13 = eve.l5;
                        btaVar.Y0(linearLayout2, R.drawable.msg_settings, 14, i13, md6.M0(2131745018, null), true);
                        btaVar.Y0(linearLayout2, R.drawable.mini_gram_14, 15, eve.xi, md6.M0(2131742539, null), true);
                        btaVar.Y0(linearLayout2, R.drawable.menu_gift, 14, i13, md6.M0(2131742514, null), false);
                        linearLayout.addView(linearLayout2, f2i.t(-2, -2, 1, 0, 7, 0, 3));
                        btaVar.B3 = true;
                        gg2 gg2Var = new gg2(1, btaVar.K0, btaVar.getContext());
                        int i14 = eve.c6;
                        km9 d0 = eve.d0(eve.u0(i14, btaVar.K0), 7, pm.M(12.0f));
                        bwe M = fwe.M(i14);
                        ave aveVar2 = btaVar.K0;
                        gg2Var.setBackground(d0);
                        fwe.j(gg2Var, d0, null, M, aveVar2);
                        gg2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gg2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (md6.a0 ? 5 : 3) | 16;
                        gg2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        gg2Var.e(md6.M0(2131750016, null), "", true, false, false);
                        gg2Var.setPadding(md6.a0 ? pm.M(4.0f) : 0, pm.M(12.0f), md6.a0 ? 0 : pm.M(4.0f), pm.M(12.0f));
                        gg2Var.setOnClickListener(new pr8(btaVar, gg2Var, (byte) 19));
                        linearLayout.addView(gg2Var, f2i.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        bfVar2.K = (byte) 20;
                        r5 = 0;
                        final byte b3 = 0;
                        alertDialog$Builder3.j(md6.M0(2131749987, null), new te() { // from class: iqa
                            @Override // te
                            public final void r(bf bfVar3, int i15) {
                                byte b4 = b3;
                                mz4[] mz4VarArr2 = mz4VarArr;
                                bta btaVar2 = btaVar;
                                switch (b4) {
                                    case 0:
                                        o11 h = bfVar3.h(i15, true, true);
                                        mz4 mz4Var = mz4VarArr2[0];
                                        Objects.requireNonNull(mz4Var);
                                        btaVar2.D2(true, bfVar3, h, new dz4(mz4Var, (byte) 2));
                                        break;
                                    default:
                                        o11 h2 = bfVar3.h(i15, true, true);
                                        mz4 mz4Var2 = mz4VarArr2[0];
                                        Objects.requireNonNull(mz4Var2);
                                        btaVar2.D2(false, bfVar3, h2, new dz4(mz4Var2, (byte) 2));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(btaVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new esa(btaVar.getContext(), kxcVar), f2i.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(btaVar.getContext());
                        int i15 = eve.d5;
                        vd4.x(textView3, i15, btaVar.K0, 1, 20.0f);
                        textView3.setText(md6.M0(2131750090, null));
                        linearLayout3.addView(textView3, f2i.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(btaVar.getContext());
                        fwe.X(textView4, i15, btaVar.K0);
                        textView4.setTextSize(1, 16.0f);
                        s98.p(null, null, 2131750091, new Object[]{btaVar.s1()}, textView4);
                        linearLayout3.addView(textView4, f2i.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, btaVar.K0, btaVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r5 = 0;
                        final byte b4 = 1;
                        alertDialog$Builder4.j(md6.M0(2131750092, null), new te() { // from class: iqa
                            @Override // te
                            public final void r(bf bfVar3, int i152) {
                                byte b42 = b4;
                                mz4[] mz4VarArr2 = mz4VarArr;
                                bta btaVar2 = btaVar;
                                switch (b42) {
                                    case 0:
                                        o11 h = bfVar3.h(i152, true, true);
                                        mz4 mz4Var = mz4VarArr2[0];
                                        Objects.requireNonNull(mz4Var);
                                        btaVar2.D2(true, bfVar3, h, new dz4(mz4Var, (byte) 2));
                                        break;
                                    default:
                                        o11 h2 = bfVar3.h(i152, true, true);
                                        mz4 mz4Var2 = mz4VarArr2[0];
                                        Objects.requireNonNull(mz4Var2);
                                        btaVar2.D2(false, bfVar3, h2, new dz4(mz4Var2, (byte) 2));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    qm8.z(r5, 2131752532, alertDialog$Builder, r5);
                    break;
                } else {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, btaVar.K0, btaVar.getContext());
                    String M03 = md6.M0(2131750085, null);
                    bf bfVar3 = alertDialog$Builder2.a;
                    bfVar3.V = M03;
                    bfVar3.X = md6.G(Math.max(1, i3), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                }
                b50.v(null, 2131747363, alertDialog$Builder2, null);
                break;
        }
    }

    public /* synthetic */ ci(bta btaVar, int i, int i2, int i3, mz4[] mz4VarArr, kxc kxcVar) {
        this.e = btaVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = mz4VarArr;
        this.g = kxcVar;
    }
}
