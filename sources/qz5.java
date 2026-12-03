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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qz5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qz5(Object obj, Object obj2, byte b) {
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
        int i = num.intValue() == 0 ? 30 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? ds7.L2 : num.intValue() == 3 ? 365 : num.intValue() == 4 ? 548 : num.intValue() == 5 ? 730 : 0;
        pd pdVar = new pd(3, null, privacySettingsActivity.getParentActivity());
        pdVar.j0 = false;
        pdVar.show();
        TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
        TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
        setaccountttl.ttl = tL_accountDaysTTL;
        tL_accountDaysTTL.days = i;
        privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new ss8(privacySettingsActivity, pdVar, setaccountttl, b));
    }

    private final void b(View view) {
        gt8 gt8Var = (gt8) this.b;
        k79 k79Var = (k79) this.c;
        boolean z = gt8Var.w;
        gt8Var.w = !z;
        if (z) {
            k79Var.I(69);
            k79Var.L(99);
        } else {
            k79Var.I(36);
            k79Var.L(69);
        }
        k79Var.start();
    }

    private final void c(View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.c;
        RectF rectF = ProfileActivity.Z6;
        t31.e();
        k11.u(profileActivity.getParentActivity(), tL_collectibleInfo.url);
    }

    private final void d(View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.c;
        RectF rectF = ProfileActivity.Z6;
        long j = profileActivity.e1;
        long j2 = profileActivity.E1;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = chat.default_banned_rights;
        TLRPC.ChannelParticipant channelParticipant = profileActivity.H2;
        gf2 gf2Var = new gf2(j, j2, null, tL_chatBannedRights, channelParticipant != null ? channelParticipant.banned_rights : null, "", 1, true, false, null);
        gf2Var.Y0 = new ov8(profileActivity, chat, gf2Var);
        profileActivity.presentFragment(gf2Var);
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
        ib8 ib8Var;
        byte b;
        byte b2 = 14;
        byte b3 = 6;
        byte b4 = 2;
        boolean z = false;
        byte b5 = 1;
        switch (this.a) {
            case 0:
                xz5 xz5Var = (xz5) this.b;
                vz5 vz5Var = (vz5) this.c;
                TLRPC.InputPeer j1 = yg7.s1(xz5Var.a).j1(s87.B1(xz5Var.s1));
                if (xz5Var.r1 != 2) {
                    xz5Var.u1 = j1;
                } else if (xz5Var.s1 != xz5Var.t1) {
                    vz5Var.a(j1, xz5Var.o1.size() > 1, false, false);
                }
                xz5Var.dismiss();
                break;
            case 1:
                j16 j16Var = (j16) this.b;
                e eVar = (e) this.c;
                j16Var.R.dismiss();
                if (j16Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i5 = j16Var.d0;
                    if (i5 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i5 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    rl3 rl3Var = new rl3(bundle);
                    rl3Var.E2 = new x54(j16Var, rl3Var, (byte) 9);
                    eVar.presentFragment(rl3Var);
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, j16Var.d0);
                    b71 b71Var = new b71(bundle2);
                    b71Var.d = j16Var.g0;
                    b71Var.Z();
                    eVar.presentFragment(b71Var);
                    break;
                }
            case 2:
                lf6[] lf6VarArr = (lf6[]) this.b;
                y26[] y26VarArr = (y26[]) this.c;
                String str = LaunchActivity.C1;
                Integer num2 = (Integer) view.getTag();
                lf6VarArr[0] = ((y26) view).getCurrentLocale();
                int i6 = 0;
                while (i6 < 2) {
                    y26VarArr[i6].a.a(i6 == num2.intValue(), true);
                    i6++;
                }
                break;
            case 3:
                i86 i86Var = (i86) this.b;
                Context context = (Context) this.c;
                e eVar2 = i86Var.B2;
                int i7 = i86Var.Y1;
                if (i7 != 11 && i7 != 34) {
                    byte b6 = 21;
                    byte b7 = 25;
                    byte b8 = 20;
                    if (i7 != 19 && i7 != 32 && !i86Var.e1()) {
                        if (i7 != 18 && i7 != 20 && i7 != 24 && i7 != 25 && i7 != 26 && i7 != 29 && i7 != 22 && i7 != 23 && i7 != 21 && i7 != 27 && i7 != 28 && i7 != 30 && i7 != 35) {
                            if (!xgc.h(i86Var.a).p() && !yg7.s1(i86Var.a).L3() && !i86Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, i86.g1(i7)));
                                    i86Var.dismiss();
                                    break;
                                }
                            } else {
                                i86Var.dismiss();
                                break;
                            }
                        } else {
                            ol.g(i86Var.W0());
                            i86Var.dismiss();
                            break;
                        }
                    } else {
                        xh1 xh1Var = i86Var.T1;
                        if (xh1Var.b) {
                            if (!xgc.h(i86Var.a).p() || !lo0.k()) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, i86Var.H0, context);
                                alertDialog$Builder.a.S = of6.M0(2131746748, null);
                                alertDialog$Builder.a.U = ol.T2(of6.M0(i86Var.d1() ? 2131746746 : 2131746747, null));
                                alertDialog$Builder.j(of6.M0(2131752109, null), new t76(i86Var, (byte) 0));
                                alertDialog$Builder.g(of6.M0(2131752562, null), new u95(b8));
                                alertDialog$Builder.o();
                                break;
                            } else {
                                vn0.i(i86Var.R1, i86Var);
                                break;
                            }
                        } else if (xh1Var.a) {
                            if (xh1Var.c == 0) {
                                if (!xh1Var.e || !lo0.k()) {
                                    i86Var.U0();
                                    break;
                                } else {
                                    i86Var.W1 = true;
                                    i86Var.o2.e0 = false;
                                    e eVar3 = i86Var.n1;
                                    xh1 xh1Var2 = i86Var.T1;
                                    ra9 ra9Var = new ra9(eVar3, xh1Var2.h, xh1Var2.k);
                                    ra9Var.show();
                                    ra9Var.G0 = new o1(i86Var, b7);
                                    break;
                                }
                            } else {
                                ?? frameLayout = new FrameLayout(i86Var.getContext());
                                af0 af0Var = new af0(i86Var.getContext());
                                af0Var.setRoundRadius(ol.M(30.0f));
                                frameLayout.addView(af0Var, sye.c(60.0f, 60));
                                frameLayout.setClipChildren(false);
                                Paint paint = new Paint(1);
                                paint.setColor(wtb.w0(null, wtb.h5, false));
                                frameLayout.addView(new x76(i86Var.getContext(), paint, i86Var.getContext().getDrawable(R.drawable.filled_limit_boost)), sye.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                                ImageView imageView = new ImageView(i86Var.getContext());
                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                uub.s(imageView, wtb.m6, null, PorterDuff.Mode.SRC_ATOP);
                                frameLayout.addView(imageView, sye.e(24, 24, 17));
                                af0 af0Var2 = new af0(i86Var.getContext());
                                af0Var2.setRoundRadius(ol.M(30.0f));
                                frameLayout.addView(af0Var2, sye.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                                ?? frameLayout2 = new FrameLayout(i86Var.getContext());
                                frameLayout2.addView(frameLayout, sye.e(-2, 60, 1));
                                frameLayout2.setClipChildren(false);
                                TextView textView = new TextView(context);
                                textView.setLetterSpacing(0.025f);
                                uub.X(textView, wtb.j5, null);
                                textView.setTextSize(1, 16.0f);
                                frameLayout2.addView(textView, sye.t(-1, -2, 0, 24, 80, 24, 0));
                                oc0 oc0Var = new oc0((rtb) null);
                                TLRPC.Chat M0 = yg7.s1(i86Var.a).M0(Long.valueOf(-i86Var.T1.c));
                                oc0Var.p(M0);
                                af0Var.g(M0, oc0Var);
                                oc0 oc0Var2 = new oc0((rtb) null);
                                TLRPC.Chat M02 = yg7.s1(i86Var.a).M0(Long.valueOf(-i86Var.R1));
                                oc0Var2.p(M02);
                                af0Var2.g(M02, oc0Var2);
                                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                                alertDialog$Builder2.n(frameLayout2);
                                cn9.r("ReplaceBoostChannelDescription", null, 2131745984, new Object[]{M0.title, M02.title}, textView);
                                alertDialog$Builder2.j(of6.M0(2131745986, null), new t76(i86Var, (byte) 1));
                                alertDialog$Builder2.g(of6.M0(2131752562, null), new u95(b6));
                                alertDialog$Builder2.o();
                                break;
                            }
                        } else {
                            int i8 = xh1Var.f;
                            if (i8 != 0) {
                                vn0.g(i8);
                                break;
                            }
                        }
                    }
                }
                break;
            case 4:
                qj.x((Context) this.c, of6.M0(2131750834, null), of6.M0(2131745225, null), -1L, new i96((s96) this.b, (byte) 0));
                break;
            case 5:
                s96 s96Var = (s96) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (s96Var.e == null) {
                    p96 p96Var = s96Var.f;
                    if (p96Var.e.h) {
                        int i9 = -s96Var.N;
                        s96Var.N = i9;
                        ol.B3(i9, p96Var, null);
                        break;
                    } else {
                        tqb tqbVar = (tqb) view;
                        Switch r3 = tqbVar.e;
                        tqbVar.setChecked(!r3.h);
                        s96Var.r.setVisibility(r3.h ? (byte) 0 : (byte) 8);
                        ol.r(runnableArr[0]);
                        boolean z2 = r3.h;
                        p96 p96Var2 = s96Var.f;
                        if (z2) {
                            p96Var2.setChecked(false);
                            s96Var.f.setCheckBoxIcon(R.drawable.permission_locked);
                            s96Var.h.setText(of6.M0(2131754186, null));
                            l96 l96Var = new l96(s96Var, (byte) 1);
                            runnableArr[0] = l96Var;
                            ol.e3(l96Var, 60L);
                            break;
                        } else {
                            p96Var2.setCheckBoxIcon(0);
                            s96Var.h.setText(of6.M0(2131754187, null));
                            l96 l96Var2 = new l96(s96Var, b4);
                            runnableArr[0] = l96Var2;
                            ol.d3(l96Var2);
                            break;
                        }
                    }
                }
                break;
            case 6:
                ug6 ug6Var = (ug6) this.b;
                ug6Var.B0((pg6) this.c);
                og6 og6Var = ug6Var.P0;
                if (og6Var != null) {
                    og6Var.dismiss();
                    break;
                }
                break;
            case 7:
                ej6 ej6Var = (ej6) this.b;
                Context context2 = (Context) this.c;
                String string = ej6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    osb osbVar = new osb();
                    osbVar.a |= 256;
                    osbVar.b = indexOf;
                    int i10 = lastIndexOf + 1;
                    osbVar.c = i10;
                    spannableStringBuilder.setSpan(new psb(osbVar, 0), indexOf, i10, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = of6.M0(2131748471, null);
                SpannableStringBuilder T2 = ol.T2(of6.M0(2131748475, null));
                int i11 = ej6Var.H;
                int i12 = i11 / 86400;
                int i13 = i11 % 86400;
                int i14 = i13 / 3600;
                int i15 = (i13 % 3600) / 60;
                if (i12 == 0 && i14 == 0) {
                    i15 = Math.max(1, i15);
                }
                if (i12 == 0 || i14 == 0) {
                    c = 0;
                    if (i14 == 0 || i15 == 0) {
                        c2 = 1;
                        a0 = i12 != 0 ? of6.a0(null, null, 2131748477, of6.G(i12, "Days", new Object[0])) : i14 != 0 ? of6.a0(null, null, 2131748477, of6.G(i12, "Hours", new Object[0])) : of6.a0(null, null, 2131748477, of6.G(i15, "Minutes", new Object[0]));
                    } else {
                        c2 = 1;
                        a0 = of6.a0(null, null, 2131748478, of6.G(i14, "Hours", new Object[0]), of6.G(i15, "Minutes", new Object[0]));
                    }
                } else {
                    c = 0;
                    a0 = of6.a0(null, null, 2131748478, of6.G(i12, "Days", new Object[0]), of6.G(i14, "Hours", new Object[0]));
                    c2 = 1;
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[c2] = a0;
                alertDialog$Builder3.a.U = ol.n0(T2, charSequenceArr);
                alertDialog$Builder3.j(of6.M0(2131748479, null), new n35((Object) ej6Var, (byte) 26));
                alertDialog$Builder3.g(of6.M0(2131752562, null), null);
                alertDialog$Builder3.o();
                break;
            case 8:
                mj6 mj6Var = (mj6) this.b;
                Context context3 = (Context) this.c;
                rl6 rl6Var = mj6Var.E;
                if (rl6Var.W.getTag() == null) {
                    if (mj6Var.n.has_recovery) {
                        rl6Var.B1(0, true);
                        TLRPC.TL_auth_requestPasswordRecovery tL_auth_requestPasswordRecovery = new TLRPC.TL_auth_requestPasswordRecovery();
                        i = ((e) rl6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_requestPasswordRecovery, new kj6(mj6Var, (byte) 1), 10);
                        break;
                    } else {
                        ol.u1(mj6Var.a);
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                        alertDialog$Builder4.a.S = of6.M0(2131745785, null);
                        alertDialog$Builder4.a.U = of6.M0(2131745787, null);
                        alertDialog$Builder4.j(of6.M0(2131751998, null), null);
                        alertDialog$Builder4.g(of6.M0(2131745831, null), new n35((Object) mj6Var, (byte) 27));
                        alertDialog$Builder4.o();
                        break;
                    }
                }
                break;
            case 9:
                uk6 uk6Var = (uk6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = uk6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = uk6Var.s0) != null) {
                    uk6Var.v0.q1(bundle3, tL_auth_sentCode, true);
                    break;
                } else if (!uk6Var.g0) {
                    sk6 sk6Var = uk6Var.w;
                    if ((sk6Var == null || sk6Var.getVisibility() == 8) && !uk6Var.l0) {
                        if (uk6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = uk6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = uk6Var.c;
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
                                ue4.g(e, true);
                            }
                            uk6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = of6.M0(2131745785, null);
                            Object[] objArr = new Object[i2];
                            objArr[0] = uk6Var.b;
                            alertDialog$Builder5.a.U = ol.T2(of6.a0(null, null, 2131751402, objArr));
                            alertDialog$Builder5.h(of6.M0(2131751403, null), new x54(uk6Var, context4, (byte) 26));
                            alertDialog$Builder5.j(of6.M0(2131751998, null), null);
                            alertDialog$Builder5.g(of6.M0(2131751405, null), new jk6(uk6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            break;
                        } else if (uk6Var.v0.W.getTag() == null) {
                            uk6Var.v();
                            break;
                        }
                    }
                }
                break;
            case 10:
                ql6 ql6Var = (ql6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = ql6Var.R;
                if (toast != null) {
                    toast.cancel();
                    ql6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i16 = ql6Var.P;
                if (i16 <= 0 || currentTimeMillis - ql6Var.Q <= 1500) {
                    i3 = 0;
                    i4 = i16;
                } else {
                    i3 = 0;
                    ql6Var.P = 0;
                    i4 = 0;
                }
                int i17 = i4 + 1;
                ql6Var.P = i17;
                ql6Var.Q = currentTimeMillis;
                if (i17 >= 5) {
                    ql6Var.P = i3;
                    ql6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(ql6Var.getContext());
                    alertDialog$Builder6.a.S = of6.M0(2131745201, null);
                    alertDialog$Builder6.e(new String[]{of6.M0(d21.a ? 2131751596 : 2131751588, null), of6.M0(2131751570, null)}, new o30(ql6Var, b4));
                    alertDialog$Builder6.o();
                    break;
                } else if (i17 > 1) {
                    Toast makeText = Toast.makeText(context5, of6.G(5 - i17, "DebugMenuLoginToast", new Object[0]), 0);
                    ql6Var.R = makeText;
                    makeText.show();
                    break;
                }
                break;
            case 11:
                za7 za7Var = (za7) this.b;
                s87 s87Var = (s87) this.c;
                bb7 bb7Var = za7Var.d;
                if (!bb7Var.d0(s87Var)) {
                    bb7Var.getOrCreateStoryViewer().J(bb7Var.getParentActivity(), s87Var.l, ecb.a(bb7Var.f));
                    break;
                }
                break;
            case 12:
                wq7 wq7Var = (wq7) this.b;
                fq7 fq7Var = (fq7) this.c;
                wq7Var.finishPreviewFragment();
                fq7Var.run();
                break;
            case 13:
                jx7 jx7Var = (jx7) this.b;
                g01 g01Var = (g01) this.c;
                if (!jx7Var.c2) {
                    g01Var.run();
                    break;
                }
                break;
            case 14:
                my7 my7Var = (my7) this.b;
                pic picVar = (pic) this.c;
                a61 a61Var = my7Var.m1;
                if (a61Var.e0 && !a61Var.R) {
                    ol.u1(my7Var.j1);
                    picVar.a(Long.valueOf(my7Var.o1));
                    break;
                }
                break;
            case 15:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                passcodeActivity.h.setInputType((atomicBoolean.get() ? ds7.Z1 : 128) | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                uub.s(passcodeActivity.s, atomicBoolean.get() ? wtb.l6 : wtb.H6, null, PorterDuff.Mode.SRC_ATOP);
                break;
            case 16:
                ((p) this.b).o0(view, (String) this.c);
                break;
            case 17:
                nb8 nb8Var = (nb8) this.b;
                ky0 ky0Var = (ky0) this.c;
                ((xhb) nb8Var.K1).h(new cq8(nb8Var.D0.f, 14, false));
                ky0Var.dismiss();
                break;
            case 18:
                nb8 nb8Var2 = (nb8) this.b;
                vcb vcbVar = (vcb) this.c;
                gib gibVar = nb8Var2.D0;
                if (vcbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    long longValue = vcbVar.b.longValue();
                    Long l = vcbVar.b;
                    if (longValue >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (!vcbVar.e || (num = vcbVar.d) == null) {
                        gibVar.L(new ProfileActivity(bundle4, null));
                        break;
                    } else {
                        bundle4.putInt("message_id", num.intValue());
                        gibVar.L(new bw1(bundle4));
                        break;
                    }
                } else {
                    t31 Q = new b41(nb8Var2.W0, nb8Var2.v0).Q(R.raw.error, 36, of6.M0(2131744304, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 19:
                hb8 hb8Var = (hb8) this.b;
                ndb ndbVar = (ndb) this.c;
                nb8 nb8Var3 = hb8Var.x;
                o04 alert = ndbVar.getAlert();
                if (alert != null && (ib8Var = nb8Var3.K1) != null) {
                    ((xhb) ib8Var).h(alert);
                    nb8Var3.n1.a();
                    break;
                }
                break;
            case 20:
                qc8 qc8Var = (qc8) this.b;
                rtb rtbVar = (rtb) this.c;
                ArrayList arrayList = qc8Var.B1;
                ArrayList arrayList2 = qc8Var.C1;
                e eVar4 = qc8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = qc8Var.D1;
                if (qc8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(qc8Var.getContext());
                    alertDialog$Builder7.a.S = of6.M0(2131754437, null);
                    alertDialog$Builder7.g(of6.M0(2131752562, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{of6.M0(2131751674, null), of6.M0(2131754368, null)}, new mc8(qc8Var));
                    alertDialog$Builder7.o();
                    break;
                } else {
                    StringBuilder sb = !tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", ix2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                    int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                    if (lastIndexOf2 >= 0) {
                        tL_userContact_old2.phone = null;
                        int size = arrayList2.size() - 1;
                        while (size >= 0) {
                            nl nlVar = (nl) arrayList2.get(size);
                            boolean z3 = nlVar.d;
                            byte b9 = b5;
                            ?? r4 = nlVar.a;
                            if (z3) {
                                if (tL_userContact_old2.phone == null) {
                                    tL_userContact_old2.phone = nlVar.c(z);
                                }
                                for (?? r14 = z; r14 < r4.size(); r14++) {
                                    sb.insert(lastIndexOf2, ((String) r4.get(r14)) + "\n");
                                }
                            }
                            size--;
                            b5 = b9;
                            z = false;
                        }
                        b = b5;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            nl nlVar2 = (nl) arrayList.get(size2);
                            boolean z4 = nlVar2.d;
                            ArrayList arrayList3 = nlVar2.a;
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
                        b = 1;
                    }
                    boolean z5 = eVar4 instanceof bw1;
                    if (z5) {
                        bw1 bw1Var = (bw1) eVar4;
                        if (bw1Var.W7()) {
                            qj.I(qc8Var.getContext(), bw1Var.a(), new gc8(qc8Var), rtbVar);
                            break;
                        }
                    }
                    qj.X(qc8Var.a, z5 ? ((bw1) eVar4).a() : 0L, b, new km7(qc8Var, b2));
                    break;
                }
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                by5 by5Var = (by5) this.c;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.S4 != null) {
                    by5Var.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof bw1) {
                        ((bw1) eVar5).Y9(photoViewer.S4, false, true);
                    }
                    k11.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, yg7.s1(photoViewer.U).l4.K2.f, false, false);
                    break;
                }
                break;
            case 22:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                Activity activity = (Activity) this.c;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (!photoViewer2.K0() && !photoViewer2.r) {
                    int i18 = photoViewer2.O4;
                    if (i18 >= 0 && i18 < photoViewer2.g7.size()) {
                        Object obj = photoViewer2.g7.get(photoViewer2.O4);
                        if (obj instanceof ks6) {
                            ks6 ks6Var = (ks6) obj;
                            if (!ks6Var.b || ks6Var.d()) {
                                ks6Var.z = Boolean.valueOf(!ks6Var.c());
                                photoViewer2.k1.setPhotoState(ks6Var.c());
                                boolean c3 = ks6Var.c();
                                ek5 ek5Var = photoViewer2.l1;
                                if (ek5Var != null) {
                                    ek5Var.f(true);
                                    photoViewer2.l1 = null;
                                }
                                if (photoViewer2.F != null) {
                                    photoViewer2.l1 = new ek5(photoViewer2.F, 3);
                                    SpannableStringBuilder append = new SpannableStringBuilder("x ").append((CharSequence) of6.M0(c3 ? 2131746975 : 2131746974, null));
                                    append.setSpan(new mo2(c3 ? R.drawable.menu_quality_hd_filled : R.drawable.menu_quality_sd_filled, 0), 0, 1, 33);
                                    photoViewer2.l1.u(append);
                                    photoViewer2.f0.addView(photoViewer2.l1, sye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                                    photoViewer2.l1.setTranslationY(photoViewer2.Q0.getTranslationY());
                                    photoViewer2.l1.p(0.0f, (photoViewer2.k1.getWidth() / 2.0f) + photoViewer2.k1.getX() + photoViewer2.I0.getX());
                                    ek5 ek5Var2 = photoViewer2.l1;
                                    ek5Var2.r0 = new bh(ek5Var2, b3);
                                    ek5Var2.d = 3500L;
                                    ek5Var2.w();
                                }
                                lka.c1 = ks6Var.c();
                                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", lka.c1).apply();
                                break;
                            }
                        }
                    }
                    if (photoViewer2.k1.getTag() == null) {
                        if (photoViewer2.q8) {
                            j3c j3cVar = photoViewer2.n1;
                            if (j3cVar == null) {
                                ci8 ci8Var = photoViewer2.f0;
                                j3cVar = new j3c(activity);
                                j3cVar.d = new cyb(j3cVar, b5);
                                j3cVar.setBackgroundDrawable(wtb.b0(ol.M(3.0f), -871296751));
                                j3cVar.setTextColor(-1);
                                j3cVar.setTextSize(1, 14.0f);
                                j3cVar.setPadding(ol.M(8.0f), ol.M(7.0f), ol.M(8.0f), ol.M(7.0f));
                                j3cVar.setGravity(16);
                                ci8Var.addView(j3cVar, sye.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                                j3cVar.setVisibility(8);
                                photoViewer2.n1 = j3cVar;
                            }
                            j3cVar.setText(of6.M0(2131743224, "VideoQualityIsTooLow"));
                            j3c j3cVar2 = photoViewer2.n1;
                            ikc ikcVar = photoViewer2.k1;
                            cyb cybVar = j3cVar2.d;
                            if (ikcVar != null) {
                                j3cVar2.a = ikcVar;
                                j3cVar2.a();
                                j3cVar2.c = true;
                                ol.r(cybVar);
                                ol.e3(cybVar, 2000L);
                                ViewPropertyAnimator viewPropertyAnimator = j3cVar2.b;
                                if (viewPropertyAnimator != null) {
                                    viewPropertyAnimator.setListener(null);
                                    j3cVar2.b.cancel();
                                    j3cVar2.b = null;
                                }
                                if (j3cVar2.getVisibility() != 0) {
                                    j3cVar2.setAlpha(0.0f);
                                    j3cVar2.setVisibility(0);
                                    ViewPropertyAnimator listener = j3cVar2.animate().setDuration(300L).alpha(1.0f).setListener(null);
                                    j3cVar2.b = listener;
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
                o82.u0((bw1) this.c, 41026, new km7((cm8) this.b, (byte) 15), null);
                break;
            case 24:
                ((by5) this.b).N((by5) this.c);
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
                k29 k29Var = (k29) this.b;
                x54 x54Var = (x54) this.c;
                if (k29Var.K.getTag() == null) {
                    int max = (int) Math.max(1.0f, k29Var.getValue());
                    ug6 ug6Var2 = (ug6) x54Var.b;
                    TLRPC.User user = (TLRPC.User) x54Var.c;
                    if (ug6Var2.getLocationController().h(ug6Var2.m0) == null) {
                        AlertDialog$Builder alertDialog$Builder8 = new AlertDialog$Builder(ug6Var2.getParentActivity());
                        alertDialog$Builder8.a.S = of6.M0(2131745168, null);
                        alertDialog$Builder8.a.U = of6.M0(2131745169, null);
                        alertDialog$Builder8.j(of6.M0(2131745170, null), new jf(ug6Var2, user, max, r5));
                        alertDialog$Builder8.g(of6.M0(2131752562, null), null);
                        ug6Var2.showDialog(alertDialog$Builder8.a);
                    } else {
                        ug6Var2.O.M = true;
                        ug6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                        ug6Var2.r0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        ug6Var2.getLocationController().o(max, ug6Var2.m0, true);
                        z = true;
                    }
                    if (z) {
                        k29Var.a();
                        break;
                    }
                }
                break;
        }
    }
}
