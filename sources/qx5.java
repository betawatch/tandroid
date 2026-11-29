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
import java.net.URLEncoder;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qx5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qx5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(View view) {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Activity activity = (Activity) this.c;
        Drawable[] drawableArr = PhotoViewer.e9;
        if (photoViewer.K0() || photoViewer.r) {
            return;
        }
        int i = photoViewer.O4;
        byte b = 0;
        if (i >= 0 && i < photoViewer.g7.size()) {
            Object obj = photoViewer.g7.get(photoViewer.O4);
            if (obj instanceof lq6) {
                lq6 lq6Var = (lq6) obj;
                if (!lq6Var.b || lq6Var.d()) {
                    lq6Var.z = Boolean.valueOf(!lq6Var.c());
                    photoViewer.k1.setPhotoState(lq6Var.c());
                    boolean c = lq6Var.c();
                    ei5 ei5Var = photoViewer.l1;
                    if (ei5Var != null) {
                        ei5Var.f(true);
                        photoViewer.l1 = null;
                    }
                    if (photoViewer.F != null) {
                        photoViewer.l1 = new ei5(photoViewer.F, 3);
                        SpannableStringBuilder append = new SpannableStringBuilder("x ").append((CharSequence) nd6.M0(c ? 2131746956 : 2131746955, null));
                        append.setSpan(new do2(c ? R.drawable.menu_quality_hd_filled : R.drawable.menu_quality_sd_filled, 0), 0, 1, 33);
                        photoViewer.l1.u(append);
                        photoViewer.f0.addView(photoViewer.l1, dve.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                        photoViewer.l1.setTranslationY(photoViewer.Q0.getTranslationY());
                        photoViewer.l1.p(0.0f, (photoViewer.k1.getWidth() / 2.0f) + photoViewer.k1.getX() + photoViewer.I0.getX());
                        ei5 ei5Var2 = photoViewer.l1;
                        ei5Var2.r0 = new uh(ei5Var2, (byte) 6);
                        ei5Var2.d = 3500L;
                        ei5Var2.w();
                    }
                    rha.d1 = lq6Var.c();
                    a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", rha.d1).apply();
                    return;
                }
            }
        }
        if (photoViewer.k1.getTag() != null) {
            photoViewer.h2(true);
            photoViewer.x1(1);
            return;
        }
        if (photoViewer.q8) {
            m0c m0cVar = photoViewer.n1;
            if (m0cVar == null) {
                kf8 kf8Var = photoViewer.f0;
                m0cVar = new m0c(activity);
                m0cVar.d = new l0c(m0cVar, b);
                m0cVar.setBackgroundDrawable(brb.b0(hm.L(3.0f), -871296751));
                m0cVar.setTextColor(-1);
                m0cVar.setTextSize(1, 14.0f);
                m0cVar.setPadding(hm.L(8.0f), hm.L(7.0f), hm.L(8.0f), hm.L(7.0f));
                m0cVar.setGravity(16);
                kf8Var.addView(m0cVar, dve.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                m0cVar.setVisibility(8);
                photoViewer.n1 = m0cVar;
            }
            m0cVar.setText(nd6.M0(2131743206, "VideoQualityIsTooLow"));
            m0c m0cVar2 = photoViewer.n1;
            khc khcVar = photoViewer.k1;
            l0c l0cVar = m0cVar2.d;
            if (khcVar != null) {
                m0cVar2.a = khcVar;
                m0cVar2.a();
                m0cVar2.c = true;
                hm.r(l0cVar);
                hm.d3(l0cVar, 2000L);
                ViewPropertyAnimator viewPropertyAnimator = m0cVar2.b;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.setListener(null);
                    m0cVar2.b.cancel();
                    m0cVar2.b = null;
                }
                if (m0cVar2.getVisibility() != 0) {
                    m0cVar2.setAlpha(0.0f);
                    m0cVar2.setVisibility(0);
                    ViewPropertyAnimator listener = m0cVar2.animate().setDuration(300L).alpha(1.0f).setListener(null);
                    m0cVar2.b = listener;
                    listener.start();
                }
            }
        }
    }

    private final void b(View view) {
        boolean z;
        qz8 qz8Var = (qz8) this.b;
        z44 z44Var = (z44) this.c;
        if (qz8Var.K.getTag() == null) {
            int max = (int) Math.max(1.0f, qz8Var.getValue());
            te6 te6Var = (te6) z44Var.b;
            TLRPC.User user = (TLRPC.User) z44Var.c;
            if (te6Var.getLocationController().h(te6Var.m0) == null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(te6Var.getParentActivity());
                String M0 = nd6.M0(2131745149, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131745150, null);
                alertDialog$Builder.j(nd6.M0(2131745151, null), new cg((Object) te6Var, (Object) user, max, (byte) 8));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                te6Var.showDialog(ieVar);
                z = false;
            } else {
                te6Var.O.M = true;
                te6Var.c.setImageResource(R.drawable.msg_location_alert2);
                te6Var.r0().k(0L, 24, Integer.valueOf(max), user, null, null);
                te6Var.getLocationController().o(max, te6Var.m0, true);
                z = true;
            }
            if (z) {
                qz8Var.a();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10, types: [int] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r2v16, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v23, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r5v16, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r5v66, types: [java.util.ArrayList] */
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
        s88 s88Var;
        int i5;
        String str;
        byte b = 14;
        byte b2 = 15;
        byte b3 = 2;
        boolean z = false;
        boolean z2 = false;
        int i6 = 1;
        switch (this.a) {
            case 0:
                xx5 xx5Var = (xx5) this.b;
                vx5 vx5Var = (vx5) this.c;
                TLRPC.InputPeer k1 = ye7.t1(xx5Var.a).k1(s67.B1(xx5Var.w1));
                if (xx5Var.v1 != 2) {
                    xx5Var.y1 = k1;
                } else if (xx5Var.w1 != xx5Var.x1) {
                    vx5Var.a(k1, xx5Var.s1.size() > 1, false, false);
                }
                xx5Var.dismiss();
                break;
            case 1:
                kz5 kz5Var = (kz5) this.b;
                e eVar = (e) this.c;
                kz5Var.R.dismiss();
                if (kz5Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i7 = kz5Var.d0;
                    if (i7 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i7 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    bl3 bl3Var = new bl3(bundle);
                    bl3Var.E2 = new z44(kz5Var, bl3Var, (byte) 9);
                    eVar.presentFragment(bl3Var);
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, kz5Var.d0);
                    d71 d71Var = new d71(bundle2);
                    d71Var.d = kz5Var.g0;
                    d71Var.Z();
                    eVar.presentFragment(d71Var);
                    break;
                }
            case 2:
                ld6[] ld6VarArr = (ld6[]) this.b;
                z06[] z06VarArr = (z06[]) this.c;
                String str2 = LaunchActivity.C1;
                Integer num2 = (Integer) view.getTag();
                ld6VarArr[0] = ((z06) view).getCurrentLocale();
                int i8 = 0;
                while (i8 < 2) {
                    z06VarArr[i8].a.a(i8 == num2.intValue(), true);
                    i8++;
                }
                break;
            case 3:
                j66 j66Var = (j66) this.b;
                Context context = (Context) this.c;
                e eVar2 = j66Var.F2;
                int i9 = j66Var.c2;
                if (i9 != 11 && i9 != 34) {
                    byte b4 = 24;
                    if (i9 != 19 && i9 != 32 && !j66Var.k1()) {
                        if (i9 != 18 && i9 != 20 && i9 != 24 && i9 != 25 && i9 != 26 && i9 != 29 && i9 != 22 && i9 != 23 && i9 != 21 && i9 != 27 && i9 != 28 && i9 != 30 && i9 != 35) {
                            if (!aec.h(j66Var.a).p() && !ye7.t1(j66Var.a).N3() && !j66Var.I2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, j66.m1(i9)));
                                    j66Var.dismiss();
                                    break;
                                }
                            } else {
                                j66Var.dismiss();
                                break;
                            }
                        } else {
                            hm.g(j66Var.c1());
                            j66Var.dismiss();
                            break;
                        }
                    } else {
                        wh1 wh1Var = j66Var.X1;
                        if (wh1Var.b) {
                            if (!aec.h(j66Var.a).p() || !oo0.k()) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j66Var.J0, context);
                                alertDialog$Builder.a.S = nd6.M0(2131746729, null);
                                alertDialog$Builder.a.U = hm.S2(nd6.M0(j66Var.j1() ? 2131746727 : 2131746728, null));
                                alertDialog$Builder.j(nd6.M0(2131752085, null), new u56(j66Var, (byte) 0));
                                alertDialog$Builder.g(nd6.M0(2131752538, null), new no5(b2));
                                alertDialog$Builder.o();
                                break;
                            } else {
                                yn0.i(j66Var.V1, j66Var);
                                break;
                            }
                        } else if (wh1Var.a) {
                            if (wh1Var.c == 0) {
                                if (!wh1Var.e || !oo0.k()) {
                                    j66Var.a1();
                                    break;
                                } else {
                                    j66Var.a2 = true;
                                    j66Var.s2.e0 = false;
                                    e eVar3 = j66Var.r1;
                                    wh1 wh1Var2 = j66Var.X1;
                                    y79 y79Var = new y79(eVar3, wh1Var2.h, wh1Var2.k);
                                    y79Var.show();
                                    y79Var.I0 = new o1(j66Var, b4);
                                    break;
                                }
                            } else {
                                ?? frameLayout = new FrameLayout(j66Var.getContext());
                                df0 df0Var = new df0(j66Var.getContext());
                                df0Var.setRoundRadius(hm.L(30.0f));
                                frameLayout.addView(df0Var, dve.c(60.0f, 60));
                                frameLayout.setClipChildren(false);
                                Paint paint = new Paint(1);
                                paint.setColor(brb.w0(null, brb.h5, false));
                                frameLayout.addView(new b91(j66Var.getContext(), paint, j66Var.getContext().getDrawable(R.drawable.filled_limit_boost)), dve.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                                ImageView imageView = new ImageView(j66Var.getContext());
                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                asb.s(imageView, brb.m6, null, PorterDuff.Mode.SRC_ATOP);
                                frameLayout.addView(imageView, dve.e(24, 24, 17));
                                df0 df0Var2 = new df0(j66Var.getContext());
                                df0Var2.setRoundRadius(hm.L(30.0f));
                                frameLayout.addView(df0Var2, dve.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                                ?? frameLayout2 = new FrameLayout(j66Var.getContext());
                                frameLayout2.addView(frameLayout, dve.e(-2, 60, 1));
                                frameLayout2.setClipChildren(false);
                                TextView textView = new TextView(context);
                                textView.setLetterSpacing(0.025f);
                                asb.X(textView, brb.j5, null);
                                textView.setTextSize(1, 16.0f);
                                frameLayout2.addView(textView, dve.t(-1, -2, 0, 24, 80, 24, 0));
                                rc0 rc0Var = new rc0((wqb) null);
                                TLRPC.Chat N0 = ye7.t1(j66Var.a).N0(Long.valueOf(-j66Var.X1.c));
                                rc0Var.p(N0);
                                df0Var.g(N0, rc0Var);
                                rc0 rc0Var2 = new rc0((wqb) null);
                                TLRPC.Chat N02 = ye7.t1(j66Var.a).N0(Long.valueOf(-j66Var.V1));
                                rc0Var2.p(N02);
                                df0Var2.g(N02, rc0Var2);
                                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                                alertDialog$Builder2.n(frameLayout2);
                                mk9.r("ReplaceBoostChannelDescription", null, 2131745965, new Object[]{N0.title, N02.title}, textView);
                                alertDialog$Builder2.j(nd6.M0(2131745967, null), new u56(j66Var, (byte) 1));
                                alertDialog$Builder2.g(nd6.M0(2131752538, null), new no5((byte) 16));
                                alertDialog$Builder2.o();
                                break;
                            }
                        } else {
                            int i10 = wh1Var.f;
                            if (i10 != 0) {
                                yn0.g(i10);
                                break;
                            }
                        }
                    }
                }
                break;
            case 4:
                jk.x((Context) this.c, nd6.M0(2131750810, null), nd6.M0(2131745206, null), -1L, new j76((t76) this.b, (byte) 0));
                break;
            case 5:
                t76 t76Var = (t76) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (t76Var.e == null) {
                    q76 q76Var = t76Var.f;
                    if (q76Var.e.h) {
                        int i11 = -t76Var.N;
                        t76Var.N = i11;
                        hm.A3(i11, q76Var, null);
                        break;
                    } else {
                        xnb xnbVar = (xnb) view;
                        Switch r4 = xnbVar.e;
                        xnbVar.setChecked(!r4.h);
                        t76Var.r.setVisibility(r4.h ? 0 : 8);
                        hm.r(runnableArr[0]);
                        boolean z3 = r4.h;
                        q76 q76Var2 = t76Var.f;
                        if (z3) {
                            q76Var2.setChecked(false);
                            t76Var.f.setCheckBoxIcon(R.drawable.permission_locked);
                            t76Var.h.setText(nd6.M0(2131754162, null));
                            m76 m76Var = new m76(t76Var, (byte) 1);
                            runnableArr[0] = m76Var;
                            hm.d3(m76Var, 60L);
                            break;
                        } else {
                            q76Var2.setCheckBoxIcon(0);
                            t76Var.h.setText(nd6.M0(2131754163, null));
                            m76 m76Var2 = new m76(t76Var, b3);
                            runnableArr[0] = m76Var2;
                            hm.c3(m76Var2);
                            break;
                        }
                    }
                }
                break;
            case 6:
                te6 te6Var = (te6) this.b;
                te6Var.B0((oe6) this.c);
                ne6 ne6Var = te6Var.P0;
                if (ne6Var != null) {
                    ne6Var.dismiss();
                    break;
                }
                break;
            case 7:
                dh6 dh6Var = (dh6) this.b;
                Context context2 = (Context) this.c;
                String string = dh6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    spb spbVar = new spb();
                    spbVar.a |= 256;
                    spbVar.b = indexOf;
                    int i12 = lastIndexOf + 1;
                    spbVar.c = i12;
                    spannableStringBuilder.setSpan(new tpb(spbVar, 0), indexOf, i12, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = nd6.M0(2131748450, null);
                SpannableStringBuilder S2 = hm.S2(nd6.M0(2131748454, null));
                int i13 = dh6Var.H;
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
                        a0 = i14 != 0 ? nd6.a0(null, null, 2131748456, nd6.G(i14, "Days", new Object[0])) : i16 != 0 ? nd6.a0(null, null, 2131748456, nd6.G(i14, "Hours", new Object[0])) : nd6.a0(null, null, 2131748456, nd6.G(i17, "Minutes", new Object[0]));
                    } else {
                        c2 = 1;
                        a0 = nd6.a0(null, null, 2131748457, nd6.G(i16, "Hours", new Object[0]), nd6.G(i17, "Minutes", new Object[0]));
                    }
                } else {
                    c = 0;
                    a0 = nd6.a0(null, null, 2131748457, nd6.G(i14, "Days", new Object[0]), nd6.G(i16, "Hours", new Object[0]));
                    c2 = 1;
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[c2] = a0;
                alertDialog$Builder3.a.U = hm.m0(S2, charSequenceArr);
                alertDialog$Builder3.j(nd6.M0(2131748458, null), new ux4((Object) dh6Var, (byte) 29));
                alertDialog$Builder3.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder3.o();
                break;
            case 8:
                mh6 mh6Var = (mh6) this.b;
                Context context3 = (Context) this.c;
                rj6 rj6Var = mh6Var.E;
                if (rj6Var.W.getTag() == null) {
                    if (mh6Var.n.has_recovery) {
                        rj6Var.B1(0, true);
                        TLRPC.TL_auth_requestPasswordRecovery tL_auth_requestPasswordRecovery = new TLRPC.TL_auth_requestPasswordRecovery();
                        i = ((e) rj6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_requestPasswordRecovery, new jh6(mh6Var, (byte) 1), 10);
                        break;
                    } else {
                        hm.t1(mh6Var.a);
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                        alertDialog$Builder4.a.S = nd6.M0(2131745766, null);
                        alertDialog$Builder4.a.U = nd6.M0(2131745768, null);
                        alertDialog$Builder4.j(nd6.M0(2131751974, null), null);
                        alertDialog$Builder4.g(nd6.M0(2131745812, null), new lh6(mh6Var, (byte) 0));
                        alertDialog$Builder4.o();
                        break;
                    }
                }
                break;
            case 9:
                vi6 vi6Var = (vi6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = vi6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = vi6Var.s0) != null) {
                    vi6Var.v0.q1(bundle3, tL_auth_sentCode, true);
                    break;
                } else if (!vi6Var.g0) {
                    si6 si6Var = vi6Var.w;
                    if ((si6Var == null || si6Var.getVisibility() == 8) && !vi6Var.l0) {
                        if (vi6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = vi6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = vi6Var.c;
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
                                fd4.g(e, true);
                            }
                            vi6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = nd6.M0(2131745766, null);
                            Object[] objArr = new Object[i2];
                            objArr[0] = vi6Var.b;
                            alertDialog$Builder5.a.U = hm.S2(nd6.a0(null, null, 2131751378, objArr));
                            alertDialog$Builder5.h(nd6.M0(2131751379, null), new z44(vi6Var, context4, (byte) 26));
                            alertDialog$Builder5.j(nd6.M0(2131751974, null), null);
                            alertDialog$Builder5.g(nd6.M0(2131751381, null), new ji6(vi6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            break;
                        } else if (vi6Var.v0.W.getTag() == null) {
                            vi6Var.v();
                            break;
                        }
                    }
                }
                break;
            case 10:
                qj6 qj6Var = (qj6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = qj6Var.R;
                if (toast != null) {
                    toast.cancel();
                    qj6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i18 = qj6Var.P;
                if (i18 <= 0 || currentTimeMillis - qj6Var.Q <= 1500) {
                    i3 = 0;
                    i4 = i18;
                } else {
                    i3 = 0;
                    qj6Var.P = 0;
                    i4 = 0;
                }
                int i19 = i4 + 1;
                qj6Var.P = i19;
                qj6Var.Q = currentTimeMillis;
                if (i19 >= 5) {
                    qj6Var.P = i3;
                    qj6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(qj6Var.getContext());
                    alertDialog$Builder6.a.S = nd6.M0(2131745182, null);
                    alertDialog$Builder6.e(new String[]{nd6.M0(f21.a ? 2131751572 : 2131751564, null), nd6.M0(2131751546, null)}, new r30(qj6Var, b3));
                    alertDialog$Builder6.o();
                    break;
                } else if (i19 > 1) {
                    Toast makeText = Toast.makeText(context5, nd6.G(5 - i19, "DebugMenuLoginToast", new Object[0]), 0);
                    qj6Var.R = makeText;
                    makeText.show();
                    break;
                }
                break;
            case 11:
                y87 y87Var = (y87) this.b;
                s67 s67Var = (s67) this.c;
                a97 a97Var = y87Var.d;
                if (!a97Var.d0(s67Var)) {
                    a97Var.getOrCreateStoryViewer().J(a97Var.getParentActivity(), s67Var.l, i9b.a(a97Var.f));
                    break;
                }
                break;
            case 12:
                ru7 ru7Var = (ru7) this.b;
                i01 i01Var = (i01) this.c;
                if (!ru7Var.g2) {
                    i01Var.run();
                    break;
                }
                break;
            case 13:
                uv7 uv7Var = (uv7) this.b;
                rfc rfcVar = (rfc) this.c;
                c61 c61Var = uv7Var.q1;
                if (c61Var.e0 && !c61Var.R) {
                    hm.t1(uv7Var.n1);
                    rfcVar.a(Long.valueOf(uv7Var.s1));
                    break;
                }
                break;
            case 14:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                passcodeActivity.h.setInputType((atomicBoolean.get() ? op7.Z1 : 128) | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                asb.s(passcodeActivity.s, atomicBoolean.get() ? brb.l6 : brb.H6, null, PorterDuff.Mode.SRC_ATOP);
                break;
            case 15:
                ((p) this.b).o0(view, (String) this.c);
                break;
            case 16:
                x88 x88Var = (x88) this.b;
                my0 my0Var = (my0) this.c;
                ((cfb) x88Var.G1).h(new jn8(x88Var.z0.f, 14, false));
                my0Var.dismiss();
                break;
            case 17:
                x88 x88Var2 = (x88) this.b;
                y9b y9bVar = (y9b) this.c;
                lfb lfbVar = x88Var2.z0;
                if (y9bVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    long longValue = y9bVar.b.longValue();
                    Long l = y9bVar.b;
                    if (longValue >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (!y9bVar.e || (num = y9bVar.d) == null) {
                        lfbVar.L(new ProfileActivity(bundle4, null));
                        break;
                    } else {
                        bundle4.putInt("message_id", num.intValue());
                        lfbVar.L(new zv1(bundle4));
                        break;
                    }
                } else {
                    v31 Q = new d41(x88Var2.S0, x88Var2.r0).Q(R.raw.error, 36, nd6.M0(2131744286, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 18:
                r88 r88Var = (r88) this.b;
                rab rabVar = (rab) this.c;
                x88 x88Var3 = r88Var.x;
                qz3 alert = rabVar.getAlert();
                if (alert != null && (s88Var = x88Var3.G1) != null) {
                    ((cfb) s88Var).h(alert);
                    x88Var3.j1.a();
                    break;
                }
                break;
            case 19:
                aa8 aa8Var = (aa8) this.b;
                wqb wqbVar = (wqb) this.c;
                ArrayList arrayList = aa8Var.F1;
                ArrayList arrayList2 = aa8Var.G1;
                e eVar4 = aa8Var.s1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = aa8Var.H1;
                if (aa8Var.D1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(aa8Var.getContext());
                    alertDialog$Builder7.a.S = nd6.M0(2131754437, null);
                    alertDialog$Builder7.g(nd6.M0(2131752538, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{nd6.M0(2131751650, null), nd6.M0(2131754368, null)}, new w98(aa8Var));
                    alertDialog$Builder7.o();
                    break;
                } else {
                    StringBuilder sb = !tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", rw2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                    int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                    if (lastIndexOf2 >= 0) {
                        tL_userContact_old2.phone = null;
                        int size = arrayList2.size() - 1;
                        while (size >= 0) {
                            gm gmVar = (gm) arrayList2.get(size);
                            boolean z4 = gmVar.d;
                            int i20 = i6;
                            ?? r5 = gmVar.a;
                            if (z4) {
                                if (tL_userContact_old2.phone == null) {
                                    tL_userContact_old2.phone = gmVar.c(z);
                                }
                                for (?? r14 = z; r14 < r5.size(); r14++) {
                                    sb.insert(lastIndexOf2, ((String) r5.get(r14)) + "\n");
                                }
                            }
                            size--;
                            i6 = i20;
                            z = false;
                        }
                        i5 = i6;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            gm gmVar2 = (gm) arrayList.get(size2);
                            boolean z5 = gmVar2.d;
                            ArrayList arrayList3 = gmVar2.a;
                            if (z5) {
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
                    boolean z6 = eVar4 instanceof zv1;
                    if (z6) {
                        zv1 zv1Var = (zv1) eVar4;
                        if (zv1Var.X7()) {
                            jk.J(aa8Var.getContext(), zv1Var.a(), new q98(aa8Var), wqbVar);
                            break;
                        }
                    }
                    jk.X(aa8Var.a, z6 ? ((zv1) eVar4).a() : 0L, i5, new nk7(aa8Var, b));
                    break;
                }
            case 20:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                bw5 bw5Var = (bw5) this.c;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.S4 != null) {
                    bw5Var.u();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof zv1) {
                        ((zv1) eVar5).Z9(photoViewer.S4, false, true);
                    }
                    m11.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, ye7.t1(photoViewer.U).m4.I2.f, false, false);
                    break;
                }
                break;
            case 21:
                a(view);
                break;
            case 22:
                d82.g0((zv1) this.c, 41026, new nk7((jj8) this.b, b2), null);
                break;
            case 23:
                ((bw5) this.b).L((bw5) this.c);
                break;
            case 24:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                AlertDialog$Builder alertDialog$Builder8 = (AlertDialog$Builder) this.c;
                privacySettingsActivity.getClass();
                alertDialog$Builder8.a.M0.run();
                Integer num3 = (Integer) view.getTag();
                int i21 = num3.intValue() == 0 ? 30 : num3.intValue() == 1 ? 90 : num3.intValue() == 2 ? op7.L2 : num3.intValue() == 3 ? 365 : num3.intValue() == 4 ? 548 : num3.intValue() == 5 ? 730 : 0;
                ie ieVar = new ie(3, null, privacySettingsActivity.getParentActivity());
                ieVar.j0 = false;
                ieVar.show();
                TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
                TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
                setaccountttl.ttl = tL_accountDaysTTL;
                tL_accountDaysTTL.days = i21;
                privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new dq8((Object) privacySettingsActivity, (Object) ieVar, (Object) setaccountttl, (byte) (z2 ? 1 : 0)));
                break;
            case 25:
                mq8 mq8Var = (mq8) this.b;
                q49 q49Var = (q49) this.c;
                boolean z7 = mq8Var.w;
                mq8Var.w = !z7;
                if (z7) {
                    q49Var.H(69);
                    q49Var.K(99);
                } else {
                    q49Var.H(36);
                    q49Var.K(69);
                }
                q49Var.start();
                break;
            case 26:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.c;
                RectF rectF = ProfileActivity.e7;
                v31.e();
                m11.u(profileActivity.getParentActivity(), tL_collectibleInfo.url);
                break;
            case 27:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF2 = ProfileActivity.e7;
                long j = profileActivity2.e1;
                long j2 = profileActivity2.E1;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = chat.default_banned_rights;
                TLRPC.ChannelParticipant channelParticipant = profileActivity2.H2;
                we2 we2Var = new we2(j, j2, null, tL_chatBannedRights, channelParticipant != null ? channelParticipant.banned_rights : null, "", 1, true, false, null);
                we2Var.Y0 = new vs8(profileActivity2, chat, we2Var);
                profileActivity2.presentFragment(we2Var);
                break;
            case 28:
                b(view);
                break;
            default:
                d09 d09Var = (d09) this.b;
                Context context6 = (Context) this.c;
                StringBuilder sb2 = new StringBuilder();
                String obj = d09Var.a[0].getText().toString();
                String obj2 = d09Var.a[3].getText().toString();
                String obj3 = d09Var.a[2].getText().toString();
                String obj4 = d09Var.a[1].getText().toString();
                String obj5 = d09Var.a[4].getText().toString();
                try {
                    if (d09Var.w == 3) {
                        k86 a = yz8.a();
                        a.o(d09Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        a.f = obj5 != null ? obj5 : "";
                        d09Var.b0(context6, a.c().e());
                        break;
                    } else {
                        if (!TextUtils.isEmpty(obj)) {
                            sb2.append("server=");
                            sb2.append(URLEncoder.encode(obj, "UTF-8"));
                        }
                        if (!TextUtils.isEmpty(obj4)) {
                            if (sb2.length() != 0) {
                                sb2.append("&");
                            }
                            sb2.append("port=");
                            sb2.append(URLEncoder.encode(obj4, "UTF-8"));
                        }
                        if (d09Var.w == 2) {
                            str = "https://t.me/proxy?";
                            if (sb2.length() != 0) {
                                sb2.append("&");
                            }
                            sb2.append("secret=");
                            sb2.append(URLEncoder.encode(obj5, "UTF-8"));
                        } else {
                            str = "https://t.me/socks?";
                            if (!TextUtils.isEmpty(obj3)) {
                                if (sb2.length() != 0) {
                                    sb2.append("&");
                                }
                                sb2.append("user=");
                                sb2.append(URLEncoder.encode(obj3, "UTF-8"));
                            }
                            if (!TextUtils.isEmpty(obj2)) {
                                if (sb2.length() != 0) {
                                    sb2.append("&");
                                }
                                sb2.append("pass=");
                                sb2.append(URLEncoder.encode(obj2, "UTF-8"));
                            }
                        }
                        if (sb2.length() != 0) {
                            d09Var.b0(context6, str.concat(sb2.toString()));
                            break;
                        }
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
        }
    }
}
