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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh implements rfc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ jh(int i, int i2, zi ziVar, bj bjVar, int i3, aj ajVar) {
        this.b = i;
        this.c = i2;
        this.e = ziVar;
        this.f = bjVar;
        this.d = i3;
        this.g = ajVar;
    }

    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14, types: [fe, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v26 */
    @Override // rfc
    public final void a(Object obj) {
        int i;
        int i2;
        ?? r10;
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
                zi ziVar = (zi) callback;
                bj bjVar = (bj) obj3;
                aj ajVar = (aj) obj2;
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
                    i2 = ziVar.getValue();
                    i = bjVar.getValue();
                } else {
                    i = i3 % 60;
                    i2 = (i3 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                ziVar.setMinValue(i7);
                ziVar.setMaxValue(i9);
                if (i2 > i9) {
                    ziVar.setValue(i9);
                    i2 = i9;
                } else if (i2 < i7) {
                    ziVar.setValue(i7);
                    i2 = i7;
                }
                if (i2 <= i7) {
                    bjVar.setMinValue(i6);
                    bjVar.setMaxValue(i7 == i9 ? i8 : 59);
                } else if (i2 >= i9) {
                    if (i7 != i9) {
                        i6 = 0;
                    }
                    bjVar.setMinValue(i6);
                    bjVar.setMaxValue(i8);
                } else if (i7 == i9) {
                    bjVar.setMinValue(i6);
                    bjVar.setMaxValue(i8);
                } else {
                    bjVar.setMinValue(0);
                    bjVar.setMaxValue(59);
                }
                if (i > bjVar.getMaxValue()) {
                    i = bjVar.getMaxValue();
                    bjVar.setValue(i);
                } else if (i < bjVar.getMinValue()) {
                    i = bjVar.getMinValue();
                    bjVar.setValue(i);
                }
                if (!bool.booleanValue()) {
                    ziVar.setValue(i2);
                    bjVar.setValue(i);
                }
                ajVar.invalidate();
                break;
            default:
                final sxa sxaVar = (sxa) callback;
                final uy4[] uy4VarArr = (uy4[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                byte b2 = 20;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    cu9 cu9Var = new cu9(sxaVar, l, uy4VarArr, b2);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull O0 = ye7.t1(sxaVar.a).O0(-l.longValue());
                        if (O0 == null) {
                            TLRPC.TL_channels_getFullChannel tL_channels_getFullChannel = new TLRPC.TL_channels_getFullChannel();
                            tL_channels_getFullChannel.channel = ye7.t1(sxaVar.a).i1(-l.longValue());
                            ConnectionsManager.getInstance(sxaVar.a).sendRequest(tL_channels_getFullChannel, new un7(sxaVar, cu9Var, (byte) 29));
                            break;
                        } else if (!O0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, sxaVar.J0, sxaVar.getContext());
                            String M0 = nd6.M0(2131750189, null);
                            ie ieVar = alertDialog$Builder2.a;
                            ieVar.S = M0;
                            ieVar.U = nd6.M0(2131750190, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User Y1 = ye7.t1(sxaVar.a).Y1(l);
                        TLRPC.UserFull Z1 = ye7.t1(sxaVar.a).Z1(l.longValue());
                        if (Z1 != null && (disallowedGiftsSettings = Z1.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            b10.v(nd6.a0(null, null, 2131743365, fh3.s(l.longValue())), new d41(uy4VarArr[0].c, sxaVar.J0), R.raw.error, 36);
                            break;
                        } else if (Z1 == null && Y1 != null) {
                            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                            tL_users_getFullUser.id = ye7.t1(sxaVar.a).r1(Y1);
                            ConnectionsManager.getInstance(sxaVar.a).sendRequest(tL_users_getFullUser, new av0((Object) sxaVar, (Object) uy4VarArr, (Object) l, (Object) cu9Var, (byte) 19));
                            break;
                        }
                    }
                    cu9Var.run();
                    break;
                } else if (i5 >= i4) {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, sxaVar.J0, sxaVar.getContext());
                        String M02 = nd6.M0(2131750031, null);
                        ie ieVar2 = alertDialog$Builder3.a;
                        ieVar2.S = M02;
                        ieVar2.U = nd6.M0(2131750030, null);
                        String x = c.C(sxaVar.a).x();
                        LinearLayout linearLayout = new LinearLayout(sxaVar.getContext());
                        linearLayout.setOrientation(1);
                        if (!TextUtils.isEmpty(x)) {
                            TextView textView = new TextView(sxaVar.getContext());
                            textView.setTypeface(hm.n1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(hm.L(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, hm.L(14.0f), 0, hm.L(14.0f));
                            int i10 = brb.j5;
                            int v0 = brb.v0(i10, sxaVar.J0);
                            ShapeDrawable b0 = brb.b0(hm.L(20.0f), brb.p1(0.045f, v0));
                            wrb K = asb.K(0.045f, i10);
                            wqb wqbVar = sxaVar.J0;
                            textView.setBackground(b0);
                            asb.j(textView, b0, K, null, wqbVar);
                            int v02 = brb.v0(brb.r5, sxaVar.J0);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            int length = (x.length() + 3) / 4;
                            for (int i11 = 0; i11 < length; i11++) {
                                if (i11 > 0) {
                                    spannableStringBuilder.append((CharSequence) (i11 % 4 == 0 ? "\n" : " "));
                                }
                                int length2 = spannableStringBuilder.length();
                                int i12 = i11 << 2;
                                spannableStringBuilder.append((CharSequence) x, i12, Math.min(x.length(), i12 + 4));
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(((i11 / 4) + (i11 % 4)) % 2 == 0 ? v0 : v02), length2, spannableStringBuilder.length(), 33);
                            }
                            textView.setText(spannableStringBuilder);
                            linearLayout.addView(textView, dve.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(sxaVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        asb.X(textView2, brb.j5, sxaVar.J0);
                        mk9.q(textView2, 17, null, 2131750035);
                        linearLayout.addView(textView2, dve.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(sxaVar.getContext());
                        linearLayout2.setOrientation(0);
                        byte b3 = 16;
                        linearLayout2.setGravity(16);
                        int i13 = brb.r5;
                        sxaVar.c1(linearLayout2, R.drawable.msg_settings, 14, i13, nd6.M0(2131745191, null), true);
                        sxaVar.c1(linearLayout2, R.drawable.mini_gram_14, 15, brb.Fi, nd6.M0(2131742813, null), true);
                        sxaVar.c1(linearLayout2, R.drawable.menu_gift, 14, i13, nd6.M0(2131742789, null), false);
                        linearLayout.addView(linearLayout2, dve.t(-2, -2, 1, 0, 7, 0, 3));
                        sxaVar.v3 = true;
                        ai2 ai2Var = new ai2(1, sxaVar.J0, sxaVar.getContext());
                        int i14 = brb.i6;
                        hg0 f0 = brb.f0(brb.v0(i14, sxaVar.J0), 7, hm.L(12.0f));
                        wrb M = asb.M(i14);
                        wqb wqbVar2 = sxaVar.J0;
                        ai2Var.setBackground(f0);
                        asb.j(ai2Var, f0, null, M, wqbVar2);
                        ai2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ai2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (nd6.a0 ? 5 : 3) | 16;
                        ai2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        ai2Var.e(nd6.M0(2131750065, null), "", true, false, false);
                        ai2Var.setPadding(nd6.a0 ? hm.L(4.0f) : 0, hm.L(12.0f), nd6.a0 ? 0 : hm.L(4.0f), hm.L(12.0f));
                        ai2Var.setOnClickListener(new y09(sxaVar, ai2Var, b3));
                        linearLayout.addView(ai2Var, dve.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        ieVar2.H = (byte) 20;
                        r10 = 0;
                        final byte b4 = 0;
                        alertDialog$Builder3.j(nd6.M0(2131750036, null), new fe() { // from class: mua
                            @Override // fe
                            public final void v(ie ieVar3, int i15) {
                                byte b5 = b4;
                                uy4[] uy4VarArr2 = uy4VarArr;
                                sxa sxaVar2 = sxaVar;
                                switch (b5) {
                                    case 0:
                                        l11 g = ieVar3.g(i15, true, true);
                                        uy4 uy4Var = uy4VarArr2[0];
                                        Objects.requireNonNull(uy4Var);
                                        sxaVar2.z2(true, ieVar3, g, new jy4(uy4Var, (byte) 1));
                                        break;
                                    default:
                                        l11 g2 = ieVar3.g(i15, true, true);
                                        uy4 uy4Var2 = uy4VarArr2[0];
                                        Objects.requireNonNull(uy4Var2);
                                        sxaVar2.z2(false, ieVar3, g2, new jy4(uy4Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(sxaVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new twa(sxaVar.getContext(), tL_starGiftUnique), dve.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(sxaVar.getContext());
                        int i15 = brb.j5;
                        te4.w(textView3, i15, sxaVar.J0, 1, 20.0f);
                        textView3.setText(nd6.M0(2131750139, null));
                        linearLayout3.addView(textView3, dve.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(sxaVar.getContext());
                        asb.X(textView4, i15, sxaVar.J0);
                        textView4.setTextSize(1, 16.0f);
                        mk9.r(null, null, 2131750140, new Object[]{sxaVar.t1()}, textView4);
                        linearLayout3.addView(textView4, dve.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, sxaVar.J0, sxaVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r10 = 0;
                        final byte b5 = 1;
                        alertDialog$Builder4.j(nd6.M0(2131750141, null), new fe() { // from class: mua
                            @Override // fe
                            public final void v(ie ieVar3, int i152) {
                                byte b52 = b5;
                                uy4[] uy4VarArr2 = uy4VarArr;
                                sxa sxaVar2 = sxaVar;
                                switch (b52) {
                                    case 0:
                                        l11 g = ieVar3.g(i152, true, true);
                                        uy4 uy4Var = uy4VarArr2[0];
                                        Objects.requireNonNull(uy4Var);
                                        sxaVar2.z2(true, ieVar3, g, new jy4(uy4Var, (byte) 1));
                                        break;
                                    default:
                                        l11 g2 = ieVar3.g(i152, true, true);
                                        uy4 uy4Var2 = uy4VarArr2[0];
                                        Objects.requireNonNull(uy4Var2);
                                        sxaVar2.z2(false, ieVar3, g2, new jy4(uy4Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    um8.y(r10, 2131752538, alertDialog$Builder, r10);
                    break;
                } else {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, sxaVar.J0, sxaVar.getContext());
                    String M03 = nd6.M0(2131750134, null);
                    ie ieVar3 = alertDialog$Builder2.a;
                    ieVar3.S = M03;
                    ieVar3.U = nd6.G(Math.max(1, i3), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                }
                b10.u(null, 2131747526, alertDialog$Builder2, null);
                break;
        }
    }

    public /* synthetic */ jh(sxa sxaVar, int i, int i2, int i3, uy4[] uy4VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = sxaVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = uy4VarArr;
        this.g = tL_starGiftUnique;
    }
}
