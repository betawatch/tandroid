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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig implements gfc {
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

    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [ed, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v27 */
    @Override // gfc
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
                final kxa kxaVar = (kxa) callback;
                final yx4[] yx4VarArr = (yx4[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    hp9 hp9Var = new hp9(kxaVar, l, yx4VarArr, (byte) 26);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull N0 = ce7.s1(kxaVar.a).N0(-l.longValue());
                        if (N0 == null) {
                            TLRPC.TL_channels_getFullChannel tL_channels_getFullChannel = new TLRPC.TL_channels_getFullChannel();
                            tL_channels_getFullChannel.channel = ce7.s1(kxaVar.a).h1(-l.longValue());
                            ConnectionsManager.getInstance(kxaVar.a).sendRequest(tL_channels_getFullChannel, new zm7(kxaVar, hp9Var, (byte) 29));
                            break;
                        } else if (!N0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, kxaVar.J0, kxaVar.getContext());
                            String M0 = sc6.M0(2131750213, null);
                            hd hdVar = alertDialog$Builder2.a;
                            hdVar.S = M0;
                            hdVar.U = sc6.M0(2131750214, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User X1 = ce7.s1(kxaVar.a).X1(l);
                        TLRPC.UserFull Y1 = ce7.s1(kxaVar.a).Y1(l.longValue());
                        if (Y1 != null && (disallowedGiftsSettings = Y1.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            b00.v(sc6.a0(null, null, 2131743389, fg3.s(l.longValue())), new e31(yx4VarArr[0].c, kxaVar.J0), R.raw.error, 36);
                            break;
                        } else if (Y1 == null && X1 != null) {
                            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                            tL_users_getFullUser.id = ce7.s1(kxaVar.a).q1(X1);
                            ConnectionsManager.getInstance(kxaVar.a).sendRequest(tL_users_getFullUser, new au0((Object) kxaVar, (Object) yx4VarArr, (Object) l, (Object) hp9Var, (byte) 19));
                            break;
                        }
                    }
                    hp9Var.run();
                    break;
                } else if (i5 >= i4) {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, kxaVar.J0, kxaVar.getContext());
                        String M02 = sc6.M0(2131750055, null);
                        hd hdVar2 = alertDialog$Builder3.a;
                        hdVar2.S = M02;
                        hdVar2.U = sc6.M0(2131750054, null);
                        String x = c.C(kxaVar.a).x();
                        LinearLayout linearLayout = new LinearLayout(kxaVar.getContext());
                        linearLayout.setOrientation(1);
                        if (!TextUtils.isEmpty(x)) {
                            TextView textView = new TextView(kxaVar.getContext());
                            textView.setTypeface(gl.o1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(gl.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, gl.M(14.0f), 0, gl.M(14.0f));
                            int i10 = pqb.j5;
                            int v0 = pqb.v0(i10, kxaVar.J0);
                            ShapeDrawable b0 = pqb.b0(gl.M(20.0f), pqb.p1(0.045f, v0));
                            jrb K = nrb.K(0.045f, i10);
                            kqb kqbVar = kxaVar.J0;
                            textView.setBackground(b0);
                            nrb.j(textView, b0, K, null, kqbVar);
                            int v02 = pqb.v0(pqb.r5, kxaVar.J0);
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
                            linearLayout.addView(textView, que.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(kxaVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        nrb.X(textView2, pqb.j5, kxaVar.J0);
                        byte b2 = 17;
                        ck9.q(textView2, 17, null, 2131750059);
                        linearLayout.addView(textView2, que.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(kxaVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i13 = pqb.r5;
                        kxaVar.c1(linearLayout2, R.drawable.msg_settings, 14, i13, sc6.M0(2131745215, null), true);
                        kxaVar.c1(linearLayout2, R.drawable.mini_gram_14, 15, pqb.Fi, sc6.M0(2131742837, null), true);
                        kxaVar.c1(linearLayout2, R.drawable.menu_gift, 14, i13, sc6.M0(2131742813, null), false);
                        linearLayout.addView(linearLayout2, que.t(-2, -2, 1, 0, 7, 0, 3));
                        kxaVar.v3 = true;
                        bh2 bh2Var = new bh2(1, kxaVar.J0, kxaVar.getContext());
                        int i14 = pqb.i6;
                        hf0 f0 = pqb.f0(pqb.v0(i14, kxaVar.J0), 7, gl.M(12.0f));
                        jrb M = nrb.M(i14);
                        kqb kqbVar2 = kxaVar.J0;
                        bh2Var.setBackground(f0);
                        nrb.j(bh2Var, f0, null, M, kqbVar2);
                        bh2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bh2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (sc6.a0 ? 5 : 3) | 16;
                        bh2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        bh2Var.e(sc6.M0(2131750089, null), "", true, false, false);
                        bh2Var.setPadding(sc6.a0 ? gl.M(4.0f) : 0, gl.M(12.0f), sc6.a0 ? 0 : gl.M(4.0f), gl.M(12.0f));
                        bh2Var.setOnClickListener(new sz8(kxaVar, bh2Var, b2));
                        linearLayout.addView(bh2Var, que.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        hdVar2.H = (byte) 20;
                        r5 = 0;
                        final byte b3 = 0;
                        alertDialog$Builder3.j(sc6.M0(2131750060, null), new ed() { // from class: dua
                            @Override // ed
                            public final void w(hd hdVar3, int i15) {
                                byte b4 = b3;
                                yx4[] yx4VarArr2 = yx4VarArr;
                                kxa kxaVar2 = kxaVar;
                                switch (b4) {
                                    case 0:
                                        m01 g = hdVar3.g(i15, true, true);
                                        yx4 yx4Var = yx4VarArr2[0];
                                        Objects.requireNonNull(yx4Var);
                                        kxaVar2.z2(true, hdVar3, g, new nx4(yx4Var, (byte) 1));
                                        break;
                                    default:
                                        m01 g2 = hdVar3.g(i15, true, true);
                                        yx4 yx4Var2 = yx4VarArr2[0];
                                        Objects.requireNonNull(yx4Var2);
                                        kxaVar2.z2(false, hdVar3, g2, new nx4(yx4Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(kxaVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new lwa(kxaVar.getContext(), tL_starGiftUnique), que.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(kxaVar.getContext());
                        int i15 = pqb.j5;
                        me4.w(textView3, i15, kxaVar.J0, 1, 20.0f);
                        textView3.setText(sc6.M0(2131750163, null));
                        linearLayout3.addView(textView3, que.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(kxaVar.getContext());
                        nrb.X(textView4, i15, kxaVar.J0);
                        textView4.setTextSize(1, 16.0f);
                        ck9.r(null, null, 2131750164, new Object[]{kxaVar.t1()}, textView4);
                        linearLayout3.addView(textView4, que.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, kxaVar.J0, kxaVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r5 = 0;
                        final byte b4 = 1;
                        alertDialog$Builder4.j(sc6.M0(2131750165, null), new ed() { // from class: dua
                            @Override // ed
                            public final void w(hd hdVar3, int i152) {
                                byte b42 = b4;
                                yx4[] yx4VarArr2 = yx4VarArr;
                                kxa kxaVar2 = kxaVar;
                                switch (b42) {
                                    case 0:
                                        m01 g = hdVar3.g(i152, true, true);
                                        yx4 yx4Var = yx4VarArr2[0];
                                        Objects.requireNonNull(yx4Var);
                                        kxaVar2.z2(true, hdVar3, g, new nx4(yx4Var, (byte) 1));
                                        break;
                                    default:
                                        m01 g2 = hdVar3.g(i152, true, true);
                                        yx4 yx4Var2 = yx4VarArr2[0];
                                        Objects.requireNonNull(yx4Var2);
                                        kxaVar2.z2(false, hdVar3, g2, new nx4(yx4Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    km8.y(r5, 2131752562, alertDialog$Builder, r5);
                    break;
                } else {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, kxaVar.J0, kxaVar.getContext());
                    String M03 = sc6.M0(2131750158, null);
                    hd hdVar3 = alertDialog$Builder2.a;
                    hdVar3.S = M03;
                    hdVar3.U = sc6.G(Math.max(1, i3), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                }
                b00.u(null, 2131747550, alertDialog$Builder2, null);
                break;
        }
    }

    public /* synthetic */ ig(kxa kxaVar, int i, int i2, int i3, yx4[] yx4VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = kxaVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = yx4VarArr;
        this.g = tL_starGiftUnique;
    }
}
