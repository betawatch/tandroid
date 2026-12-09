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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dh implements glc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ dh(int i, int i2, ti tiVar, vi viVar, int i3, ui uiVar) {
        this.b = i;
        this.c = i2;
        this.e = tiVar;
        this.f = viVar;
        this.d = i3;
        this.g = uiVar;
    }

    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.lang.String, vd] */
    /* JADX WARN: Type inference failed for: r4v40 */
    @Override // glc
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
                ti tiVar = (ti) callback;
                vi viVar = (vi) obj3;
                ui uiVar = (ui) obj2;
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
                    i2 = tiVar.getValue();
                    i = viVar.getValue();
                } else {
                    i = i3 % 60;
                    i2 = (i3 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                tiVar.setMinValue(i7);
                tiVar.setMaxValue(i9);
                if (i2 > i9) {
                    tiVar.setValue(i9);
                    i2 = i9;
                } else if (i2 < i7) {
                    tiVar.setValue(i7);
                    i2 = i7;
                }
                if (i2 <= i7) {
                    viVar.setMinValue(i6);
                    viVar.setMaxValue(i7 == i9 ? i8 : 59);
                } else if (i2 >= i9) {
                    if (i7 != i9) {
                        i6 = 0;
                    }
                    viVar.setMinValue(i6);
                    viVar.setMaxValue(i8);
                } else if (i7 == i9) {
                    viVar.setMinValue(i6);
                    viVar.setMaxValue(i8);
                } else {
                    viVar.setMinValue(0);
                    viVar.setMaxValue(59);
                }
                if (i > viVar.getMaxValue()) {
                    i = viVar.getMaxValue();
                    viVar.setValue(i);
                } else if (i < viVar.getMinValue()) {
                    i = viVar.getMinValue();
                    viVar.setValue(i);
                }
                if (!bool.booleanValue()) {
                    tiVar.setValue(i2);
                    viVar.setValue(i);
                }
                uiVar.invalidate();
                break;
            default:
                final h3b h3bVar = (h3b) callback;
                final d25[] d25VarArr = (d25[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    zt9 zt9Var = new zt9(h3bVar, l, d25VarArr, (byte) 28);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull N0 = xi7.s1(h3bVar.a).N0(-l.longValue());
                        if (N0 == null) {
                            TLRPC.TL_channels_getFullChannel tL_channels_getFullChannel = new TLRPC.TL_channels_getFullChannel();
                            tL_channels_getFullChannel.channel = xi7.s1(h3bVar.a).h1(-l.longValue());
                            ConnectionsManager.getInstance(h3bVar.a).sendRequest(tL_channels_getFullChannel, new qr7(h3bVar, zt9Var, (byte) 29));
                            break;
                        } else if (!N0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, h3bVar.H0, h3bVar.getContext());
                            String M0 = kh6.M0(2131750214, null);
                            de deVar = alertDialog$Builder2.a;
                            deVar.S = M0;
                            deVar.U = kh6.M0(2131750215, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User X1 = xi7.s1(h3bVar.a).X1(l);
                        TLRPC.UserFull Y1 = xi7.s1(h3bVar.a).Y1(l.longValue());
                        if (Y1 != null && (disallowedGiftsSettings = Y1.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            k10.v(kh6.a0(null, null, 2131743330, gi3.s(l.longValue())), new m41(d25VarArr[0].c, h3bVar.H0), R.raw.error, 36);
                            break;
                        } else if (Y1 == null && X1 != null) {
                            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                            tL_users_getFullUser.id = xi7.s1(h3bVar.a).q1(X1);
                            ConnectionsManager.getInstance(h3bVar.a).sendRequest(tL_users_getFullUser, new jv0((Object) h3bVar, (Object) d25VarArr, (Object) l, (Object) zt9Var, (byte) 22));
                            break;
                        }
                    }
                    zt9Var.run();
                    break;
                } else if (i5 >= i4) {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, h3bVar.H0, h3bVar.getContext());
                        String M02 = kh6.M0(2131750056, null);
                        de deVar2 = alertDialog$Builder3.a;
                        deVar2.S = M02;
                        deVar2.U = kh6.M0(2131750055, null);
                        String y = c.D(h3bVar.a).y();
                        LinearLayout linearLayout = new LinearLayout(h3bVar.getContext());
                        linearLayout.setOrientation(1);
                        if (!TextUtils.isEmpty(y)) {
                            TextView textView = new TextView(h3bVar.getContext());
                            textView.setTypeface(bm.q1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(bm.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, bm.M(14.0f), 0, bm.M(14.0f));
                            int i10 = nwb.j5;
                            int w0 = nwb.w0(i10, h3bVar.H0);
                            ShapeDrawable b0 = nwb.b0(bm.M(20.0f), nwb.r1(0.045f, w0));
                            hxb K = lxb.K(0.045f, i10);
                            iwb iwbVar = h3bVar.H0;
                            textView.setBackground(b0);
                            lxb.j(textView, b0, K, null, iwbVar);
                            int w02 = nwb.w0(nwb.r5, h3bVar.H0);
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
                            linearLayout.addView(textView, k1f.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(h3bVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        lxb.X(textView2, nwb.j5, h3bVar.H0);
                        op9.q(textView2, 17, null, 2131750060);
                        linearLayout.addView(textView2, k1f.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(h3bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i13 = nwb.r5;
                        h3bVar.W0(linearLayout2, R.drawable.msg_settings, 14, i13, kh6.M0(2131745159, null), true);
                        h3bVar.W0(linearLayout2, R.drawable.mini_gram_14, 15, nwb.Di, kh6.M0(2131742778, null), true);
                        h3bVar.W0(linearLayout2, R.drawable.menu_gift, 14, i13, kh6.M0(2131742754, null), false);
                        linearLayout.addView(linearLayout2, k1f.t(-2, -2, 1, 0, 7, 0, 3));
                        h3bVar.s3 = true;
                        ri2 ri2Var = new ri2(1, h3bVar.H0, h3bVar.getContext());
                        int i14 = nwb.i6;
                        pg0 f0 = nwb.f0(nwb.w0(i14, h3bVar.H0), 7, bm.M(12.0f));
                        hxb M = lxb.M(i14);
                        iwb iwbVar2 = h3bVar.H0;
                        ri2Var.setBackground(f0);
                        lxb.j(ri2Var, f0, null, M, iwbVar2);
                        ri2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ri2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (kh6.a0 ? 5 : 3) | 16;
                        ri2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        ri2Var.e(kh6.M0(2131750090, null), "", true, false, false);
                        ri2Var.setPadding(kh6.a0 ? bm.M(4.0f) : 0, bm.M(12.0f), kh6.a0 ? 0 : bm.M(4.0f), bm.M(12.0f));
                        ri2Var.setOnClickListener(new px8(h3bVar, ri2Var, (byte) 21));
                        linearLayout.addView(ri2Var, k1f.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        deVar2.H = (byte) 20;
                        r4 = 0;
                        final byte b2 = 0;
                        alertDialog$Builder3.j(kh6.M0(2131750061, null), new vd() { // from class: yza
                            @Override // vd
                            public final void m(de deVar3, int i15) {
                                byte b3 = b2;
                                d25[] d25VarArr2 = d25VarArr;
                                h3b h3bVar2 = h3bVar;
                                switch (b3) {
                                    case 0:
                                        u11 h = deVar3.h(i15, true, true);
                                        d25 d25Var = d25VarArr2[0];
                                        Objects.requireNonNull(d25Var);
                                        h3bVar2.u2(true, deVar3, h, new s15(d25Var, (byte) 1));
                                        break;
                                    default:
                                        u11 h2 = deVar3.h(i15, true, true);
                                        d25 d25Var2 = d25VarArr2[0];
                                        Objects.requireNonNull(d25Var2);
                                        h3bVar2.u2(false, deVar3, h2, new s15(d25Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(h3bVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new i2b(h3bVar.getContext(), tL_starGiftUnique), k1f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(h3bVar.getContext());
                        int i15 = nwb.j5;
                        bh4.w(textView3, i15, h3bVar.H0, 1, 20.0f);
                        textView3.setText(kh6.M0(2131750164, null));
                        linearLayout3.addView(textView3, k1f.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(h3bVar.getContext());
                        lxb.X(textView4, i15, h3bVar.H0);
                        textView4.setTextSize(1, 16.0f);
                        op9.r(null, null, 2131750165, new Object[]{h3bVar.n1()}, textView4);
                        linearLayout3.addView(textView4, k1f.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, h3bVar.H0, h3bVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r4 = 0;
                        final byte b3 = 1;
                        alertDialog$Builder4.j(kh6.M0(2131750166, null), new vd() { // from class: yza
                            @Override // vd
                            public final void m(de deVar3, int i152) {
                                byte b32 = b3;
                                d25[] d25VarArr2 = d25VarArr;
                                h3b h3bVar2 = h3bVar;
                                switch (b32) {
                                    case 0:
                                        u11 h = deVar3.h(i152, true, true);
                                        d25 d25Var = d25VarArr2[0];
                                        Objects.requireNonNull(d25Var);
                                        h3bVar2.u2(true, deVar3, h, new s15(d25Var, (byte) 1));
                                        break;
                                    default:
                                        u11 h2 = deVar3.h(i152, true, true);
                                        d25 d25Var2 = d25VarArr2[0];
                                        Objects.requireNonNull(d25Var2);
                                        h3bVar2.u2(false, deVar3, h2, new s15(d25Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    js8.y(r4, 2131752563, alertDialog$Builder, r4);
                    break;
                } else {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, h3bVar.H0, h3bVar.getContext());
                    String M03 = kh6.M0(2131750159, null);
                    de deVar3 = alertDialog$Builder2.a;
                    deVar3.S = M03;
                    deVar3.U = kh6.G(Math.max(1, i3), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                }
                k10.u(null, 2131747497, alertDialog$Builder2, null);
                break;
        }
    }

    public /* synthetic */ dh(h3b h3bVar, int i, int i2, int i3, d25[] d25VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = h3bVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = d25VarArr;
        this.g = tL_starGiftUnique;
    }
}
