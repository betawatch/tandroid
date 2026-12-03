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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg implements qic {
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
                final q0b q0bVar = (q0b) callback;
                final l05[] l05VarArr = (l05[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    is9 is9Var = new is9(q0bVar, l, l05VarArr, (byte) 26);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull N0 = ah7.s1(q0bVar.a).N0(-l.longValue());
                        if (N0 == null) {
                            TLRPC.TL_channels_getFullChannel tL_channels_getFullChannel = new TLRPC.TL_channels_getFullChannel();
                            tL_channels_getFullChannel.channel = ah7.s1(q0bVar.a).h1(-l.longValue());
                            ConnectionsManager.getInstance(q0bVar.a).sendRequest(tL_channels_getFullChannel, new rp7(q0bVar, is9Var, (byte) 29));
                            break;
                        } else if (!N0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, q0bVar.H0, q0bVar.getContext());
                            String M0 = qf6.M0(2131750213, null);
                            qd qdVar = alertDialog$Builder2.a;
                            qdVar.S = M0;
                            qdVar.U = qf6.M0(2131750214, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User X1 = ah7.s1(q0bVar.a).X1(l);
                        TLRPC.UserFull Y1 = ah7.s1(q0bVar.a).Y1(l.longValue());
                        if (Y1 != null && (disallowedGiftsSettings = Y1.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            a10.v(qf6.a0(null, null, 2131743380, vh3.s(l.longValue())), new c41(l05VarArr[0].c, q0bVar.H0), R.raw.error, 36);
                            break;
                        } else if (Y1 == null && X1 != null) {
                            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                            tL_users_getFullUser.id = ah7.s1(q0bVar.a).q1(X1);
                            ConnectionsManager.getInstance(q0bVar.a).sendRequest(tL_users_getFullUser, new zu0((Object) q0bVar, (Object) l05VarArr, (Object) l, (Object) is9Var, (byte) 19));
                            break;
                        }
                    }
                    is9Var.run();
                    break;
                } else if (i5 >= i4) {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, q0bVar.H0, q0bVar.getContext());
                        String M02 = qf6.M0(2131750055, null);
                        qd qdVar2 = alertDialog$Builder3.a;
                        qdVar2.S = M02;
                        qdVar2.U = qf6.M0(2131750054, null);
                        String y = c.D(q0bVar.a).y();
                        LinearLayout linearLayout = new LinearLayout(q0bVar.getContext());
                        linearLayout.setOrientation(1);
                        if (!TextUtils.isEmpty(y)) {
                            TextView textView = new TextView(q0bVar.getContext());
                            textView.setTypeface(pl.p1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(pl.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, pl.M(14.0f), 0, pl.M(14.0f));
                            int i10 = wtb.j5;
                            int v0 = wtb.v0(i10, q0bVar.H0);
                            ShapeDrawable b0 = wtb.b0(pl.M(20.0f), wtb.p1(0.045f, v0));
                            qub K = uub.K(0.045f, i10);
                            stb stbVar = q0bVar.H0;
                            textView.setBackground(b0);
                            uub.j(textView, b0, K, null, stbVar);
                            int v02 = wtb.v0(wtb.r5, q0bVar.H0);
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
                        TextView textView2 = new TextView(q0bVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        uub.X(textView2, wtb.j5, q0bVar.H0);
                        ep9.p(textView2, 17, null, 2131750059);
                        linearLayout.addView(textView2, sye.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(q0bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i13 = wtb.r5;
                        q0bVar.W0(linearLayout2, R.drawable.msg_settings, 14, i13, qf6.M0(2131745207, null), true);
                        q0bVar.W0(linearLayout2, R.drawable.mini_gram_14, 15, wtb.Fi, qf6.M0(2131742828, null), true);
                        q0bVar.W0(linearLayout2, R.drawable.menu_gift, 14, i13, qf6.M0(2131742804, null), false);
                        linearLayout.addView(linearLayout2, sye.t(-2, -2, 1, 0, 7, 0, 3));
                        q0bVar.r3 = true;
                        ji2 ji2Var = new ji2(1, q0bVar.H0, q0bVar.getContext());
                        int i14 = wtb.i6;
                        fg0 f0 = wtb.f0(wtb.v0(i14, q0bVar.H0), 7, pl.M(12.0f));
                        qub M = uub.M(i14);
                        stb stbVar2 = q0bVar.H0;
                        ji2Var.setBackground(f0);
                        uub.j(ji2Var, f0, null, M, stbVar2);
                        ji2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ji2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (qf6.a0 ? 5 : 3) | 16;
                        ji2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        ji2Var.e(qf6.M0(2131750089, null), "", true, false, false);
                        ji2Var.setPadding(qf6.a0 ? pl.M(4.0f) : 0, pl.M(12.0f), qf6.a0 ? 0 : pl.M(4.0f), pl.M(12.0f));
                        ji2Var.setOnClickListener(new w29(q0bVar, ji2Var, (byte) 18));
                        linearLayout.addView(ji2Var, sye.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        qdVar2.H = (byte) 20;
                        r4 = 0;
                        final byte b2 = 0;
                        alertDialog$Builder3.j(qf6.M0(2131750060, null), new nd() { // from class: jxa
                            @Override // nd
                            public final void n(qd qdVar3, int i15) {
                                byte b3 = b2;
                                l05[] l05VarArr2 = l05VarArr;
                                q0b q0bVar2 = q0bVar;
                                switch (b3) {
                                    case 0:
                                        k11 g = qdVar3.g(i15, true, true);
                                        l05 l05Var = l05VarArr2[0];
                                        Objects.requireNonNull(l05Var);
                                        q0bVar2.t2(true, qdVar3, g, new a05(l05Var, (byte) 1));
                                        break;
                                    default:
                                        k11 g2 = qdVar3.g(i15, true, true);
                                        l05 l05Var2 = l05VarArr2[0];
                                        Objects.requireNonNull(l05Var2);
                                        q0bVar2.t2(false, qdVar3, g2, new a05(l05Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(q0bVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new rza(q0bVar.getContext(), tL_starGiftUnique), sye.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(q0bVar.getContext());
                        int i15 = wtb.j5;
                        zt2.t(textView3, i15, q0bVar.H0, 1, 20.0f);
                        textView3.setText(qf6.M0(2131750163, null));
                        linearLayout3.addView(textView3, sye.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(q0bVar.getContext());
                        uub.X(textView4, i15, q0bVar.H0);
                        textView4.setTextSize(1, 16.0f);
                        ep9.q(null, null, 2131750164, new Object[]{q0bVar.n1()}, textView4);
                        linearLayout3.addView(textView4, sye.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, q0bVar.H0, q0bVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r4 = 0;
                        final byte b3 = 1;
                        alertDialog$Builder4.j(qf6.M0(2131750165, null), new nd() { // from class: jxa
                            @Override // nd
                            public final void n(qd qdVar3, int i152) {
                                byte b32 = b3;
                                l05[] l05VarArr2 = l05VarArr;
                                q0b q0bVar2 = q0bVar;
                                switch (b32) {
                                    case 0:
                                        k11 g = qdVar3.g(i152, true, true);
                                        l05 l05Var = l05VarArr2[0];
                                        Objects.requireNonNull(l05Var);
                                        q0bVar2.t2(true, qdVar3, g, new a05(l05Var, (byte) 1));
                                        break;
                                    default:
                                        k11 g2 = qdVar3.g(i152, true, true);
                                        l05 l05Var2 = l05VarArr2[0];
                                        Objects.requireNonNull(l05Var2);
                                        q0bVar2.t2(false, qdVar3, g2, new a05(l05Var2, (byte) 1));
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
                    String M03 = qf6.M0(2131750158, null);
                    qd qdVar3 = alertDialog$Builder2.a;
                    qdVar3.S = M03;
                    qdVar3.U = qf6.G(Math.max(1, i3), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                }
                a10.u(null, 2131747545, alertDialog$Builder2, null);
                break;
        }
    }

    public /* synthetic */ rg(q0b q0bVar, int i, int i2, int i3, l05[] l05VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = q0bVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = l05VarArr;
        this.g = tL_starGiftUnique;
    }
}
