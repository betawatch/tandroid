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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh implements yvc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ eh(int i, int i2, ui uiVar, wi wiVar, int i3, vi viVar) {
        this.b = i;
        this.c = i2;
        this.e = uiVar;
        this.f = wiVar;
        this.d = i3;
        this.g = viVar;
    }

    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.String, wd] */
    /* JADX WARN: Type inference failed for: r5v29 */
    @Override // yvc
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
                ui uiVar = (ui) callback;
                wi wiVar = (wi) obj3;
                vi viVar = (vi) obj2;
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
                    i2 = uiVar.getValue();
                    i = wiVar.getValue();
                } else {
                    i = i3 % 60;
                    i2 = (i3 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                uiVar.setMinValue(i7);
                uiVar.setMaxValue(i9);
                if (i2 > i9) {
                    uiVar.setValue(i9);
                    i2 = i9;
                } else if (i2 < i7) {
                    uiVar.setValue(i7);
                    i2 = i7;
                }
                if (i2 <= i7) {
                    wiVar.setMinValue(i6);
                    wiVar.setMaxValue(i7 == i9 ? i8 : 59);
                } else if (i2 >= i9) {
                    if (i7 != i9) {
                        i6 = 0;
                    }
                    wiVar.setMinValue(i6);
                    wiVar.setMaxValue(i8);
                } else if (i7 == i9) {
                    wiVar.setMinValue(i6);
                    wiVar.setMaxValue(i8);
                } else {
                    wiVar.setMinValue(0);
                    wiVar.setMaxValue(59);
                }
                if (i > wiVar.getMaxValue()) {
                    i = wiVar.getMaxValue();
                    wiVar.setValue(i);
                } else if (i < wiVar.getMinValue()) {
                    i = wiVar.getMinValue();
                    wiVar.setValue(i);
                }
                if (!bool.booleanValue()) {
                    uiVar.setValue(i2);
                    wiVar.setValue(i);
                }
                viVar.invalidate();
                break;
            default:
                final pcb pcbVar = (pcb) callback;
                final y65[] y65VarArr = (y65[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    eza ezaVar = new eza(pcbVar, l, y65VarArr, (byte) 4);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull N0 = ep7.s1(pcbVar.a).N0(-l.longValue());
                        if (N0 == null) {
                            TLRPC.TL_channels_getFullChannel tL_channels_getFullChannel = new TLRPC.TL_channels_getFullChannel();
                            tL_channels_getFullChannel.channel = ep7.s1(pcbVar.a).h1(-l.longValue());
                            ConnectionsManager.getInstance(pcbVar.a).sendRequest(tL_channels_getFullChannel, new ym7(pcbVar, ezaVar, (byte) 29));
                            break;
                        } else if (!N0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, pcbVar.K0, pcbVar.getContext());
                            String M0 = on6.M0(2131750187, null);
                            ee eeVar = alertDialog$Builder2.a;
                            eeVar.V = M0;
                            eeVar.X = on6.M0(2131750188, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User X1 = ep7.s1(pcbVar.a).X1(l);
                        TLRPC.UserFull Y1 = ep7.s1(pcbVar.a).Y1(l.longValue());
                        if (Y1 != null && (disallowedGiftsSettings = Y1.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            y40.w(on6.a0(null, null, 2131743264, gl3.s(l.longValue())), new d51(y65VarArr[0].c, pcbVar.K0), R.raw.error, 36);
                            break;
                        } else if (Y1 == null && X1 != null) {
                            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                            tL_users_getFullUser.id = ep7.s1(pcbVar.a).q1(X1);
                            ConnectionsManager.getInstance(pcbVar.a).sendRequest(tL_users_getFullUser, new xv0((Object) pcbVar, (Object) y65VarArr, (Object) l, (Object) ezaVar, (byte) 22));
                            break;
                        }
                    }
                    ezaVar.run();
                    break;
                } else if (i5 >= i4) {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, pcbVar.K0, pcbVar.getContext());
                        String M02 = on6.M0(2131750029, null);
                        ee eeVar2 = alertDialog$Builder3.a;
                        eeVar2.V = M02;
                        eeVar2.X = on6.M0(2131750028, null);
                        String y = c.D(pcbVar.a).y();
                        LinearLayout linearLayout = new LinearLayout(pcbVar.getContext());
                        linearLayout.setOrientation(1);
                        if (!TextUtils.isEmpty(y)) {
                            TextView textView = new TextView(pcbVar.getContext());
                            textView.setTypeface(cm.q1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(cm.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, cm.M(14.0f), 0, cm.M(14.0f));
                            int i10 = j6c.d5;
                            int u0 = j6c.u0(i10, pcbVar.K0);
                            ShapeDrawable Y = j6c.Y(cm.M(20.0f), j6c.p1(0.045f, u0));
                            i7c K = m7c.K(0.045f, i10);
                            f6c f6cVar = pcbVar.K0;
                            textView.setBackground(Y);
                            m7c.j(textView, Y, K, null, f6cVar);
                            int u02 = j6c.u0(j6c.l5, pcbVar.K0);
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
                            linearLayout.addView(textView, zdf.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(pcbVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        m7c.X(textView2, j6c.d5, pcbVar.K0);
                        le9.q(textView2, 17, null, 2131750033);
                        linearLayout.addView(textView2, zdf.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(pcbVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i13 = j6c.l5;
                        pcbVar.W0(linearLayout2, R.drawable.msg_settings, 14, i13, on6.M0(2131745093, null), true);
                        pcbVar.W0(linearLayout2, R.drawable.mini_gram_14, 15, j6c.xi, on6.M0(2131742711, null), true);
                        pcbVar.W0(linearLayout2, R.drawable.menu_gift, 14, i13, on6.M0(2131742686, null), false);
                        linearLayout.addView(linearLayout2, zdf.t(-2, -2, 1, 0, 7, 0, 3));
                        pcbVar.z3 = true;
                        gk2 gk2Var = new gk2(1, pcbVar.K0, pcbVar.getContext());
                        int i14 = j6c.c6;
                        w2a c0 = j6c.c0(j6c.u0(i14, pcbVar.K0), 7, cm.M(12.0f));
                        i7c M = m7c.M(i14);
                        f6c f6cVar2 = pcbVar.K0;
                        gk2Var.setBackground(c0);
                        m7c.j(gk2Var, c0, null, M, f6cVar2);
                        gk2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gk2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (on6.a0 ? 5 : 3) | 16;
                        gk2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        gk2Var.e(on6.M0(2131750063, null), "", true, false, false);
                        gk2Var.setPadding(on6.a0 ? cm.M(4.0f) : 0, cm.M(12.0f), on6.a0 ? 0 : cm.M(4.0f), cm.M(12.0f));
                        gk2Var.setOnClickListener(new g59(pcbVar, gk2Var, (byte) 21));
                        linearLayout.addView(gk2Var, zdf.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        eeVar2.K = (byte) 20;
                        r5 = 0;
                        final byte b2 = 0;
                        alertDialog$Builder3.j(on6.M0(2131750034, null), new wd() { // from class: n9b
                            @Override // wd
                            public final void p(ee eeVar3, int i15) {
                                byte b3 = b2;
                                y65[] y65VarArr2 = y65VarArr;
                                pcb pcbVar2 = pcbVar;
                                switch (b3) {
                                    case 0:
                                        k21 h = eeVar3.h(i15, true, true);
                                        y65 y65Var = y65VarArr2[0];
                                        Objects.requireNonNull(y65Var);
                                        pcbVar2.y2(true, eeVar3, h, new n65(y65Var, (byte) 1));
                                        break;
                                    default:
                                        k21 h2 = eeVar3.h(i15, true, true);
                                        y65 y65Var2 = y65VarArr2[0];
                                        Objects.requireNonNull(y65Var2);
                                        pcbVar2.y2(false, eeVar3, h2, new n65(y65Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(pcbVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new qbb(pcbVar.getContext(), tL_starGiftUnique), zdf.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(pcbVar.getContext());
                        int i15 = j6c.d5;
                        nk4.w(textView3, i15, pcbVar.K0, 1, 20.0f);
                        textView3.setText(on6.M0(2131750137, null));
                        linearLayout3.addView(textView3, zdf.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(pcbVar.getContext());
                        m7c.X(textView4, i15, pcbVar.K0);
                        textView4.setTextSize(1, 16.0f);
                        le9.r(null, null, 2131750138, new Object[]{pcbVar.p1()}, textView4);
                        linearLayout3.addView(textView4, zdf.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, pcbVar.K0, pcbVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r5 = 0;
                        final byte b3 = 1;
                        alertDialog$Builder4.j(on6.M0(2131750139, null), new wd() { // from class: n9b
                            @Override // wd
                            public final void p(ee eeVar3, int i152) {
                                byte b32 = b3;
                                y65[] y65VarArr2 = y65VarArr;
                                pcb pcbVar2 = pcbVar;
                                switch (b32) {
                                    case 0:
                                        k21 h = eeVar3.h(i152, true, true);
                                        y65 y65Var = y65VarArr2[0];
                                        Objects.requireNonNull(y65Var);
                                        pcbVar2.y2(true, eeVar3, h, new n65(y65Var, (byte) 1));
                                        break;
                                    default:
                                        k21 h2 = eeVar3.h(i152, true, true);
                                        y65 y65Var2 = y65VarArr2[0];
                                        Objects.requireNonNull(y65Var2);
                                        pcbVar2.y2(false, eeVar3, h2, new n65(y65Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    wz8.z(r5, 2131752564, alertDialog$Builder, r5);
                    break;
                } else {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, pcbVar.K0, pcbVar.getContext());
                    String M03 = on6.M0(2131750132, null);
                    ee eeVar3 = alertDialog$Builder2.a;
                    eeVar3.V = M03;
                    eeVar3.X = on6.G(Math.max(1, i3), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                }
                y40.v(null, 2131747437, alertDialog$Builder2, null);
                break;
        }
    }

    public /* synthetic */ eh(pcb pcbVar, int i, int i2, int i3, y65[] y65VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = pcbVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = y65VarArr;
        this.g = tL_starGiftUnique;
    }
}
