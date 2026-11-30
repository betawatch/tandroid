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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg implements ngc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ jg(int i, int i2, zh zhVar, bi biVar, int i3, ai aiVar) {
        this.b = i;
        this.c = i2;
        this.e = zhVar;
        this.f = biVar;
        this.d = i3;
        this.g = aiVar;
    }

    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [fd, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v27 */
    @Override // ngc
    public final void a(Object obj) {
        int i;
        int i2;
        ?? r5;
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
                zh zhVar = (zh) callback;
                bi biVar = (bi) obj3;
                ai aiVar = (ai) obj2;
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
                    i2 = zhVar.getValue();
                    i = biVar.getValue();
                } else {
                    i = i3 % 60;
                    i2 = (i3 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                zhVar.setMinValue(i7);
                zhVar.setMaxValue(i9);
                if (i2 > i9) {
                    zhVar.setValue(i9);
                    i2 = i9;
                } else if (i2 < i7) {
                    zhVar.setValue(i7);
                    i2 = i7;
                }
                if (i2 <= i7) {
                    biVar.setMinValue(i6);
                    biVar.setMaxValue(i7 == i9 ? i8 : 59);
                } else if (i2 >= i9) {
                    if (i7 != i9) {
                        i6 = 0;
                    }
                    biVar.setMinValue(i6);
                    biVar.setMaxValue(i8);
                } else if (i7 == i9) {
                    biVar.setMinValue(i6);
                    biVar.setMaxValue(i8);
                } else {
                    biVar.setMinValue(0);
                    biVar.setMaxValue(59);
                }
                if (i > biVar.getMaxValue()) {
                    i = biVar.getMaxValue();
                    biVar.setValue(i);
                } else if (i < biVar.getMinValue()) {
                    i = biVar.getMinValue();
                    biVar.setValue(i);
                }
                if (!bool.booleanValue()) {
                    zhVar.setValue(i2);
                    biVar.setValue(i);
                }
                aiVar.invalidate();
                break;
            default:
                final sya syaVar = (sya) callback;
                final ty4[] ty4VarArr = (ty4[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    oq9 oq9Var = new oq9(syaVar, l, ty4VarArr, (byte) 26);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull N0 = ef7.s1(syaVar.a).N0(-l.longValue());
                        if (N0 == null) {
                            TLRPC.TL_channels_getFullChannel tL_channels_getFullChannel = new TLRPC.TL_channels_getFullChannel();
                            tL_channels_getFullChannel.channel = ef7.s1(syaVar.a).h1(-l.longValue());
                            ConnectionsManager.getInstance(syaVar.a).sendRequest(tL_channels_getFullChannel, new bo7(syaVar, oq9Var, (byte) 29));
                            break;
                        } else if (!N0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, syaVar.J0, syaVar.getContext());
                            String M0 = xd6.M0(2131750213, null);
                            id idVar = alertDialog$Builder2.a;
                            idVar.S = M0;
                            idVar.U = xd6.M0(2131750214, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User X1 = ef7.s1(syaVar.a).X1(l);
                        TLRPC.UserFull Y1 = ef7.s1(syaVar.a).Y1(l.longValue());
                        if (Y1 != null && (disallowedGiftsSettings = Y1.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            b00.v(xd6.a0(null, null, 2131743389, ig3.s(l.longValue())), new e31(ty4VarArr[0].c, syaVar.J0), R.raw.error, 36);
                            break;
                        } else if (Y1 == null && X1 != null) {
                            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                            tL_users_getFullUser.id = ef7.s1(syaVar.a).q1(X1);
                            ConnectionsManager.getInstance(syaVar.a).sendRequest(tL_users_getFullUser, new au0((Object) syaVar, (Object) ty4VarArr, (Object) l, (Object) oq9Var, (byte) 19));
                            break;
                        }
                    }
                    oq9Var.run();
                    break;
                } else if (i5 >= i4) {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, syaVar.J0, syaVar.getContext());
                        String M02 = xd6.M0(2131750055, null);
                        id idVar2 = alertDialog$Builder3.a;
                        idVar2.S = M02;
                        idVar2.U = xd6.M0(2131750054, null);
                        String y = c.D(syaVar.a).y();
                        LinearLayout linearLayout = new LinearLayout(syaVar.getContext());
                        linearLayout.setOrientation(1);
                        if (!TextUtils.isEmpty(y)) {
                            TextView textView = new TextView(syaVar.getContext());
                            textView.setTypeface(hl.o1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(hl.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, hl.M(14.0f), 0, hl.M(14.0f));
                            int i10 = xrb.j5;
                            int v0 = xrb.v0(i10, syaVar.J0);
                            ShapeDrawable b0 = xrb.b0(hl.M(20.0f), xrb.p1(0.045f, v0));
                            rsb K = vsb.K(0.045f, i10);
                            trb trbVar = syaVar.J0;
                            textView.setBackground(b0);
                            vsb.j(textView, b0, K, null, trbVar);
                            int v02 = xrb.v0(xrb.r5, syaVar.J0);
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
                            linearLayout.addView(textView, rwe.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(syaVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        vsb.X(textView2, xrb.j5, syaVar.J0);
                        byte b2 = 17;
                        jl9.p(textView2, 17, null, 2131750059);
                        linearLayout.addView(textView2, rwe.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(syaVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i13 = xrb.r5;
                        syaVar.c1(linearLayout2, R.drawable.msg_settings, 14, i13, xd6.M0(2131745215, null), true);
                        syaVar.c1(linearLayout2, R.drawable.mini_gram_14, 15, xrb.Fi, xd6.M0(2131742837, null), true);
                        syaVar.c1(linearLayout2, R.drawable.menu_gift, 14, i13, xd6.M0(2131742813, null), false);
                        linearLayout.addView(linearLayout2, rwe.t(-2, -2, 1, 0, 7, 0, 3));
                        syaVar.v3 = true;
                        ch2 ch2Var = new ch2(1, syaVar.J0, syaVar.getContext());
                        int i14 = xrb.i6;
                        hf0 f0 = xrb.f0(xrb.v0(i14, syaVar.J0), 7, hl.M(12.0f));
                        rsb M = vsb.M(i14);
                        trb trbVar2 = syaVar.J0;
                        ch2Var.setBackground(f0);
                        vsb.j(ch2Var, f0, null, M, trbVar2);
                        ch2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ch2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (xd6.a0 ? 5 : 3) | 16;
                        ch2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        ch2Var.e(xd6.M0(2131750089, null), "", true, false, false);
                        ch2Var.setPadding(xd6.a0 ? hl.M(4.0f) : 0, hl.M(12.0f), xd6.a0 ? 0 : hl.M(4.0f), hl.M(12.0f));
                        ch2Var.setOnClickListener(new b19(syaVar, ch2Var, b2));
                        linearLayout.addView(ch2Var, rwe.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        idVar2.H = (byte) 20;
                        r5 = 0;
                        final byte b3 = 0;
                        alertDialog$Builder3.j(xd6.M0(2131750060, null), new fd() { // from class: lva
                            @Override // fd
                            public final void u(id idVar3, int i15) {
                                byte b4 = b3;
                                ty4[] ty4VarArr2 = ty4VarArr;
                                sya syaVar2 = syaVar;
                                switch (b4) {
                                    case 0:
                                        m01 g = idVar3.g(i15, true, true);
                                        ty4 ty4Var = ty4VarArr2[0];
                                        Objects.requireNonNull(ty4Var);
                                        syaVar2.z2(true, idVar3, g, new iy4(ty4Var, (byte) 1));
                                        break;
                                    default:
                                        m01 g2 = idVar3.g(i15, true, true);
                                        ty4 ty4Var2 = ty4VarArr2[0];
                                        Objects.requireNonNull(ty4Var2);
                                        syaVar2.z2(false, idVar3, g2, new iy4(ty4Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(syaVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new txa(syaVar.getContext(), tL_starGiftUnique), rwe.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(syaVar.getContext());
                        int i15 = xrb.j5;
                        se4.x(textView3, i15, syaVar.J0, 1, 20.0f);
                        textView3.setText(xd6.M0(2131750163, null));
                        linearLayout3.addView(textView3, rwe.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(syaVar.getContext());
                        vsb.X(textView4, i15, syaVar.J0);
                        textView4.setTextSize(1, 16.0f);
                        jl9.q(null, null, 2131750164, new Object[]{syaVar.t1()}, textView4);
                        linearLayout3.addView(textView4, rwe.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, syaVar.J0, syaVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r5 = 0;
                        final byte b4 = 1;
                        alertDialog$Builder4.j(xd6.M0(2131750165, null), new fd() { // from class: lva
                            @Override // fd
                            public final void u(id idVar3, int i152) {
                                byte b42 = b4;
                                ty4[] ty4VarArr2 = ty4VarArr;
                                sya syaVar2 = syaVar;
                                switch (b42) {
                                    case 0:
                                        m01 g = idVar3.g(i152, true, true);
                                        ty4 ty4Var = ty4VarArr2[0];
                                        Objects.requireNonNull(ty4Var);
                                        syaVar2.z2(true, idVar3, g, new iy4(ty4Var, (byte) 1));
                                        break;
                                    default:
                                        m01 g2 = idVar3.g(i152, true, true);
                                        ty4 ty4Var2 = ty4VarArr2[0];
                                        Objects.requireNonNull(ty4Var2);
                                        syaVar2.z2(false, idVar3, g2, new iy4(ty4Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    tn8.y(r5, 2131752562, alertDialog$Builder, r5);
                    break;
                } else {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, syaVar.J0, syaVar.getContext());
                    String M03 = xd6.M0(2131750158, null);
                    id idVar3 = alertDialog$Builder2.a;
                    idVar3.S = M03;
                    idVar3.U = xd6.G(Math.max(1, i3), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                }
                b00.u(null, 2131747550, alertDialog$Builder2, null);
                break;
        }
    }

    public /* synthetic */ jg(sya syaVar, int i, int i2, int i3, ty4[] ty4VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = syaVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = ty4VarArr;
        this.g = tL_starGiftUnique;
    }
}
