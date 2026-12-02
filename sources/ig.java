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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig implements vhc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ig(int i, int i2, yh yhVar, ai aiVar, int i3, zh zhVar) {
        this.b = i;
        this.c = i2;
        this.e = yhVar;
        this.f = aiVar;
        this.d = i3;
        this.g = zhVar;
    }

    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [ed, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v40 */
    @Override // vhc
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
                yh yhVar = (yh) callback;
                ai aiVar = (ai) obj3;
                zh zhVar = (zh) obj2;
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
                    i2 = yhVar.getValue();
                    i = aiVar.getValue();
                } else {
                    i = i3 % 60;
                    i2 = (i3 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                yhVar.setMinValue(i7);
                yhVar.setMaxValue(i9);
                if (i2 > i9) {
                    yhVar.setValue(i9);
                    i2 = i9;
                } else if (i2 < i7) {
                    yhVar.setValue(i7);
                    i2 = i7;
                }
                if (i2 <= i7) {
                    aiVar.setMinValue(i6);
                    aiVar.setMaxValue(i7 == i9 ? i8 : 59);
                } else if (i2 >= i9) {
                    if (i7 != i9) {
                        i6 = 0;
                    }
                    aiVar.setMinValue(i6);
                    aiVar.setMaxValue(i8);
                } else if (i7 == i9) {
                    aiVar.setMinValue(i6);
                    aiVar.setMaxValue(i8);
                } else {
                    aiVar.setMinValue(0);
                    aiVar.setMaxValue(59);
                }
                if (i > aiVar.getMaxValue()) {
                    i = aiVar.getMaxValue();
                    aiVar.setValue(i);
                } else if (i < aiVar.getMinValue()) {
                    i = aiVar.getMinValue();
                    aiVar.setValue(i);
                }
                if (!bool.booleanValue()) {
                    yhVar.setValue(i2);
                    aiVar.setValue(i);
                }
                zhVar.invalidate();
                break;
            default:
                final xza xzaVar = (xza) callback;
                final pz4[] pz4VarArr = (pz4[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    sr9 sr9Var = new sr9(xzaVar, l, pz4VarArr, (byte) 26);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull N0 = fg7.s1(xzaVar.a).N0(-l.longValue());
                        if (N0 == null) {
                            TLRPC.TL_channels_getFullChannel tL_channels_getFullChannel = new TLRPC.TL_channels_getFullChannel();
                            tL_channels_getFullChannel.channel = fg7.s1(xzaVar.a).h1(-l.longValue());
                            ConnectionsManager.getInstance(xzaVar.a).sendRequest(tL_channels_getFullChannel, new bp7(xzaVar, sr9Var, (byte) 29));
                            break;
                        } else if (!N0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, xzaVar.H0, xzaVar.getContext());
                            String M0 = ue6.M0(2131750213, null);
                            hd hdVar = alertDialog$Builder2.a;
                            hdVar.S = M0;
                            hdVar.U = ue6.M0(2131750214, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User X1 = fg7.s1(xzaVar.a).X1(l);
                        TLRPC.UserFull Y1 = fg7.s1(xzaVar.a).Y1(l.longValue());
                        if (Y1 != null && (disallowedGiftsSettings = Y1.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            m00.v(ue6.a0(null, null, 2131743384, bh3.s(l.longValue())), new p31(pz4VarArr[0].c, xzaVar.H0), R.raw.error, 36);
                            break;
                        } else if (Y1 == null && X1 != null) {
                            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                            tL_users_getFullUser.id = fg7.s1(xzaVar.a).q1(X1);
                            ConnectionsManager.getInstance(xzaVar.a).sendRequest(tL_users_getFullUser, new mu0((Object) xzaVar, (Object) pz4VarArr, (Object) l, (Object) sr9Var, (byte) 19));
                            break;
                        }
                    }
                    sr9Var.run();
                    break;
                } else if (i5 >= i4) {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, xzaVar.H0, xzaVar.getContext());
                        String M02 = ue6.M0(2131750055, null);
                        hd hdVar2 = alertDialog$Builder3.a;
                        hdVar2.S = M02;
                        hdVar2.U = ue6.M0(2131750054, null);
                        String y = c.D(xzaVar.a).y();
                        LinearLayout linearLayout = new LinearLayout(xzaVar.getContext());
                        linearLayout.setOrientation(1);
                        if (!TextUtils.isEmpty(y)) {
                            TextView textView = new TextView(xzaVar.getContext());
                            textView.setTypeface(gl.o1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(gl.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, gl.M(14.0f), 0, gl.M(14.0f));
                            int i10 = etb.j5;
                            int v0 = etb.v0(i10, xzaVar.H0);
                            ShapeDrawable b0 = etb.b0(gl.M(20.0f), etb.p1(0.045f, v0));
                            ytb K = cub.K(0.045f, i10);
                            atb atbVar = xzaVar.H0;
                            textView.setBackground(b0);
                            cub.j(textView, b0, K, null, atbVar);
                            int v02 = etb.v0(etb.r5, xzaVar.H0);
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
                            linearLayout.addView(textView, vxe.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(xzaVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        cub.X(textView2, etb.j5, xzaVar.H0);
                        nm9.p(textView2, 17, null, 2131750059);
                        linearLayout.addView(textView2, vxe.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(xzaVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i13 = etb.r5;
                        xzaVar.W0(linearLayout2, R.drawable.msg_settings, 14, i13, ue6.M0(2131745210, null), true);
                        xzaVar.W0(linearLayout2, R.drawable.mini_gram_14, 15, etb.Fi, ue6.M0(2131742832, null), true);
                        xzaVar.W0(linearLayout2, R.drawable.menu_gift, 14, i13, ue6.M0(2131742808, null), false);
                        linearLayout.addView(linearLayout2, vxe.t(-2, -2, 1, 0, 7, 0, 3));
                        xzaVar.r3 = true;
                        vh2 vh2Var = new vh2(1, xzaVar.H0, xzaVar.getContext());
                        int i14 = etb.i6;
                        rf0 f0 = etb.f0(etb.v0(i14, xzaVar.H0), 7, gl.M(12.0f));
                        ytb M = cub.M(i14);
                        atb atbVar2 = xzaVar.H0;
                        vh2Var.setBackground(f0);
                        cub.j(vh2Var, f0, null, M, atbVar2);
                        vh2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vh2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (ue6.a0 ? 5 : 3) | 16;
                        vh2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        vh2Var.e(ue6.M0(2131750089, null), "", true, false, false);
                        vh2Var.setPadding(ue6.a0 ? gl.M(4.0f) : 0, gl.M(12.0f), ue6.a0 ? 0 : gl.M(4.0f), gl.M(12.0f));
                        vh2Var.setOnClickListener(new f29(xzaVar, vh2Var, (byte) 18));
                        linearLayout.addView(vh2Var, vxe.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        hdVar2.H = (byte) 20;
                        r4 = 0;
                        final byte b2 = 0;
                        alertDialog$Builder3.j(ue6.M0(2131750060, null), new ed() { // from class: qwa
                            @Override // ed
                            public final void r(hd hdVar3, int i15) {
                                byte b3 = b2;
                                pz4[] pz4VarArr2 = pz4VarArr;
                                xza xzaVar2 = xzaVar;
                                switch (b3) {
                                    case 0:
                                        x01 g = hdVar3.g(i15, true, true);
                                        pz4 pz4Var = pz4VarArr2[0];
                                        Objects.requireNonNull(pz4Var);
                                        xzaVar2.t2(true, hdVar3, g, new ez4(pz4Var, (byte) 1));
                                        break;
                                    default:
                                        x01 g2 = hdVar3.g(i15, true, true);
                                        pz4 pz4Var2 = pz4VarArr2[0];
                                        Objects.requireNonNull(pz4Var2);
                                        xzaVar2.t2(false, hdVar3, g2, new ez4(pz4Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(xzaVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new yya(xzaVar.getContext(), tL_starGiftUnique), vxe.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(xzaVar.getContext());
                        int i15 = etb.j5;
                        nf4.x(textView3, i15, xzaVar.H0, 1, 20.0f);
                        textView3.setText(ue6.M0(2131750163, null));
                        linearLayout3.addView(textView3, vxe.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(xzaVar.getContext());
                        cub.X(textView4, i15, xzaVar.H0);
                        textView4.setTextSize(1, 16.0f);
                        nm9.q(null, null, 2131750164, new Object[]{xzaVar.n1()}, textView4);
                        linearLayout3.addView(textView4, vxe.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, xzaVar.H0, xzaVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r4 = 0;
                        final byte b3 = 1;
                        alertDialog$Builder4.j(ue6.M0(2131750165, null), new ed() { // from class: qwa
                            @Override // ed
                            public final void r(hd hdVar3, int i152) {
                                byte b32 = b3;
                                pz4[] pz4VarArr2 = pz4VarArr;
                                xza xzaVar2 = xzaVar;
                                switch (b32) {
                                    case 0:
                                        x01 g = hdVar3.g(i152, true, true);
                                        pz4 pz4Var = pz4VarArr2[0];
                                        Objects.requireNonNull(pz4Var);
                                        xzaVar2.t2(true, hdVar3, g, new ez4(pz4Var, (byte) 1));
                                        break;
                                    default:
                                        x01 g2 = hdVar3.g(i152, true, true);
                                        pz4 pz4Var2 = pz4VarArr2[0];
                                        Objects.requireNonNull(pz4Var2);
                                        xzaVar2.t2(false, hdVar3, g2, new ez4(pz4Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    zo8.y(r4, 2131752562, alertDialog$Builder, r4);
                    break;
                } else {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, xzaVar.H0, xzaVar.getContext());
                    String M03 = ue6.M0(2131750158, null);
                    hd hdVar3 = alertDialog$Builder2.a;
                    hdVar3.S = M03;
                    hdVar3.U = ue6.G(Math.max(1, i3), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                }
                m00.u(null, 2131747545, alertDialog$Builder2, null);
                break;
        }
    }

    public /* synthetic */ ig(xza xzaVar, int i, int i2, int i3, pz4[] pz4VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = xzaVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = pz4VarArr;
        this.g = tL_starGiftUnique;
    }
}
