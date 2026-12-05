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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg implements fkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ rg(int i, int i2, hi hiVar, ji jiVar, int i3, ii iiVar) {
        this.b = i;
        this.c = i2;
        this.e = hiVar;
        this.f = jiVar;
        this.d = i3;
        this.g = iiVar;
    }

    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.lang.String, nd] */
    /* JADX WARN: Type inference failed for: r4v40 */
    @Override // fkc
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
                hi hiVar = (hi) callback;
                ji jiVar = (ji) obj3;
                ii iiVar = (ii) obj2;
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
                    i2 = hiVar.getValue();
                    i = jiVar.getValue();
                } else {
                    i = i3 % 60;
                    i2 = (i3 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                hiVar.setMinValue(i7);
                hiVar.setMaxValue(i9);
                if (i2 > i9) {
                    hiVar.setValue(i9);
                    i2 = i9;
                } else if (i2 < i7) {
                    hiVar.setValue(i7);
                    i2 = i7;
                }
                if (i2 <= i7) {
                    jiVar.setMinValue(i6);
                    jiVar.setMaxValue(i7 == i9 ? i8 : 59);
                } else if (i2 >= i9) {
                    if (i7 != i9) {
                        i6 = 0;
                    }
                    jiVar.setMinValue(i6);
                    jiVar.setMaxValue(i8);
                } else if (i7 == i9) {
                    jiVar.setMinValue(i6);
                    jiVar.setMaxValue(i8);
                } else {
                    jiVar.setMinValue(0);
                    jiVar.setMaxValue(59);
                }
                if (i > jiVar.getMaxValue()) {
                    i = jiVar.getMaxValue();
                    jiVar.setValue(i);
                } else if (i < jiVar.getMinValue()) {
                    i = jiVar.getMinValue();
                    jiVar.setValue(i);
                }
                if (!bool.booleanValue()) {
                    hiVar.setValue(i2);
                    jiVar.setValue(i);
                }
                iiVar.invalidate();
                break;
            default:
                final d2b d2bVar = (d2b) callback;
                final t05[] t05VarArr = (t05[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    ts9 ts9Var = new ts9(d2bVar, l, t05VarArr, (byte) 28);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull N0 = kh7.s1(d2bVar.a).N0(-l.longValue());
                        if (N0 == null) {
                            TLRPC.TL_channels_getFullChannel tL_channels_getFullChannel = new TLRPC.TL_channels_getFullChannel();
                            tL_channels_getFullChannel.channel = kh7.s1(d2bVar.a).h1(-l.longValue());
                            ConnectionsManager.getInstance(d2bVar.a).sendRequest(tL_channels_getFullChannel, new cq7(d2bVar, ts9Var, (byte) 29));
                            break;
                        } else if (!N0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, d2bVar.H0, d2bVar.getContext());
                            String M0 = ag6.M0(2131750213, null);
                            qd qdVar = alertDialog$Builder2.a;
                            qdVar.S = M0;
                            qdVar.U = ag6.M0(2131750214, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User X1 = kh7.s1(d2bVar.a).X1(l);
                        TLRPC.UserFull Y1 = kh7.s1(d2bVar.a).Y1(l.longValue());
                        if (Y1 != null && (disallowedGiftsSettings = Y1.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            a10.v(ag6.a0(null, null, 2131743338, uh3.s(l.longValue())), new c41(t05VarArr[0].c, d2bVar.H0), R.raw.error, 36);
                            break;
                        } else if (Y1 == null && X1 != null) {
                            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                            tL_users_getFullUser.id = kh7.s1(d2bVar.a).q1(X1);
                            ConnectionsManager.getInstance(d2bVar.a).sendRequest(tL_users_getFullUser, new zu0((Object) d2bVar, (Object) t05VarArr, (Object) l, (Object) ts9Var, (byte) 20));
                            break;
                        }
                    }
                    ts9Var.run();
                    break;
                } else if (i5 >= i4) {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, d2bVar.H0, d2bVar.getContext());
                        String M02 = ag6.M0(2131750055, null);
                        qd qdVar2 = alertDialog$Builder3.a;
                        qdVar2.S = M02;
                        qdVar2.U = ag6.M0(2131750054, null);
                        String y = c.D(d2bVar.a).y();
                        LinearLayout linearLayout = new LinearLayout(d2bVar.getContext());
                        linearLayout.setOrientation(1);
                        if (!TextUtils.isEmpty(y)) {
                            TextView textView = new TextView(d2bVar.getContext());
                            textView.setTypeface(pl.p1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(pl.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, pl.M(14.0f), 0, pl.M(14.0f));
                            int i10 = lvb.j5;
                            int v0 = lvb.v0(i10, d2bVar.H0);
                            ShapeDrawable b0 = lvb.b0(pl.M(20.0f), lvb.p1(0.045f, v0));
                            fwb K = jwb.K(0.045f, i10);
                            hvb hvbVar = d2bVar.H0;
                            textView.setBackground(b0);
                            jwb.j(textView, b0, K, null, hvbVar);
                            int v02 = lvb.v0(lvb.r5, d2bVar.H0);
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
                            linearLayout.addView(textView, j0f.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(d2bVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        jwb.X(textView2, lvb.j5, d2bVar.H0);
                        io9.p(textView2, 17, null, 2131750059);
                        linearLayout.addView(textView2, j0f.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(d2bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i13 = lvb.r5;
                        d2bVar.W0(linearLayout2, R.drawable.msg_settings, 14, i13, ag6.M0(2131745167, null), true);
                        d2bVar.W0(linearLayout2, R.drawable.mini_gram_14, 15, lvb.Fi, ag6.M0(2131742786, null), true);
                        d2bVar.W0(linearLayout2, R.drawable.menu_gift, 14, i13, ag6.M0(2131742762, null), false);
                        linearLayout.addView(linearLayout2, j0f.t(-2, -2, 1, 0, 7, 0, 3));
                        d2bVar.r3 = true;
                        ii2 ii2Var = new ii2(1, d2bVar.H0, d2bVar.getContext());
                        int i14 = lvb.i6;
                        fg0 f0 = lvb.f0(lvb.v0(i14, d2bVar.H0), 7, pl.M(12.0f));
                        fwb M = jwb.M(i14);
                        hvb hvbVar2 = d2bVar.H0;
                        ii2Var.setBackground(f0);
                        jwb.j(ii2Var, f0, null, M, hvbVar2);
                        ii2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ii2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (ag6.a0 ? 5 : 3) | 16;
                        ii2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        ii2Var.e(ag6.M0(2131750089, null), "", true, false, false);
                        ii2Var.setPadding(ag6.a0 ? pl.M(4.0f) : 0, pl.M(12.0f), ag6.a0 ? 0 : pl.M(4.0f), pl.M(12.0f));
                        ii2Var.setOnClickListener(new o39(d2bVar, ii2Var, (byte) 19));
                        linearLayout.addView(ii2Var, j0f.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        qdVar2.H = (byte) 20;
                        r4 = 0;
                        final byte b2 = 0;
                        alertDialog$Builder3.j(ag6.M0(2131750060, null), new nd() { // from class: xya
                            @Override // nd
                            public final void n(qd qdVar3, int i15) {
                                byte b3 = b2;
                                t05[] t05VarArr2 = t05VarArr;
                                d2b d2bVar2 = d2bVar;
                                switch (b3) {
                                    case 0:
                                        k11 g = qdVar3.g(i15, true, true);
                                        t05 t05Var = t05VarArr2[0];
                                        Objects.requireNonNull(t05Var);
                                        d2bVar2.t2(true, qdVar3, g, new i05(t05Var, (byte) 1));
                                        break;
                                    default:
                                        k11 g2 = qdVar3.g(i15, true, true);
                                        t05 t05Var2 = t05VarArr2[0];
                                        Objects.requireNonNull(t05Var2);
                                        d2bVar2.t2(false, qdVar3, g2, new i05(t05Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(d2bVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new e1b(d2bVar.getContext(), tL_starGiftUnique), j0f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(d2bVar.getContext());
                        int i15 = lvb.j5;
                        tg4.x(textView3, i15, d2bVar.H0, 1, 20.0f);
                        textView3.setText(ag6.M0(2131750163, null));
                        linearLayout3.addView(textView3, j0f.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(d2bVar.getContext());
                        jwb.X(textView4, i15, d2bVar.H0);
                        textView4.setTextSize(1, 16.0f);
                        io9.q(null, null, 2131750164, new Object[]{d2bVar.n1()}, textView4);
                        linearLayout3.addView(textView4, j0f.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, d2bVar.H0, d2bVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r4 = 0;
                        final byte b3 = 1;
                        alertDialog$Builder4.j(ag6.M0(2131750165, null), new nd() { // from class: xya
                            @Override // nd
                            public final void n(qd qdVar3, int i152) {
                                byte b32 = b3;
                                t05[] t05VarArr2 = t05VarArr;
                                d2b d2bVar2 = d2bVar;
                                switch (b32) {
                                    case 0:
                                        k11 g = qdVar3.g(i152, true, true);
                                        t05 t05Var = t05VarArr2[0];
                                        Objects.requireNonNull(t05Var);
                                        d2bVar2.t2(true, qdVar3, g, new i05(t05Var, (byte) 1));
                                        break;
                                    default:
                                        k11 g2 = qdVar3.g(i152, true, true);
                                        t05 t05Var2 = t05VarArr2[0];
                                        Objects.requireNonNull(t05Var2);
                                        d2bVar2.t2(false, qdVar3, g2, new i05(t05Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    xq8.y(r4, 2131752562, alertDialog$Builder, r4);
                    break;
                } else {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, d2bVar.H0, d2bVar.getContext());
                    String M03 = ag6.M0(2131750158, null);
                    qd qdVar3 = alertDialog$Builder2.a;
                    qdVar3.S = M03;
                    qdVar3.U = ag6.G(Math.max(1, i3), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                }
                a10.u(null, 2131747505, alertDialog$Builder2, null);
                break;
        }
    }

    public /* synthetic */ rg(d2b d2bVar, int i, int i2, int i3, t05[] t05VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = d2bVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = t05VarArr;
        this.g = tL_starGiftUnique;
    }
}
