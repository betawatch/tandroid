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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sz5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sz5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(View view) {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.c;
        privacySettingsActivity.getClass();
        alertDialog$Builder.a.M0.run();
        Integer num = (Integer) view.getTag();
        byte b = 1;
        int i = num.intValue() == 0 ? 30 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? es7.L2 : num.intValue() == 3 ? 365 : num.intValue() == 4 ? 548 : num.intValue() == 5 ? 730 : 0;
        qd qdVar = new qd(3, null, privacySettingsActivity.getParentActivity());
        qdVar.j0 = false;
        qdVar.show();
        TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
        TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
        setaccountttl.ttl = tL_accountDaysTTL;
        tL_accountDaysTTL.days = i;
        privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new ts8(privacySettingsActivity, qdVar, setaccountttl, b));
    }

    private final void b(View view) {
        ht8 ht8Var = (ht8) this.b;
        l79 l79Var = (l79) this.c;
        boolean z = ht8Var.w;
        ht8Var.w = !z;
        if (z) {
            l79Var.I(69);
            l79Var.L(99);
        } else {
            l79Var.I(36);
            l79Var.L(69);
        }
        l79Var.start();
    }

    private final void c(View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.c;
        RectF rectF = ProfileActivity.a7;
        u31.e();
        l11.u(profileActivity.getParentActivity(), tL_collectibleInfo.url);
    }

    private final void d(View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.c;
        RectF rectF = ProfileActivity.a7;
        long j = profileActivity.e1;
        long j2 = profileActivity.E1;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = chat.default_banned_rights;
        TLRPC.ChannelParticipant channelParticipant = profileActivity.H2;
        hf2 hf2Var = new hf2(j, j2, null, tL_chatBannedRights, channelParticipant != null ? channelParticipant.banned_rights : null, "", 1, true, false, null);
        hf2Var.Y0 = new pv8(profileActivity, chat, hf2Var);
        profileActivity.presentFragment(hf2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v20, types: [int] */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r2v16, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r3v26, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r4v21, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v88, types: [java.util.ArrayList] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        char c;
        char c2;
        String a0;
        int i;
        int i2;
        TLRPC.TL_auth_sentCode tL_auth_sentCode;
        int i3;
        int i4;
        Integer num;
        jb8 jb8Var;
        int i5;
        byte b = 14;
        byte b2 = 6;
        byte b3 = 2;
        boolean z = false;
        int i6 = 1;
        switch (this.a) {
            case 0:
                zz5 zz5Var = (zz5) this.b;
                xz5 xz5Var = (xz5) this.c;
                TLRPC.InputPeer j1 = ah7.s1(zz5Var.a).j1(u87.C1(zz5Var.s1));
                if (zz5Var.r1 != 2) {
                    zz5Var.u1 = j1;
                } else if (zz5Var.s1 != zz5Var.t1) {
                    xz5Var.a(j1, zz5Var.o1.size() > 1, false, false);
                }
                zz5Var.dismiss();
                break;
            case 1:
                l16 l16Var = (l16) this.b;
                e eVar = (e) this.c;
                l16Var.R.dismiss();
                if (l16Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i7 = l16Var.d0;
                    if (i7 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i7 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    sl3 sl3Var = new sl3(bundle);
                    sl3Var.E2 = new y54(l16Var, sl3Var, (byte) 9);
                    eVar.presentFragment(sl3Var);
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, l16Var.d0);
                    c71 c71Var = new c71(bundle2);
                    c71Var.d = l16Var.g0;
                    c71Var.Z();
                    eVar.presentFragment(c71Var);
                    break;
                }
            case 2:
                nf6[] nf6VarArr = (nf6[]) this.b;
                a36[] a36VarArr = (a36[]) this.c;
                String str = LaunchActivity.C1;
                Integer num2 = (Integer) view.getTag();
                nf6VarArr[0] = ((a36) view).getCurrentLocale();
                int i8 = 0;
                while (i8 < 2) {
                    a36VarArr[i8].a.a(i8 == num2.intValue(), true);
                    i8++;
                }
                break;
            case 3:
                k86 k86Var = (k86) this.b;
                Context context = (Context) this.c;
                e eVar2 = k86Var.B2;
                int i9 = k86Var.Y1;
                if (i9 != 11 && i9 != 34) {
                    byte b4 = 21;
                    byte b5 = 25;
                    byte b6 = 20;
                    if (i9 != 19 && i9 != 32 && !k86Var.e1()) {
                        if (i9 != 18 && i9 != 20 && i9 != 24 && i9 != 25 && i9 != 26 && i9 != 29 && i9 != 22 && i9 != 23 && i9 != 21 && i9 != 27 && i9 != 28 && i9 != 30 && i9 != 35) {
                            if (!ygc.h(k86Var.a).p() && !ah7.s1(k86Var.a).N3() && !k86Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, k86.g1(i9)));
                                    k86Var.dismiss();
                                    break;
                                }
                            } else {
                                k86Var.dismiss();
                                break;
                            }
                        } else {
                            pl.g(k86Var.W0());
                            k86Var.dismiss();
                            break;
                        }
                    } else {
                        yh1 yh1Var = k86Var.T1;
                        if (yh1Var.b) {
                            if (!ygc.h(k86Var.a).p() || !mo0.k()) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k86Var.H0, context);
                                alertDialog$Builder.a.S = qf6.M0(2131746748, null);
                                alertDialog$Builder.a.U = pl.U2(qf6.M0(k86Var.d1() ? 2131746746 : 2131746747, null));
                                alertDialog$Builder.j(qf6.M0(2131752109, null), new v76(k86Var, (byte) 0));
                                alertDialog$Builder.g(qf6.M0(2131752562, null), new w95(b6));
                                alertDialog$Builder.o();
                                break;
                            } else {
                                wn0.i(k86Var.R1, k86Var);
                                break;
                            }
                        } else if (yh1Var.a) {
                            if (yh1Var.c == 0) {
                                if (!yh1Var.e || !mo0.k()) {
                                    k86Var.U0();
                                    break;
                                } else {
                                    k86Var.W1 = true;
                                    k86Var.o2.e0 = false;
                                    e eVar3 = k86Var.n1;
                                    yh1 yh1Var2 = k86Var.T1;
                                    ta9 ta9Var = new ta9(eVar3, yh1Var2.h, yh1Var2.k);
                                    ta9Var.show();
                                    ta9Var.G0 = new o1(k86Var, b5);
                                    break;
                                }
                            } else {
                                ?? frameLayout = new FrameLayout(k86Var.getContext());
                                bf0 bf0Var = new bf0(k86Var.getContext());
                                bf0Var.setRoundRadius(pl.M(30.0f));
                                frameLayout.addView(bf0Var, sye.c(60.0f, 60));
                                frameLayout.setClipChildren(false);
                                Paint paint = new Paint(1);
                                paint.setColor(wtb.w0(null, wtb.h5, false));
                                frameLayout.addView(new z76(k86Var.getContext(), paint, k86Var.getContext().getDrawable(R.drawable.filled_limit_boost)), sye.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                                ImageView imageView = new ImageView(k86Var.getContext());
                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                uub.s(imageView, wtb.m6, null, PorterDuff.Mode.SRC_ATOP);
                                frameLayout.addView(imageView, sye.e(24, 24, 17));
                                bf0 bf0Var2 = new bf0(k86Var.getContext());
                                bf0Var2.setRoundRadius(pl.M(30.0f));
                                frameLayout.addView(bf0Var2, sye.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                                ?? frameLayout2 = new FrameLayout(k86Var.getContext());
                                frameLayout2.addView(frameLayout, sye.e(-2, 60, 1));
                                frameLayout2.setClipChildren(false);
                                TextView textView = new TextView(context);
                                textView.setLetterSpacing(0.025f);
                                uub.X(textView, wtb.j5, null);
                                textView.setTextSize(1, 16.0f);
                                frameLayout2.addView(textView, sye.t(-1, -2, 0, 24, 80, 24, 0));
                                pc0 pc0Var = new pc0((stb) null);
                                TLRPC.Chat M0 = ah7.s1(k86Var.a).M0(Long.valueOf(-k86Var.T1.c));
                                pc0Var.p(M0);
                                bf0Var.g(M0, pc0Var);
                                pc0 pc0Var2 = new pc0((stb) null);
                                TLRPC.Chat M02 = ah7.s1(k86Var.a).M0(Long.valueOf(-k86Var.R1));
                                pc0Var2.p(M02);
                                bf0Var2.g(M02, pc0Var2);
                                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                                alertDialog$Builder2.n(frameLayout2);
                                ep9.q("ReplaceBoostChannelDescription", null, 2131745982, new Object[]{M0.title, M02.title}, textView);
                                alertDialog$Builder2.j(qf6.M0(2131745984, null), new v76(k86Var, (byte) 1));
                                alertDialog$Builder2.g(qf6.M0(2131752562, null), new w95(b4));
                                alertDialog$Builder2.o();
                                break;
                            }
                        } else {
                            int i10 = yh1Var.f;
                            if (i10 != 0) {
                                wn0.g(i10);
                                break;
                            }
                        }
                    }
                }
                break;
            case 4:
                rj.x((Context) this.c, qf6.M0(2131750834, null), qf6.M0(2131745223, null), -1L, new k96((u96) this.b, (byte) 0));
                break;
            case 5:
                u96 u96Var = (u96) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (u96Var.e == null) {
                    r96 r96Var = u96Var.f;
                    if (r96Var.e.h) {
                        int i11 = -u96Var.N;
                        u96Var.N = i11;
                        pl.C3(i11, r96Var, null);
                        break;
                    } else {
                        uqb uqbVar = (uqb) view;
                        Switch r3 = uqbVar.e;
                        uqbVar.setChecked(!r3.h);
                        u96Var.r.setVisibility(r3.h ? (byte) 0 : (byte) 8);
                        pl.r(runnableArr[0]);
                        boolean z2 = r3.h;
                        r96 r96Var2 = u96Var.f;
                        if (z2) {
                            r96Var2.setChecked(false);
                            u96Var.f.setCheckBoxIcon(R.drawable.permission_locked);
                            u96Var.h.setText(qf6.M0(2131754186, null));
                            n96 n96Var = new n96(u96Var, (byte) 1);
                            runnableArr[0] = n96Var;
                            pl.f3(n96Var, 60L);
                            break;
                        } else {
                            r96Var2.setCheckBoxIcon(0);
                            u96Var.h.setText(qf6.M0(2131754187, null));
                            n96 n96Var2 = new n96(u96Var, b3);
                            runnableArr[0] = n96Var2;
                            pl.e3(n96Var2);
                            break;
                        }
                    }
                }
                break;
            case 6:
                wg6 wg6Var = (wg6) this.b;
                wg6Var.B0((rg6) this.c);
                qg6 qg6Var = wg6Var.P0;
                if (qg6Var != null) {
                    qg6Var.dismiss();
                    break;
                }
                break;
            case 7:
                gj6 gj6Var = (gj6) this.b;
                Context context2 = (Context) this.c;
                String string = gj6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    psb psbVar = new psb();
                    psbVar.a |= 256;
                    psbVar.b = indexOf;
                    int i12 = lastIndexOf + 1;
                    psbVar.c = i12;
                    spannableStringBuilder.setSpan(new qsb(psbVar, 0), indexOf, i12, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = qf6.M0(2131748471, null);
                SpannableStringBuilder U2 = pl.U2(qf6.M0(2131748475, null));
                int i13 = gj6Var.H;
                int i14 = i13 / 86400;
                int i15 = i13 % 86400;
                int i16 = i15 / 3600;
                int i17 = (i15 % 3600) / 60;
                if (i14 == 0 && i16 == 0) {
                    i17 = Math.max(1, i17);
                }
                if (i14 == 0 || i16 == 0) {
                    c = 0;
                    if (i16 == 0 || i17 == 0) {
                        c2 = 1;
                        a0 = i14 != 0 ? qf6.a0(null, null, 2131748477, qf6.G(i14, "Days", new Object[0])) : i16 != 0 ? qf6.a0(null, null, 2131748477, qf6.G(i14, "Hours", new Object[0])) : qf6.a0(null, null, 2131748477, qf6.G(i17, "Minutes", new Object[0]));
                    } else {
                        c2 = 1;
                        a0 = qf6.a0(null, null, 2131748478, qf6.G(i16, "Hours", new Object[0]), qf6.G(i17, "Minutes", new Object[0]));
                    }
                } else {
                    c = 0;
                    a0 = qf6.a0(null, null, 2131748478, qf6.G(i14, "Days", new Object[0]), qf6.G(i16, "Hours", new Object[0]));
                    c2 = 1;
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[c2] = a0;
                alertDialog$Builder3.a.U = pl.n0(U2, charSequenceArr);
                alertDialog$Builder3.j(qf6.M0(2131748479, null), new p35((Object) gj6Var, (byte) 26));
                alertDialog$Builder3.g(qf6.M0(2131752562, null), null);
                alertDialog$Builder3.o();
                break;
            case 8:
                oj6 oj6Var = (oj6) this.b;
                Context context3 = (Context) this.c;
                tl6 tl6Var = oj6Var.E;
                if (tl6Var.W.getTag() == null) {
                    if (oj6Var.n.has_recovery) {
                        tl6Var.B1(0, true);
                        TLRPC.TL_auth_requestPasswordRecovery tL_auth_requestPasswordRecovery = new TLRPC.TL_auth_requestPasswordRecovery();
                        i = ((e) tl6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_requestPasswordRecovery, new mj6(oj6Var, (byte) 1), 10);
                        break;
                    } else {
                        pl.v1(oj6Var.a);
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                        alertDialog$Builder4.a.S = qf6.M0(2131745783, null);
                        alertDialog$Builder4.a.U = qf6.M0(2131745785, null);
                        alertDialog$Builder4.j(qf6.M0(2131751998, null), null);
                        alertDialog$Builder4.g(qf6.M0(2131745829, null), new p35((Object) oj6Var, (byte) 27));
                        alertDialog$Builder4.o();
                        break;
                    }
                }
                break;
            case 9:
                wk6 wk6Var = (wk6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = wk6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = wk6Var.s0) != null) {
                    wk6Var.v0.q1(bundle3, tL_auth_sentCode, true);
                    break;
                } else if (!wk6Var.g0) {
                    uk6 uk6Var = wk6Var.w;
                    if ((uk6Var == null || uk6Var.getVisibility() == 8) && !wk6Var.l0) {
                        if (wk6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = wk6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = wk6Var.c;
                            tL_auth_reportMissingCode.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tL_auth_reportMissingCode.mnc = networkOperator.substring(3);
                                }
                                i2 = 1;
                            } catch (Exception e) {
                                i2 = 1;
                                ve4.g(e, true);
                            }
                            wk6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = qf6.M0(2131745783, null);
                            Object[] objArr = new Object[i2];
                            objArr[0] = wk6Var.b;
                            alertDialog$Builder5.a.U = pl.U2(qf6.a0(null, null, 2131751402, objArr));
                            alertDialog$Builder5.h(qf6.M0(2131751403, null), new y54(wk6Var, context4, (byte) 26));
                            alertDialog$Builder5.j(qf6.M0(2131751998, null), null);
                            alertDialog$Builder5.g(qf6.M0(2131751405, null), new lk6(wk6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            break;
                        } else if (wk6Var.v0.W.getTag() == null) {
                            wk6Var.v();
                            break;
                        }
                    }
                }
                break;
            case 10:
                sl6 sl6Var = (sl6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = sl6Var.R;
                if (toast != null) {
                    toast.cancel();
                    sl6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i18 = sl6Var.P;
                if (i18 <= 0 || currentTimeMillis - sl6Var.Q <= 1500) {
                    i3 = 0;
                    i4 = i18;
                } else {
                    i3 = 0;
                    sl6Var.P = 0;
                    i4 = 0;
                }
                int i19 = i4 + 1;
                sl6Var.P = i19;
                sl6Var.Q = currentTimeMillis;
                if (i19 >= 5) {
                    sl6Var.P = i3;
                    sl6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(sl6Var.getContext());
                    alertDialog$Builder6.a.S = qf6.M0(2131745199, null);
                    alertDialog$Builder6.e(new String[]{qf6.M0(e21.a ? 2131751596 : 2131751588, null), qf6.M0(2131751570, null)}, new p30(sl6Var, b3));
                    alertDialog$Builder6.o();
                    break;
                } else if (i19 > 1) {
                    Toast makeText = Toast.makeText(context5, qf6.G(5 - i19, "DebugMenuLoginToast", new Object[0]), 0);
                    sl6Var.R = makeText;
                    makeText.show();
                    break;
                }
                break;
            case 11:
                bb7 bb7Var = (bb7) this.b;
                u87 u87Var = (u87) this.c;
                db7 db7Var = bb7Var.d;
                if (!db7Var.d0(u87Var)) {
                    db7Var.getOrCreateStoryViewer().J(db7Var.getParentActivity(), u87Var.l, fcb.a(db7Var.f));
                    break;
                }
                break;
            case 12:
                xq7 xq7Var = (xq7) this.b;
                gq7 gq7Var = (gq7) this.c;
                xq7Var.finishPreviewFragment();
                gq7Var.run();
                break;
            case 13:
                kx7 kx7Var = (kx7) this.b;
                h01 h01Var = (h01) this.c;
                if (!kx7Var.c2) {
                    h01Var.run();
                    break;
                }
                break;
            case 14:
                ny7 ny7Var = (ny7) this.b;
                qic qicVar = (qic) this.c;
                b61 b61Var = ny7Var.m1;
                if (b61Var.e0 && !b61Var.R) {
                    pl.v1(ny7Var.j1);
                    qicVar.a(Long.valueOf(ny7Var.o1));
                    break;
                }
                break;
            case 15:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                passcodeActivity.h.setInputType((atomicBoolean.get() ? es7.Z1 : 128) | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                uub.s(passcodeActivity.s, atomicBoolean.get() ? wtb.l6 : wtb.H6, null, PorterDuff.Mode.SRC_ATOP);
                break;
            case 16:
                ((p) this.b).o0(view, (String) this.c);
                break;
            case 17:
                ob8 ob8Var = (ob8) this.b;
                ly0 ly0Var = (ly0) this.c;
                ((yhb) ob8Var.K1).h(new dq8(ob8Var.D0.f, 14, false));
                ly0Var.dismiss();
                break;
            case 18:
                ob8 ob8Var2 = (ob8) this.b;
                wcb wcbVar = (wcb) this.c;
                hib hibVar = ob8Var2.D0;
                if (wcbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    long longValue = wcbVar.b.longValue();
                    Long l = wcbVar.b;
                    if (longValue >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (!wcbVar.e || (num = wcbVar.d) == null) {
                        hibVar.L(new ProfileActivity(bundle4, null));
                        break;
                    } else {
                        bundle4.putInt("message_id", num.intValue());
                        hibVar.L(new cw1(bundle4));
                        break;
                    }
                } else {
                    u31 Q = new c41(ob8Var2.W0, ob8Var2.v0).Q(R.raw.error, 36, qf6.M0(2131744302, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 19:
                ib8 ib8Var = (ib8) this.b;
                odb odbVar = (odb) this.c;
                ob8 ob8Var3 = ib8Var.x;
                p04 alert = odbVar.getAlert();
                if (alert != null && (jb8Var = ob8Var3.K1) != null) {
                    ((yhb) jb8Var).h(alert);
                    ob8Var3.n1.a();
                    break;
                }
                break;
            case 20:
                rc8 rc8Var = (rc8) this.b;
                stb stbVar = (stb) this.c;
                ArrayList arrayList = rc8Var.B1;
                ArrayList arrayList2 = rc8Var.C1;
                e eVar4 = rc8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = rc8Var.D1;
                if (rc8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(rc8Var.getContext());
                    alertDialog$Builder7.a.S = qf6.M0(2131754437, null);
                    alertDialog$Builder7.g(qf6.M0(2131752562, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{qf6.M0(2131751674, null), qf6.M0(2131754368, null)}, new nc8(rc8Var));
                    alertDialog$Builder7.o();
                    break;
                } else {
                    StringBuilder sb = !tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", jx2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                    int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                    if (lastIndexOf2 >= 0) {
                        tL_userContact_old2.phone = null;
                        int size = arrayList2.size() - 1;
                        while (size >= 0) {
                            ol olVar = (ol) arrayList2.get(size);
                            boolean z3 = olVar.d;
                            int i20 = i6;
                            ?? r4 = olVar.a;
                            if (z3) {
                                if (tL_userContact_old2.phone == null) {
                                    tL_userContact_old2.phone = olVar.c(z);
                                }
                                for (?? r14 = z; r14 < r4.size(); r14++) {
                                    sb.insert(lastIndexOf2, ((String) r4.get(r14)) + "\n");
                                }
                            }
                            size--;
                            i6 = i20;
                            z = false;
                        }
                        i5 = i6;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            ol olVar2 = (ol) arrayList.get(size2);
                            boolean z4 = olVar2.d;
                            ArrayList arrayList3 = olVar2.a;
                            if (z4) {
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
                    } else {
                        i5 = 1;
                    }
                    boolean z5 = eVar4 instanceof cw1;
                    if (z5) {
                        cw1 cw1Var = (cw1) eVar4;
                        if (cw1Var.W7()) {
                            rj.I(rc8Var.getContext(), cw1Var.a(), new hc8(rc8Var), stbVar);
                            break;
                        }
                    }
                    rj.X(rc8Var.a, z5 ? ((cw1) eVar4).a() : 0L, i5, new lm7(rc8Var, b));
                    break;
                }
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                dy5 dy5Var = (dy5) this.c;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.S4 != null) {
                    dy5Var.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof cw1) {
                        ((cw1) eVar5).Y9(photoViewer.S4, false, true);
                    }
                    l11.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, ah7.s1(photoViewer.U).n4.K2.f, false, false);
                    break;
                }
                break;
            case 22:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                Activity activity = (Activity) this.c;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (!photoViewer2.K0() && !photoViewer2.r) {
                    int i21 = photoViewer2.O4;
                    if (i21 >= 0 && i21 < photoViewer2.g7.size()) {
                        Object obj = photoViewer2.g7.get(photoViewer2.O4);
                        if (obj instanceof ms6) {
                            ms6 ms6Var = (ms6) obj;
                            if (!ms6Var.b || ms6Var.d()) {
                                ms6Var.z = Boolean.valueOf(!ms6Var.c());
                                photoViewer2.k1.setPhotoState(ms6Var.c());
                                boolean c3 = ms6Var.c();
                                gk5 gk5Var = photoViewer2.l1;
                                if (gk5Var != null) {
                                    gk5Var.f(true);
                                    photoViewer2.l1 = null;
                                }
                                if (photoViewer2.F != null) {
                                    photoViewer2.l1 = new gk5(photoViewer2.F, 3);
                                    SpannableStringBuilder append = new SpannableStringBuilder("x ").append((CharSequence) qf6.M0(c3 ? 2131746975 : 2131746974, null));
                                    append.setSpan(new no2(c3 ? R.drawable.menu_quality_hd_filled : R.drawable.menu_quality_sd_filled, 0), 0, 1, 33);
                                    photoViewer2.l1.u(append);
                                    photoViewer2.f0.addView(photoViewer2.l1, sye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                                    photoViewer2.l1.setTranslationY(photoViewer2.Q0.getTranslationY());
                                    photoViewer2.l1.p(0.0f, (photoViewer2.k1.getWidth() / 2.0f) + photoViewer2.k1.getX() + photoViewer2.I0.getX());
                                    gk5 gk5Var2 = photoViewer2.l1;
                                    gk5Var2.r0 = new ch(gk5Var2, b2);
                                    gk5Var2.d = 3500L;
                                    gk5Var2.w();
                                }
                                mka.c1 = ms6Var.c();
                                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", mka.c1).apply();
                                break;
                            }
                        }
                    }
                    if (photoViewer2.k1.getTag() == null) {
                        if (photoViewer2.q8) {
                            k3c k3cVar = photoViewer2.n1;
                            if (k3cVar == null) {
                                di8 di8Var = photoViewer2.f0;
                                k3cVar = new k3c(activity);
                                k3cVar.d = new byb(k3cVar, b3);
                                k3cVar.setBackgroundDrawable(wtb.b0(pl.M(3.0f), -871296751));
                                k3cVar.setTextColor(-1);
                                k3cVar.setTextSize(1, 14.0f);
                                k3cVar.setPadding(pl.M(8.0f), pl.M(7.0f), pl.M(8.0f), pl.M(7.0f));
                                k3cVar.setGravity(16);
                                di8Var.addView(k3cVar, sye.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                                k3cVar.setVisibility(8);
                                photoViewer2.n1 = k3cVar;
                            }
                            k3cVar.setText(qf6.M0(2131743222, "VideoQualityIsTooLow"));
                            k3c k3cVar2 = photoViewer2.n1;
                            jkc jkcVar = photoViewer2.k1;
                            byb bybVar = k3cVar2.d;
                            if (jkcVar != null) {
                                k3cVar2.a = jkcVar;
                                k3cVar2.a();
                                k3cVar2.c = true;
                                pl.r(bybVar);
                                pl.f3(bybVar, 2000L);
                                ViewPropertyAnimator viewPropertyAnimator = k3cVar2.b;
                                if (viewPropertyAnimator != null) {
                                    viewPropertyAnimator.setListener(null);
                                    k3cVar2.b.cancel();
                                    k3cVar2.b = null;
                                }
                                if (k3cVar2.getVisibility() != 0) {
                                    k3cVar2.setAlpha(0.0f);
                                    k3cVar2.setVisibility(0);
                                    ViewPropertyAnimator listener = k3cVar2.animate().setDuration(300L).alpha(1.0f).setListener(null);
                                    k3cVar2.b = listener;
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
            case 23:
                p82.u0((cw1) this.c, 41026, new lm7((dm8) this.b, (byte) 15), null);
                break;
            case 24:
                ((dy5) this.b).N((dy5) this.c);
                break;
            case 25:
                a(view);
                break;
            case 26:
                b(view);
                break;
            case 27:
                c(view);
                break;
            case 28:
                d(view);
                break;
            default:
                l29 l29Var = (l29) this.b;
                y54 y54Var = (y54) this.c;
                if (l29Var.K.getTag() == null) {
                    int max = (int) Math.max(1.0f, l29Var.getValue());
                    wg6 wg6Var2 = (wg6) y54Var.b;
                    TLRPC.User user = (TLRPC.User) y54Var.c;
                    if (wg6Var2.getLocationController().h(wg6Var2.m0) == null) {
                        AlertDialog$Builder alertDialog$Builder8 = new AlertDialog$Builder(wg6Var2.getParentActivity());
                        alertDialog$Builder8.a.S = qf6.M0(2131745166, null);
                        alertDialog$Builder8.a.U = qf6.M0(2131745167, null);
                        alertDialog$Builder8.j(qf6.M0(2131745168, null), new kf(wg6Var2, user, max, r5));
                        alertDialog$Builder8.g(qf6.M0(2131752562, null), null);
                        wg6Var2.showDialog(alertDialog$Builder8.a);
                    } else {
                        wg6Var2.O.M = true;
                        wg6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                        wg6Var2.r0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        wg6Var2.getLocationController().o(max, wg6Var2.m0, true);
                        z = true;
                    }
                    if (z) {
                        l29Var.a();
                        break;
                    }
                }
                break;
        }
    }
}
