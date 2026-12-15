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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dh implements zmc {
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
    @Override // zmc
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
                final t4b t4bVar = (t4b) callback;
                final u25[] u25VarArr = (u25[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    kza kzaVar = new kza(t4bVar, l, u25VarArr, (byte) 1);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull N0 = mj7.s1(t4bVar.a).N0(-l.longValue());
                        if (N0 == null) {
                            TLRPC.TL_channels_getFullChannel tL_channels_getFullChannel = new TLRPC.TL_channels_getFullChannel();
                            tL_channels_getFullChannel.channel = mj7.s1(t4bVar.a).h1(-l.longValue());
                            ConnectionsManager.getInstance(t4bVar.a).sendRequest(tL_channels_getFullChannel, new ds7(t4bVar, kzaVar, (byte) 28));
                            break;
                        } else if (!N0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, t4bVar.H0, t4bVar.getContext());
                            String M0 = ii6.M0(2131750211, null);
                            de deVar = alertDialog$Builder2.a;
                            deVar.S = M0;
                            deVar.U = ii6.M0(2131750212, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User X1 = mj7.s1(t4bVar.a).X1(l);
                        TLRPC.UserFull Y1 = mj7.s1(t4bVar.a).Y1(l.longValue());
                        if (Y1 != null && (disallowedGiftsSettings = Y1.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            o40.w(ii6.a0(null, null, 2131743300, si3.s(l.longValue())), new m41(u25VarArr[0].c, t4bVar.H0), R.raw.error, 36);
                            break;
                        } else if (Y1 == null && X1 != null) {
                            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                            tL_users_getFullUser.id = mj7.s1(t4bVar.a).q1(X1);
                            ConnectionsManager.getInstance(t4bVar.a).sendRequest(tL_users_getFullUser, new jv0((Object) t4bVar, (Object) u25VarArr, (Object) l, (Object) kzaVar, (byte) 21));
                            break;
                        }
                    }
                    kzaVar.run();
                    break;
                } else if (i5 >= i4) {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, t4bVar.H0, t4bVar.getContext());
                        String M02 = ii6.M0(2131750053, null);
                        de deVar2 = alertDialog$Builder3.a;
                        deVar2.S = M02;
                        deVar2.U = ii6.M0(2131750052, null);
                        String y = c.D(t4bVar.a).y();
                        LinearLayout linearLayout = new LinearLayout(t4bVar.getContext());
                        linearLayout.setOrientation(1);
                        if (!TextUtils.isEmpty(y)) {
                            TextView textView = new TextView(t4bVar.getContext());
                            textView.setTypeface(bm.q1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(bm.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, bm.M(14.0f), 0, bm.M(14.0f));
                            int i10 = eyb.d5;
                            int u0 = eyb.u0(i10, t4bVar.H0);
                            ShapeDrawable Y = eyb.Y(bm.M(20.0f), eyb.p1(0.045f, u0));
                            czb K = gzb.K(0.045f, i10);
                            ayb aybVar = t4bVar.H0;
                            textView.setBackground(Y);
                            gzb.j(textView, Y, K, null, aybVar);
                            int u02 = eyb.u0(eyb.l5, t4bVar.H0);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            int length = (y.length() + 3) / 4;
                            for (int i11 = 0; i11 < length; i11++) {
                                if (i11 > 0) {
                                    spannableStringBuilder.append((CharSequence) (i11 % 4 == 0 ? "\n" : " "));
                                }
                                int length2 = spannableStringBuilder.length();
                                int i12 = i11 << 2;
                                spannableStringBuilder.append((CharSequence) y, i12, Math.min(y.length(), i12 + 4));
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(((i11 / 4) + (i11 % 4)) % 2 == 0 ? u0 : u02), length2, spannableStringBuilder.length(), 33);
                            }
                            textView.setText(spannableStringBuilder);
                            linearLayout.addView(textView, j3f.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(t4bVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        gzb.X(textView2, eyb.d5, t4bVar.H0);
                        qs9.p(textView2, 17, null, 2131750057);
                        linearLayout.addView(textView2, j3f.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(t4bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i13 = eyb.l5;
                        t4bVar.W0(linearLayout2, R.drawable.msg_settings, 14, i13, ii6.M0(2131745129, null), true);
                        t4bVar.W0(linearLayout2, R.drawable.mini_gram_14, 15, eyb.xi, ii6.M0(2131742747, null), true);
                        t4bVar.W0(linearLayout2, R.drawable.menu_gift, 14, i13, ii6.M0(2131742723, null), false);
                        linearLayout.addView(linearLayout2, j3f.t(-2, -2, 1, 0, 7, 0, 3));
                        t4bVar.v3 = true;
                        dj2 dj2Var = new dj2(1, t4bVar.H0, t4bVar.getContext());
                        int i14 = eyb.c6;
                        xv9 c0 = eyb.c0(eyb.u0(i14, t4bVar.H0), 7, bm.M(12.0f));
                        czb M = gzb.M(i14);
                        ayb aybVar2 = t4bVar.H0;
                        dj2Var.setBackground(c0);
                        gzb.j(dj2Var, c0, null, M, aybVar2);
                        dj2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dj2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (ii6.a0 ? 5 : 3) | 16;
                        dj2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        dj2Var.e(ii6.M0(2131750087, null), "", true, false, false);
                        dj2Var.setPadding(ii6.a0 ? bm.M(4.0f) : 0, bm.M(12.0f), ii6.a0 ? 0 : bm.M(4.0f), bm.M(12.0f));
                        dj2Var.setOnClickListener(new ly8(t4bVar, dj2Var, (byte) 21));
                        linearLayout.addView(dj2Var, j3f.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        deVar2.H = (byte) 20;
                        r4 = 0;
                        final byte b2 = 0;
                        alertDialog$Builder3.j(ii6.M0(2131750058, null), new vd() { // from class: s1b
                            @Override // vd
                            public final void o(de deVar3, int i15) {
                                byte b3 = b2;
                                u25[] u25VarArr2 = u25VarArr;
                                t4b t4bVar2 = t4bVar;
                                switch (b3) {
                                    case 0:
                                        u11 h = deVar3.h(i15, true, true);
                                        u25 u25Var = u25VarArr2[0];
                                        Objects.requireNonNull(u25Var);
                                        t4bVar2.v2(true, deVar3, h, new j25(u25Var, (byte) 1));
                                        break;
                                    default:
                                        u11 h2 = deVar3.h(i15, true, true);
                                        u25 u25Var2 = u25VarArr2[0];
                                        Objects.requireNonNull(u25Var2);
                                        t4bVar2.v2(false, deVar3, h2, new j25(u25Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(t4bVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new t3b(t4bVar.getContext(), tL_starGiftUnique), j3f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(t4bVar.getContext());
                        int i15 = eyb.d5;
                        zu2.s(textView3, i15, t4bVar.H0, 1, 20.0f);
                        textView3.setText(ii6.M0(2131750161, null));
                        linearLayout3.addView(textView3, j3f.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(t4bVar.getContext());
                        gzb.X(textView4, i15, t4bVar.H0);
                        textView4.setTextSize(1, 16.0f);
                        qs9.q(null, null, 2131750162, new Object[]{t4bVar.o1()}, textView4);
                        linearLayout3.addView(textView4, j3f.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, t4bVar.H0, t4bVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r4 = 0;
                        final byte b3 = 1;
                        alertDialog$Builder4.j(ii6.M0(2131750163, null), new vd() { // from class: s1b
                            @Override // vd
                            public final void o(de deVar3, int i152) {
                                byte b32 = b3;
                                u25[] u25VarArr2 = u25VarArr;
                                t4b t4bVar2 = t4bVar;
                                switch (b32) {
                                    case 0:
                                        u11 h = deVar3.h(i152, true, true);
                                        u25 u25Var = u25VarArr2[0];
                                        Objects.requireNonNull(u25Var);
                                        t4bVar2.v2(true, deVar3, h, new j25(u25Var, (byte) 1));
                                        break;
                                    default:
                                        u11 h2 = deVar3.h(i152, true, true);
                                        u25 u25Var2 = u25VarArr2[0];
                                        Objects.requireNonNull(u25Var2);
                                        t4bVar2.v2(false, deVar3, h2, new j25(u25Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    dt8.z(r4, 2131752564, alertDialog$Builder, r4);
                    break;
                } else {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, t4bVar.H0, t4bVar.getContext());
                    String M03 = ii6.M0(2131750156, null);
                    de deVar3 = alertDialog$Builder2.a;
                    deVar3.S = M03;
                    deVar3.U = ii6.G(Math.max(1, i3), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                }
                o40.v(null, 2131747473, alertDialog$Builder2, null);
                break;
        }
    }

    public /* synthetic */ dh(t4b t4bVar, int i, int i2, int i3, u25[] u25VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = t4bVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = u25VarArr;
        this.g = tL_starGiftUnique;
    }
}
