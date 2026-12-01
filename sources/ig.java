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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig implements shc {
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
    @Override // shc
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
                final wza wzaVar = (wza) callback;
                final qz4[] qz4VarArr = (qz4[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    os9 os9Var = new os9(wzaVar, l, qz4VarArr, (byte) 25);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull N0 = fg7.s1(wzaVar.a).N0(-l.longValue());
                        if (N0 == null) {
                            TLRPC.TL_channels_getFullChannel tL_channels_getFullChannel = new TLRPC.TL_channels_getFullChannel();
                            tL_channels_getFullChannel.channel = fg7.s1(wzaVar.a).h1(-l.longValue());
                            ConnectionsManager.getInstance(wzaVar.a).sendRequest(tL_channels_getFullChannel, new bp7(wzaVar, os9Var, (byte) 29));
                            break;
                        } else if (!N0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, wzaVar.H0, wzaVar.getContext());
                            String M0 = ve6.M0(2131750213, null);
                            hd hdVar = alertDialog$Builder2.a;
                            hdVar.S = M0;
                            hdVar.U = ve6.M0(2131750214, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User X1 = fg7.s1(wzaVar.a).X1(l);
                        TLRPC.UserFull Y1 = fg7.s1(wzaVar.a).Y1(l.longValue());
                        if (Y1 != null && (disallowedGiftsSettings = Y1.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            m00.v(ve6.a0(null, null, 2131743389, bh3.s(l.longValue())), new p31(qz4VarArr[0].c, wzaVar.H0), R.raw.error, 36);
                            break;
                        } else if (Y1 == null && X1 != null) {
                            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                            tL_users_getFullUser.id = fg7.s1(wzaVar.a).q1(X1);
                            ConnectionsManager.getInstance(wzaVar.a).sendRequest(tL_users_getFullUser, new mu0((Object) wzaVar, (Object) qz4VarArr, (Object) l, (Object) os9Var, (byte) 19));
                            break;
                        }
                    }
                    os9Var.run();
                    break;
                } else if (i5 >= i4) {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, wzaVar.H0, wzaVar.getContext());
                        String M02 = ve6.M0(2131750055, null);
                        hd hdVar2 = alertDialog$Builder3.a;
                        hdVar2.S = M02;
                        hdVar2.U = ve6.M0(2131750054, null);
                        String y = c.D(wzaVar.a).y();
                        LinearLayout linearLayout = new LinearLayout(wzaVar.getContext());
                        linearLayout.setOrientation(1);
                        if (!TextUtils.isEmpty(y)) {
                            TextView textView = new TextView(wzaVar.getContext());
                            textView.setTypeface(gl.o1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(gl.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, gl.M(14.0f), 0, gl.M(14.0f));
                            int i10 = ctb.j5;
                            int v0 = ctb.v0(i10, wzaVar.H0);
                            ShapeDrawable b0 = ctb.b0(gl.M(20.0f), ctb.p1(0.045f, v0));
                            wtb K = aub.K(0.045f, i10);
                            ysb ysbVar = wzaVar.H0;
                            textView.setBackground(b0);
                            aub.j(textView, b0, K, null, ysbVar);
                            int v02 = ctb.v0(ctb.r5, wzaVar.H0);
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
                            linearLayout.addView(textView, uxe.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(wzaVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        aub.X(textView2, ctb.j5, wzaVar.H0);
                        mm9.p(textView2, 17, null, 2131750059);
                        linearLayout.addView(textView2, uxe.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(wzaVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i13 = ctb.r5;
                        wzaVar.W0(linearLayout2, R.drawable.msg_settings, 14, i13, ve6.M0(2131745215, null), true);
                        wzaVar.W0(linearLayout2, R.drawable.mini_gram_14, 15, ctb.Fi, ve6.M0(2131742837, null), true);
                        wzaVar.W0(linearLayout2, R.drawable.menu_gift, 14, i13, ve6.M0(2131742813, null), false);
                        linearLayout.addView(linearLayout2, uxe.t(-2, -2, 1, 0, 7, 0, 3));
                        wzaVar.r3 = true;
                        vh2 vh2Var = new vh2(1, wzaVar.H0, wzaVar.getContext());
                        int i14 = ctb.i6;
                        rf0 f0 = ctb.f0(ctb.v0(i14, wzaVar.H0), 7, gl.M(12.0f));
                        wtb M = aub.M(i14);
                        ysb ysbVar2 = wzaVar.H0;
                        vh2Var.setBackground(f0);
                        aub.j(vh2Var, f0, null, M, ysbVar2);
                        vh2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vh2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (ve6.a0 ? 5 : 3) | 16;
                        vh2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        vh2Var.e(ve6.M0(2131750089, null), "", true, false, false);
                        vh2Var.setPadding(ve6.a0 ? gl.M(4.0f) : 0, gl.M(12.0f), ve6.a0 ? 0 : gl.M(4.0f), gl.M(12.0f));
                        vh2Var.setOnClickListener(new e29(wzaVar, vh2Var, (byte) 18));
                        linearLayout.addView(vh2Var, uxe.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        hdVar2.H = (byte) 20;
                        r4 = 0;
                        final byte b2 = 0;
                        alertDialog$Builder3.j(ve6.M0(2131750060, null), new ed() { // from class: pwa
                            @Override // ed
                            public final void r(hd hdVar3, int i15) {
                                byte b3 = b2;
                                qz4[] qz4VarArr2 = qz4VarArr;
                                wza wzaVar2 = wzaVar;
                                switch (b3) {
                                    case 0:
                                        x01 g = hdVar3.g(i15, true, true);
                                        qz4 qz4Var = qz4VarArr2[0];
                                        Objects.requireNonNull(qz4Var);
                                        wzaVar2.t2(true, hdVar3, g, new fz4(qz4Var, (byte) 1));
                                        break;
                                    default:
                                        x01 g2 = hdVar3.g(i15, true, true);
                                        qz4 qz4Var2 = qz4VarArr2[0];
                                        Objects.requireNonNull(qz4Var2);
                                        wzaVar2.t2(false, hdVar3, g2, new fz4(qz4Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(wzaVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new xya(wzaVar.getContext(), tL_starGiftUnique), uxe.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(wzaVar.getContext());
                        int i15 = ctb.j5;
                        of4.x(textView3, i15, wzaVar.H0, 1, 20.0f);
                        textView3.setText(ve6.M0(2131750163, null));
                        linearLayout3.addView(textView3, uxe.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(wzaVar.getContext());
                        aub.X(textView4, i15, wzaVar.H0);
                        textView4.setTextSize(1, 16.0f);
                        mm9.q(null, null, 2131750164, new Object[]{wzaVar.n1()}, textView4);
                        linearLayout3.addView(textView4, uxe.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, wzaVar.H0, wzaVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r4 = 0;
                        final byte b3 = 1;
                        alertDialog$Builder4.j(ve6.M0(2131750165, null), new ed() { // from class: pwa
                            @Override // ed
                            public final void r(hd hdVar3, int i152) {
                                byte b32 = b3;
                                qz4[] qz4VarArr2 = qz4VarArr;
                                wza wzaVar2 = wzaVar;
                                switch (b32) {
                                    case 0:
                                        x01 g = hdVar3.g(i152, true, true);
                                        qz4 qz4Var = qz4VarArr2[0];
                                        Objects.requireNonNull(qz4Var);
                                        wzaVar2.t2(true, hdVar3, g, new fz4(qz4Var, (byte) 1));
                                        break;
                                    default:
                                        x01 g2 = hdVar3.g(i152, true, true);
                                        qz4 qz4Var2 = qz4VarArr2[0];
                                        Objects.requireNonNull(qz4Var2);
                                        wzaVar2.t2(false, hdVar3, g2, new fz4(qz4Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    yo8.y(r4, 2131752562, alertDialog$Builder, r4);
                    break;
                } else {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, wzaVar.H0, wzaVar.getContext());
                    String M03 = ve6.M0(2131750158, null);
                    hd hdVar3 = alertDialog$Builder2.a;
                    hdVar3.S = M03;
                    hdVar3.U = ve6.G(Math.max(1, i3), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                }
                m00.u(null, 2131747550, alertDialog$Builder2, null);
                break;
        }
    }

    public /* synthetic */ ig(wza wzaVar, int i, int i2, int i3, qz4[] qz4VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = wzaVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = qz4VarArr;
        this.g = tL_starGiftUnique;
    }
}
