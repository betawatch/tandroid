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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch implements xkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ch(int i, int i2, si siVar, ui uiVar, int i3, ti tiVar) {
        this.b = i;
        this.c = i2;
        this.e = siVar;
        this.f = uiVar;
        this.d = i3;
        this.g = tiVar;
    }

    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.lang.String, ud] */
    /* JADX WARN: Type inference failed for: r4v40 */
    @Override // xkc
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
                si siVar = (si) callback;
                ui uiVar = (ui) obj3;
                ti tiVar = (ti) obj2;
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
                    i2 = siVar.getValue();
                    i = uiVar.getValue();
                } else {
                    i = i3 % 60;
                    i2 = (i3 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                siVar.setMinValue(i7);
                siVar.setMaxValue(i9);
                if (i2 > i9) {
                    siVar.setValue(i9);
                    i2 = i9;
                } else if (i2 < i7) {
                    siVar.setValue(i7);
                    i2 = i7;
                }
                if (i2 <= i7) {
                    uiVar.setMinValue(i6);
                    uiVar.setMaxValue(i7 == i9 ? i8 : 59);
                } else if (i2 >= i9) {
                    if (i7 != i9) {
                        i6 = 0;
                    }
                    uiVar.setMinValue(i6);
                    uiVar.setMaxValue(i8);
                } else if (i7 == i9) {
                    uiVar.setMinValue(i6);
                    uiVar.setMaxValue(i8);
                } else {
                    uiVar.setMinValue(0);
                    uiVar.setMaxValue(59);
                }
                if (i > uiVar.getMaxValue()) {
                    i = uiVar.getMaxValue();
                    uiVar.setValue(i);
                } else if (i < uiVar.getMinValue()) {
                    i = uiVar.getMinValue();
                    uiVar.setValue(i);
                }
                if (!bool.booleanValue()) {
                    siVar.setValue(i2);
                    uiVar.setValue(i);
                }
                tiVar.invalidate();
                break;
            default:
                final d3b d3bVar = (d3b) callback;
                final d25[] d25VarArr = (d25[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    ep9 ep9Var = new ep9(d3bVar, l, d25VarArr, (byte) 29);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull N0 = li7.s1(d3bVar.a).N0(-l.longValue());
                        if (N0 == null) {
                            TLRPC.TL_channels_getFullChannel tL_channels_getFullChannel = new TLRPC.TL_channels_getFullChannel();
                            tL_channels_getFullChannel.channel = li7.s1(d3bVar.a).h1(-l.longValue());
                            ConnectionsManager.getInstance(d3bVar.a).sendRequest(tL_channels_getFullChannel, new dr7(d3bVar, ep9Var, (byte) 28));
                            break;
                        } else if (!N0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, d3bVar.H0, d3bVar.getContext());
                            String M0 = jh6.M0(2131750215, null);
                            ce ceVar = alertDialog$Builder2.a;
                            ceVar.S = M0;
                            ceVar.U = jh6.M0(2131750216, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User X1 = li7.s1(d3bVar.a).X1(l);
                        TLRPC.UserFull Y1 = li7.s1(d3bVar.a).Y1(l.longValue());
                        if (Y1 != null && (disallowedGiftsSettings = Y1.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            j10.v(jh6.a0(null, null, 2131743316, fi3.s(l.longValue())), new m41(d25VarArr[0].c, d3bVar.H0), R.raw.error, 36);
                            break;
                        } else if (Y1 == null && X1 != null) {
                            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                            tL_users_getFullUser.id = li7.s1(d3bVar.a).q1(X1);
                            ConnectionsManager.getInstance(d3bVar.a).sendRequest(tL_users_getFullUser, new jv0((Object) d3bVar, (Object) d25VarArr, (Object) l, (Object) ep9Var, (byte) 21));
                            break;
                        }
                    }
                    ep9Var.run();
                    break;
                } else if (i5 >= i4) {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, d3bVar.H0, d3bVar.getContext());
                        String M02 = jh6.M0(2131750057, null);
                        ce ceVar2 = alertDialog$Builder3.a;
                        ceVar2.S = M02;
                        ceVar2.U = jh6.M0(2131750056, null);
                        String y = c.D(d3bVar.a).y();
                        LinearLayout linearLayout = new LinearLayout(d3bVar.getContext());
                        linearLayout.setOrientation(1);
                        if (!TextUtils.isEmpty(y)) {
                            TextView textView = new TextView(d3bVar.getContext());
                            textView.setTypeface(am.q1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(am.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, am.M(14.0f), 0, am.M(14.0f));
                            int i10 = jwb.j5;
                            int w0 = jwb.w0(i10, d3bVar.H0);
                            ShapeDrawable b0 = jwb.b0(am.M(20.0f), jwb.r1(0.045f, w0));
                            dxb K = hxb.K(0.045f, i10);
                            ewb ewbVar = d3bVar.H0;
                            textView.setBackground(b0);
                            hxb.j(textView, b0, K, null, ewbVar);
                            int w02 = jwb.w0(jwb.r5, d3bVar.H0);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            int length = (y.length() + 3) / 4;
                            for (int i11 = 0; i11 < length; i11++) {
                                if (i11 > 0) {
                                    spannableStringBuilder.append((CharSequence) (i11 % 4 == 0 ? "\n" : " "));
                                }
                                int length2 = spannableStringBuilder.length();
                                int i12 = i11 << 2;
                                spannableStringBuilder.append((CharSequence) y, i12, Math.min(y.length(), i12 + 4));
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(((i11 / 4) + (i11 % 4)) % 2 == 0 ? w0 : w02), length2, spannableStringBuilder.length(), 33);
                            }
                            textView.setText(spannableStringBuilder);
                            linearLayout.addView(textView, b1f.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(d3bVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        hxb.X(textView2, jwb.j5, d3bVar.H0);
                        gp9.q(textView2, 17, null, 2131750061);
                        linearLayout.addView(textView2, b1f.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(d3bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i13 = jwb.r5;
                        d3bVar.W0(linearLayout2, R.drawable.msg_settings, 14, i13, jh6.M0(2131745145, null), true);
                        d3bVar.W0(linearLayout2, R.drawable.mini_gram_14, 15, jwb.Di, jh6.M0(2131742764, null), true);
                        d3bVar.W0(linearLayout2, R.drawable.menu_gift, 14, i13, jh6.M0(2131742740, null), false);
                        linearLayout.addView(linearLayout2, b1f.t(-2, -2, 1, 0, 7, 0, 3));
                        d3bVar.v3 = true;
                        ri2 ri2Var = new ri2(1, d3bVar.H0, d3bVar.getContext());
                        int i14 = jwb.i6;
                        pg0 f0 = jwb.f0(jwb.w0(i14, d3bVar.H0), 7, am.M(12.0f));
                        dxb M = hxb.M(i14);
                        ewb ewbVar2 = d3bVar.H0;
                        ri2Var.setBackground(f0);
                        hxb.j(ri2Var, f0, null, M, ewbVar2);
                        ri2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ri2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (jh6.a0 ? 5 : 3) | 16;
                        ri2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        ri2Var.e(jh6.M0(2131750091, null), "", true, false, false);
                        ri2Var.setPadding(jh6.a0 ? am.M(4.0f) : 0, am.M(12.0f), jh6.a0 ? 0 : am.M(4.0f), am.M(12.0f));
                        ri2Var.setOnClickListener(new gx8(d3bVar, ri2Var, (byte) 20));
                        linearLayout.addView(ri2Var, b1f.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        ceVar2.H = (byte) 20;
                        r4 = 0;
                        final byte b2 = 0;
                        alertDialog$Builder3.j(jh6.M0(2131750062, null), new ud() { // from class: yza
                            @Override // ud
                            public final void p(ce ceVar3, int i15) {
                                byte b3 = b2;
                                d25[] d25VarArr2 = d25VarArr;
                                d3b d3bVar2 = d3bVar;
                                switch (b3) {
                                    case 0:
                                        u11 h = ceVar3.h(i15, true, true);
                                        d25 d25Var = d25VarArr2[0];
                                        Objects.requireNonNull(d25Var);
                                        d3bVar2.w2(true, ceVar3, h, new s15(d25Var, (byte) 1));
                                        break;
                                    default:
                                        u11 h2 = ceVar3.h(i15, true, true);
                                        d25 d25Var2 = d25VarArr2[0];
                                        Objects.requireNonNull(d25Var2);
                                        d3bVar2.w2(false, ceVar3, h2, new s15(d25Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(d3bVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new d2b(d3bVar.getContext(), tL_starGiftUnique), b1f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(d3bVar.getContext());
                        int i15 = jwb.j5;
                        ah4.w(textView3, i15, d3bVar.H0, 1, 20.0f);
                        textView3.setText(jh6.M0(2131750165, null));
                        linearLayout3.addView(textView3, b1f.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(d3bVar.getContext());
                        hxb.X(textView4, i15, d3bVar.H0);
                        textView4.setTextSize(1, 16.0f);
                        gp9.r(null, null, 2131750166, new Object[]{d3bVar.o1()}, textView4);
                        linearLayout3.addView(textView4, b1f.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, d3bVar.H0, d3bVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r4 = 0;
                        final byte b3 = 1;
                        alertDialog$Builder4.j(jh6.M0(2131750167, null), new ud() { // from class: yza
                            @Override // ud
                            public final void p(ce ceVar3, int i152) {
                                byte b32 = b3;
                                d25[] d25VarArr2 = d25VarArr;
                                d3b d3bVar2 = d3bVar;
                                switch (b32) {
                                    case 0:
                                        u11 h = ceVar3.h(i152, true, true);
                                        d25 d25Var = d25VarArr2[0];
                                        Objects.requireNonNull(d25Var);
                                        d3bVar2.w2(true, ceVar3, h, new s15(d25Var, (byte) 1));
                                        break;
                                    default:
                                        u11 h2 = ceVar3.h(i152, true, true);
                                        d25 d25Var2 = d25VarArr2[0];
                                        Objects.requireNonNull(d25Var2);
                                        d3bVar2.w2(false, ceVar3, h2, new s15(d25Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    zr8.y(r4, 2131752564, alertDialog$Builder, r4);
                    break;
                } else {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, d3bVar.H0, d3bVar.getContext());
                    String M03 = jh6.M0(2131750160, null);
                    ce ceVar3 = alertDialog$Builder2.a;
                    ceVar3.S = M03;
                    ceVar3.U = jh6.G(Math.max(1, i3), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                }
                j10.u(null, 2131747489, alertDialog$Builder2, null);
                break;
        }
    }

    public /* synthetic */ ch(d3b d3bVar, int i, int i2, int i3, d25[] d25VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = d3bVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = d25VarArr;
        this.g = tL_starGiftUnique;
    }
}
