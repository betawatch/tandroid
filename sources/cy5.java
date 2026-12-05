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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cy5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cy5(PhotoViewer photoViewer, ny5 ny5Var) {
        this.a = (byte) 22;
        this.c = photoViewer;
        this.b = ny5Var;
    }

    private final void a(View view) {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.c;
        privacySettingsActivity.getClass();
        alertDialog$Builder.a.M0.run();
        Integer num = (Integer) view.getTag();
        byte b = 1;
        int i = num.intValue() == 0 ? 30 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? rt7.L2 : num.intValue() == 3 ? 365 : num.intValue() == 4 ? 548 : num.intValue() == 5 ? 730 : 0;
        qd qdVar = new qd(3, null, privacySettingsActivity.getParentActivity());
        qdVar.j0 = false;
        qdVar.show();
        TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
        TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
        setaccountttl.ttl = tL_accountDaysTTL;
        tL_accountDaysTTL.days = i;
        privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new du8(privacySettingsActivity, qdVar, setaccountttl, b));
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
        sc8 sc8Var;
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
                ny5 ny5Var = (ny5) this.b;
                ku6 ku6Var = (ku6) this.c;
                ny5Var.v();
                ku6Var.run();
                break;
            case 1:
                i06 i06Var = (i06) this.b;
                g06 g06Var = (g06) this.c;
                TLRPC.InputPeer j1 = kh7.s1(i06Var.a).j1(e97.C1(i06Var.s1));
                if (i06Var.r1 != 2) {
                    i06Var.u1 = j1;
                } else if (i06Var.s1 != i06Var.t1) {
                    g06Var.a(j1, i06Var.o1.size() > 1, false, false);
                }
                i06Var.dismiss();
                break;
            case 2:
                u16 u16Var = (u16) this.b;
                e eVar = (e) this.c;
                u16Var.R.dismiss();
                if (u16Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i4 = u16Var.d0;
                    if (i4 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i4 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    rl3 rl3Var = new rl3(bundle);
                    rl3Var.E2 = new y54(u16Var, rl3Var, (byte) 9);
                    eVar.presentFragment(rl3Var);
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, u16Var.d0);
                    c71 c71Var = new c71(bundle2);
                    c71Var.d = u16Var.g0;
                    c71Var.Z();
                    eVar.presentFragment(c71Var);
                    break;
                }
            case 3:
                xf6[] xf6VarArr = (xf6[]) this.b;
                j36[] j36VarArr = (j36[]) this.c;
                String str = LaunchActivity.C1;
                Integer num2 = (Integer) view.getTag();
                xf6VarArr[0] = ((j36) view).getCurrentLocale();
                int i5 = 0;
                while (i5 < 2) {
                    j36VarArr[i5].a.a(i5 == num2.intValue(), true);
                    i5++;
                }
                break;
            case 4:
                u86 u86Var = (u86) this.b;
                Context context = (Context) this.c;
                e eVar2 = u86Var.B2;
                int i6 = u86Var.Y1;
                if (i6 != 11 && i6 != 34) {
                    byte b4 = 21;
                    byte b5 = 25;
                    byte b6 = 20;
                    if (i6 != 19 && i6 != 32 && !u86Var.e1()) {
                        if (i6 != 18 && i6 != 20 && i6 != 24 && i6 != 25 && i6 != 26 && i6 != 29 && i6 != 22 && i6 != 23 && i6 != 21 && i6 != 27 && i6 != 28 && i6 != 30 && i6 != 35) {
                            if (!nic.h(u86Var.a).p() && !kh7.s1(u86Var.a).N3() && !u86Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, u86.g1(i6)));
                                    u86Var.dismiss();
                                    break;
                                }
                            } else {
                                u86Var.dismiss();
                                break;
                            }
                        } else {
                            pl.g(u86Var.W0());
                            u86Var.dismiss();
                            break;
                        }
                    } else {
                        xh1 xh1Var = u86Var.T1;
                        if (xh1Var.b) {
                            if (!nic.h(u86Var.a).p() || !mo0.k()) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, u86Var.H0, context);
                                alertDialog$Builder.a.S = ag6.M0(2131746708, null);
                                alertDialog$Builder.a.U = pl.U2(ag6.M0(u86Var.d1() ? 2131746706 : 2131746707, null));
                                alertDialog$Builder.j(ag6.M0(2131752109, null), new f86(u86Var, (byte) 0));
                                alertDialog$Builder.g(ag6.M0(2131752562, null), new ea5(b6));
                                alertDialog$Builder.o();
                                break;
                            } else {
                                wn0.i(u86Var.R1, u86Var);
                                break;
                            }
                        } else if (xh1Var.a) {
                            if (xh1Var.c == 0) {
                                if (!xh1Var.e || !mo0.k()) {
                                    u86Var.U0();
                                    break;
                                } else {
                                    u86Var.W1 = true;
                                    u86Var.o2.e0 = false;
                                    e eVar3 = u86Var.n1;
                                    xh1 xh1Var2 = u86Var.T1;
                                    ac9 ac9Var = new ac9(eVar3, xh1Var2.h, xh1Var2.k);
                                    ac9Var.show();
                                    ac9Var.G0 = new o1(u86Var, b5);
                                    break;
                                }
                            } else {
                                ?? frameLayout = new FrameLayout(u86Var.getContext());
                                bf0 bf0Var = new bf0(u86Var.getContext());
                                bf0Var.setRoundRadius(pl.M(30.0f));
                                frameLayout.addView(bf0Var, j0f.c(60.0f, 60));
                                frameLayout.setClipChildren(false);
                                Paint paint = new Paint(1);
                                paint.setColor(lvb.w0(null, lvb.h5, false));
                                frameLayout.addView(new j86(u86Var.getContext(), paint, u86Var.getContext().getDrawable(R.drawable.filled_limit_boost)), j0f.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                                ImageView imageView = new ImageView(u86Var.getContext());
                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                jwb.s(imageView, lvb.m6, null, PorterDuff.Mode.SRC_ATOP);
                                frameLayout.addView(imageView, j0f.e(24, 24, 17));
                                bf0 bf0Var2 = new bf0(u86Var.getContext());
                                bf0Var2.setRoundRadius(pl.M(30.0f));
                                frameLayout.addView(bf0Var2, j0f.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                                ?? frameLayout2 = new FrameLayout(u86Var.getContext());
                                frameLayout2.addView(frameLayout, j0f.e(-2, 60, 1));
                                frameLayout2.setClipChildren(false);
                                TextView textView = new TextView(context);
                                textView.setLetterSpacing(0.025f);
                                jwb.X(textView, lvb.j5, null);
                                textView.setTextSize(1, 16.0f);
                                frameLayout2.addView(textView, j0f.t(-1, -2, 0, 24, 80, 24, 0));
                                pc0 pc0Var = new pc0((hvb) null);
                                TLRPC.Chat M0 = kh7.s1(u86Var.a).M0(Long.valueOf(-u86Var.T1.c));
                                pc0Var.p(M0);
                                bf0Var.g(M0, pc0Var);
                                pc0 pc0Var2 = new pc0((hvb) null);
                                TLRPC.Chat M02 = kh7.s1(u86Var.a).M0(Long.valueOf(-u86Var.R1));
                                pc0Var2.p(M02);
                                bf0Var2.g(M02, pc0Var2);
                                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                                alertDialog$Builder2.n(frameLayout2);
                                io9.q("ReplaceBoostChannelDescription", null, 2131745942, new Object[]{M0.title, M02.title}, textView);
                                alertDialog$Builder2.j(ag6.M0(2131745944, null), new f86(u86Var, z2 ? 1 : 0));
                                alertDialog$Builder2.g(ag6.M0(2131752562, null), new ea5(b4));
                                alertDialog$Builder2.o();
                                break;
                            }
                        } else {
                            int i7 = xh1Var.f;
                            if (i7 != 0) {
                                wn0.g(i7);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                rj.x((Context) this.c, ag6.M0(2131750834, null), ag6.M0(2131745182, null), -1L, new u96((ea6) this.b, (byte) 0));
                break;
            case 6:
                ea6 ea6Var = (ea6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (ea6Var.e == null) {
                    ba6 ba6Var = ea6Var.f;
                    if (ba6Var.e.h) {
                        int i8 = -ea6Var.N;
                        ea6Var.N = i8;
                        pl.C3(i8, ba6Var, null);
                        break;
                    } else {
                        hsb hsbVar = (hsb) view;
                        Switch r3 = hsbVar.e;
                        hsbVar.setChecked(!r3.h);
                        ea6Var.r.setVisibility(r3.h ? 0 : 8);
                        pl.r(runnableArr[0]);
                        boolean z6 = r3.h;
                        ba6 ba6Var2 = ea6Var.f;
                        if (z6) {
                            ba6Var2.setChecked(false);
                            ea6Var.f.setCheckBoxIcon(R.drawable.permission_locked);
                            ea6Var.h.setText(ag6.M0(2131754186, null));
                            x96 x96Var = new x96(ea6Var, z3 ? 1 : 0);
                            runnableArr[0] = x96Var;
                            pl.f3(x96Var, 60L);
                            break;
                        } else {
                            ba6Var2.setCheckBoxIcon(0);
                            ea6Var.h.setText(ag6.M0(2131754187, null));
                            x96 x96Var2 = new x96(ea6Var, b3);
                            runnableArr[0] = x96Var2;
                            pl.e3(x96Var2);
                            break;
                        }
                    }
                }
                break;
            case 7:
                gh6 gh6Var = (gh6) this.b;
                gh6Var.B0((bh6) this.c);
                ah6 ah6Var = gh6Var.P0;
                if (ah6Var != null) {
                    ah6Var.dismiss();
                    break;
                }
                break;
            case 8:
                qj6 qj6Var = (qj6) this.b;
                Context context2 = (Context) this.c;
                String string = qj6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    cub cubVar = new cub();
                    cubVar.a |= 256;
                    cubVar.b = indexOf;
                    int i9 = lastIndexOf + 1;
                    cubVar.c = i9;
                    spannableStringBuilder.setSpan(new dub(cubVar, 0), indexOf, i9, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = ag6.M0(2131748471, null);
                SpannableStringBuilder U2 = pl.U2(ag6.M0(2131748475, null));
                int i10 = qj6Var.H;
                int i11 = i10 / 86400;
                int i12 = i10 % 86400;
                int i13 = i12 / 3600;
                int i14 = (i12 % 3600) / 60;
                if (i11 == 0 && i13 == 0) {
                    i14 = Math.max(1, i14);
                }
                if (i11 == 0 || i13 == 0) {
                    c = 0;
                    a0 = (i13 == 0 || i14 == 0) ? i11 != 0 ? ag6.a0(null, null, 2131748477, ag6.G(i11, "Days", new Object[0])) : i13 != 0 ? ag6.a0(null, null, 2131748477, ag6.G(i11, "Hours", new Object[0])) : ag6.a0(null, null, 2131748477, ag6.G(i14, "Minutes", new Object[0])) : ag6.a0(null, null, 2131748478, ag6.G(i13, "Hours", new Object[0]), ag6.G(i14, "Minutes", new Object[0]));
                } else {
                    c = 0;
                    a0 = ag6.a0(null, null, 2131748478, ag6.G(i11, "Days", new Object[0]), ag6.G(i13, "Hours", new Object[0]));
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.U = pl.n0(U2, charSequenceArr);
                alertDialog$Builder3.j(ag6.M0(2131748479, null), new x35((Object) qj6Var, (byte) 26));
                alertDialog$Builder3.g(ag6.M0(2131752562, null), null);
                alertDialog$Builder3.o();
                break;
            case 9:
                yj6 yj6Var = (yj6) this.b;
                Context context3 = (Context) this.c;
                dm6 dm6Var = yj6Var.E;
                if (dm6Var.W.getTag() == null) {
                    if (yj6Var.n.has_recovery) {
                        dm6Var.B1(0, true);
                        TLRPC.TL_auth_requestPasswordRecovery tL_auth_requestPasswordRecovery = new TLRPC.TL_auth_requestPasswordRecovery();
                        i = ((e) dm6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_requestPasswordRecovery, new wj6(yj6Var, z4 ? 1 : 0), 10);
                        break;
                    } else {
                        pl.v1(yj6Var.a);
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                        alertDialog$Builder4.a.S = ag6.M0(2131745742, null);
                        alertDialog$Builder4.a.U = ag6.M0(2131745744, null);
                        alertDialog$Builder4.j(ag6.M0(2131751998, null), null);
                        alertDialog$Builder4.g(ag6.M0(2131745788, null), new x35((Object) yj6Var, (byte) 27));
                        alertDialog$Builder4.o();
                        break;
                    }
                }
                break;
            case 10:
                gl6 gl6Var = (gl6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = gl6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = gl6Var.s0) != null) {
                    gl6Var.v0.q1(bundle3, tL_auth_sentCode, true);
                    break;
                } else if (!gl6Var.g0) {
                    el6 el6Var = gl6Var.w;
                    if ((el6Var == null || el6Var.getVisibility() == 8) && !gl6Var.l0) {
                        if (gl6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = gl6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = gl6Var.c;
                            tL_auth_reportMissingCode.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tL_auth_reportMissingCode.mnc = networkOperator.substring(3);
                                }
                            } catch (Exception e) {
                                ef4.g(e, true);
                            }
                            gl6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = ag6.M0(2131745742, null);
                            alertDialog$Builder5.a.U = pl.U2(ag6.a0(null, null, 2131751402, gl6Var.b));
                            alertDialog$Builder5.h(ag6.M0(2131751403, null), new y54(gl6Var, context4, (byte) 26));
                            alertDialog$Builder5.j(ag6.M0(2131751998, null), null);
                            alertDialog$Builder5.g(ag6.M0(2131751405, null), new vk6(gl6Var, z5 ? 1 : 0));
                            alertDialog$Builder5.o();
                            break;
                        } else if (gl6Var.v0.W.getTag() == null) {
                            gl6Var.v();
                            break;
                        }
                    }
                }
                break;
            case 11:
                cm6 cm6Var = (cm6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = cm6Var.R;
                if (toast != null) {
                    toast.cancel();
                    cm6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i15 = cm6Var.P;
                if (i15 <= 0 || currentTimeMillis - cm6Var.Q <= 1500) {
                    i2 = 0;
                    i3 = i15;
                } else {
                    i2 = 0;
                    cm6Var.P = 0;
                    i3 = 0;
                }
                int i16 = i3 + 1;
                cm6Var.P = i16;
                cm6Var.Q = currentTimeMillis;
                if (i16 >= 5) {
                    cm6Var.P = i2;
                    cm6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(cm6Var.getContext());
                    alertDialog$Builder6.a.S = ag6.M0(2131745158, null);
                    alertDialog$Builder6.e(new String[]{ag6.M0(e21.a ? 2131751596 : 2131751588, null), ag6.M0(2131751570, null)}, new p30(cm6Var, b3));
                    alertDialog$Builder6.o();
                    break;
                } else if (i16 > 1) {
                    Toast makeText = Toast.makeText(context5, ag6.G(5 - i16, "DebugMenuLoginToast", new Object[0]), 0);
                    cm6Var.R = makeText;
                    makeText.show();
                    break;
                }
                break;
            case 12:
                lb7 lb7Var = (lb7) this.b;
                e97 e97Var = (e97) this.c;
                nb7 nb7Var = lb7Var.d;
                if (!nb7Var.d0(e97Var)) {
                    nb7Var.getOrCreateStoryViewer().J(nb7Var.getParentActivity(), e97Var.l, udb.a(nb7Var.f));
                    break;
                }
                break;
            case 13:
                lr7 lr7Var = (lr7) this.b;
                Runnable runnable = (Runnable) this.c;
                lr7Var.finishPreviewFragment();
                runnable.run();
                break;
            case 14:
                ty7 ty7Var = (ty7) this.b;
                h01 h01Var = (h01) this.c;
                if (!ty7Var.c2) {
                    h01Var.run();
                    break;
                }
                break;
            case 15:
                vz7 vz7Var = (vz7) this.b;
                fkc fkcVar = (fkc) this.c;
                b61 b61Var = vz7Var.m1;
                if (b61Var.e0 && !b61Var.R) {
                    pl.v1(vz7Var.j1);
                    fkcVar.a(Long.valueOf(vz7Var.o1));
                    break;
                }
                break;
            case 16:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                passcodeActivity.h.setInputType((atomicBoolean.get() ? rt7.Z1 : 128) | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                jwb.s(passcodeActivity.s, atomicBoolean.get() ? lvb.l6 : lvb.H6, null, PorterDuff.Mode.SRC_ATOP);
                break;
            case 17:
                ((p) this.b).o0(view, (String) this.c);
                break;
            case 18:
                wc8 wc8Var = (wc8) this.b;
                ly0 ly0Var = (ly0) this.c;
                ((ljb) wc8Var.K1).h(new mr8(wc8Var.D0.f, 14, false));
                ly0Var.dismiss();
                break;
            case 19:
                wc8 wc8Var2 = (wc8) this.b;
                leb lebVar = (leb) this.c;
                ujb ujbVar = wc8Var2.D0;
                if (lebVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    long longValue = lebVar.b.longValue();
                    Long l = lebVar.b;
                    if (longValue >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (!lebVar.e || (num = lebVar.d) == null) {
                        ujbVar.L(new ProfileActivity(bundle4, null));
                        break;
                    } else {
                        bundle4.putInt("message_id", num.intValue());
                        ujbVar.L(new bw1(bundle4));
                        break;
                    }
                } else {
                    u31 Q = new c41(wc8Var2.W0, wc8Var2.v0).Q(R.raw.error, 36, ag6.M0(2131744259, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 20:
                rc8 rc8Var = (rc8) this.b;
                dfb dfbVar = (dfb) this.c;
                wc8 wc8Var3 = rc8Var.x;
                p04 alert = dfbVar.getAlert();
                if (alert != null && (sc8Var = wc8Var3.K1) != null) {
                    ((ljb) sc8Var).h(alert);
                    wc8Var3.n1.a();
                    break;
                }
                break;
            case 21:
                zd8 zd8Var = (zd8) this.b;
                hvb hvbVar = (hvb) this.c;
                ArrayList arrayList = zd8Var.B1;
                ArrayList arrayList2 = zd8Var.C1;
                e eVar4 = zd8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = zd8Var.D1;
                if (zd8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(zd8Var.getContext());
                    alertDialog$Builder7.a.S = ag6.M0(2131754437, null);
                    alertDialog$Builder7.g(ag6.M0(2131752562, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{ag6.M0(2131751674, null), ag6.M0(2131754368, null)}, new vd8(zd8Var));
                    alertDialog$Builder7.o();
                    break;
                } else {
                    StringBuilder sb = !tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", ix2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                    int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                    if (lastIndexOf2 >= 0) {
                        tL_userContact_old2.phone = null;
                        int size = arrayList2.size() - 1;
                        while (size >= 0) {
                            ol olVar = (ol) arrayList2.get(size);
                            boolean z7 = olVar.d;
                            ?? r15 = olVar.a;
                            if (z7) {
                                if (tL_userContact_old2.phone == null) {
                                    tL_userContact_old2.phone = olVar.c(z);
                                }
                                for (?? r13 = z; r13 < r15.size(); r13++) {
                                    sb.insert(lastIndexOf2, ((String) r15.get(r13)) + "\n");
                                }
                            }
                            size--;
                            z = false;
                        }
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            ol olVar2 = (ol) arrayList.get(size2);
                            boolean z8 = olVar2.d;
                            ArrayList arrayList3 = olVar2.a;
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
                    boolean z9 = eVar4 instanceof bw1;
                    if (z9) {
                        bw1 bw1Var = (bw1) eVar4;
                        if (bw1Var.W7()) {
                            rj.I(zd8Var.getContext(), bw1Var.a(), new pd8(zd8Var), hvbVar);
                            break;
                        }
                    }
                    rj.X(zd8Var.a, z9 ? ((bw1) eVar4).a() : 0L, 1, new wm7(zd8Var, (byte) 13));
                    break;
                }
            case 22:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                ny5 ny5Var2 = (ny5) this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.S4 != null) {
                    ny5Var2.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof bw1) {
                        ((bw1) eVar5).Y9(photoViewer.S4, false, true);
                    }
                    l11.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, kh7.s1(photoViewer.U).n4.L2.f, false, false);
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
                        if (obj instanceof ws6) {
                            ws6 ws6Var = (ws6) obj;
                            if (!ws6Var.b || ws6Var.d()) {
                                ws6Var.z = Boolean.valueOf(!ws6Var.c());
                                photoViewer2.k1.setPhotoState(ws6Var.c());
                                boolean c2 = ws6Var.c();
                                ok5 ok5Var = photoViewer2.l1;
                                if (ok5Var != null) {
                                    ok5Var.f(true);
                                    photoViewer2.l1 = null;
                                }
                                if (photoViewer2.F != null) {
                                    photoViewer2.l1 = new ok5(photoViewer2.F, 3);
                                    SpannableStringBuilder append = new SpannableStringBuilder("x ").append((CharSequence) ag6.M0(c2 ? 2131746935 : 2131746934, null));
                                    append.setSpan(new no2(c2 ? R.drawable.menu_quality_hd_filled : R.drawable.menu_quality_sd_filled, 0), 0, 1, 33);
                                    photoViewer2.l1.u(append);
                                    photoViewer2.f0.addView(photoViewer2.l1, j0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                                    photoViewer2.l1.setTranslationY(photoViewer2.Q0.getTranslationY());
                                    photoViewer2.l1.p(0.0f, (photoViewer2.k1.getWidth() / 2.0f) + photoViewer2.k1.getX() + photoViewer2.I0.getX());
                                    ok5 ok5Var2 = photoViewer2.l1;
                                    ok5Var2.r0 = new ch(ok5Var2, b);
                                    ok5Var2.d = 3500L;
                                    ok5Var2.w();
                                }
                                tla.c1 = ws6Var.c();
                                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", tla.c1).apply();
                                break;
                            }
                        }
                    }
                    if (photoViewer2.k1.getTag() == null) {
                        if (photoViewer2.q8) {
                            y4c y4cVar = photoViewer2.n1;
                            if (y4cVar == null) {
                                kj8 kj8Var = photoViewer2.f0;
                                y4cVar = new y4c(activity);
                                y4cVar.d = new pub(y4cVar, (byte) 7);
                                y4cVar.setBackgroundDrawable(lvb.b0(pl.M(3.0f), -871296751));
                                y4cVar.setTextColor(-1);
                                y4cVar.setTextSize(1, 14.0f);
                                y4cVar.setPadding(pl.M(8.0f), pl.M(7.0f), pl.M(8.0f), pl.M(7.0f));
                                y4cVar.setGravity(16);
                                kj8Var.addView(y4cVar, j0f.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                                y4cVar.setVisibility(8);
                                photoViewer2.n1 = y4cVar;
                            }
                            y4cVar.setText(ag6.M0(2131743179, "VideoQualityIsTooLow"));
                            y4c y4cVar2 = photoViewer2.n1;
                            ylc ylcVar = photoViewer2.k1;
                            pub pubVar = y4cVar2.d;
                            if (ylcVar != null) {
                                y4cVar2.a = ylcVar;
                                y4cVar2.a();
                                y4cVar2.c = true;
                                pl.r(pubVar);
                                pl.f3(pubVar, 2000L);
                                ViewPropertyAnimator viewPropertyAnimator = y4cVar2.b;
                                if (viewPropertyAnimator != null) {
                                    viewPropertyAnimator.setListener(null);
                                    y4cVar2.b.cancel();
                                    y4cVar2.b = null;
                                }
                                if (y4cVar2.getVisibility() != 0) {
                                    y4cVar2.setAlpha(0.0f);
                                    y4cVar2.setVisibility(0);
                                    ViewPropertyAnimator listener = y4cVar2.animate().setDuration(300L).alpha(1.0f).setListener(null);
                                    y4cVar2.b = listener;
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
                o82.u0((bw1) this.c, 41026, new wm7((kn8) this.b, b2), null);
                break;
            case 25:
                ((ny5) this.b).N((ny5) this.c);
                break;
            case 26:
                a(view);
                break;
            case 27:
                qu8 qu8Var = (qu8) this.b;
                u89 u89Var = (u89) this.c;
                boolean z10 = qu8Var.w;
                qu8Var.w = !z10;
                if (z10) {
                    u89Var.I(69);
                    u89Var.L(99);
                } else {
                    u89Var.I(36);
                    u89Var.L(69);
                }
                u89Var.start();
                break;
            case 28:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.c;
                RectF rectF = ProfileActivity.a7;
                u31.e();
                l11.u(profileActivity.getParentActivity(), tL_collectibleInfo.url);
                break;
            default:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF2 = ProfileActivity.a7;
                long j = profileActivity2.e1;
                long j2 = profileActivity2.E1;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = chat.default_banned_rights;
                TLRPC.ChannelParticipant channelParticipant = profileActivity2.H2;
                gf2 gf2Var = new gf2(j, j2, null, tL_chatBannedRights, channelParticipant != null ? channelParticipant.banned_rights : null, "", 1, true, false, null);
                gf2Var.Y0 = new ww8(profileActivity2, chat, gf2Var);
                profileActivity2.presentFragment(gf2Var);
                break;
        }
    }

    public /* synthetic */ cy5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
