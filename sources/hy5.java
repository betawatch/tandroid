// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class hy5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hy5(PhotoViewer photoViewer, sy5 sy5Var) {
        this.a = (byte) 22;
        this.c = photoViewer;
        this.b = sy5Var;
    }

    private final void a(View view) {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.c;
        privacySettingsActivity.getClass();
        alertDialog$Builder.a.J0.run();
        Integer num = (Integer) view.getTag();
        byte b = 1;
        int i = num.intValue() == 0 ? 30 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? yt7.L2 : num.intValue() == 3 ? 365 : num.intValue() == 4 ? 548 : num.intValue() == 5 ? 730 : 0;
        wd wdVar = new wd(3, null, privacySettingsActivity.getParentActivity());
        wdVar.j0 = false;
        wdVar.show();
        TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
        TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
        setaccountttl.ttl = tL_accountDaysTTL;
        tL_accountDaysTTL.days = i;
        privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new ju8(privacySettingsActivity, wdVar, setaccountttl, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v16, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r3v26, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r4v19, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        char c;
        String a0;
        int i;
        TLRPC.TL_auth_sentCode tL_auth_sentCode;
        int i2;
        int i3;
        Integer num;
        zc8 zc8Var;
        byte b = 6;
        byte b2 = 14;
        byte b3 = 2;
        boolean z = false;
        boolean z2 = true;
        boolean z3 = true;
        boolean z4 = true;
        boolean z5 = true;
        switch (this.a) {
            case 0:
                sy5 sy5Var = (sy5) this.b;
                qu6 qu6Var = (qu6) this.c;
                sy5Var.v();
                qu6Var.run();
                break;
            case 1:
                n06 n06Var = (n06) this.b;
                l06 l06Var = (l06) this.c;
                TLRPC.InputPeer j1 = qh7.s1(n06Var.a).j1(k97.C1(n06Var.s1));
                if (n06Var.r1 != 2) {
                    n06Var.u1 = j1;
                } else if (n06Var.s1 != n06Var.t1) {
                    l06Var.a(j1, n06Var.o1.size() > 1, false, false);
                }
                n06Var.dismiss();
                break;
            case 2:
                z16 z16Var = (z16) this.b;
                e eVar = (e) this.c;
                z16Var.R.dismiss();
                if (z16Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i4 = z16Var.d0;
                    if (i4 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i4 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    xl3 xl3Var = new xl3(bundle);
                    xl3Var.E2 = new c64(z16Var, xl3Var, (byte) 9);
                    eVar.presentFragment(xl3Var);
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, z16Var.d0);
                    h71 h71Var = new h71(bundle2);
                    h71Var.d = z16Var.g0;
                    h71Var.Z();
                    eVar.presentFragment(h71Var);
                    break;
                }
            case 3:
                cg6[] cg6VarArr = (cg6[]) this.b;
                o36[] o36VarArr = (o36[]) this.c;
                String str = LaunchActivity.C1;
                Integer num2 = (Integer) view.getTag();
                cg6VarArr[0] = ((o36) view).getCurrentLocale();
                int i5 = 0;
                while (i5 < 2) {
                    o36VarArr[i5].a.a(i5 == num2.intValue(), true);
                    i5++;
                }
                break;
            case 4:
                z86 z86Var = (z86) this.b;
                Context context = (Context) this.c;
                e eVar2 = z86Var.B2;
                int i6 = z86Var.Y1;
                if (i6 != 11 && i6 != 34) {
                    byte b4 = 21;
                    byte b5 = 25;
                    byte b6 = 20;
                    if (i6 != 19 && i6 != 32 && !z86Var.e1()) {
                        if (i6 != 18 && i6 != 20 && i6 != 24 && i6 != 25 && i6 != 26 && i6 != 29 && i6 != 22 && i6 != 23 && i6 != 21 && i6 != 27 && i6 != 28 && i6 != 30 && i6 != 35) {
                            if (!uic.h(z86Var.a).p() && !qh7.s1(z86Var.a).N3() && !z86Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, z86.g1(i6)));
                                    z86Var.dismiss();
                                    break;
                                }
                            } else {
                                z86Var.dismiss();
                                break;
                            }
                        } else {
                            ul.g(z86Var.W0());
                            z86Var.dismiss();
                            break;
                        }
                    } else {
                        di1 di1Var = z86Var.T1;
                        if (di1Var.b) {
                            if (!uic.h(z86Var.a).p() || !ro0.k()) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z86Var.H0, context);
                                alertDialog$Builder.a.S = fg6.M0(2131746709, null);
                                alertDialog$Builder.a.U = ul.U2(fg6.M0(z86Var.d1() ? 2131746707 : 2131746708, null));
                                alertDialog$Builder.j(fg6.M0(2131752110, null), new k86(z86Var, (byte) 0));
                                alertDialog$Builder.g(fg6.M0(2131752563, null), new ka5(b6));
                                alertDialog$Builder.o();
                                break;
                            } else {
                                bo0.i(z86Var.R1, z86Var);
                                break;
                            }
                        } else if (di1Var.a) {
                            if (di1Var.c == 0) {
                                if (!di1Var.e || !ro0.k()) {
                                    z86Var.U0();
                                    break;
                                } else {
                                    z86Var.W1 = true;
                                    z86Var.o2.e0 = false;
                                    e eVar3 = z86Var.n1;
                                    di1 di1Var2 = z86Var.T1;
                                    jc9 jc9Var = new jc9(eVar3, di1Var2.h, di1Var2.k);
                                    jc9Var.show();
                                    jc9Var.G0 = new o1(z86Var, b5);
                                    break;
                                }
                            } else {
                                ?? frameLayout = new FrameLayout(z86Var.getContext());
                                gf0 gf0Var = new gf0(z86Var.getContext());
                                gf0Var.setRoundRadius(ul.M(30.0f));
                                frameLayout.addView(gf0Var, n0f.c(60.0f, 60));
                                frameLayout.setClipChildren(false);
                                Paint paint = new Paint(1);
                                paint.setColor(svb.x0(null, svb.h5, false));
                                frameLayout.addView(new o86(z86Var.getContext(), paint, z86Var.getContext().getDrawable(R.drawable.filled_limit_boost)), n0f.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                                ImageView imageView = new ImageView(z86Var.getContext());
                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                qwb.s(imageView, svb.m6, null, PorterDuff.Mode.SRC_ATOP);
                                frameLayout.addView(imageView, n0f.e(24, 24, 17));
                                gf0 gf0Var2 = new gf0(z86Var.getContext());
                                gf0Var2.setRoundRadius(ul.M(30.0f));
                                frameLayout.addView(gf0Var2, n0f.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                                ?? frameLayout2 = new FrameLayout(z86Var.getContext());
                                frameLayout2.addView(frameLayout, n0f.e(-2, 60, 1));
                                frameLayout2.setClipChildren(false);
                                TextView textView = new TextView(context);
                                textView.setLetterSpacing(0.025f);
                                qwb.X(textView, svb.j5, null);
                                textView.setTextSize(1, 16.0f);
                                frameLayout2.addView(textView, n0f.t(-1, -2, 0, 24, 80, 24, 0));
                                uc0 uc0Var = new uc0((nvb) null);
                                TLRPC.Chat M0 = qh7.s1(z86Var.a).M0(Long.valueOf(-z86Var.T1.c));
                                uc0Var.p(M0);
                                gf0Var.g(M0, uc0Var);
                                uc0 uc0Var2 = new uc0((nvb) null);
                                TLRPC.Chat M02 = qh7.s1(z86Var.a).M0(Long.valueOf(-z86Var.R1));
                                uc0Var2.p(M02);
                                gf0Var2.g(M02, uc0Var2);
                                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                                alertDialog$Builder2.n(frameLayout2);
                                to9.r("ReplaceBoostChannelDescription", null, 2131745943, new Object[]{M0.title, M02.title}, textView);
                                alertDialog$Builder2.j(fg6.M0(2131745945, null), new k86(z86Var, z2 ? 1 : 0));
                                alertDialog$Builder2.g(fg6.M0(2131752563, null), new ka5(b4));
                                alertDialog$Builder2.o();
                                break;
                            }
                        } else {
                            int i7 = di1Var.f;
                            if (i7 != 0) {
                                bo0.g(i7);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                xj.x((Context) this.c, fg6.M0(2131750835, null), fg6.M0(2131745183, null), -1L, new z96((ja6) this.b, (byte) 0));
                break;
            case 6:
                ja6 ja6Var = (ja6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (ja6Var.e == null) {
                    ga6 ga6Var = ja6Var.f;
                    if (ga6Var.e.h) {
                        int i8 = -ja6Var.N;
                        ja6Var.N = i8;
                        ul.C3(i8, ga6Var, null);
                        break;
                    } else {
                        osb osbVar = (osb) view;
                        Switch r3 = osbVar.e;
                        osbVar.setChecked(!r3.h);
                        ja6Var.r.setVisibility(r3.h ? 0 : 8);
                        ul.r(runnableArr[0]);
                        boolean z6 = r3.h;
                        ga6 ga6Var2 = ja6Var.f;
                        if (z6) {
                            ga6Var2.setChecked(false);
                            ja6Var.f.setCheckBoxIcon(R.drawable.permission_locked);
                            ja6Var.h.setText(fg6.M0(2131754186, null));
                            ca6 ca6Var = new ca6(ja6Var, z3 ? 1 : 0);
                            runnableArr[0] = ca6Var;
                            ul.f3(ca6Var, 60L);
                            break;
                        } else {
                            ga6Var2.setCheckBoxIcon(0);
                            ja6Var.h.setText(fg6.M0(2131754187, null));
                            ca6 ca6Var2 = new ca6(ja6Var, b3);
                            runnableArr[0] = ca6Var2;
                            ul.e3(ca6Var2);
                            break;
                        }
                    }
                }
                break;
            case 7:
                lh6 lh6Var = (lh6) this.b;
                lh6Var.B0((gh6) this.c);
                fh6 fh6Var = lh6Var.P0;
                if (fh6Var != null) {
                    fh6Var.dismiss();
                    break;
                }
                break;
            case 8:
                vj6 vj6Var = (vj6) this.b;
                Context context2 = (Context) this.c;
                String string = vj6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    jub jubVar = new jub();
                    jubVar.a |= 256;
                    jubVar.b = indexOf;
                    int i9 = lastIndexOf + 1;
                    jubVar.c = i9;
                    spannableStringBuilder.setSpan(new kub(jubVar, 0), indexOf, i9, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = fg6.M0(2131748472, null);
                SpannableStringBuilder U2 = ul.U2(fg6.M0(2131748476, null));
                int i10 = vj6Var.H;
                int i11 = i10 / 86400;
                int i12 = i10 % 86400;
                int i13 = i12 / 3600;
                int i14 = (i12 % 3600) / 60;
                if (i11 == 0 && i13 == 0) {
                    i14 = Math.max(1, i14);
                }
                if (i11 == 0 || i13 == 0) {
                    c = 0;
                    a0 = (i13 == 0 || i14 == 0) ? i11 != 0 ? fg6.a0(null, null, 2131748478, fg6.G(i11, "Days", new Object[0])) : i13 != 0 ? fg6.a0(null, null, 2131748478, fg6.G(i11, "Hours", new Object[0])) : fg6.a0(null, null, 2131748478, fg6.G(i14, "Minutes", new Object[0])) : fg6.a0(null, null, 2131748479, fg6.G(i13, "Hours", new Object[0]), fg6.G(i14, "Minutes", new Object[0]));
                } else {
                    c = 0;
                    a0 = fg6.a0(null, null, 2131748479, fg6.G(i11, "Days", new Object[0]), fg6.G(i13, "Hours", new Object[0]));
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.U = ul.n0(U2, charSequenceArr);
                alertDialog$Builder3.j(fg6.M0(2131748480, null), new d45((Object) vj6Var, (byte) 26));
                alertDialog$Builder3.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder3.o();
                break;
            case 9:
                dk6 dk6Var = (dk6) this.b;
                Context context3 = (Context) this.c;
                im6 im6Var = dk6Var.E;
                if (im6Var.W.getTag() == null) {
                    if (dk6Var.n.has_recovery) {
                        im6Var.B1(0, true);
                        TLRPC.TL_auth_requestPasswordRecovery tL_auth_requestPasswordRecovery = new TLRPC.TL_auth_requestPasswordRecovery();
                        i = ((e) im6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_requestPasswordRecovery, new bk6(dk6Var, z4 ? 1 : 0), 10);
                        break;
                    } else {
                        ul.v1(dk6Var.a);
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                        alertDialog$Builder4.a.S = fg6.M0(2131745743, null);
                        alertDialog$Builder4.a.U = fg6.M0(2131745745, null);
                        alertDialog$Builder4.j(fg6.M0(2131751999, null), null);
                        alertDialog$Builder4.g(fg6.M0(2131745789, null), new d45((Object) dk6Var, (byte) 27));
                        alertDialog$Builder4.o();
                        break;
                    }
                }
                break;
            case 10:
                ll6 ll6Var = (ll6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = ll6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = ll6Var.s0) != null) {
                    ll6Var.v0.q1(bundle3, tL_auth_sentCode, true);
                    break;
                } else if (!ll6Var.g0) {
                    jl6 jl6Var = ll6Var.w;
                    if ((jl6Var == null || jl6Var.getVisibility() == 8) && !ll6Var.l0) {
                        if (ll6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = ll6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = ll6Var.c;
                            tL_auth_reportMissingCode.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tL_auth_reportMissingCode.mnc = networkOperator.substring(3);
                                }
                            } catch (Exception e) {
                                if4.g(e, true);
                            }
                            ll6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = fg6.M0(2131745743, null);
                            alertDialog$Builder5.a.U = ul.U2(fg6.a0(null, null, 2131751403, ll6Var.b));
                            alertDialog$Builder5.h(fg6.M0(2131751404, null), new c64(ll6Var, context4, (byte) 26));
                            alertDialog$Builder5.j(fg6.M0(2131751999, null), null);
                            alertDialog$Builder5.g(fg6.M0(2131751406, null), new al6(ll6Var, z5 ? 1 : 0));
                            alertDialog$Builder5.o();
                            break;
                        } else if (ll6Var.v0.W.getTag() == null) {
                            ll6Var.v();
                            break;
                        }
                    }
                }
                break;
            case 11:
                hm6 hm6Var = (hm6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = hm6Var.R;
                if (toast != null) {
                    toast.cancel();
                    hm6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i15 = hm6Var.P;
                if (i15 <= 0 || currentTimeMillis - hm6Var.Q <= 1500) {
                    i2 = 0;
                    i3 = i15;
                } else {
                    i2 = 0;
                    hm6Var.P = 0;
                    i3 = 0;
                }
                int i16 = i3 + 1;
                hm6Var.P = i16;
                hm6Var.Q = currentTimeMillis;
                if (i16 >= 5) {
                    hm6Var.P = i2;
                    hm6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(hm6Var.getContext());
                    alertDialog$Builder6.a.S = fg6.M0(2131745159, null);
                    alertDialog$Builder6.e(new String[]{fg6.M0(j21.a ? 2131751597 : 2131751589, null), fg6.M0(2131751571, null)}, new u30(hm6Var, b3));
                    alertDialog$Builder6.o();
                    break;
                } else if (i16 > 1) {
                    Toast makeText = Toast.makeText(context5, fg6.G(5 - i16, "DebugMenuLoginToast", new Object[0]), 0);
                    hm6Var.R = makeText;
                    makeText.show();
                    break;
                }
                break;
            case 12:
                rb7 rb7Var = (rb7) this.b;
                k97 k97Var = (k97) this.c;
                tb7 tb7Var = rb7Var.d;
                if (!tb7Var.d0(k97Var)) {
                    tb7Var.getOrCreateStoryViewer().J(tb7Var.getParentActivity(), k97Var.l, deb.a(tb7Var.f));
                    break;
                }
                break;
            case 13:
                rr7 rr7Var = (rr7) this.b;
                Runnable runnable = (Runnable) this.c;
                rr7Var.finishPreviewFragment();
                runnable.run();
                break;
            case 14:
                az7 az7Var = (az7) this.b;
                m01 m01Var = (m01) this.c;
                if (!az7Var.c2) {
                    m01Var.run();
                    break;
                }
                break;
            case 15:
                c08 c08Var = (c08) this.b;
                mkc mkcVar = (mkc) this.c;
                g61 g61Var = c08Var.m1;
                if (g61Var.e0 && !g61Var.R) {
                    ul.v1(c08Var.j1);
                    mkcVar.a(Long.valueOf(c08Var.o1));
                    break;
                }
                break;
            case 16:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                passcodeActivity.h.setInputType((atomicBoolean.get() ? yt7.Z1 : 128) | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                qwb.s(passcodeActivity.s, atomicBoolean.get() ? svb.l6 : svb.H6, null, PorterDuff.Mode.SRC_ATOP);
                break;
            case 17:
                ((p) this.b).o0(view, (String) this.c);
                break;
            case 18:
                dd8 dd8Var = (dd8) this.b;
                qy0 qy0Var = (qy0) this.c;
                ((ujb) dd8Var.q1).h(new tr8(dd8Var.j0.f, 14, false));
                qy0Var.dismiss();
                break;
            case 19:
                dd8 dd8Var2 = (dd8) this.b;
                ueb uebVar = (ueb) this.c;
                dkb dkbVar = dd8Var2.j0;
                if (uebVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    long longValue = uebVar.b.longValue();
                    Long l = uebVar.b;
                    if (longValue >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (!uebVar.e || (num = uebVar.d) == null) {
                        dkbVar.L(new ProfileActivity(bundle4, null));
                        break;
                    } else {
                        bundle4.putInt("message_id", num.intValue());
                        dkbVar.L(new gw1(bundle4));
                        break;
                    }
                } else {
                    z31 Q = new h41(dd8Var2.C0, dd8Var2.b0).Q(R.raw.error, 36, fg6.M0(2131744260, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 20:
                yc8 yc8Var = (yc8) this.b;
                mfb mfbVar = (mfb) this.c;
                dd8 dd8Var3 = yc8Var.x;
                t04 alert = mfbVar.getAlert();
                if (alert != null && (zc8Var = dd8Var3.q1) != null) {
                    ((ujb) zc8Var).h(alert);
                    dd8Var3.T0.a();
                    break;
                }
                break;
            case 21:
                ge8 ge8Var = (ge8) this.b;
                nvb nvbVar = (nvb) this.c;
                ArrayList arrayList = ge8Var.B1;
                ArrayList arrayList2 = ge8Var.C1;
                e eVar4 = ge8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = ge8Var.D1;
                if (ge8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(ge8Var.getContext());
                    alertDialog$Builder7.a.S = fg6.M0(2131754437, null);
                    alertDialog$Builder7.g(fg6.M0(2131752563, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{fg6.M0(2131751675, null), fg6.M0(2131754368, null)}, new ce8(ge8Var));
                    alertDialog$Builder7.o();
                    break;
                } else {
                    StringBuilder sb = !tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", nx2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                    int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                    if (lastIndexOf2 >= 0) {
                        tL_userContact_old2.phone = null;
                        int size = arrayList2.size() - 1;
                        while (size >= 0) {
                            tl tlVar = (tl) arrayList2.get(size);
                            boolean z7 = tlVar.d;
                            ?? r15 = tlVar.a;
                            if (z7) {
                                if (tL_userContact_old2.phone == null) {
                                    tL_userContact_old2.phone = tlVar.c(z);
                                }
                                for (?? r13 = z; r13 < r15.size(); r13++) {
                                    sb.insert(lastIndexOf2, ((String) r15.get(r13)) + "\n");
                                }
                            }
                            size--;
                            z = false;
                        }
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            tl tlVar2 = (tl) arrayList.get(size2);
                            boolean z8 = tlVar2.d;
                            ArrayList arrayList3 = tlVar2.a;
                            if (z8) {
                                for (int size3 = arrayList3.size() - 1; size3 >= 0; size3 += -1) {
                                    sb.insert(lastIndexOf2, ((String) arrayList3.get(size3)) + "\n");
                                }
                            }
                        }
                        tL_userContact_old2.restriction_reason.clear();
                        TLRPC.RestrictionReason restrictionReason = new TLRPC.RestrictionReason();
                        restrictionReason.text = sb.toString();
                        restrictionReason.reason = "";
                        restrictionReason.platform = "";
                        tL_userContact_old2.restriction_reason.add(restrictionReason);
                    }
                    boolean z9 = eVar4 instanceof gw1;
                    if (z9) {
                        gw1 gw1Var = (gw1) eVar4;
                        if (gw1Var.W7()) {
                            xj.I(ge8Var.getContext(), gw1Var.a(), new wd8(ge8Var), nvbVar);
                            break;
                        }
                    }
                    xj.X(ge8Var.a, z9 ? ((gw1) eVar4).a() : 0L, 1, new cn7(ge8Var, (byte) 13));
                    break;
                }
            case 22:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                sy5 sy5Var2 = (sy5) this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.S4 != null) {
                    sy5Var2.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof gw1) {
                        ((gw1) eVar5).Y9(photoViewer.S4, false, true);
                    }
                    q11.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, qh7.s1(photoViewer.U).n4.L2.f, false, false);
                    break;
                }
                break;
            case 23:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                Activity activity = (Activity) this.c;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (!photoViewer2.K0() && !photoViewer2.r) {
                    int i17 = photoViewer2.O4;
                    if (i17 >= 0 && i17 < photoViewer2.g7.size()) {
                        Object obj = photoViewer2.g7.get(photoViewer2.O4);
                        if (obj instanceof ct6) {
                            ct6 ct6Var = (ct6) obj;
                            if (!ct6Var.b || ct6Var.d()) {
                                ct6Var.z = Boolean.valueOf(!ct6Var.c());
                                photoViewer2.k1.setPhotoState(ct6Var.c());
                                boolean c2 = ct6Var.c();
                                uk5 uk5Var = photoViewer2.l1;
                                if (uk5Var != null) {
                                    uk5Var.f(true);
                                    photoViewer2.l1 = null;
                                }
                                if (photoViewer2.F != null) {
                                    photoViewer2.l1 = new uk5(photoViewer2.F, 3);
                                    SpannableStringBuilder append = new SpannableStringBuilder("x ").append((CharSequence) fg6.M0(c2 ? 2131746936 : 2131746935, null));
                                    append.setSpan(new ro2(c2 ? R.drawable.menu_quality_hd_filled : R.drawable.menu_quality_sd_filled, 0), 0, 1, 33);
                                    photoViewer2.l1.u(append);
                                    photoViewer2.f0.addView(photoViewer2.l1, n0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                                    photoViewer2.l1.setTranslationY(photoViewer2.Q0.getTranslationY());
                                    photoViewer2.l1.p(0.0f, (photoViewer2.k1.getWidth() / 2.0f) + photoViewer2.k1.getX() + photoViewer2.I0.getX());
                                    uk5 uk5Var2 = photoViewer2.l1;
                                    uk5Var2.r0 = new ih(uk5Var2, b);
                                    uk5Var2.d = 3500L;
                                    uk5Var2.w();
                                }
                                fma.c1 = ct6Var.c();
                                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", fma.c1).apply();
                                break;
                            }
                        }
                    }
                    if (photoViewer2.k1.getTag() == null) {
                        if (photoViewer2.q8) {
                            f5c f5cVar = photoViewer2.n1;
                            if (f5cVar == null) {
                                sj8 sj8Var = photoViewer2.f0;
                                f5cVar = new f5c(activity);
                                f5cVar.d = new wub(f5cVar, (byte) 7);
                                f5cVar.setBackgroundDrawable(svb.b0(ul.M(3.0f), -871296751));
                                f5cVar.setTextColor(-1);
                                f5cVar.setTextSize(1, 14.0f);
                                f5cVar.setPadding(ul.M(8.0f), ul.M(7.0f), ul.M(8.0f), ul.M(7.0f));
                                f5cVar.setGravity(16);
                                sj8Var.addView(f5cVar, n0f.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                                f5cVar.setVisibility(8);
                                photoViewer2.n1 = f5cVar;
                            }
                            f5cVar.setText(fg6.M0(2131743180, "VideoQualityIsTooLow"));
                            f5c f5cVar2 = photoViewer2.n1;
                            fmc fmcVar = photoViewer2.k1;
                            wub wubVar = f5cVar2.d;
                            if (fmcVar != null) {
                                f5cVar2.a = fmcVar;
                                f5cVar2.a();
                                f5cVar2.c = true;
                                ul.r(wubVar);
                                ul.f3(wubVar, 2000L);
                                ViewPropertyAnimator viewPropertyAnimator = f5cVar2.b;
                                if (viewPropertyAnimator != null) {
                                    viewPropertyAnimator.setListener(null);
                                    f5cVar2.b.cancel();
                                    f5cVar2.b = null;
                                }
                                if (f5cVar2.getVisibility() != 0) {
                                    f5cVar2.setAlpha(0.0f);
                                    f5cVar2.setVisibility(0);
                                    ViewPropertyAnimator listener = f5cVar2.animate().setDuration(300L).alpha(1.0f).setListener(null);
                                    f5cVar2.b = listener;
                                    listener.start();
                                    break;
                                }
                            }
                        }
                    } else {
                        photoViewer2.h2(true);
                        photoViewer2.x1(1);
                        break;
                    }
                }
                break;
            case 24:
                t82.u0((gw1) this.c, 41026, new cn7((rn8) this.b, b2), null);
                break;
            case 25:
                ((sy5) this.b).N((sy5) this.c);
                break;
            case 26:
                a(view);
                break;
            case 27:
                wu8 wu8Var = (wu8) this.b;
                d99 d99Var = (d99) this.c;
                boolean z10 = wu8Var.w;
                wu8Var.w = !z10;
                if (z10) {
                    d99Var.I(69);
                    d99Var.L(99);
                } else {
                    d99Var.I(36);
                    d99Var.L(69);
                }
                d99Var.start();
                break;
            case 28:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.c;
                RectF rectF = ProfileActivity.s7;
                z31.e();
                q11.u(profileActivity.getParentActivity(), tL_collectibleInfo.url);
                break;
            default:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF2 = ProfileActivity.s7;
                long j = profileActivity2.e1;
                long j2 = profileActivity2.E1;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = chat.default_banned_rights;
                TLRPC.ChannelParticipant channelParticipant = profileActivity2.H2;
                lf2 lf2Var = new lf2(j, j2, null, tL_chatBannedRights, channelParticipant != null ? channelParticipant.banned_rights : null, "", 1, true, false, null);
                lf2Var.Y0 = new fx8(profileActivity2, chat, lf2Var);
                profileActivity2.presentFragment(lf2Var);
                break;
        }
    }

    public /* synthetic */ hy5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
