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
import org.telegram.tlgen.TLMethod_channels_getFullChannel;
import org.telegram.tlgen.TLMethod_users_getFullUser;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei implements kyc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ei(int i, int i2, uj ujVar, wj wjVar, int i3, vj vjVar) {
        this.b = i;
        this.c = i2;
        this.e = ujVar;
        this.f = wjVar;
        this.d = i3;
        this.g = vjVar;
    }

    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.String, we] */
    /* JADX WARN: Type inference failed for: r5v29 */
    @Override // kyc
    public final void a(Object obj) {
        int i;
        int i2;
        ?? r5;
        AlertDialog$Builder alertDialog$Builder;
        int i3;
        AlertDialog$Builder alertDialog$Builder2;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        byte b = this.a;
        Object obj2 = this.g;
        Object obj3 = this.f;
        int i4 = this.d;
        int i5 = this.c;
        int i6 = this.b;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                uj ujVar = (uj) callback;
                wj wjVar = (wj) obj3;
                vj vjVar = (vj) obj2;
                Boolean bool = (Boolean) obj;
                int i7 = i6 % 60;
                int i8 = (i6 - i7) / 60;
                int i9 = i5 % 60;
                int i10 = (i5 - i9) / 60;
                if (i9 == 0 && i10 > 0) {
                    i10--;
                    i9 = 59;
                }
                if (bool.booleanValue()) {
                    i2 = ujVar.getValue();
                    i = wjVar.getValue();
                } else {
                    i = i4 % 60;
                    i2 = (i4 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                ujVar.setMinValue(i8);
                ujVar.setMaxValue(i10);
                if (i2 > i10) {
                    ujVar.setValue(i10);
                    i2 = i10;
                } else if (i2 < i8) {
                    ujVar.setValue(i8);
                    i2 = i8;
                }
                if (i2 <= i8) {
                    wjVar.setMinValue(i7);
                    wjVar.setMaxValue(i8 == i10 ? i9 : 59);
                } else if (i2 >= i10) {
                    if (i8 != i10) {
                        i7 = 0;
                    }
                    wjVar.setMinValue(i7);
                    wjVar.setMaxValue(i9);
                } else if (i8 == i10) {
                    wjVar.setMinValue(i7);
                    wjVar.setMaxValue(i9);
                } else {
                    wjVar.setMinValue(0);
                    wjVar.setMaxValue(59);
                }
                if (i > wjVar.getMaxValue()) {
                    i = wjVar.getMaxValue();
                    wjVar.setValue(i);
                } else if (i < wjVar.getMinValue()) {
                    i = wjVar.getMinValue();
                    wjVar.setValue(i);
                }
                if (!bool.booleanValue()) {
                    ujVar.setValue(i2);
                    wjVar.setValue(i);
                }
                vjVar.invalidate();
                break;
            default:
                final meb mebVar = (meb) callback;
                final g85[] g85VarArr = (g85[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    sta staVar = new sta(mebVar, l, g85VarArr, (byte) 12);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull O0 = pq7.v1(mebVar.a).O0(-l.longValue());
                        if (O0 == null) {
                            TLMethod_channels_getFullChannel tLMethod_channels_getFullChannel = new TLMethod_channels_getFullChannel();
                            tLMethod_channels_getFullChannel.channel = pq7.v1(mebVar.a).i1(-l.longValue());
                            ConnectionsManager.getInstance(mebVar.a).sendRequest(tLMethod_channels_getFullChannel, new f4b(mebVar, staVar, (byte) 3));
                            break;
                        } else if (!O0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, mebVar.K0, mebVar.getContext());
                            String M0 = xo6.M0(2131750141, null);
                            ef efVar = alertDialog$Builder2.a;
                            efVar.V = M0;
                            efVar.X = xo6.M0(2131750142, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User a2 = pq7.v1(mebVar.a).a2(l);
                        TLRPC.UserFull b2 = pq7.v1(mebVar.a).b2(l.longValue());
                        if (b2 != null && (disallowedGiftsSettings = b2.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            y50.w(xo6.a0(null, null, 2131743188, km3.s(l.longValue())), new d61(g85VarArr[0].c, mebVar.K0), R.raw.error, 36);
                            break;
                        } else if (b2 == null && a2 != null) {
                            TLMethod_users_getFullUser tLMethod_users_getFullUser = new TLMethod_users_getFullUser();
                            tLMethod_users_getFullUser.id = pq7.v1(mebVar.a).t1(a2);
                            ConnectionsManager.getInstance(mebVar.a).sendRequest(tLMethod_users_getFullUser, new ww0((Object) mebVar, (Object) g85VarArr, (Object) l, (Object) staVar, (byte) 22));
                            break;
                        }
                    }
                    staVar.run();
                    break;
                } else if (i6 >= i5) {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, mebVar.K0, mebVar.getContext());
                        String M02 = xo6.M0(2131749983, null);
                        ef efVar2 = alertDialog$Builder3.a;
                        efVar2.V = M02;
                        efVar2.X = xo6.M0(2131749982, null);
                        String A = c.F(mebVar.a).A();
                        LinearLayout linearLayout = new LinearLayout(mebVar.getContext());
                        linearLayout.setOrientation(1);
                        if (TextUtils.isEmpty(A)) {
                            i3 = 3;
                        } else {
                            TextView textView = new TextView(mebVar.getContext());
                            textView.setTypeface(cn.r1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(cn.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, cn.M(14.0f), 0, cn.M(14.0f));
                            int i11 = l8c.d5;
                            int u0 = l8c.u0(i11, mebVar.K0);
                            i3 = 3;
                            ShapeDrawable Z = l8c.Z(cn.M(20.0f), l8c.q1(0.045f, u0));
                            j9c K = n9c.K(0.045f, i11);
                            h8c h8cVar = mebVar.K0;
                            textView.setBackground(Z);
                            n9c.j(textView, Z, K, null, h8cVar);
                            int u02 = l8c.u0(l8c.l5, mebVar.K0);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            int length = (A.length() + 3) / 4;
                            for (int i12 = 0; i12 < length; i12++) {
                                if (i12 > 0) {
                                    spannableStringBuilder.append((CharSequence) (i12 % 4 == 0 ? "\n" : " "));
                                }
                                int length2 = spannableStringBuilder.length();
                                int i13 = i12 << 2;
                                spannableStringBuilder.append((CharSequence) A, i13, Math.min(A.length(), i13 + 4));
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(((i12 / 4) + (i12 % 4)) % 2 == 0 ? u0 : u02), length2, spannableStringBuilder.length(), 33);
                            }
                            textView.setText(spannableStringBuilder);
                            linearLayout.addView(textView, mgf.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(mebVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        n9c.X(textView2, l8c.d5, mebVar.K0);
                        dg9.q(textView2, 17, null, 2131749987);
                        linearLayout.addView(textView2, mgf.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(mebVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i14 = l8c.l5;
                        mebVar.Y0(linearLayout2, R.drawable.msg_settings, 14, i14, xo6.M0(2131745048, null), true);
                        mebVar.Y0(linearLayout2, R.drawable.mini_gram_14, 15, l8c.xi, xo6.M0(2131742635, null), true);
                        mebVar.Y0(linearLayout2, R.drawable.menu_gift, 14, i14, xo6.M0(2131742610, null), false);
                        linearLayout.addView(linearLayout2, mgf.t(-2, -2, 1, 0, 7, 0, 3));
                        mebVar.B3 = true;
                        jl2 jl2Var = new jl2(1, mebVar.K0, mebVar.getContext());
                        int i15 = l8c.c6;
                        l4a d0 = l8c.d0(l8c.u0(i15, mebVar.K0), 7, cn.M(12.0f));
                        j9c M = n9c.M(i15);
                        h8c h8cVar2 = mebVar.K0;
                        jl2Var.setBackground(d0);
                        n9c.j(jl2Var, d0, null, M, h8cVar2);
                        jl2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) jl2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (xo6.a0 ? 5 : i3) | 16;
                        jl2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        jl2Var.e(xo6.M0(2131750017, null), "", true, false, false);
                        jl2Var.setPadding(xo6.a0 ? cn.M(4.0f) : 0, cn.M(12.0f), xo6.a0 ? 0 : cn.M(4.0f), cn.M(12.0f));
                        jl2Var.setOnClickListener(new s69(mebVar, jl2Var, (byte) 21));
                        linearLayout.addView(jl2Var, mgf.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        efVar2.K = (byte) 20;
                        r5 = 0;
                        final byte b3 = 0;
                        alertDialog$Builder3.j(xo6.M0(2131749988, null), new we() { // from class: mbb
                            @Override // we
                            public final void y(ef efVar3, int i16) {
                                byte b4 = b3;
                                g85[] g85VarArr2 = g85VarArr;
                                meb mebVar2 = mebVar;
                                switch (b4) {
                                    case 0:
                                        l31 h = efVar3.h(i16, true, true);
                                        g85 g85Var = g85VarArr2[0];
                                        Objects.requireNonNull(g85Var);
                                        mebVar2.C2(true, efVar3, h, new w75(g85Var, (byte) 1));
                                        break;
                                    default:
                                        l31 h2 = efVar3.h(i16, true, true);
                                        g85 g85Var2 = g85VarArr2[0];
                                        Objects.requireNonNull(g85Var2);
                                        mebVar2.C2(false, efVar3, h2, new w75(g85Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(mebVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new ndb(mebVar.getContext(), tL_starGiftUnique), mgf.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(mebVar.getContext());
                        int i16 = l8c.d5;
                        rl4.w(textView3, i16, mebVar.K0, 1, 20.0f);
                        textView3.setText(xo6.M0(2131750091, null));
                        linearLayout3.addView(textView3, mgf.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(mebVar.getContext());
                        n9c.X(textView4, i16, mebVar.K0);
                        textView4.setTextSize(1, 16.0f);
                        dg9.r(null, null, 2131750092, new Object[]{mebVar.r1()}, textView4);
                        linearLayout3.addView(textView4, mgf.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, mebVar.K0, mebVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r5 = 0;
                        final byte b4 = 1;
                        alertDialog$Builder4.j(xo6.M0(2131750093, null), new we() { // from class: mbb
                            @Override // we
                            public final void y(ef efVar3, int i162) {
                                byte b42 = b4;
                                g85[] g85VarArr2 = g85VarArr;
                                meb mebVar2 = mebVar;
                                switch (b42) {
                                    case 0:
                                        l31 h = efVar3.h(i162, true, true);
                                        g85 g85Var = g85VarArr2[0];
                                        Objects.requireNonNull(g85Var);
                                        mebVar2.C2(true, efVar3, h, new w75(g85Var, (byte) 1));
                                        break;
                                    default:
                                        l31 h2 = efVar3.h(i162, true, true);
                                        g85 g85Var2 = g85VarArr2[0];
                                        Objects.requireNonNull(g85Var2);
                                        mebVar2.C2(false, efVar3, h2, new w75(g85Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    j19.z(r5, 2131752532, alertDialog$Builder, r5);
                    break;
                } else {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, mebVar.K0, mebVar.getContext());
                    String M03 = xo6.M0(2131750086, null);
                    ef efVar3 = alertDialog$Builder2.a;
                    efVar3.V = M03;
                    efVar3.X = xo6.G(Math.max(1, i4), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                }
                y50.v(null, 2131747393, alertDialog$Builder2, null);
                break;
        }
    }

    public /* synthetic */ ei(meb mebVar, int i, int i2, int i3, g85[] g85VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = mebVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = g85VarArr;
        this.g = tL_starGiftUnique;
    }
}
