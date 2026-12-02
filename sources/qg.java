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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg implements qic {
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
    @Override // qic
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
                final q0b q0bVar = (q0b) callback;
                final k05[] k05VarArr = (k05[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    is9 is9Var = new is9(q0bVar, l, k05VarArr, (byte) 26);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull N0 = zg7.s1(q0bVar.a).N0(-l.longValue());
                        if (N0 == null) {
                            TLRPC.TL_channels_getFullChannel tL_channels_getFullChannel = new TLRPC.TL_channels_getFullChannel();
                            tL_channels_getFullChannel.channel = zg7.s1(q0bVar.a).h1(-l.longValue());
                            ConnectionsManager.getInstance(q0bVar.a).sendRequest(tL_channels_getFullChannel, new rp7(q0bVar, is9Var, (byte) 29));
                            break;
                        } else if (!N0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, q0bVar.H0, q0bVar.getContext());
                            String M0 = pf6.M0(2131750213, null);
                            pd pdVar = alertDialog$Builder2.a;
                            pdVar.S = M0;
                            pdVar.U = pf6.M0(2131750214, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User X1 = zg7.s1(q0bVar.a).X1(l);
                        TLRPC.UserFull Y1 = zg7.s1(q0bVar.a).Y1(l.longValue());
                        if (Y1 != null && (disallowedGiftsSettings = Y1.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            z00.v(pf6.a0(null, null, 2131743383, uh3.s(l.longValue())), new b41(k05VarArr[0].c, q0bVar.H0), R.raw.error, 36);
                            break;
                        } else if (Y1 == null && X1 != null) {
                            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                            tL_users_getFullUser.id = zg7.s1(q0bVar.a).q1(X1);
                            ConnectionsManager.getInstance(q0bVar.a).sendRequest(tL_users_getFullUser, new yu0((Object) q0bVar, (Object) k05VarArr, (Object) l, (Object) is9Var, (byte) 19));
                            break;
                        }
                    }
                    is9Var.run();
                    break;
                } else if (i5 >= i4) {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, q0bVar.H0, q0bVar.getContext());
                        String M02 = pf6.M0(2131750055, null);
                        pd pdVar2 = alertDialog$Builder3.a;
                        pdVar2.S = M02;
                        pdVar2.U = pf6.M0(2131750054, null);
                        String y = c.D(q0bVar.a).y();
                        LinearLayout linearLayout = new LinearLayout(q0bVar.getContext());
                        linearLayout.setOrientation(1);
                        if (!TextUtils.isEmpty(y)) {
                            TextView textView = new TextView(q0bVar.getContext());
                            textView.setTypeface(ol.o1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(ol.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, ol.M(14.0f), 0, ol.M(14.0f));
                            int i10 = xtb.j5;
                            int v0 = xtb.v0(i10, q0bVar.H0);
                            ShapeDrawable b0 = xtb.b0(ol.M(20.0f), xtb.p1(0.045f, v0));
                            rub K = vub.K(0.045f, i10);
                            stb stbVar = q0bVar.H0;
                            textView.setBackground(b0);
                            vub.j(textView, b0, K, null, stbVar);
                            int v02 = xtb.v0(xtb.r5, q0bVar.H0);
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
                            linearLayout.addView(textView, tye.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(q0bVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        vub.X(textView2, xtb.j5, q0bVar.H0);
                        dn9.q(textView2, 17, null, 2131750059);
                        linearLayout.addView(textView2, tye.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(q0bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i13 = xtb.r5;
                        q0bVar.W0(linearLayout2, R.drawable.msg_settings, 14, i13, pf6.M0(2131745210, null), true);
                        q0bVar.W0(linearLayout2, R.drawable.mini_gram_14, 15, xtb.Fi, pf6.M0(2131742831, null), true);
                        q0bVar.W0(linearLayout2, R.drawable.menu_gift, 14, i13, pf6.M0(2131742807, null), false);
                        linearLayout.addView(linearLayout2, tye.t(-2, -2, 1, 0, 7, 0, 3));
                        q0bVar.r3 = true;
                        ii2 ii2Var = new ii2(1, q0bVar.H0, q0bVar.getContext());
                        int i14 = xtb.i6;
                        eg0 f0 = xtb.f0(xtb.v0(i14, q0bVar.H0), 7, ol.M(12.0f));
                        rub M = vub.M(i14);
                        stb stbVar2 = q0bVar.H0;
                        ii2Var.setBackground(f0);
                        vub.j(ii2Var, f0, null, M, stbVar2);
                        ii2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ii2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (pf6.a0 ? 5 : 3) | 16;
                        ii2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        ii2Var.e(pf6.M0(2131750089, null), "", true, false, false);
                        ii2Var.setPadding(pf6.a0 ? ol.M(4.0f) : 0, ol.M(12.0f), pf6.a0 ? 0 : ol.M(4.0f), ol.M(12.0f));
                        ii2Var.setOnClickListener(new w29(q0bVar, ii2Var, (byte) 18));
                        linearLayout.addView(ii2Var, tye.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        pdVar2.H = (byte) 20;
                        r4 = 0;
                        final byte b2 = 0;
                        alertDialog$Builder3.j(pf6.M0(2131750060, null), new md() { // from class: jxa
                            @Override // md
                            public final void n(pd pdVar3, int i15) {
                                byte b3 = b2;
                                k05[] k05VarArr2 = k05VarArr;
                                q0b q0bVar2 = q0bVar;
                                switch (b3) {
                                    case 0:
                                        j11 g = pdVar3.g(i15, true, true);
                                        k05 k05Var = k05VarArr2[0];
                                        Objects.requireNonNull(k05Var);
                                        q0bVar2.t2(true, pdVar3, g, new zz4(k05Var, (byte) 1));
                                        break;
                                    default:
                                        j11 g2 = pdVar3.g(i15, true, true);
                                        k05 k05Var2 = k05VarArr2[0];
                                        Objects.requireNonNull(k05Var2);
                                        q0bVar2.t2(false, pdVar3, g2, new zz4(k05Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(q0bVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new rza(q0bVar.getContext(), tL_starGiftUnique), tye.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(q0bVar.getContext());
                        int i15 = xtb.j5;
                        jg4.w(textView3, i15, q0bVar.H0, 1, 20.0f);
                        textView3.setText(pf6.M0(2131750163, null));
                        linearLayout3.addView(textView3, tye.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(q0bVar.getContext());
                        vub.X(textView4, i15, q0bVar.H0);
                        textView4.setTextSize(1, 16.0f);
                        dn9.r(null, null, 2131750164, new Object[]{q0bVar.n1()}, textView4);
                        linearLayout3.addView(textView4, tye.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, q0bVar.H0, q0bVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r4 = 0;
                        final byte b3 = 1;
                        alertDialog$Builder4.j(pf6.M0(2131750165, null), new md() { // from class: jxa
                            @Override // md
                            public final void n(pd pdVar3, int i152) {
                                byte b32 = b3;
                                k05[] k05VarArr2 = k05VarArr;
                                q0b q0bVar2 = q0bVar;
                                switch (b32) {
                                    case 0:
                                        j11 g = pdVar3.g(i152, true, true);
                                        k05 k05Var = k05VarArr2[0];
                                        Objects.requireNonNull(k05Var);
                                        q0bVar2.t2(true, pdVar3, g, new zz4(k05Var, (byte) 1));
                                        break;
                                    default:
                                        j11 g2 = pdVar3.g(i152, true, true);
                                        k05 k05Var2 = k05VarArr2[0];
                                        Objects.requireNonNull(k05Var2);
                                        q0bVar2.t2(false, pdVar3, g2, new zz4(k05Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    op8.y(r4, 2131752562, alertDialog$Builder, r4);
                    break;
                } else {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, q0bVar.H0, q0bVar.getContext());
                    String M03 = pf6.M0(2131750158, null);
                    pd pdVar3 = alertDialog$Builder2.a;
                    pdVar3.S = M03;
                    pdVar3.U = pf6.G(Math.max(1, i3), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                }
                z00.u(null, 2131747545, alertDialog$Builder2, null);
                break;
        }
    }

    public /* synthetic */ qg(q0b q0bVar, int i, int i2, int i3, k05[] k05VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = q0bVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = k05VarArr;
        this.g = tL_starGiftUnique;
    }
}
