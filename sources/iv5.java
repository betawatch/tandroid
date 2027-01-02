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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class iv5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ iv5(PhotoViewer photoViewer, uv5 uv5Var) {
        this.a = (byte) 23;
        this.c = photoViewer;
        this.b = uv5Var;
    }

    private final void a(View view) {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.c;
        privacySettingsActivity.getClass();
        alertDialog$Builder.a.M0.run();
        Integer num = (Integer) view.getTag();
        byte b = 4;
        int i = num.intValue() == 0 ? 30 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? jq7.L2 : num.intValue() == 3 ? 365 : num.intValue() == 4 ? 548 : num.intValue() == 5 ? 730 : 0;
        bf bfVar = new bf(3, null, privacySettingsActivity.getParentActivity());
        bfVar.m0 = false;
        bfVar.show();
        myd mydVar = new myd();
        zeb zebVar = new zeb();
        mydVar.ttl = zebVar;
        zebVar.days = i;
        privacySettingsActivity.getConnectionsManager().sendRequest(mydVar, new k58(privacySettingsActivity, bfVar, mydVar, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [int] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v16, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r3v21, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r6v11, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        char c;
        String a0;
        int i;
        dhd dhdVar;
        int i2;
        int i3;
        Integer num;
        b98 b98Var;
        byte b = 6;
        byte b2 = 16;
        byte b3 = 24;
        byte b4 = 3;
        byte b5 = 2;
        boolean z = false;
        boolean z2 = true;
        boolean z3 = true;
        boolean z4 = true;
        boolean z5 = true;
        boolean z6 = true;
        switch (this.a) {
            case 0:
                uv5 uv5Var = (uv5) this.b;
                ((mh3) this.c).run();
                if (uv5Var.Q) {
                    uv5Var.v();
                    break;
                }
                break;
            case 1:
                uv5 uv5Var2 = (uv5) this.b;
                vd6 vd6Var = (vd6) this.c;
                uv5Var2.v();
                vd6Var.run();
                break;
            case 2:
                mx5 mx5Var = (mx5) this.b;
                lx5 lx5Var = (lx5) this.c;
                r2c n1 = rd7.w1(mx5Var.a).n1(n57.G1(mx5Var.v1));
                if (mx5Var.u1 != 2) {
                    mx5Var.x1 = n1;
                } else if (mx5Var.v1 != mx5Var.w1) {
                    lx5Var.a(n1, mx5Var.r1.size() > 1, false, false);
                }
                mx5Var.dismiss();
                break;
            case 3:
                yy5 yy5Var = (yy5) this.b;
                e eVar = (e) this.c;
                yy5Var.U.dismiss();
                if (yy5Var.j0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i4 = yy5Var.g0;
                    if (i4 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i4 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    dk3 dk3Var = new dk3(bundle);
                    dk3Var.H2 = new ju3(yy5Var, dk3Var, (byte) 13);
                    eVar.presentFragment(dk3Var);
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, yy5Var.g0);
                    e71 e71Var = new e71(bundle2);
                    e71Var.d = yy5Var.j0;
                    e71Var.e0();
                    eVar.presentFragment(e71Var);
                    break;
                }
            case 4:
                jd6[] jd6VarArr = (jd6[]) this.b;
                m06[] m06VarArr = (m06[]) this.c;
                String str = LaunchActivity.I1;
                Integer num2 = (Integer) view.getTag();
                jd6VarArr[0] = ((m06) view).getCurrentLocale();
                int i5 = 0;
                while (i5 < 2) {
                    m06VarArr[i5].a.a(i5 == num2.intValue(), true);
                    i5++;
                }
                break;
            case 5:
                u56 u56Var = (u56) this.b;
                Context context = (Context) this.c;
                e eVar2 = u56Var.E2;
                int i6 = u56Var.b2;
                if (i6 != 11 && i6 != 34) {
                    byte b6 = 25;
                    if (i6 != 19 && i6 != 32 && !u56Var.f1()) {
                        if (i6 != 18 && i6 != 20 && i6 != 24 && i6 != 25 && i6 != 26 && i6 != 29 && i6 != 22 && i6 != 23 && i6 != 21 && i6 != 27 && i6 != 28 && i6 != 30 && i6 != 35) {
                            if (!yhf.h(u56Var.a).p() && !rd7.w1(u56Var.a).R3() && !u56Var.H2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, u56.h1(i6)));
                                    u56Var.dismiss();
                                    break;
                                }
                            } else {
                                u56Var.dismiss();
                                break;
                            }
                        } else {
                            pm.g(u56Var.X0());
                            u56Var.dismiss();
                            break;
                        }
                    } else {
                        ph1 ph1Var = u56Var.W1;
                        if (ph1Var.b) {
                            if (!yhf.h(u56Var.a).p() || !cp0.k()) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, u56Var.K0, context);
                                alertDialog$Builder.a.V = md6.M0(2131746565, null);
                                alertDialog$Builder.a.X = pm.X2(md6.M0(u56Var.e1() ? 2131746563 : 2131746564, null));
                                alertDialog$Builder.j(md6.M0(2131752075, null), new i56(u56Var, (byte) 0));
                                alertDialog$Builder.g(md6.M0(2131752532, null), new g65(b3));
                                alertDialog$Builder.o();
                                break;
                            } else {
                                q3h.i(u56Var.U1, u56Var);
                                break;
                            }
                        } else if (ph1Var.a) {
                            if (ph1Var.c == 0) {
                                if (!ph1Var.e || !cp0.k()) {
                                    u56Var.V0();
                                    break;
                                } else {
                                    u56Var.Z1 = true;
                                    u56Var.r2.h0 = false;
                                    e eVar3 = u56Var.q1;
                                    ph1 ph1Var2 = u56Var.W1;
                                    j69 j69Var = new j69(eVar3, ph1Var2.h, ph1Var2.k);
                                    j69Var.show();
                                    j69Var.J0 = new n1(u56Var, b6);
                                    break;
                                }
                            } else {
                                ?? frameLayout = new FrameLayout(u56Var.getContext());
                                vf0 vf0Var = new vf0(u56Var.getContext());
                                vf0Var.setRoundRadius(pm.M(30.0f));
                                frameLayout.addView(vf0Var, f2i.c(60.0f, 60));
                                frameLayout.setClipChildren(false);
                                Paint paint = new Paint(1);
                                paint.setColor(eve.v0(null, eve.b5, false));
                                frameLayout.addView(new l56(u56Var.getContext(), paint, u56Var.getContext().getDrawable(R.drawable.filled_limit_boost)), f2i.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                                ImageView imageView = new ImageView(u56Var.getContext());
                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                fwe.s(imageView, eve.g6, null, PorterDuff.Mode.SRC_ATOP);
                                frameLayout.addView(imageView, f2i.e(24, 24, 17));
                                vf0 vf0Var2 = new vf0(u56Var.getContext());
                                vf0Var2.setRoundRadius(pm.M(30.0f));
                                frameLayout.addView(vf0Var2, f2i.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                                ?? frameLayout2 = new FrameLayout(u56Var.getContext());
                                frameLayout2.addView(frameLayout, f2i.e(-2, 60, 1));
                                frameLayout2.setClipChildren(false);
                                TextView textView = new TextView(context);
                                textView.setLetterSpacing(0.025f);
                                fwe.X(textView, eve.d5, null);
                                textView.setTextSize(1, 16.0f);
                                frameLayout2.addView(textView, f2i.t(-1, -2, 0, 24, 80, 24, 0));
                                md0 md0Var = new md0((ave) null);
                                jlb O0 = rd7.w1(u56Var.a).O0(Long.valueOf(-u56Var.W1.c));
                                md0Var.o(O0);
                                vf0Var.h(O0, md0Var);
                                md0 md0Var2 = new md0((ave) null);
                                jlb O02 = rd7.w1(u56Var.a).O0(Long.valueOf(-u56Var.U1));
                                md0Var2.o(O02);
                                vf0Var2.h(O02, md0Var2);
                                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                                alertDialog$Builder2.n(frameLayout2);
                                s98.p("ReplaceBoostChannelDescription", null, 2131745799, new Object[]{O0.title, O02.title}, textView);
                                alertDialog$Builder2.j(md6.M0(2131745801, null), new i56(u56Var, z2 ? 1 : 0));
                                alertDialog$Builder2.g(md6.M0(2131752532, null), new g65(b6));
                                alertDialog$Builder2.o();
                                break;
                            }
                        } else {
                            int i7 = ph1Var.f;
                            if (i7 != 0) {
                                q3h.g(i7);
                                break;
                            }
                        }
                    }
                }
                break;
            case 6:
                sk.x((Context) this.c, md6.M0(2131750800, null), md6.M0(2131745033, null), -1L, new v66((f76) this.b, (byte) 0));
                break;
            case 7:
                f76 f76Var = (f76) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (f76Var.e == null) {
                    c76 c76Var = f76Var.f;
                    if (c76Var.e.h) {
                        int i8 = -f76Var.Q;
                        f76Var.Q = i8;
                        pm.F3(i8, c76Var, null);
                        break;
                    } else {
                        ase aseVar = (ase) view;
                        Switch r3 = aseVar.e;
                        aseVar.setChecked(!r3.h);
                        f76Var.r.setVisibility(r3.h ? 0 : 8);
                        pm.r(runnableArr[0]);
                        boolean z7 = r3.h;
                        c76 c76Var2 = f76Var.f;
                        if (z7) {
                            c76Var2.setChecked(false);
                            f76Var.f.setCheckBoxIcon(R.drawable.permission_locked);
                            f76Var.h.setText(md6.M0(2131754154, null));
                            y66 y66Var = new y66(f76Var, z3 ? 1 : 0);
                            runnableArr[0] = y66Var;
                            pm.i3(y66Var, 60L);
                            break;
                        } else {
                            c76Var2.setCheckBoxIcon(0);
                            f76Var.h.setText(md6.M0(2131754155, null));
                            y66 y66Var2 = new y66(f76Var, b5);
                            runnableArr[0] = y66Var2;
                            pm.h3(y66Var2);
                            break;
                        }
                    }
                }
                break;
            case 8:
                qe6 qe6Var = (qe6) this.b;
                qe6Var.J0((le6) this.c);
                ke6 ke6Var = qe6Var.S0;
                if (ke6Var != null) {
                    ke6Var.dismiss();
                    break;
                }
                break;
            case 9:
                zg6 zg6Var = (zg6) this.b;
                Context context2 = (Context) this.c;
                String string = zg6Var.H.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ute uteVar = new ute();
                    uteVar.a |= 256;
                    uteVar.b = indexOf;
                    int i9 = lastIndexOf + 1;
                    uteVar.c = i9;
                    spannableStringBuilder.setSpan(new vte(uteVar, 0), indexOf, i9, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.V = md6.M0(2131748334, null);
                SpannableStringBuilder X2 = pm.X2(md6.M0(2131748338, null));
                int i10 = zg6Var.K;
                int i11 = i10 / 86400;
                int i12 = i10 % 86400;
                int i13 = i12 / 3600;
                int i14 = (i12 % 3600) / 60;
                if (i11 == 0 && i13 == 0) {
                    i14 = Math.max(1, i14);
                }
                if (i11 == 0 || i13 == 0) {
                    c = 0;
                    a0 = (i13 == 0 || i14 == 0) ? i11 != 0 ? md6.a0(null, null, 2131748340, md6.G(i11, "Days", new Object[0])) : i13 != 0 ? md6.a0(null, null, 2131748340, md6.G(i11, "Hours", new Object[0])) : md6.a0(null, null, 2131748340, md6.G(i14, "Minutes", new Object[0])) : md6.a0(null, null, 2131748341, md6.G(i13, "Hours", new Object[0]), md6.G(i14, "Minutes", new Object[0]));
                } else {
                    c = 0;
                    a0 = md6.a0(null, null, 2131748341, md6.G(i11, "Days", new Object[0]), md6.G(i13, "Hours", new Object[0]));
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.X = pm.n0(X2, charSequenceArr);
                alertDialog$Builder3.j(md6.M0(2131748342, null), new l36(zg6Var, b5));
                alertDialog$Builder3.g(md6.M0(2131752532, null), null);
                alertDialog$Builder3.o();
                break;
            case 10:
                ih6 ih6Var = (ih6) this.b;
                Context context3 = (Context) this.c;
                pj6 pj6Var = ih6Var.H;
                if (pj6Var.Z.getTag() == null) {
                    if (ih6Var.n.has_recovery) {
                        pj6Var.R1(0, true);
                        jwd jwdVar = new jwd((byte) 17);
                        i = ((e) pj6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(jwdVar, new fh6(ih6Var, z4 ? 1 : 0), 10);
                        break;
                    } else {
                        pm.x1(ih6Var.a);
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                        alertDialog$Builder4.a.V = md6.M0(2131745599, null);
                        alertDialog$Builder4.a.X = md6.M0(2131745601, null);
                        alertDialog$Builder4.j(md6.M0(2131751964, null), null);
                        alertDialog$Builder4.g(md6.M0(2131745645, null), new l36(ih6Var, b4));
                        alertDialog$Builder4.o();
                        break;
                    }
                }
                break;
            case 11:
                ui6 ui6Var = (ui6) this.b;
                Context context4 = (Context) this.c;
                pj6 pj6Var2 = ui6Var.y0;
                if (pj6Var2.J == 4) {
                    if (!ui6Var.j0) {
                        eja.l0(pj6Var2, new ud((byte) 10), true);
                        break;
                    }
                } else {
                    Bundle bundle3 = ui6Var.u0;
                    if (bundle3 != null && (dhdVar = ui6Var.v0) != null) {
                        pj6Var2.F1(bundle3, dhdVar, true);
                        break;
                    } else if (!ui6Var.j0) {
                        si6 si6Var = ui6Var.w;
                        if ((si6Var == null || si6Var.getVisibility() == 8) && !ui6Var.o0) {
                            if (ui6Var.m0 == 0) {
                                w0e w0eVar = new w0e();
                                w0eVar.phone_number = ui6Var.d;
                                w0eVar.phone_code_hash = ui6Var.c;
                                w0eVar.mnc = "";
                                try {
                                    String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                    if (!TextUtils.isEmpty(networkOperator)) {
                                        networkOperator.substring(0, 3);
                                        w0eVar.mnc = networkOperator.substring(3);
                                    }
                                } catch (Exception e) {
                                    xc4.g(e, true);
                                }
                                ui6Var.y0.getConnectionsManager().sendRequest(w0eVar, null, 8);
                                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                                alertDialog$Builder5.a.V = md6.M0(2131745599, null);
                                alertDialog$Builder5.a.X = pm.X2(md6.a0(null, null, 2131751368, ui6Var.b));
                                alertDialog$Builder5.h(md6.M0(2131751369, null), new fi6(ui6Var, context4, z6 ? 1 : 0));
                                alertDialog$Builder5.j(md6.M0(2131751964, null), null);
                                alertDialog$Builder5.g(md6.M0(2131751371, null), new ji6(ui6Var, z5 ? 1 : 0));
                                alertDialog$Builder5.o();
                                break;
                            } else if (ui6Var.y0.Z.getTag() == null) {
                                ui6Var.v();
                                break;
                            }
                        }
                    }
                }
                break;
            case 12:
                oj6 oj6Var = (oj6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = oj6Var.U;
                if (toast != null) {
                    toast.cancel();
                    oj6Var.U = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i15 = oj6Var.S;
                if (i15 <= 0 || currentTimeMillis - oj6Var.T <= 1500) {
                    i2 = 0;
                    i3 = i15;
                } else {
                    i2 = 0;
                    oj6Var.S = 0;
                    i3 = 0;
                }
                int i16 = i3 + 1;
                oj6Var.S = i16;
                oj6Var.T = currentTimeMillis;
                if (i16 >= 5) {
                    oj6Var.S = i2;
                    oj6Var.T = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(oj6Var.getContext());
                    alertDialog$Builder6.a.V = md6.M0(2131745009, null);
                    alertDialog$Builder6.e(new String[]{md6.M0(i21.a ? 2131751562 : 2131751554, null), md6.M0(2131751536, null)}, new m40(oj6Var, b5));
                    alertDialog$Builder6.o();
                    break;
                } else if (i16 > 1) {
                    Toast makeText = Toast.makeText(context5, md6.G(5 - i16, "DebugMenuLoginToast", new Object[0]), 0);
                    oj6Var.U = makeText;
                    makeText.show();
                    break;
                }
                break;
            case 13:
                st stVar = (st) this.b;
                n57 n57Var = (n57) this.c;
                o77 o77Var = (o77) stVar.e;
                if (!o77Var.j0(n57Var)) {
                    o77Var.getOrCreateStoryViewer().J(o77Var.getParentActivity(), n57Var.l, w3b.a(o77Var.f));
                    break;
                }
                break;
            case 14:
                eo7 eo7Var = (eo7) this.b;
                Runnable runnable = (Runnable) this.c;
                eo7Var.finishPreviewFragment();
                runnable.run();
                break;
            case 15:
                vv7 vv7Var = (vv7) this.b;
                k01 k01Var = (k01) this.c;
                if (!vv7Var.f2) {
                    k01Var.run();
                    break;
                }
                break;
            case 16:
                bx7 bx7Var = (bx7) this.b;
                xjf xjfVar = (xjf) this.c;
                e61 e61Var = bx7Var.p1;
                if (e61Var.h0 && !e61Var.U) {
                    pm.x1(bx7Var.m1);
                    xjfVar.a(Long.valueOf(bx7Var.r1));
                    break;
                }
                break;
            case 17:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                passcodeActivity.h.setInputType((atomicBoolean.get() ? jq7.Z1 : 128) | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                fwe.s(passcodeActivity.s, atomicBoolean.get() ? eve.f6 : eve.B6, null, PorterDuff.Mode.SRC_ATOP);
                break;
            case 18:
                ((m) this.b).w0(view, (String) this.c);
                break;
            case 19:
                f98 f98Var = (f98) this.b;
                ny0 ny0Var = (ny0) this.c;
                ((n9b) f98Var.u1).h(new gn8(f98Var.n0.f, 14, false));
                ny0Var.dismiss();
                break;
            case 20:
                f98 f98Var2 = (f98) this.b;
                k4b k4bVar = (k4b) this.c;
                v9b v9bVar = f98Var2.n0;
                if (k4bVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    long longValue = k4bVar.b.longValue();
                    Long l = k4bVar.b;
                    if (longValue >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (!k4bVar.e || (num = k4bVar.d) == null) {
                        v9bVar.L(new ProfileActivity(bundle4, null));
                        break;
                    } else {
                        bundle4.putInt("message_id", num.intValue());
                        v9bVar.L(new ku1(bundle4));
                        break;
                    }
                } else {
                    w31 Q = new d41(f98Var2.G0, f98Var2.f0).Q(R.raw.error, 36, md6.M0(2131744043, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 21:
                a98 a98Var = (a98) this.b;
                m5b m5bVar = (m5b) this.c;
                f98 f98Var3 = a98Var.x;
                wy3 alert = m5bVar.getAlert();
                if (alert != null && (b98Var = f98Var3.u1) != null) {
                    ((n9b) b98Var).h(alert);
                    f98Var3.X0.a();
                    break;
                }
                break;
            case 22:
                ea8 ea8Var = (ea8) this.b;
                ave aveVar = (ave) this.c;
                ArrayList arrayList = ea8Var.E1;
                ArrayList arrayList2 = ea8Var.F1;
                e eVar4 = ea8Var.r1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = ea8Var.G1;
                if (ea8Var.C1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(ea8Var.getContext());
                    alertDialog$Builder7.a.V = md6.M0(2131754437, null);
                    alertDialog$Builder7.g(md6.M0(2131752532, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{md6.M0(2131751640, null), md6.M0(2131754368, null)}, new bl0(ea8Var, b5));
                    alertDialog$Builder7.o();
                    break;
                } else {
                    StringBuilder sb = !tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", wu2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                    int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                    if (lastIndexOf2 >= 0) {
                        tL_userContact_old2.phone = null;
                        int size = arrayList2.size() - 1;
                        while (size >= 0) {
                            om omVar = (om) arrayList2.get(size);
                            boolean z8 = omVar.d;
                            ?? r15 = omVar.a;
                            if (z8) {
                                if (tL_userContact_old2.phone == null) {
                                    tL_userContact_old2.phone = omVar.c(z);
                                }
                                for (?? r13 = z; r13 < r15.size(); r13++) {
                                    sb.insert(lastIndexOf2, ((String) r15.get(r13)) + "\n");
                                }
                            }
                            size--;
                            z = false;
                        }
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            om omVar2 = (om) arrayList.get(size2);
                            boolean z9 = omVar2.d;
                            ArrayList arrayList3 = omVar2.a;
                            if (z9) {
                                for (int size3 = arrayList3.size() - 1; size3 >= 0; size3 += -1) {
                                    sb.insert(lastIndexOf2, ((String) arrayList3.get(size3)) + "\n");
                                }
                            }
                        }
                        tL_userContact_old2.restriction_reason.clear();
                        nrc nrcVar = new nrc();
                        nrcVar.text = sb.toString();
                        nrcVar.reason = "";
                        nrcVar.platform = "";
                        tL_userContact_old2.restriction_reason.add(nrcVar);
                    }
                    boolean z10 = eVar4 instanceof ku1;
                    if (z10) {
                        ku1 ku1Var = (ku1) eVar4;
                        if (ku1Var.f8()) {
                            sk.I(ea8Var.getContext(), ku1Var.a(), new z98(ea8Var), aveVar);
                            break;
                        }
                    }
                    sk.X(ea8Var.a, z10 ? ((ku1) eVar4).a() : 0L, 1, new w57(ea8Var, (byte) 15));
                    break;
                }
            case 23:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                uv5 uv5Var3 = (uv5) this.b;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (photoViewer.V4 != null) {
                    uv5Var3.v();
                    e eVar5 = photoViewer.o4;
                    if (eVar5 instanceof ku1) {
                        ((ku1) eVar5).ja(photoViewer.V4, false, true);
                    }
                    i4h.t(photoViewer.I, Uri.parse(photoViewer.V4.T0), true, false, false, null, null, false, rd7.w1(photoViewer.X).r4.S2.f, false, false);
                    break;
                }
                break;
            case 24:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                Activity activity = (Activity) this.c;
                Drawable[] drawableArr2 = PhotoViewer.m9;
                if (!photoViewer2.L0() && !photoViewer2.r) {
                    int i17 = photoViewer2.R4;
                    if (i17 >= 0 && i17 < photoViewer2.j7.size()) {
                        Object obj = photoViewer2.j7.get(photoViewer2.R4);
                        if (obj instanceof vp6) {
                            vp6 vp6Var = (vp6) obj;
                            if (!vp6Var.b || vp6Var.d()) {
                                vp6Var.z = Boolean.valueOf(!vp6Var.c());
                                photoViewer2.n1.setPhotoState(vp6Var.c());
                                boolean c2 = vp6Var.c();
                                yh5 yh5Var = photoViewer2.o1;
                                if (yh5Var != null) {
                                    yh5Var.f(true);
                                    photoViewer2.o1 = null;
                                }
                                if (photoViewer2.I != null) {
                                    photoViewer2.o1 = new yh5(photoViewer2.I, 3);
                                    SpannableStringBuilder append = new SpannableStringBuilder("x ").append((CharSequence) md6.M0(c2 ? 2131746792 : 2131746791, null));
                                    append.setSpan(new jm2(c2 ? R.drawable.menu_quality_hd_filled : R.drawable.menu_quality_sd_filled, 0), 0, 1, 33);
                                    photoViewer2.o1.v(append);
                                    photoViewer2.i0.addView(photoViewer2.o1, f2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                                    photoViewer2.o1.setTranslationY(photoViewer2.T0.getTranslationY());
                                    photoViewer2.o1.q(0.0f, (photoViewer2.n1.getWidth() / 2.0f) + photoViewer2.n1.getX() + photoViewer2.L0.getX());
                                    yh5 yh5Var2 = photoViewer2.o1;
                                    yh5Var2.u0 = new qi(yh5Var2, b);
                                    yh5Var2.d = 3500L;
                                    yh5Var2.y();
                                }
                                yda.d1 = vp6Var.c();
                                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", yda.d1).apply();
                                break;
                            }
                        }
                    }
                    if (photoViewer2.n1.getTag() == null) {
                        if (photoViewer2.y8) {
                            o4f o4fVar = photoViewer2.q1;
                            if (o4fVar == null) {
                                mf8 mf8Var = photoViewer2.i0;
                                o4fVar = new o4f(activity);
                                o4fVar.d = new x7b(o4fVar, b3);
                                o4fVar.setBackgroundDrawable(eve.Z(pm.M(3.0f), -871296751));
                                o4fVar.setTextColor(-1);
                                o4fVar.setTextSize(1, 14.0f);
                                o4fVar.setPadding(pm.M(8.0f), pm.M(7.0f), pm.M(8.0f), pm.M(7.0f));
                                o4fVar.setGravity(16);
                                mf8Var.addView(o4fVar, f2i.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                                o4fVar.setVisibility(8);
                                photoViewer2.q1 = o4fVar;
                            }
                            o4fVar.setText(md6.M0(2131742933, "VideoQualityIsTooLow"));
                            o4f o4fVar2 = photoViewer2.q1;
                            vlf vlfVar = photoViewer2.n1;
                            x7b x7bVar = o4fVar2.d;
                            if (vlfVar != null) {
                                o4fVar2.a = vlfVar;
                                o4fVar2.a();
                                o4fVar2.c = true;
                                pm.r(x7bVar);
                                pm.i3(x7bVar, 2000L);
                                ViewPropertyAnimator viewPropertyAnimator = o4fVar2.b;
                                if (viewPropertyAnimator != null) {
                                    viewPropertyAnimator.setListener(null);
                                    o4fVar2.b.cancel();
                                    o4fVar2.b = null;
                                }
                                if (o4fVar2.getVisibility() != 0) {
                                    o4fVar2.setAlpha(0.0f);
                                    o4fVar2.setVisibility(0);
                                    ViewPropertyAnimator listener = o4fVar2.animate().setDuration(300L).alpha(1.0f).setListener(null);
                                    o4fVar2.b = listener;
                                    listener.start();
                                    break;
                                }
                            }
                        }
                    } else {
                        photoViewer2.i2(true);
                        photoViewer2.y1(1);
                        break;
                    }
                }
                break;
            case 25:
                s62.v0((ku1) this.c, 41026, new w57((nj8) this.b, b2), null);
                break;
            case 26:
                ((uv5) this.b).N((uv5) this.c);
                break;
            case 27:
                a(view);
                break;
            case 28:
                zp8 zp8Var = (zp8) this.b;
                n39 n39Var = (n39) this.c;
                boolean z11 = zp8Var.w;
                zp8Var.w = !z11;
                if (z11) {
                    n39Var.I(69);
                    n39Var.L(99);
                } else {
                    n39Var.I(36);
                    n39Var.L(69);
                }
                n39Var.start();
                break;
            default:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                kjd kjdVar = (kjd) this.c;
                RectF rectF = ProfileActivity.o7;
                w31.e();
                i4h.u(profileActivity.getParentActivity(), kjdVar.url);
                break;
        }
    }

    public /* synthetic */ iv5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
