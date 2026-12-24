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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dh implements cqc {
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

    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.String, vd] */
    /* JADX WARN: Type inference failed for: r5v29 */
    @Override // cqc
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
                ti tiVar = (ti) callback;
                vi viVar = (vi) obj3;
                ui uiVar = (ui) obj2;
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
                    i2 = tiVar.getValue();
                    i = viVar.getValue();
                } else {
                    i = i4 % 60;
                    i2 = (i4 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                tiVar.setMinValue(i8);
                tiVar.setMaxValue(i10);
                if (i2 > i10) {
                    tiVar.setValue(i10);
                    i2 = i10;
                } else if (i2 < i8) {
                    tiVar.setValue(i8);
                    i2 = i8;
                }
                if (i2 <= i8) {
                    viVar.setMinValue(i7);
                    viVar.setMaxValue(i8 == i10 ? i9 : 59);
                } else if (i2 >= i10) {
                    if (i8 != i10) {
                        i7 = 0;
                    }
                    viVar.setMinValue(i7);
                    viVar.setMaxValue(i9);
                } else if (i8 == i10) {
                    viVar.setMinValue(i7);
                    viVar.setMaxValue(i9);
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
                final o6b o6bVar = (o6b) callback;
                final e35[] e35VarArr = (e35[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    dra draVar = new dra(o6bVar, l, e35VarArr, (byte) 10);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull N0 = pk7.u1(o6bVar.a).N0(-l.longValue());
                        if (N0 == null) {
                            TLMethod_channels_getFullChannel tLMethod_channels_getFullChannel = new TLMethod_channels_getFullChannel();
                            tLMethod_channels_getFullChannel.channel = pk7.u1(o6bVar.a).h1(-l.longValue());
                            ConnectionsManager.getInstance(o6bVar.a).sendRequest(tLMethod_channels_getFullChannel, new nwa(o6bVar, draVar, (byte) 3));
                            break;
                        } else if (!N0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, o6bVar.H0, o6bVar.getContext());
                            String M0 = wi6.M0(2131750174, null);
                            de deVar = alertDialog$Builder2.a;
                            deVar.S = M0;
                            deVar.U = wi6.M0(2131750175, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User Z1 = pk7.u1(o6bVar.a).Z1(l);
                        TLRPC.UserFull a2 = pk7.u1(o6bVar.a).a2(l.longValue());
                        if (a2 != null && (disallowedGiftsSettings = a2.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            o40.w(wi6.a0(null, null, 2131743219, qi3.s(l.longValue())), new j41(e35VarArr[0].c, o6bVar.H0), R.raw.error, 36);
                            break;
                        } else if (a2 == null && Z1 != null) {
                            TLMethod_users_getFullUser tLMethod_users_getFullUser = new TLMethod_users_getFullUser();
                            tLMethod_users_getFullUser.id = pk7.u1(o6bVar.a).s1(Z1);
                            ConnectionsManager.getInstance(o6bVar.a).sendRequest(tLMethod_users_getFullUser, new fv0((Object) o6bVar, (Object) e35VarArr, (Object) l, (Object) draVar, (byte) 22));
                            break;
                        }
                    }
                    draVar.run();
                    break;
                } else if (i6 >= i5) {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, o6bVar.H0, o6bVar.getContext());
                        String M02 = wi6.M0(2131750016, null);
                        de deVar2 = alertDialog$Builder3.a;
                        deVar2.S = M02;
                        deVar2.U = wi6.M0(2131750015, null);
                        String A = c.F(o6bVar.a).A();
                        LinearLayout linearLayout = new LinearLayout(o6bVar.getContext());
                        linearLayout.setOrientation(1);
                        if (TextUtils.isEmpty(A)) {
                            i3 = 3;
                        } else {
                            TextView textView = new TextView(o6bVar.getContext());
                            textView.setTypeface(bm.r1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(bm.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, bm.M(14.0f), 0, bm.M(14.0f));
                            int i11 = p0c.d5;
                            int u0 = p0c.u0(i11, o6bVar.H0);
                            i3 = 3;
                            ShapeDrawable Z = p0c.Z(bm.M(20.0f), p0c.p1(0.045f, u0));
                            n1c K = r1c.K(0.045f, i11);
                            k0c k0cVar = o6bVar.H0;
                            textView.setBackground(Z);
                            r1c.j(textView, Z, K, null, k0cVar);
                            int u02 = p0c.u0(p0c.l5, o6bVar.H0);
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
                            linearLayout.addView(textView, n6f.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(o6bVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        r1c.X(textView2, p0c.d5, o6bVar.H0);
                        nu9.q(textView2, 17, null, 2131750020);
                        linearLayout.addView(textView2, n6f.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(o6bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i14 = p0c.l5;
                        o6bVar.Y0(linearLayout2, R.drawable.msg_settings, 14, i14, wi6.M0(2131745079, null), true);
                        o6bVar.Y0(linearLayout2, R.drawable.mini_gram_14, 15, p0c.xi, wi6.M0(2131742666, null), true);
                        o6bVar.Y0(linearLayout2, R.drawable.menu_gift, 14, i14, wi6.M0(2131742641, null), false);
                        linearLayout.addView(linearLayout2, n6f.t(-2, -2, 1, 0, 7, 0, 3));
                        o6bVar.y3 = true;
                        dj2 dj2Var = new dj2(1, o6bVar.H0, o6bVar.getContext());
                        int i15 = p0c.c6;
                        tx9 d0 = p0c.d0(p0c.u0(i15, o6bVar.H0), 7, bm.M(12.0f));
                        n1c M = r1c.M(i15);
                        k0c k0cVar2 = o6bVar.H0;
                        dj2Var.setBackground(d0);
                        r1c.j(dj2Var, d0, null, M, k0cVar2);
                        dj2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dj2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (wi6.a0 ? 5 : i3) | 16;
                        dj2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        dj2Var.e(wi6.M0(2131750050, null), "", true, false, false);
                        dj2Var.setPadding(wi6.a0 ? bm.M(4.0f) : 0, bm.M(12.0f), wi6.a0 ? 0 : bm.M(4.0f), bm.M(12.0f));
                        dj2Var.setOnClickListener(new b09(o6bVar, dj2Var, (byte) 21));
                        linearLayout.addView(dj2Var, n6f.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        deVar2.H = (byte) 20;
                        r5 = 0;
                        final byte b2 = 0;
                        alertDialog$Builder3.j(wi6.M0(2131750021, null), new vd() { // from class: p3b
                            @Override // vd
                            public final void u(de deVar3, int i16) {
                                byte b3 = b2;
                                e35[] e35VarArr2 = e35VarArr;
                                o6b o6bVar2 = o6bVar;
                                switch (b3) {
                                    case 0:
                                        r11 h = deVar3.h(i16, true, true);
                                        e35 e35Var = e35VarArr2[0];
                                        Objects.requireNonNull(e35Var);
                                        o6bVar2.C2(true, deVar3, h, new u25(e35Var, (byte) 1));
                                        break;
                                    default:
                                        r11 h2 = deVar3.h(i16, true, true);
                                        e35 e35Var2 = e35VarArr2[0];
                                        Objects.requireNonNull(e35Var2);
                                        o6bVar2.C2(false, deVar3, h2, new u25(e35Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(o6bVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new p5b(o6bVar.getContext(), tL_starGiftUnique), n6f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(o6bVar.getContext());
                        int i16 = p0c.d5;
                        xu2.s(textView3, i16, o6bVar.H0, 1, 20.0f);
                        textView3.setText(wi6.M0(2131750124, null));
                        linearLayout3.addView(textView3, n6f.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(o6bVar.getContext());
                        r1c.X(textView4, i16, o6bVar.H0);
                        textView4.setTextSize(1, 16.0f);
                        nu9.r(null, null, 2131750125, new Object[]{o6bVar.r1()}, textView4);
                        linearLayout3.addView(textView4, n6f.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, o6bVar.H0, o6bVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r5 = 0;
                        final byte b3 = 1;
                        alertDialog$Builder4.j(wi6.M0(2131750126, null), new vd() { // from class: p3b
                            @Override // vd
                            public final void u(de deVar3, int i162) {
                                byte b32 = b3;
                                e35[] e35VarArr2 = e35VarArr;
                                o6b o6bVar2 = o6bVar;
                                switch (b32) {
                                    case 0:
                                        r11 h = deVar3.h(i162, true, true);
                                        e35 e35Var = e35VarArr2[0];
                                        Objects.requireNonNull(e35Var);
                                        o6bVar2.C2(true, deVar3, h, new u25(e35Var, (byte) 1));
                                        break;
                                    default:
                                        r11 h2 = deVar3.h(i162, true, true);
                                        e35 e35Var2 = e35VarArr2[0];
                                        Objects.requireNonNull(e35Var2);
                                        o6bVar2.C2(false, deVar3, h2, new u25(e35Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    vu8.z(r5, 2131752564, alertDialog$Builder, r5);
                    break;
                } else {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, o6bVar.H0, o6bVar.getContext());
                    String M03 = wi6.M0(2131750119, null);
                    de deVar3 = alertDialog$Builder2.a;
                    deVar3.S = M03;
                    deVar3.U = wi6.G(Math.max(1, i4), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                }
                o40.v(null, 2131747424, alertDialog$Builder2, null);
                break;
        }
    }

    public /* synthetic */ dh(o6b o6bVar, int i, int i2, int i3, e35[] e35VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = o6bVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = e35VarArr;
        this.g = tL_starGiftUnique;
    }
}
