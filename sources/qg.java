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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg implements pic {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ qg(int i, int i2, gi giVar, ii iiVar, int i3, hi hiVar) {
        this.b = i;
        this.c = i2;
        this.e = giVar;
        this.f = iiVar;
        this.d = i3;
        this.g = hiVar;
    }

    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.lang.String, md] */
    /* JADX WARN: Type inference failed for: r4v40 */
    @Override // pic
    public final void a(Object obj) {
        int i;
        int i2;
        ?? r4;
        AlertDialog$Builder alertDialog$Builder;
        AlertDialog$Builder alertDialog$Builder2;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        byte b = this.a;
        Object obj2 = this.g;
        Object obj3 = this.f;
        int i3 = this.d;
        int i4 = this.c;
        int i5 = this.b;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                gi giVar = (gi) callback;
                ii iiVar = (ii) obj3;
                hi hiVar = (hi) obj2;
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
                    i2 = giVar.getValue();
                    i = iiVar.getValue();
                } else {
                    i = i3 % 60;
                    i2 = (i3 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                giVar.setMinValue(i7);
                giVar.setMaxValue(i9);
                if (i2 > i9) {
                    giVar.setValue(i9);
                    i2 = i9;
                } else if (i2 < i7) {
                    giVar.setValue(i7);
                    i2 = i7;
                }
                if (i2 <= i7) {
                    iiVar.setMinValue(i6);
                    iiVar.setMaxValue(i7 == i9 ? i8 : 59);
                } else if (i2 >= i9) {
                    if (i7 != i9) {
                        i6 = 0;
                    }
                    iiVar.setMinValue(i6);
                    iiVar.setMaxValue(i8);
                } else if (i7 == i9) {
                    iiVar.setMinValue(i6);
                    iiVar.setMaxValue(i8);
                } else {
                    iiVar.setMinValue(0);
                    iiVar.setMaxValue(59);
                }
                if (i > iiVar.getMaxValue()) {
                    i = iiVar.getMaxValue();
                    iiVar.setValue(i);
                } else if (i < iiVar.getMinValue()) {
                    i = iiVar.getMinValue();
                    iiVar.setValue(i);
                }
                if (!bool.booleanValue()) {
                    giVar.setValue(i2);
                    iiVar.setValue(i);
                }
                hiVar.invalidate();
                break;
            default:
                final p0b p0bVar = (p0b) callback;
                final j05[] j05VarArr = (j05[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    hs9 hs9Var = new hs9(p0bVar, l, j05VarArr, (byte) 26);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull N0 = yg7.s1(p0bVar.a).N0(-l.longValue());
                        if (N0 == null) {
                            TLRPC.TL_channels_getFullChannel tL_channels_getFullChannel = new TLRPC.TL_channels_getFullChannel();
                            tL_channels_getFullChannel.channel = yg7.s1(p0bVar.a).h1(-l.longValue());
                            ConnectionsManager.getInstance(p0bVar.a).sendRequest(tL_channels_getFullChannel, new qp7(p0bVar, hs9Var, (byte) 29));
                            break;
                        } else if (!N0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, p0bVar.H0, p0bVar.getContext());
                            String M0 = of6.M0(2131750213, null);
                            pd pdVar = alertDialog$Builder2.a;
                            pdVar.S = M0;
                            pdVar.U = of6.M0(2131750214, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User X1 = yg7.s1(p0bVar.a).X1(l);
                        TLRPC.UserFull Y1 = yg7.s1(p0bVar.a).Y1(l.longValue());
                        if (Y1 != null && (disallowedGiftsSettings = Y1.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            z00.v(of6.a0(null, null, 2131743383, uh3.s(l.longValue())), new b41(j05VarArr[0].c, p0bVar.H0), R.raw.error, 36);
                            break;
                        } else if (Y1 == null && X1 != null) {
                            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                            tL_users_getFullUser.id = yg7.s1(p0bVar.a).q1(X1);
                            ConnectionsManager.getInstance(p0bVar.a).sendRequest(tL_users_getFullUser, new yu0((Object) p0bVar, (Object) j05VarArr, (Object) l, (Object) hs9Var, (byte) 19));
                            break;
                        }
                    }
                    hs9Var.run();
                    break;
                } else if (i5 >= i4) {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, p0bVar.H0, p0bVar.getContext());
                        String M02 = of6.M0(2131750055, null);
                        pd pdVar2 = alertDialog$Builder3.a;
                        pdVar2.S = M02;
                        pdVar2.U = of6.M0(2131750054, null);
                        String y = c.D(p0bVar.a).y();
                        LinearLayout linearLayout = new LinearLayout(p0bVar.getContext());
                        linearLayout.setOrientation(1);
                        if (!TextUtils.isEmpty(y)) {
                            TextView textView = new TextView(p0bVar.getContext());
                            textView.setTypeface(ol.o1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(ol.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, ol.M(14.0f), 0, ol.M(14.0f));
                            int i10 = wtb.j5;
                            int v0 = wtb.v0(i10, p0bVar.H0);
                            ShapeDrawable b0 = wtb.b0(ol.M(20.0f), wtb.p1(0.045f, v0));
                            qub K = uub.K(0.045f, i10);
                            rtb rtbVar = p0bVar.H0;
                            textView.setBackground(b0);
                            uub.j(textView, b0, K, null, rtbVar);
                            int v02 = wtb.v0(wtb.r5, p0bVar.H0);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            int length = (y.length() + 3) / 4;
                            for (int i11 = 0; i11 < length; i11++) {
                                if (i11 > 0) {
                                    spannableStringBuilder.append((CharSequence) (i11 % 4 == 0 ? "\n" : " "));
                                }
                                int length2 = spannableStringBuilder.length();
                                int i12 = i11 << 2;
                                spannableStringBuilder.append((CharSequence) y, i12, Math.min(y.length(), i12 + 4));
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(((i11 / 4) + (i11 % 4)) % 2 == 0 ? v0 : v02), length2, spannableStringBuilder.length(), 33);
                            }
                            textView.setText(spannableStringBuilder);
                            linearLayout.addView(textView, sye.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(p0bVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        uub.X(textView2, wtb.j5, p0bVar.H0);
                        cn9.q(textView2, 17, null, 2131750059);
                        linearLayout.addView(textView2, sye.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(p0bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i13 = wtb.r5;
                        p0bVar.W0(linearLayout2, R.drawable.msg_settings, 14, i13, of6.M0(2131745210, null), true);
                        p0bVar.W0(linearLayout2, R.drawable.mini_gram_14, 15, wtb.Fi, of6.M0(2131742831, null), true);
                        p0bVar.W0(linearLayout2, R.drawable.menu_gift, 14, i13, of6.M0(2131742807, null), false);
                        linearLayout.addView(linearLayout2, sye.t(-2, -2, 1, 0, 7, 0, 3));
                        p0bVar.r3 = true;
                        ii2 ii2Var = new ii2(1, p0bVar.H0, p0bVar.getContext());
                        int i14 = wtb.i6;
                        eg0 f0 = wtb.f0(wtb.v0(i14, p0bVar.H0), 7, ol.M(12.0f));
                        qub M = uub.M(i14);
                        rtb rtbVar2 = p0bVar.H0;
                        ii2Var.setBackground(f0);
                        uub.j(ii2Var, f0, null, M, rtbVar2);
                        ii2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ii2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (of6.a0 ? 5 : 3) | 16;
                        ii2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        ii2Var.e(of6.M0(2131750089, null), "", true, false, false);
                        ii2Var.setPadding(of6.a0 ? ol.M(4.0f) : 0, ol.M(12.0f), of6.a0 ? 0 : ol.M(4.0f), ol.M(12.0f));
                        ii2Var.setOnClickListener(new v29(p0bVar, ii2Var, (byte) 18));
                        linearLayout.addView(ii2Var, sye.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        pdVar2.H = (byte) 20;
                        r4 = 0;
                        final byte b2 = 0;
                        alertDialog$Builder3.j(of6.M0(2131750060, null), new md() { // from class: ixa
                            @Override // md
                            public final void n(pd pdVar3, int i15) {
                                byte b3 = b2;
                                j05[] j05VarArr2 = j05VarArr;
                                p0b p0bVar2 = p0bVar;
                                switch (b3) {
                                    case 0:
                                        j11 g = pdVar3.g(i15, true, true);
                                        j05 j05Var = j05VarArr2[0];
                                        Objects.requireNonNull(j05Var);
                                        p0bVar2.t2(true, pdVar3, g, new yz4(j05Var, (byte) 1));
                                        break;
                                    default:
                                        j11 g2 = pdVar3.g(i15, true, true);
                                        j05 j05Var2 = j05VarArr2[0];
                                        Objects.requireNonNull(j05Var2);
                                        p0bVar2.t2(false, pdVar3, g2, new yz4(j05Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(p0bVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new qza(p0bVar.getContext(), tL_starGiftUnique), sye.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(p0bVar.getContext());
                        int i15 = wtb.j5;
                        ig4.w(textView3, i15, p0bVar.H0, 1, 20.0f);
                        textView3.setText(of6.M0(2131750163, null));
                        linearLayout3.addView(textView3, sye.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(p0bVar.getContext());
                        uub.X(textView4, i15, p0bVar.H0);
                        textView4.setTextSize(1, 16.0f);
                        cn9.r(null, null, 2131750164, new Object[]{p0bVar.n1()}, textView4);
                        linearLayout3.addView(textView4, sye.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, p0bVar.H0, p0bVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r4 = 0;
                        final byte b3 = 1;
                        alertDialog$Builder4.j(of6.M0(2131750165, null), new md() { // from class: ixa
                            @Override // md
                            public final void n(pd pdVar3, int i152) {
                                byte b32 = b3;
                                j05[] j05VarArr2 = j05VarArr;
                                p0b p0bVar2 = p0bVar;
                                switch (b32) {
                                    case 0:
                                        j11 g = pdVar3.g(i152, true, true);
                                        j05 j05Var = j05VarArr2[0];
                                        Objects.requireNonNull(j05Var);
                                        p0bVar2.t2(true, pdVar3, g, new yz4(j05Var, (byte) 1));
                                        break;
                                    default:
                                        j11 g2 = pdVar3.g(i152, true, true);
                                        j05 j05Var2 = j05VarArr2[0];
                                        Objects.requireNonNull(j05Var2);
                                        p0bVar2.t2(false, pdVar3, g2, new yz4(j05Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    np8.y(r4, 2131752562, alertDialog$Builder, r4);
                    break;
                } else {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, p0bVar.H0, p0bVar.getContext());
                    String M03 = of6.M0(2131750158, null);
                    pd pdVar3 = alertDialog$Builder2.a;
                    pdVar3.S = M03;
                    pdVar3.U = of6.G(Math.max(1, i3), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                }
                z00.u(null, 2131747545, alertDialog$Builder2, null);
                break;
        }
    }

    public /* synthetic */ qg(p0b p0bVar, int i, int i2, int i3, j05[] j05VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = p0bVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = j05VarArr;
        this.g = tL_starGiftUnique;
    }
}
