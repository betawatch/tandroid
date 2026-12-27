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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class di implements qhe {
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
    @Override // qhe
    public final void a(Object obj) {
        int i;
        int i2;
        ?? r5;
        AlertDialog$Builder alertDialog$Builder;
        int i3;
        AlertDialog$Builder alertDialog$Builder2;
        o2c o2cVar;
        byte b = this.a;
        Object obj2 = this.g;
        Object obj3 = this.f;
        int i4 = this.d;
        int i5 = this.c;
        int i6 = this.b;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                tj tjVar = (tj) callback;
                vj vjVar = (vj) obj3;
                uj ujVar = (uj) obj2;
                Boolean bool = (Boolean) obj;
                int i7 = i6 % 60;
                int i8 = (i6 - i7) / 60;
                int i9 = i5 % 60;
                int i10 = (i5 - i9) / 60;
                if (i9 == 0 && i10 > 0) {
                    i10--;
                    i9 = 59;
                }
                if (bool.booleanValue()) {
                    i2 = tjVar.getValue();
                    i = vjVar.getValue();
                } else {
                    i = i4 % 60;
                    i2 = (i4 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                tjVar.setMinValue(i8);
                tjVar.setMaxValue(i10);
                if (i2 > i10) {
                    tjVar.setValue(i10);
                    i2 = i10;
                } else if (i2 < i8) {
                    tjVar.setValue(i8);
                    i2 = i8;
                }
                if (i2 <= i8) {
                    vjVar.setMinValue(i7);
                    vjVar.setMaxValue(i8 == i10 ? i9 : 59);
                } else if (i2 >= i10) {
                    if (i8 != i10) {
                        i7 = 0;
                    }
                    vjVar.setMinValue(i7);
                    vjVar.setMaxValue(i9);
                } else if (i8 == i10) {
                    vjVar.setMinValue(i7);
                    vjVar.setMaxValue(i9);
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
                final geb gebVar = (geb) callback;
                final b85[] b85VarArr = (b85[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    kta ktaVar = new kta(gebVar, l, b85VarArr, (byte) 12);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull P0 = kq7.w1(gebVar.a).P0(-l.longValue());
                        if (P0 == null) {
                            syc sycVar = new syc();
                            sycVar.channel = kq7.w1(gebVar.a).j1(-l.longValue());
                            ConnectionsManager.getInstance(gebVar.a).sendRequest(sycVar, new x3b(gebVar, ktaVar, (byte) 3));
                            break;
                        } else if (!P0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, gebVar.K0, gebVar.getContext());
                            String M0 = qo6.M0(2131750140, null);
                            df dfVar = alertDialog$Builder2.a;
                            dfVar.V = M0;
                            dfVar.X = qo6.M0(2131750141, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User b2 = kq7.w1(gebVar.a).b2(l);
                        TLRPC.UserFull c2 = kq7.w1(gebVar.a).c2(l.longValue());
                        if (c2 != null && (o2cVar = c2.disallowed_stargifts) != null && o2cVar.disallow_unique_stargifts) {
                            w50.w(qo6.a0(null, null, 2131743191, dm3.s(l.longValue())), new x51(b85VarArr[0].c, gebVar.K0), R.raw.error, 36);
                            break;
                        } else if (c2 == null && b2 != null) {
                            rjd rjdVar = new rjd();
                            rjdVar.id = kq7.w1(gebVar.a).u1(b2);
                            ConnectionsManager.getInstance(gebVar.a).sendRequest(rjdVar, new rw0((Object) gebVar, (Object) b85VarArr, (Object) l, (Object) ktaVar, (byte) 21));
                            break;
                        }
                    }
                    ktaVar.run();
                    break;
                } else if (i6 >= i5) {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, gebVar.K0, gebVar.getContext());
                        String M02 = qo6.M0(2131749982, null);
                        df dfVar2 = alertDialog$Builder3.a;
                        dfVar2.V = M02;
                        dfVar2.X = qo6.M0(2131749981, null);
                        String A = c.F(gebVar.a).A();
                        LinearLayout linearLayout = new LinearLayout(gebVar.getContext());
                        linearLayout.setOrientation(1);
                        if (TextUtils.isEmpty(A)) {
                            i3 = 3;
                        } else {
                            TextView textView = new TextView(gebVar.getContext());
                            textView.setTypeface(an.r1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(an.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, an.M(14.0f), 0, an.M(14.0f));
                            int i11 = ord.d5;
                            int u0 = ord.u0(i11, gebVar.K0);
                            i3 = 3;
                            ShapeDrawable Z = ord.Z(an.M(20.0f), ord.q1(0.045f, u0));
                            msd K = qsd.K(0.045f, i11);
                            krd krdVar = gebVar.K0;
                            textView.setBackground(Z);
                            qsd.j(textView, Z, K, null, krdVar);
                            int u02 = ord.u0(ord.l5, gebVar.K0);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            int length = (A.length() + 3) / 4;
                            for (int i12 = 0; i12 < length; i12++) {
                                if (i12 > 0) {
                                    spannableStringBuilder.append((CharSequence) (i12 % 4 == 0 ? "\n" : " "));
                                }
                                int length2 = spannableStringBuilder.length();
                                int i13 = i12 << 2;
                                spannableStringBuilder.append((CharSequence) A, i13, Math.min(A.length(), i13 + 4));
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(((i12 / 4) + (i12 % 4)) % 2 == 0 ? u0 : u02), length2, spannableStringBuilder.length(), 33);
                            }
                            textView.setText(spannableStringBuilder);
                            linearLayout.addView(textView, tzg.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(gebVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        qsd.X(textView2, ord.d5, gebVar.K0);
                        de9.p(textView2, 17, null, 2131749986);
                        linearLayout.addView(textView2, tzg.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(gebVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i14 = ord.l5;
                        gebVar.Y0(linearLayout2, R.drawable.msg_settings, 14, i14, qo6.M0(2131745051, null), true);
                        gebVar.Y0(linearLayout2, R.drawable.mini_gram_14, 15, ord.xi, qo6.M0(2131742638, null), true);
                        gebVar.Y0(linearLayout2, R.drawable.menu_gift, 14, i14, qo6.M0(2131742613, null), false);
                        linearLayout.addView(linearLayout2, tzg.t(-2, -2, 1, 0, 7, 0, 3));
                        gebVar.B3 = true;
                        al2 al2Var = new al2(1, gebVar.K0, gebVar.getContext());
                        int i15 = ord.c6;
                        e4a d0 = ord.d0(ord.u0(i15, gebVar.K0), 7, an.M(12.0f));
                        msd M = qsd.M(i15);
                        krd krdVar2 = gebVar.K0;
                        al2Var.setBackground(d0);
                        qsd.j(al2Var, d0, null, M, krdVar2);
                        al2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) al2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (qo6.a0 ? 5 : i3) | 16;
                        al2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        al2Var.e(qo6.M0(2131750016, null), "", true, false, false);
                        al2Var.setPadding(qo6.a0 ? an.M(4.0f) : 0, an.M(12.0f), qo6.a0 ? 0 : an.M(4.0f), an.M(12.0f));
                        al2Var.setOnClickListener(new n69(gebVar, al2Var, (byte) 21));
                        linearLayout.addView(al2Var, tzg.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        dfVar2.K = (byte) 20;
                        r5 = 0;
                        final byte b3 = 0;
                        alertDialog$Builder3.j(qo6.M0(2131749987, null), new ve() { // from class: dbb
                            @Override // ve
                            public final void o(df dfVar3, int i16) {
                                byte b4 = b3;
                                b85[] b85VarArr2 = b85VarArr;
                                geb gebVar2 = gebVar;
                                switch (b4) {
                                    case 0:
                                        f31 h = dfVar3.h(i16, true, true);
                                        b85 b85Var = b85VarArr2[0];
                                        Objects.requireNonNull(b85Var);
                                        gebVar2.C2(true, dfVar3, h, new q75(b85Var, (byte) 1));
                                        break;
                                    default:
                                        f31 h2 = dfVar3.h(i16, true, true);
                                        b85 b85Var2 = b85VarArr2[0];
                                        Objects.requireNonNull(b85Var2);
                                        gebVar2.C2(false, dfVar3, h2, new q75(b85Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(gebVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new hdb(gebVar.getContext(), tL_starGiftUnique), tzg.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(gebVar.getContext());
                        int i16 = ord.d5;
                        kl4.w(textView3, i16, gebVar.K0, 1, 20.0f);
                        textView3.setText(qo6.M0(2131750090, null));
                        linearLayout3.addView(textView3, tzg.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(gebVar.getContext());
                        qsd.X(textView4, i16, gebVar.K0);
                        textView4.setTextSize(1, 16.0f);
                        de9.q(null, null, 2131750091, new Object[]{gebVar.r1()}, textView4);
                        linearLayout3.addView(textView4, tzg.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, gebVar.K0, gebVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r5 = 0;
                        final byte b4 = 1;
                        alertDialog$Builder4.j(qo6.M0(2131750092, null), new ve() { // from class: dbb
                            @Override // ve
                            public final void o(df dfVar3, int i162) {
                                byte b42 = b4;
                                b85[] b85VarArr2 = b85VarArr;
                                geb gebVar2 = gebVar;
                                switch (b42) {
                                    case 0:
                                        f31 h = dfVar3.h(i162, true, true);
                                        b85 b85Var = b85VarArr2[0];
                                        Objects.requireNonNull(b85Var);
                                        gebVar2.C2(true, dfVar3, h, new q75(b85Var, (byte) 1));
                                        break;
                                    default:
                                        f31 h2 = dfVar3.h(i162, true, true);
                                        b85 b85Var2 = b85VarArr2[0];
                                        Objects.requireNonNull(b85Var2);
                                        gebVar2.C2(false, dfVar3, h2, new q75(b85Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    g19.z(r5, 2131752532, alertDialog$Builder, r5);
                    break;
                } else {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, gebVar.K0, gebVar.getContext());
                    String M03 = qo6.M0(2131750085, null);
                    df dfVar3 = alertDialog$Builder2.a;
                    dfVar3.V = M03;
                    dfVar3.X = qo6.G(Math.max(1, i4), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                }
                w50.v(null, 2131747396, alertDialog$Builder2, null);
                break;
        }
    }

    public /* synthetic */ di(geb gebVar, int i, int i2, int i3, b85[] b85VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = gebVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = b85VarArr;
        this.g = tL_starGiftUnique;
    }
}
