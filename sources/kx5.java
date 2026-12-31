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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kx5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kx5(PhotoViewer photoViewer, wx5 wx5Var) {
        this.a = (byte) 23;
        this.c = photoViewer;
        this.b = wx5Var;
    }

    private final void a(View view) {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.c;
        privacySettingsActivity.getClass();
        alertDialog$Builder.a.M0.run();
        Integer num = (Integer) view.getTag();
        byte b = 4;
        int i = num.intValue() == 0 ? 30 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? ws7.L2 : num.intValue() == 3 ? 365 : num.intValue() == 4 ? 548 : num.intValue() == 5 ? 730 : 0;
        bf bfVar = new bf(3, null, privacySettingsActivity.getParentActivity());
        bfVar.m0 = false;
        bfVar.show();
        hyd hydVar = new hyd();
        hkb hkbVar = new hkb();
        hydVar.ttl = hkbVar;
        hkbVar.days = i;
        privacySettingsActivity.getConnectionsManager().sendRequest(hydVar, new z78(privacySettingsActivity, bfVar, hydVar, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15, types: [int] */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v16, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r3v25, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r5v12, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        char c;
        String a0;
        int i;
        ahd ahdVar;
        int i2;
        int i3;
        Integer num;
        tb8 tb8Var;
        byte b = 6;
        byte b2 = 16;
        byte b3 = 25;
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
                wx5 wx5Var = (wx5) this.b;
                ((pi3) this.c).run();
                if (wx5Var.Q) {
                    wx5Var.v();
                    break;
                }
                break;
            case 1:
                wx5 wx5Var2 = (wx5) this.b;
                ag6 ag6Var = (ag6) this.c;
                wx5Var2.v();
                ag6Var.run();
                break;
            case 2:
                oz5 oz5Var = (oz5) this.b;
                nz5 nz5Var = (nz5) this.c;
                h4c n1 = gg7.w1(oz5Var.a).n1(z77.G1(oz5Var.v1));
                if (oz5Var.u1 != 2) {
                    oz5Var.x1 = n1;
                } else if (oz5Var.v1 != oz5Var.w1) {
                    nz5Var.a(n1, oz5Var.r1.size() > 1, false, false);
                }
                oz5Var.dismiss();
                break;
            case 3:
                a16 a16Var = (a16) this.b;
                e eVar = (e) this.c;
                a16Var.U.dismiss();
                if (a16Var.j0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i4 = a16Var.g0;
                    if (i4 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i4 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    jl3 jl3Var = new jl3(bundle);
                    jl3Var.H2 = new sv3(a16Var, jl3Var, (byte) 13);
                    eVar.presentFragment(jl3Var);
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, a16Var.g0);
                    k71 k71Var = new k71(bundle2);
                    k71Var.d = a16Var.j0;
                    k71Var.e0();
                    eVar.presentFragment(k71Var);
                    break;
                }
            case 4:
                of6[] of6VarArr = (of6[]) this.b;
                p26[] p26VarArr = (p26[]) this.c;
                String str = LaunchActivity.I1;
                Integer num2 = (Integer) view.getTag();
                of6VarArr[0] = ((p26) view).getCurrentLocale();
                int i5 = 0;
                while (i5 < 2) {
                    p26VarArr[i5].a.a(i5 == num2.intValue(), true);
                    i5++;
                }
                break;
            case 5:
                z76 z76Var = (z76) this.b;
                Context context = (Context) this.c;
                e eVar2 = z76Var.E2;
                int i6 = z76Var.b2;
                if (i6 != 11 && i6 != 34) {
                    byte b6 = 24;
                    if (i6 != 19 && i6 != 32 && !z76Var.f1()) {
                        if (i6 != 18 && i6 != 20 && i6 != 24 && i6 != 25 && i6 != 26 && i6 != 29 && i6 != 22 && i6 != 23 && i6 != 21 && i6 != 27 && i6 != 28 && i6 != 30 && i6 != 35) {
                            if (!zhf.h(z76Var.a).p() && !gg7.w1(z76Var.a).R3() && !z76Var.H2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, z76.h1(i6)));
                                    z76Var.dismiss();
                                    break;
                                }
                            } else {
                                z76Var.dismiss();
                                break;
                            }
                        } else {
                            pm.g(z76Var.X0());
                            z76Var.dismiss();
                            break;
                        }
                    } else {
                        vh1 vh1Var = z76Var.W1;
                        if (vh1Var.b) {
                            if (!zhf.h(z76Var.a).p() || !fp0.k()) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z76Var.K0, context);
                                alertDialog$Builder.a.V = rf6.M0(2131746565, null);
                                alertDialog$Builder.a.X = pm.X2(rf6.M0(z76Var.e1() ? 2131746563 : 2131746564, null));
                                alertDialog$Builder.j(rf6.M0(2131752075, null), new n76(z76Var, (byte) 0));
                                alertDialog$Builder.g(rf6.M0(2131752532, null), new c85(b6));
                                alertDialog$Builder.o();
                                break;
                            } else {
                                x3h.i(z76Var.U1, z76Var);
                                break;
                            }
                        } else if (vh1Var.a) {
                            if (vh1Var.c == 0) {
                                if (!vh1Var.e || !fp0.k()) {
                                    z76Var.V0();
                                    break;
                                } else {
                                    z76Var.Z1 = true;
                                    z76Var.r2.h0 = false;
                                    e eVar3 = z76Var.q1;
                                    vh1 vh1Var2 = z76Var.W1;
                                    z99 z99Var = new z99(eVar3, vh1Var2.h, vh1Var2.k);
                                    z99Var.show();
                                    z99Var.J0 = new n1(z76Var, b3);
                                    break;
                                }
                            } else {
                                ?? frameLayout = new FrameLayout(z76Var.getContext());
                                wf0 wf0Var = new wf0(z76Var.getContext());
                                wf0Var.setRoundRadius(pm.M(30.0f));
                                frameLayout.addView(wf0Var, g2i.c(60.0f, 60));
                                frameLayout.setClipChildren(false);
                                Paint paint = new Paint(1);
                                paint.setColor(ave.v0(null, ave.b5, false));
                                frameLayout.addView(new q76(z76Var.getContext(), paint, z76Var.getContext().getDrawable(R.drawable.filled_limit_boost)), g2i.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                                ImageView imageView = new ImageView(z76Var.getContext());
                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                bwe.s(imageView, ave.g6, null, PorterDuff.Mode.SRC_ATOP);
                                frameLayout.addView(imageView, g2i.e(24, 24, 17));
                                wf0 wf0Var2 = new wf0(z76Var.getContext());
                                wf0Var2.setRoundRadius(pm.M(30.0f));
                                frameLayout.addView(wf0Var2, g2i.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                                ?? frameLayout2 = new FrameLayout(z76Var.getContext());
                                frameLayout2.addView(frameLayout, g2i.e(-2, 60, 1));
                                frameLayout2.setClipChildren(false);
                                TextView textView = new TextView(context);
                                textView.setLetterSpacing(0.025f);
                                bwe.X(textView, ave.d5, null);
                                textView.setTextSize(1, 16.0f);
                                frameLayout2.addView(textView, g2i.t(-1, -2, 0, 24, 80, 24, 0));
                                nd0 nd0Var = new nd0((wue) null);
                                iqb O0 = gg7.w1(z76Var.a).O0(Long.valueOf(-z76Var.W1.c));
                                nd0Var.o(O0);
                                wf0Var.g(O0, nd0Var);
                                nd0 nd0Var2 = new nd0((wue) null);
                                iqb O02 = gg7.w1(z76Var.a).O0(Long.valueOf(-z76Var.U1));
                                nd0Var2.o(O02);
                                wf0Var2.g(O02, nd0Var2);
                                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                                alertDialog$Builder2.n(frameLayout2);
                                dd8.p("ReplaceBoostChannelDescription", null, 2131745799, new Object[]{O0.title, O02.title}, textView);
                                alertDialog$Builder2.j(rf6.M0(2131745801, null), new n76(z76Var, z2 ? 1 : 0));
                                alertDialog$Builder2.g(rf6.M0(2131752532, null), new c85(b3));
                                alertDialog$Builder2.o();
                                break;
                            }
                        } else {
                            int i7 = vh1Var.f;
                            if (i7 != 0) {
                                x3h.g(i7);
                                break;
                            }
                        }
                    }
                }
                break;
            case 6:
                sk.x((Context) this.c, rf6.M0(2131750800, null), rf6.M0(2131745033, null), -1L, new z86((i96) this.b, (byte) 0));
                break;
            case 7:
                i96 i96Var = (i96) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (i96Var.e == null) {
                    g96 g96Var = i96Var.f;
                    if (g96Var.e.h) {
                        int i8 = -i96Var.Q;
                        i96Var.Q = i8;
                        pm.F3(i8, g96Var, null);
                        break;
                    } else {
                        vre vreVar = (vre) view;
                        Switch r3 = vreVar.e;
                        vreVar.setChecked(!r3.h);
                        i96Var.r.setVisibility(r3.h ? 0 : 8);
                        pm.r(runnableArr[0]);
                        boolean z7 = r3.h;
                        g96 g96Var2 = i96Var.f;
                        if (z7) {
                            g96Var2.setChecked(false);
                            i96Var.f.setCheckBoxIcon(R.drawable.permission_locked);
                            i96Var.h.setText(rf6.M0(2131754154, null));
                            c96 c96Var = new c96(i96Var, z3 ? 1 : 0);
                            runnableArr[0] = c96Var;
                            pm.i3(c96Var, 60L);
                            break;
                        } else {
                            g96Var2.setCheckBoxIcon(0);
                            i96Var.h.setText(rf6.M0(2131754155, null));
                            c96 c96Var2 = new c96(i96Var, b5);
                            runnableArr[0] = c96Var2;
                            pm.h3(c96Var2);
                            break;
                        }
                    }
                }
                break;
            case 8:
                vg6 vg6Var = (vg6) this.b;
                vg6Var.J0((qg6) this.c);
                pg6 pg6Var = vg6Var.S0;
                if (pg6Var != null) {
                    pg6Var.dismiss();
                    break;
                }
                break;
            case 9:
                ej6 ej6Var = (ej6) this.b;
                Context context2 = (Context) this.c;
                String string = ej6Var.H.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    qte qteVar = new qte();
                    qteVar.a |= 256;
                    qteVar.b = indexOf;
                    int i9 = lastIndexOf + 1;
                    qteVar.c = i9;
                    spannableStringBuilder.setSpan(new rte(qteVar, 0), indexOf, i9, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.V = rf6.M0(2131748334, null);
                SpannableStringBuilder X2 = pm.X2(rf6.M0(2131748338, null));
                int i10 = ej6Var.K;
                int i11 = i10 / 86400;
                int i12 = i10 % 86400;
                int i13 = i12 / 3600;
                int i14 = (i12 % 3600) / 60;
                if (i11 == 0 && i13 == 0) {
                    i14 = Math.max(1, i14);
                }
                if (i11 == 0 || i13 == 0) {
                    c = 0;
                    a0 = (i13 == 0 || i14 == 0) ? i11 != 0 ? rf6.a0(null, null, 2131748340, rf6.G(i11, "Days", new Object[0])) : i13 != 0 ? rf6.a0(null, null, 2131748340, rf6.G(i11, "Hours", new Object[0])) : rf6.a0(null, null, 2131748340, rf6.G(i14, "Minutes", new Object[0])) : rf6.a0(null, null, 2131748341, rf6.G(i13, "Hours", new Object[0]), rf6.G(i14, "Minutes", new Object[0]));
                } else {
                    c = 0;
                    a0 = rf6.a0(null, null, 2131748341, rf6.G(i11, "Days", new Object[0]), rf6.G(i13, "Hours", new Object[0]));
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.X = pm.n0(X2, charSequenceArr);
                alertDialog$Builder3.j(rf6.M0(2131748342, null), new q56(ej6Var, b5));
                alertDialog$Builder3.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder3.o();
                break;
            case 10:
                nj6 nj6Var = (nj6) this.b;
                Context context3 = (Context) this.c;
                tl6 tl6Var = nj6Var.H;
                if (tl6Var.Z.getTag() == null) {
                    if (nj6Var.n.has_recovery) {
                        tl6Var.R1(0, true);
                        ewd ewdVar = new ewd((byte) 17);
                        i = ((e) tl6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(ewdVar, new kj6(nj6Var, z4 ? 1 : 0), 10);
                        break;
                    } else {
                        pm.x1(nj6Var.a);
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                        alertDialog$Builder4.a.V = rf6.M0(2131745599, null);
                        alertDialog$Builder4.a.X = rf6.M0(2131745601, null);
                        alertDialog$Builder4.j(rf6.M0(2131751964, null), null);
                        alertDialog$Builder4.g(rf6.M0(2131745645, null), new q56(nj6Var, b4));
                        alertDialog$Builder4.o();
                        break;
                    }
                }
                break;
            case 11:
                yk6 yk6Var = (yk6) this.b;
                Context context4 = (Context) this.c;
                tl6 tl6Var2 = yk6Var.y0;
                if (tl6Var2.J == 4) {
                    if (!yk6Var.j0) {
                        aoa.m0(tl6Var2, new ud((byte) 10), true);
                        break;
                    }
                } else {
                    Bundle bundle3 = yk6Var.u0;
                    if (bundle3 != null && (ahdVar = yk6Var.v0) != null) {
                        tl6Var2.F1(bundle3, ahdVar, true);
                        break;
                    } else if (!yk6Var.j0) {
                        wk6 wk6Var = yk6Var.w;
                        if ((wk6Var == null || wk6Var.getVisibility() == 8) && !yk6Var.o0) {
                            if (yk6Var.m0 == 0) {
                                r0e r0eVar = new r0e();
                                r0eVar.phone_number = yk6Var.d;
                                r0eVar.phone_code_hash = yk6Var.c;
                                r0eVar.mnc = "";
                                try {
                                    String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                    if (!TextUtils.isEmpty(networkOperator)) {
                                        networkOperator.substring(0, 3);
                                        r0eVar.mnc = networkOperator.substring(3);
                                    }
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                }
                                yk6Var.y0.getConnectionsManager().sendRequest(r0eVar, null, 8);
                                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                                alertDialog$Builder5.a.V = rf6.M0(2131745599, null);
                                alertDialog$Builder5.a.X = pm.X2(rf6.a0(null, null, 2131751368, yk6Var.b));
                                alertDialog$Builder5.h(rf6.M0(2131751369, null), new jk6(yk6Var, context4, z6 ? 1 : 0));
                                alertDialog$Builder5.j(rf6.M0(2131751964, null), null);
                                alertDialog$Builder5.g(rf6.M0(2131751371, null), new nk6(yk6Var, z5 ? 1 : 0));
                                alertDialog$Builder5.o();
                                break;
                            } else if (yk6Var.y0.Z.getTag() == null) {
                                yk6Var.v();
                                break;
                            }
                        }
                    }
                }
                break;
            case 12:
                sl6 sl6Var = (sl6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = sl6Var.U;
                if (toast != null) {
                    toast.cancel();
                    sl6Var.U = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i15 = sl6Var.S;
                if (i15 <= 0 || currentTimeMillis - sl6Var.T <= 1500) {
                    i2 = 0;
                    i3 = i15;
                } else {
                    i2 = 0;
                    sl6Var.S = 0;
                    i3 = 0;
                }
                int i16 = i3 + 1;
                sl6Var.S = i16;
                sl6Var.T = currentTimeMillis;
                if (i16 >= 5) {
                    sl6Var.S = i2;
                    sl6Var.T = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(sl6Var.getContext());
                    alertDialog$Builder6.a.V = rf6.M0(2131745009, null);
                    alertDialog$Builder6.e(new String[]{rf6.M0(n21.a ? 2131751562 : 2131751554, null), rf6.M0(2131751536, null)}, new n40(sl6Var, b5));
                    alertDialog$Builder6.o();
                    break;
                } else if (i16 > 1) {
                    Toast makeText = Toast.makeText(context5, rf6.G(5 - i16, "DebugMenuLoginToast", new Object[0]), 0);
                    sl6Var.U = makeText;
                    makeText.show();
                    break;
                }
                break;
            case 13:
                st stVar = (st) this.b;
                z77 z77Var = (z77) this.c;
                da7 da7Var = (da7) stVar.e;
                if (!da7Var.k0(z77Var)) {
                    da7Var.getOrCreateStoryViewer().J(da7Var.getParentActivity(), z77Var.l, b9b.a(da7Var.f));
                    break;
                }
                break;
            case 14:
                rq7 rq7Var = (rq7) this.b;
                Runnable runnable = (Runnable) this.c;
                rq7Var.finishPreviewFragment();
                runnable.run();
                break;
            case 15:
                ly7 ly7Var = (ly7) this.b;
                p01 p01Var = (p01) this.c;
                if (!ly7Var.f2) {
                    p01Var.run();
                    break;
                }
                break;
            case 16:
                rz7 rz7Var = (rz7) this.b;
                yjf yjfVar = (yjf) this.c;
                k61 k61Var = rz7Var.p1;
                if (k61Var.h0 && !k61Var.U) {
                    pm.x1(rz7Var.m1);
                    yjfVar.a(Long.valueOf(rz7Var.r1));
                    break;
                }
                break;
            case 17:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                passcodeActivity.h.setInputType((atomicBoolean.get() ? ws7.Z1 : 128) | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                bwe.s(passcodeActivity.s, atomicBoolean.get() ? ave.f6 : ave.B6, null, PorterDuff.Mode.SRC_ATOP);
                break;
            case 18:
                ((m) this.b).v0(view, (String) this.c);
                break;
            case 19:
                xb8 xb8Var = (xb8) this.b;
                sy0 sy0Var = (sy0) this.c;
                ((web) xb8Var.u1).h(new gq8(xb8Var.n0.f, 14, false));
                sy0Var.dismiss();
                break;
            case 20:
                xb8 xb8Var2 = (xb8) this.b;
                q9b q9bVar = (q9b) this.c;
                efb efbVar = xb8Var2.n0;
                if (q9bVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    long longValue = q9bVar.b.longValue();
                    Long l = q9bVar.b;
                    if (longValue >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (!q9bVar.e || (num = q9bVar.d) == null) {
                        efbVar.L(new ProfileActivity(bundle4, null));
                        break;
                    } else {
                        bundle4.putInt("message_id", num.intValue());
                        efbVar.L(new wu1(bundle4));
                        break;
                    }
                } else {
                    c41 Q = new j41(xb8Var2.G0, xb8Var2.f0).Q(R.raw.error, 36, rf6.M0(2131744078, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 21:
                sb8 sb8Var = (sb8) this.b;
                tab tabVar = (tab) this.c;
                xb8 xb8Var3 = sb8Var.x;
                l04 alert = tabVar.getAlert();
                if (alert != null && (tb8Var = xb8Var3.u1) != null) {
                    ((web) tb8Var).h(alert);
                    xb8Var3.X0.a();
                    break;
                }
                break;
            case 22:
                vc8 vc8Var = (vc8) this.b;
                wue wueVar = (wue) this.c;
                ArrayList arrayList = vc8Var.E1;
                ArrayList arrayList2 = vc8Var.F1;
                e eVar4 = vc8Var.r1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = vc8Var.G1;
                if (vc8Var.C1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(vc8Var.getContext());
                    alertDialog$Builder7.a.V = rf6.M0(2131754437, null);
                    alertDialog$Builder7.g(rf6.M0(2131752532, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{rf6.M0(2131751640, null), rf6.M0(2131754368, null)}, new dl0(vc8Var, b5));
                    alertDialog$Builder7.o();
                    break;
                } else {
                    StringBuilder sb = !tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", uv2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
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
                        rrc rrcVar = new rrc();
                        rrcVar.text = sb.toString();
                        rrcVar.reason = "";
                        rrcVar.platform = "";
                        tL_userContact_old2.restriction_reason.add(rrcVar);
                    }
                    boolean z10 = eVar4 instanceof wu1;
                    if (z10) {
                        wu1 wu1Var = (wu1) eVar4;
                        if (wu1Var.f8()) {
                            sk.I(vc8Var.getContext(), wu1Var.a(), new qc8(vc8Var), wueVar);
                            break;
                        }
                    }
                    sk.X(vc8Var.a, z10 ? ((wu1) eVar4).a() : 0L, 1, new i87(vc8Var, (byte) 15));
                    break;
                }
            case 23:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                wx5 wx5Var3 = (wx5) this.b;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (photoViewer.V4 != null) {
                    wx5Var3.v();
                    e eVar5 = photoViewer.o4;
                    if (eVar5 instanceof wu1) {
                        ((wu1) eVar5).ja(photoViewer.V4, false, true);
                    }
                    j4h.t(photoViewer.I, Uri.parse(photoViewer.V4.T0), true, false, false, null, null, false, gg7.w1(photoViewer.X).r4.S2.f, false, false);
                    break;
                }
                break;
            case 24:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                Activity activity = (Activity) this.c;
                Drawable[] drawableArr2 = PhotoViewer.m9;
                if (!photoViewer2.K0() && !photoViewer2.r) {
                    int i17 = photoViewer2.R4;
                    if (i17 >= 0 && i17 < photoViewer2.j7.size()) {
                        Object obj = photoViewer2.j7.get(photoViewer2.R4);
                        if (obj instanceof ds6) {
                            ds6 ds6Var = (ds6) obj;
                            if (!ds6Var.b || ds6Var.d()) {
                                ds6Var.z = Boolean.valueOf(!ds6Var.c());
                                photoViewer2.n1.setPhotoState(ds6Var.c());
                                boolean c2 = ds6Var.c();
                                wj5 wj5Var = photoViewer2.o1;
                                if (wj5Var != null) {
                                    wj5Var.f(true);
                                    photoViewer2.o1 = null;
                                }
                                if (photoViewer2.I != null) {
                                    photoViewer2.o1 = new wj5(photoViewer2.I, 3);
                                    SpannableStringBuilder append = new SpannableStringBuilder("x ").append((CharSequence) rf6.M0(c2 ? 2131746792 : 2131746791, null));
                                    append.setSpan(new fn2(c2 ? R.drawable.menu_quality_hd_filled : R.drawable.menu_quality_sd_filled, 0), 0, 1, 33);
                                    photoViewer2.o1.v(append);
                                    photoViewer2.i0.addView(photoViewer2.o1, g2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                                    photoViewer2.o1.setTranslationY(photoViewer2.T0.getTranslationY());
                                    photoViewer2.o1.q(0.0f, (photoViewer2.n1.getWidth() / 2.0f) + photoViewer2.n1.getX() + photoViewer2.L0.getX());
                                    wj5 wj5Var2 = photoViewer2.o1;
                                    wj5Var2.u0 = new pi(wj5Var2, b);
                                    wj5Var2.d = 3500L;
                                    wj5Var2.y();
                                }
                                oia.d1 = ds6Var.c();
                                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", oia.d1).apply();
                                break;
                            }
                        }
                    }
                    if (photoViewer2.n1.getTag() == null) {
                        if (photoViewer2.y8) {
                            k4f k4fVar = photoViewer2.q1;
                            if (k4fVar == null) {
                                gi8 gi8Var = photoViewer2.i0;
                                k4fVar = new k4f(activity);
                                k4fVar.d = new ocb(k4fVar, b3);
                                k4fVar.setBackgroundDrawable(ave.Z(pm.M(3.0f), -871296751));
                                k4fVar.setTextColor(-1);
                                k4fVar.setTextSize(1, 14.0f);
                                k4fVar.setPadding(pm.M(8.0f), pm.M(7.0f), pm.M(8.0f), pm.M(7.0f));
                                k4fVar.setGravity(16);
                                gi8Var.addView(k4fVar, g2i.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                                k4fVar.setVisibility(8);
                                photoViewer2.q1 = k4fVar;
                            }
                            k4fVar.setText(rf6.M0(2131742995, "VideoQualityIsTooLow"));
                            k4f k4fVar2 = photoViewer2.q1;
                            vlf vlfVar = photoViewer2.n1;
                            ocb ocbVar = k4fVar2.d;
                            if (vlfVar != null) {
                                k4fVar2.a = vlfVar;
                                k4fVar2.a();
                                k4fVar2.c = true;
                                pm.r(ocbVar);
                                pm.i3(ocbVar, 2000L);
                                ViewPropertyAnimator viewPropertyAnimator = k4fVar2.b;
                                if (viewPropertyAnimator != null) {
                                    viewPropertyAnimator.setListener(null);
                                    k4fVar2.b.cancel();
                                    k4fVar2.b = null;
                                }
                                if (k4fVar2.getVisibility() != 0) {
                                    k4fVar2.setAlpha(0.0f);
                                    k4fVar2.setVisibility(0);
                                    ViewPropertyAnimator listener = k4fVar2.animate().setDuration(300L).alpha(1.0f).setListener(null);
                                    k4fVar2.b = listener;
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
                i72.u0((wu1) this.c, 41026, new i87((hm8) this.b, b2), null);
                break;
            case 26:
                ((wx5) this.b).N((wx5) this.c);
                break;
            case 27:
                a(view);
                break;
            case 28:
                ct8 ct8Var = (ct8) this.b;
                a79 a79Var = (a79) this.c;
                boolean z11 = ct8Var.w;
                ct8Var.w = !z11;
                if (z11) {
                    a79Var.I(69);
                    a79Var.L(99);
                } else {
                    a79Var.I(36);
                    a79Var.L(69);
                }
                a79Var.start();
                break;
            default:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                gjd gjdVar = (gjd) this.c;
                RectF rectF = ProfileActivity.o7;
                c41.e();
                j4h.u(profileActivity.getParentActivity(), gjdVar.url);
                break;
        }
    }

    public /* synthetic */ kx5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
