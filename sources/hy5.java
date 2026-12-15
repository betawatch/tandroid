// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hy5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hy5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(View view) {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Activity activity = (Activity) this.c;
        Drawable[] drawableArr = PhotoViewer.f9;
        if (photoViewer.K0() || photoViewer.r) {
            return;
        }
        int i = photoViewer.O4;
        if (i >= 0 && i < photoViewer.g7.size()) {
            Object obj = photoViewer.g7.get(photoViewer.O4);
            if (obj instanceof wu6) {
                wu6 wu6Var = (wu6) obj;
                if (!wu6Var.b || wu6Var.d()) {
                    wu6Var.z = Boolean.valueOf(!wu6Var.c());
                    photoViewer.k1.setPhotoState(wu6Var.c());
                    boolean c = wu6Var.c();
                    xm5 xm5Var = photoViewer.l1;
                    if (xm5Var != null) {
                        xm5Var.f(true);
                        photoViewer.l1 = null;
                    }
                    if (photoViewer.F != null) {
                        photoViewer.l1 = new xm5(photoViewer.F, 3);
                        SpannableStringBuilder append = new SpannableStringBuilder("x ").append((CharSequence) ki6.M0(c ? 2131746903 : 2131746902, null));
                        append.setSpan(new ip2(c ? R.drawable.menu_quality_hd_filled : R.drawable.menu_quality_sd_filled, 0), 0, 1, 33);
                        photoViewer.l1.u(append);
                        photoViewer.f0.addView(photoViewer.l1, l3f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                        photoViewer.l1.setTranslationY(photoViewer.Q0.getTranslationY());
                        photoViewer.l1.p(0.0f, (photoViewer.k1.getWidth() / 2.0f) + photoViewer.k1.getX() + photoViewer.I0.getX());
                        xm5 xm5Var2 = photoViewer.l1;
                        xm5Var2.r0 = new oh(xm5Var2, (byte) 6);
                        xm5Var2.d = 3500L;
                        xm5Var2.w();
                    }
                    joa.d1 = wu6Var.c();
                    a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", joa.d1).apply();
                    return;
                }
            }
        }
        if (photoViewer.k1.getTag() != null) {
            photoViewer.h2(true);
            photoViewer.x1(1);
            return;
        }
        if (photoViewer.r8) {
            x7c x7cVar = photoViewer.n1;
            if (x7cVar == null) {
                wl8 wl8Var = photoViewer.f0;
                x7cVar = new x7c(activity);
                x7cVar.d = new wrb(x7cVar, (byte) 15);
                x7cVar.setBackgroundDrawable(gyb.Y(bm.M(3.0f), -871296751));
                x7cVar.setTextColor(-1);
                x7cVar.setTextSize(1, 14.0f);
                x7cVar.setPadding(bm.M(8.0f), bm.M(7.0f), bm.M(8.0f), bm.M(7.0f));
                x7cVar.setGravity(16);
                wl8Var.addView(x7cVar, l3f.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                x7cVar.setVisibility(8);
                photoViewer.n1 = x7cVar;
            }
            x7cVar.setText(ki6.M0(2131743141, "VideoQualityIsTooLow"));
            x7c x7cVar2 = photoViewer.n1;
            voc vocVar = photoViewer.k1;
            wrb wrbVar = x7cVar2.d;
            if (vocVar != null) {
                x7cVar2.a = vocVar;
                x7cVar2.a();
                x7cVar2.c = true;
                bm.r(wrbVar);
                bm.g3(wrbVar, 2000L);
                ViewPropertyAnimator viewPropertyAnimator = x7cVar2.b;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.setListener(null);
                    x7cVar2.b.cancel();
                    x7cVar2.b = null;
                }
                if (x7cVar2.getVisibility() != 0) {
                    x7cVar2.setAlpha(0.0f);
                    x7cVar2.setVisibility(0);
                    ViewPropertyAnimator listener = x7cVar2.animate().setDuration(300L).alpha(1.0f).setListener(null);
                    x7cVar2.b = listener;
                    listener.start();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v19, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r3v102 */
    /* JADX WARN: Type inference failed for: r3v103, types: [int] */
    /* JADX WARN: Type inference failed for: r3v113 */
    /* JADX WARN: Type inference failed for: r3v27, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r4v24, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v85, types: [java.util.ArrayList] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        char c;
        String a0;
        int i;
        TLRPC.TL_auth_sentCode tL_auth_sentCode;
        int i2;
        int i3;
        Integer num;
        df8 df8Var;
        long j;
        byte b = 2;
        boolean z = false;
        switch (this.a) {
            case 0:
                ly5 ly5Var = (ly5) this.b;
                jb9 jb9Var = (jb9) this.c;
                if (!om3.F4) {
                    om3.F4 = true;
                    boolean o = gyb.I.o();
                    boolean z2 = !o;
                    fyb O0 = !o ? gyb.O0("Night") : gyb.O0("Blue");
                    gyb.o = 0;
                    gyb.u1();
                    gyb.x();
                    gb9 gb9Var = ly5Var.w;
                    gb9Var.L(!o ? gb9Var.e[0] - 1 : 0);
                    jb9Var.d();
                    int[] iArr = {(jb9Var.getMeasuredWidth() / 2) + r8, (jb9Var.getMeasuredHeight() / 2) + r8};
                    jb9Var.getLocationInWindow(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    uv7.e().k(uv7.y4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z2), jb9Var);
                    jb9Var.setContentDescription(ki6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
            case 1:
                v06 v06Var = (v06) this.b;
                ((rj3) this.c).run();
                if (v06Var.Q) {
                    v06Var.v();
                    break;
                }
                break;
            case 2:
                v06 v06Var2 = (v06) this.b;
                kw6 kw6Var = (kw6) this.c;
                v06Var2.v();
                kw6Var.run();
                break;
            case 3:
                q26 q26Var = (q26) this.b;
                o26 o26Var = (o26) this.c;
                TLRPC.InputPeer j1 = oj7.s1(q26Var.a).j1(db7.C1(q26Var.s1));
                if (q26Var.r1 != 2) {
                    q26Var.u1 = j1;
                } else if (q26Var.s1 != q26Var.t1) {
                    o26Var.a(j1, q26Var.o1.size() > 1, false, false);
                }
                q26Var.dismiss();
                break;
            case 4:
                d46 d46Var = (d46) this.b;
                e eVar = (e) this.c;
                d46Var.R.dismiss();
                if (d46Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i6 = d46Var.d0;
                    if (i6 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i6 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    om3 om3Var = new om3(bundle);
                    om3Var.E2 = new v64(d46Var, om3Var, (byte) 10);
                    eVar.presentFragment(om3Var);
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, d46Var.d0);
                    p71 p71Var = new p71(bundle2);
                    p71Var.d = d46Var.g0;
                    p71Var.a0();
                    eVar.presentFragment(p71Var);
                    break;
                }
            case 5:
                hi6[] hi6VarArr = (hi6[]) this.b;
                s56[] s56VarArr = (s56[]) this.c;
                String str = LaunchActivity.D1;
                Integer num2 = (Integer) view.getTag();
                hi6VarArr[0] = ((s56) view).getCurrentLocale();
                int i7 = 0;
                while (i7 < 2) {
                    s56VarArr[i7].a.a(i7 == num2.intValue(), true);
                    i7++;
                }
                break;
            case 6:
                eb6 eb6Var = (eb6) this.b;
                Context context = (Context) this.c;
                e eVar2 = eb6Var.B2;
                int i8 = eb6Var.Y1;
                if (i8 != 11 && i8 != 34) {
                    byte b2 = 22;
                    byte b3 = 25;
                    if (i8 != 19 && i8 != 32 && !eb6Var.e1()) {
                        if (i8 != 18 && i8 != 20 && i8 != 24 && i8 != 25 && i8 != 26 && i8 != 29 && i8 != 22 && i8 != 23 && i8 != 21 && i8 != 27 && i8 != 28 && i8 != 30 && i8 != 35) {
                            if (!ilc.h(eb6Var.a).p() && !oj7.s1(eb6Var.a).N3() && !eb6Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, eb6.g1(i8)));
                                    eb6Var.dismiss();
                                    break;
                                }
                            } else {
                                eb6Var.dismiss();
                                break;
                            }
                        } else {
                            bm.g(eb6Var.W0());
                            eb6Var.dismiss();
                            break;
                        }
                    } else {
                        ii1 ii1Var = eb6Var.T1;
                        if (ii1Var.b) {
                            if (!ilc.h(eb6Var.a).p() || !xo0.k()) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eb6Var.H0, context);
                                alertDialog$Builder.a.S = ki6.M0(2131746676, null);
                                alertDialog$Builder.a.U = bm.V2(ki6.M0(eb6Var.d1() ? 2131746674 : 2131746675, null));
                                alertDialog$Builder.j(ki6.M0(2131752111, null), new pa6(eb6Var, (byte) 0));
                                alertDialog$Builder.g(ki6.M0(2131752564, null), new j95((byte) 21));
                                alertDialog$Builder.o();
                                break;
                            } else {
                                ho0.i(eb6Var.R1, eb6Var);
                                break;
                            }
                        } else if (ii1Var.a) {
                            if (ii1Var.c == 0) {
                                if (!ii1Var.e || !xo0.k()) {
                                    eb6Var.U0();
                                    break;
                                } else {
                                    eb6Var.W1 = true;
                                    eb6Var.o2.e0 = false;
                                    e eVar3 = eb6Var.n1;
                                    ii1 ii1Var2 = eb6Var.T1;
                                    ne9 ne9Var = new ne9(eVar3, ii1Var2.h, ii1Var2.k);
                                    ne9Var.show();
                                    ne9Var.G0 = new o1(eb6Var, b3);
                                    break;
                                }
                            } else {
                                ?? frameLayout = new FrameLayout(eb6Var.getContext());
                                mf0 mf0Var = new mf0(eb6Var.getContext());
                                mf0Var.setRoundRadius(bm.M(30.0f));
                                frameLayout.addView(mf0Var, l3f.c(60.0f, 60));
                                frameLayout.setClipChildren(false);
                                Paint paint = new Paint(1);
                                paint.setColor(gyb.v0(null, gyb.b5, false));
                                frameLayout.addView(new ta6(eb6Var.getContext(), paint, eb6Var.getContext().getDrawable(R.drawable.filled_limit_boost)), l3f.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                                ImageView imageView = new ImageView(eb6Var.getContext());
                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                izb.s(imageView, gyb.g6, null, PorterDuff.Mode.SRC_ATOP);
                                frameLayout.addView(imageView, l3f.e(24, 24, 17));
                                mf0 mf0Var2 = new mf0(eb6Var.getContext());
                                mf0Var2.setRoundRadius(bm.M(30.0f));
                                frameLayout.addView(mf0Var2, l3f.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                                ?? frameLayout2 = new FrameLayout(eb6Var.getContext());
                                frameLayout2.addView(frameLayout, l3f.e(-2, 60, 1));
                                frameLayout2.setClipChildren(false);
                                TextView textView = new TextView(context);
                                textView.setLetterSpacing(0.025f);
                                izb.X(textView, gyb.d5, null);
                                textView.setTextSize(1, 16.0f);
                                frameLayout2.addView(textView, l3f.t(-1, -2, 0, 24, 80, 24, 0));
                                ad0 ad0Var = new ad0((cyb) null);
                                TLRPC.Chat M0 = oj7.s1(eb6Var.a).M0(Long.valueOf(-eb6Var.T1.c));
                                ad0Var.p(M0);
                                mf0Var.g(M0, ad0Var);
                                ad0 ad0Var2 = new ad0((cyb) null);
                                TLRPC.Chat M02 = oj7.s1(eb6Var.a).M0(Long.valueOf(-eb6Var.R1));
                                ad0Var2.p(M02);
                                mf0Var2.g(M02, ad0Var2);
                                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                                alertDialog$Builder2.n(frameLayout2);
                                ss9.q("ReplaceBoostChannelDescription", null, 2131745910, new Object[]{M0.title, M02.title}, textView);
                                alertDialog$Builder2.j(ki6.M0(2131745912, null), new pa6(eb6Var, true ? 1 : 0));
                                alertDialog$Builder2.g(ki6.M0(2131752564, null), new j95(b2));
                                alertDialog$Builder2.o();
                                break;
                            }
                        } else {
                            int i9 = ii1Var.f;
                            if (i9 != 0) {
                                ho0.g(i9);
                                break;
                            }
                        }
                    }
                }
                break;
            case 7:
                dk.x((Context) this.c, ki6.M0(2131750836, null), ki6.M0(2131745144, null), -1L, new fc6((pc6) this.b, (byte) 0));
                break;
            case 8:
                pc6 pc6Var = (pc6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (pc6Var.e == null) {
                    mc6 mc6Var = pc6Var.f;
                    if (mc6Var.e.h) {
                        int i10 = -pc6Var.N;
                        pc6Var.N = i10;
                        bm.D3(i10, mc6Var, null);
                        break;
                    } else {
                        evb evbVar = (evb) view;
                        Switch r3 = evbVar.e;
                        evbVar.setChecked(!r3.h);
                        pc6Var.r.setVisibility(r3.h ? 0 : 8);
                        bm.r(runnableArr[0]);
                        boolean z3 = r3.h;
                        mc6 mc6Var2 = pc6Var.f;
                        if (z3) {
                            mc6Var2.setChecked(false);
                            pc6Var.f.setCheckBoxIcon(R.drawable.permission_locked);
                            pc6Var.h.setText(ki6.M0(2131754186, null));
                            ic6 ic6Var = new ic6(pc6Var, true ? 1 : 0);
                            runnableArr[0] = ic6Var;
                            bm.g3(ic6Var, 60L);
                            break;
                        } else {
                            mc6Var2.setCheckBoxIcon(0);
                            pc6Var.h.setText(ki6.M0(2131754187, null));
                            ic6 ic6Var2 = new ic6(pc6Var, b);
                            runnableArr[0] = ic6Var2;
                            bm.f3(ic6Var2);
                            break;
                        }
                    }
                }
                break;
            case 9:
                qj6 qj6Var = (qj6) this.b;
                qj6Var.C0((lj6) this.c);
                kj6 kj6Var = qj6Var.P0;
                if (kj6Var != null) {
                    kj6Var.dismiss();
                    break;
                }
                break;
            case 10:
                am6 am6Var = (am6) this.b;
                Context context2 = (Context) this.c;
                String string = am6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    zwb zwbVar = new zwb();
                    zwbVar.a |= 256;
                    zwbVar.b = indexOf;
                    int i11 = lastIndexOf + 1;
                    zwbVar.c = i11;
                    spannableStringBuilder.setSpan(new axb(zwbVar, 0), indexOf, i11, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = ki6.M0(2131748446, null);
                SpannableStringBuilder V2 = bm.V2(ki6.M0(2131748450, null));
                int i12 = am6Var.H;
                int i13 = i12 / 86400;
                int i14 = i12 % 86400;
                int i15 = i14 / 3600;
                int i16 = (i14 % 3600) / 60;
                if (i13 == 0 && i15 == 0) {
                    i16 = Math.max(1, i16);
                }
                if (i13 == 0 || i15 == 0) {
                    c = 0;
                    a0 = (i15 == 0 || i16 == 0) ? i13 != 0 ? ki6.a0(null, null, 2131748452, ki6.G(i13, "Days", new Object[0])) : i15 != 0 ? ki6.a0(null, null, 2131748452, ki6.G(i13, "Hours", new Object[0])) : ki6.a0(null, null, 2131748452, ki6.G(i16, "Minutes", new Object[0])) : ki6.a0(null, null, 2131748453, ki6.G(i15, "Hours", new Object[0]), ki6.G(i16, "Minutes", new Object[0]));
                } else {
                    c = 0;
                    a0 = ki6.a0(null, null, 2131748453, ki6.G(i13, "Days", new Object[0]), ki6.G(i15, "Hours", new Object[0]));
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.U = bm.n0(V2, charSequenceArr);
                alertDialog$Builder3.j(ki6.M0(2131748454, null), new c65((Object) am6Var, (byte) 26));
                alertDialog$Builder3.g(ki6.M0(2131752564, null), null);
                alertDialog$Builder3.o();
                break;
            case 11:
                im6 im6Var = (im6) this.b;
                Context context3 = (Context) this.c;
                no6 no6Var = im6Var.E;
                if (no6Var.W.getTag() == null) {
                    if (im6Var.n.has_recovery) {
                        no6Var.C1(0, true);
                        TLRPC.TL_auth_requestPasswordRecovery tL_auth_requestPasswordRecovery = new TLRPC.TL_auth_requestPasswordRecovery();
                        i = ((e) no6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_requestPasswordRecovery, new gm6(im6Var, true ? 1 : 0), 10);
                        break;
                    } else {
                        bm.w1(im6Var.a);
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                        alertDialog$Builder4.a.S = ki6.M0(2131745710, null);
                        alertDialog$Builder4.a.U = ki6.M0(2131745712, null);
                        alertDialog$Builder4.j(ki6.M0(2131752000, null), null);
                        alertDialog$Builder4.g(ki6.M0(2131745756, null), new c65((Object) im6Var, (byte) 27));
                        alertDialog$Builder4.o();
                        break;
                    }
                }
                break;
            case 12:
                rn6 rn6Var = (rn6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = rn6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = rn6Var.s0) != null) {
                    rn6Var.v0.r1(bundle3, tL_auth_sentCode, true);
                    break;
                } else if (!rn6Var.g0) {
                    pn6 pn6Var = rn6Var.w;
                    if ((pn6Var == null || pn6Var.getVisibility() == 8) && !rn6Var.l0) {
                        if (rn6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = rn6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = rn6Var.c;
                            tL_auth_reportMissingCode.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tL_auth_reportMissingCode.mnc = networkOperator.substring(3);
                                }
                            } catch (Exception e) {
                                cg4.g(e, true);
                            }
                            rn6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = ki6.M0(2131745710, null);
                            alertDialog$Builder5.a.U = bm.V2(ki6.a0(null, null, 2131751404, rn6Var.b));
                            alertDialog$Builder5.h(ki6.M0(2131751405, null), new v64(rn6Var, context4, (byte) 27));
                            alertDialog$Builder5.j(ki6.M0(2131752000, null), null);
                            alertDialog$Builder5.g(ki6.M0(2131751407, null), new gn6(rn6Var, true ? 1 : 0));
                            alertDialog$Builder5.o();
                            break;
                        } else if (rn6Var.v0.W.getTag() == null) {
                            rn6Var.v();
                            break;
                        }
                    }
                }
                break;
            case 13:
                mo6 mo6Var = (mo6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = mo6Var.R;
                if (toast != null) {
                    toast.cancel();
                    mo6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i17 = mo6Var.P;
                if (i17 <= 0 || currentTimeMillis - mo6Var.Q <= 1500) {
                    i2 = 0;
                    i3 = i17;
                } else {
                    i2 = 0;
                    mo6Var.P = 0;
                    i3 = 0;
                }
                int i18 = i3 + 1;
                mo6Var.P = i18;
                mo6Var.Q = currentTimeMillis;
                if (i18 >= 5) {
                    mo6Var.P = i2;
                    mo6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(mo6Var.getContext());
                    alertDialog$Builder6.a.S = ki6.M0(2131745120, null);
                    alertDialog$Builder6.e(new String[]{ki6.M0(o21.a ? 2131751598 : 2131751590, null), ki6.M0(2131751572, null)}, new y30(mo6Var, b));
                    alertDialog$Builder6.o();
                    break;
                } else if (i18 > 1) {
                    Toast makeText = Toast.makeText(context5, ki6.G(5 - i18, "DebugMenuLoginToast", new Object[0]), 0);
                    mo6Var.R = makeText;
                    makeText.show();
                    break;
                }
                break;
            case 14:
                md7 md7Var = (md7) this.b;
                db7 db7Var = (db7) this.c;
                od7 od7Var = md7Var.d;
                if (!od7Var.e0(db7Var)) {
                    od7Var.getOrCreateStoryViewer().J(od7Var.getParentActivity(), db7Var.l, mgb.a(od7Var.f));
                    break;
                }
                break;
            case 15:
                pt7 pt7Var = (pt7) this.b;
                Runnable runnable = (Runnable) this.c;
                pt7Var.finishPreviewFragment();
                runnable.run();
                break;
            case 16:
                x08 x08Var = (x08) this.b;
                r01 r01Var = (r01) this.c;
                if (!x08Var.c2) {
                    r01Var.run();
                    break;
                }
                break;
            case 17:
                e28 e28Var = (e28) this.b;
                cnc cncVar = (cnc) this.c;
                o61 o61Var = e28Var.m1;
                if (o61Var.e0 && !o61Var.R) {
                    bm.w1(e28Var.j1);
                    cncVar.a(Long.valueOf(e28Var.o1));
                    break;
                }
                break;
            case 18:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                passcodeActivity.h.setInputType((atomicBoolean.get() ? uv7.Z1 : 128) | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                izb.s(passcodeActivity.s, atomicBoolean.get() ? gyb.f6 : gyb.B6, null, PorterDuff.Mode.SRC_ATOP);
                break;
            case 19:
                ((p) this.b).p0(view, (String) this.c);
                break;
            case 20:
                hf8 hf8Var = (hf8) this.b;
                vy0 vy0Var = (vy0) this.c;
                ((jmb) hf8Var.r1).h(new ut8(hf8Var.k0.f, 14, false));
                vy0Var.dismiss();
                break;
            case 21:
                hf8 hf8Var2 = (hf8) this.b;
                chb chbVar = (chb) this.c;
                smb smbVar = hf8Var2.k0;
                if (chbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    long longValue = chbVar.b.longValue();
                    Long l = chbVar.b;
                    if (longValue >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (!chbVar.e || (num = chbVar.d) == null) {
                        smbVar.L(new ProfileActivity(bundle4, null));
                        break;
                    } else {
                        bundle4.putInt("message_id", num.intValue());
                        smbVar.L(new gw1(bundle4));
                        break;
                    }
                } else {
                    e41 Q = new m41(hf8Var2.D0, hf8Var2.c0).Q(R.raw.error, 36, ki6.M0(2131744221, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 22:
                cf8 cf8Var = (cf8) this.b;
                aib aibVar = (aib) this.c;
                hf8 hf8Var3 = cf8Var.x;
                m14 alert = aibVar.getAlert();
                if (alert != null && (df8Var = hf8Var3.r1) != null) {
                    ((jmb) df8Var).h(alert);
                    hf8Var3.U0.a();
                    break;
                }
                break;
            case 23:
                kg8 kg8Var = (kg8) this.b;
                cyb cybVar = (cyb) this.c;
                ArrayList arrayList = kg8Var.B1;
                ArrayList arrayList2 = kg8Var.C1;
                e eVar4 = kg8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = kg8Var.D1;
                if (kg8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(kg8Var.getContext());
                    alertDialog$Builder7.a.S = ki6.M0(2131754437, null);
                    alertDialog$Builder7.g(ki6.M0(2131752564, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{ki6.M0(2131751676, null), ki6.M0(2131754368, null)}, new gg8(kg8Var));
                    alertDialog$Builder7.o();
                    break;
                } else {
                    StringBuilder sb = !tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", by2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                    int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                    if (lastIndexOf2 >= 0) {
                        tL_userContact_old2.phone = null;
                        int size = arrayList2.size() - 1;
                        while (size >= 0) {
                            am amVar = (am) arrayList2.get(size);
                            boolean z4 = amVar.d;
                            ?? r4 = amVar.a;
                            if (z4) {
                                if (tL_userContact_old2.phone == null) {
                                    tL_userContact_old2.phone = amVar.c(z);
                                }
                                for (?? r32 = z; r32 < r4.size(); r32++) {
                                    sb.insert(lastIndexOf2, ((String) r4.get(r32)) + "\n");
                                }
                            }
                            size--;
                            z = false;
                        }
                        j = 0;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            am amVar2 = (am) arrayList.get(size2);
                            boolean z5 = amVar2.d;
                            ArrayList arrayList3 = amVar2.a;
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
                        j = 0;
                    }
                    boolean z6 = eVar4 instanceof gw1;
                    if (z6) {
                        gw1 gw1Var = (gw1) eVar4;
                        if (gw1Var.T7()) {
                            dk.I(kg8Var.getContext(), gw1Var.a(), new ag8(kg8Var), cybVar);
                            break;
                        }
                    }
                    dk.X(kg8Var.a, z6 ? ((gw1) eVar4).a() : j, 1, new ob7(kg8Var, (byte) 15));
                    break;
                }
            case 24:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                v06 v06Var3 = (v06) this.c;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (photoViewer.S4 != null) {
                    v06Var3.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof gw1) {
                        ((gw1) eVar5).V9(photoViewer.S4, false, true);
                    }
                    v11.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, oj7.s1(photoViewer.U).n4.J2.f, false, false);
                    break;
                }
                break;
            case 25:
                a(view);
                break;
            case 26:
                v82.v0((gw1) this.c, 41026, new ob7((up8) this.b, (byte) 16), null);
                break;
            case 27:
                ((v06) this.b).N((v06) this.c);
                break;
            case 28:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                AlertDialog$Builder alertDialog$Builder8 = (AlertDialog$Builder) this.c;
                privacySettingsActivity.getClass();
                alertDialog$Builder8.a.J0.run();
                Integer num3 = (Integer) view.getTag();
                int i19 = num3.intValue() == 0 ? 30 : num3.intValue() == 1 ? 90 : num3.intValue() == 2 ? uv7.L2 : num3.intValue() == 3 ? 365 : num3.intValue() == 4 ? 548 : num3.intValue() == 5 ? 730 : 0;
                de deVar = new de(3, null, privacySettingsActivity.getParentActivity());
                deVar.j0 = false;
                deVar.show();
                TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
                TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
                setaccountttl.ttl = tL_accountDaysTTL;
                tL_accountDaysTTL.days = i19;
                privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new kw8(privacySettingsActivity, deVar, setaccountttl, true ? 1 : 0));
                break;
            default:
                xw8 xw8Var = (xw8) this.b;
                gb9 gb9Var2 = (gb9) this.c;
                boolean z7 = xw8Var.w;
                xw8Var.w = !z7;
                if (z7) {
                    gb9Var2.I(69);
                    gb9Var2.L(99);
                } else {
                    gb9Var2.I(36);
                    gb9Var2.L(69);
                }
                gb9Var2.start();
                break;
        }
    }
}
