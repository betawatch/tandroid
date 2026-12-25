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
import org.telegram.tlgen.TLMethod_account_setAccountTTL;
import org.telegram.tlgen.TLMethod_auth_reportMissingCode;
import org.telegram.tlgen.TLMethod_auth_requestPasswordRecovery;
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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class o46 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o46(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(View view) {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Activity activity = (Activity) this.c;
        Drawable[] drawableArr = PhotoViewer.i9;
        if (photoViewer.L0() || photoViewer.r) {
            return;
        }
        int i = photoViewer.R4;
        if (i >= 0 && i < photoViewer.j7.size()) {
            Object obj = photoViewer.j7.get(photoViewer.R4);
            if (obj instanceof l17) {
                l17 l17Var = (l17) obj;
                if (!l17Var.b || l17Var.d()) {
                    l17Var.z = Boolean.valueOf(!l17Var.c());
                    photoViewer.n1.setPhotoState(l17Var.c());
                    boolean c = l17Var.c();
                    ss5 ss5Var = photoViewer.o1;
                    if (ss5Var != null) {
                        ss5Var.f(true);
                        photoViewer.o1 = null;
                    }
                    if (photoViewer.I != null) {
                        photoViewer.o1 = new ss5(photoViewer.I, 3);
                        SpannableStringBuilder append = new SpannableStringBuilder("x ").append((CharSequence) uo6.M0(c ? 2131746825 : 2131746824, null));
                        append.setSpan(new nr2(c ? R.drawable.menu_quality_hd_filled : R.drawable.menu_quality_sd_filled, 0), 0, 1, 33);
                        photoViewer.o1.v(append);
                        photoViewer.i0.addView(photoViewer.o1, eff.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                        photoViewer.o1.setTranslationY(photoViewer.T0.getTranslationY());
                        photoViewer.o1.q(0.0f, (photoViewer.n1.getWidth() / 2.0f) + photoViewer.n1.getX() + photoViewer.L0.getX());
                        ss5 ss5Var2 = photoViewer.o1;
                        ss5Var2.u0 = new pi(ss5Var2, (byte) 6);
                        ss5Var2.d = 3500L;
                        ss5Var2.y();
                    }
                    xwa.d1 = l17Var.c();
                    a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", xwa.d1).apply();
                    return;
                }
            }
        }
        if (photoViewer.n1.getTag() != null) {
            photoViewer.i2(true);
            photoViewer.y1(1);
            return;
        }
        if (photoViewer.u8) {
            ahc ahcVar = photoViewer.q1;
            if (ahcVar == null) {
                ys8 ys8Var = photoViewer.i0;
                ahcVar = new ahc(activity);
                ahcVar.d = new tsb(ahcVar, (byte) 25);
                ahcVar.setBackgroundDrawable(d7c.Z(cn.M(3.0f), -871296751));
                ahcVar.setTextColor(-1);
                ahcVar.setTextSize(1, 14.0f);
                ahcVar.setPadding(cn.M(8.0f), cn.M(7.0f), cn.M(8.0f), cn.M(7.0f));
                ahcVar.setGravity(16);
                ys8Var.addView(ahcVar, eff.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                ahcVar.setVisibility(8);
                photoViewer.q1 = ahcVar;
            }
            ahcVar.setText(uo6.M0(2131743032, "VideoQualityIsTooLow"));
            ahc ahcVar2 = photoViewer.q1;
            vyc vycVar = photoViewer.n1;
            tsb tsbVar = ahcVar2.d;
            if (vycVar != null) {
                ahcVar2.a = vycVar;
                ahcVar2.a();
                ahcVar2.c = true;
                cn.r(tsbVar);
                cn.h3(tsbVar, 2000L);
                ViewPropertyAnimator viewPropertyAnimator = ahcVar2.b;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.setListener(null);
                    ahcVar2.b.cancel();
                    ahcVar2.b = null;
                }
                if (ahcVar2.getVisibility() != 0) {
                    ahcVar2.setAlpha(0.0f);
                    ahcVar2.setVisibility(0);
                    ViewPropertyAnimator listener = ahcVar2.animate().setDuration(300L).alpha(1.0f).setListener(null);
                    ahcVar2.b = listener;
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
    /* JADX WARN: Type inference failed for: r3v26, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r4v21, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v72, types: [java.util.ArrayList] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b;
        String a0;
        int i;
        TLRPC.TL_auth_sentCode tL_auth_sentCode;
        int i2;
        int i3;
        Integer num;
        fm8 fm8Var;
        long j;
        byte b2 = 10;
        byte b3 = 2;
        boolean z = false;
        switch (this.a) {
            case 0:
                t46 t46Var = (t46) this.b;
                yi9 yi9Var = (yi9) this.c;
                if (!eq3.I4) {
                    eq3.I4 = true;
                    boolean o = d7c.I.o();
                    boolean z2 = !o;
                    c7c Q0 = !o ? d7c.Q0("Night") : d7c.Q0("Blue");
                    d7c.o = 0;
                    d7c.v1();
                    d7c.x();
                    vi9 vi9Var = t46Var.w;
                    vi9Var.L(!o ? vi9Var.e[0] - 1 : 0);
                    yi9Var.d();
                    int[] iArr = {(yi9Var.getMeasuredWidth() / 2) + r7, (yi9Var.getMeasuredHeight() / 2) + r7};
                    yi9Var.getLocationInWindow(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    v28.e().k(v28.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z2), yi9Var);
                    yi9Var.setContentDescription(uo6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
            case 1:
                d76 d76Var = (d76) this.b;
                ((in3) this.c).run();
                if (d76Var.Q) {
                    d76Var.v();
                    break;
                }
                break;
            case 2:
                d76 d76Var2 = (d76) this.b;
                dp6 dp6Var = (dp6) this.c;
                d76Var2.v();
                dp6Var.run();
                break;
            case 3:
                a96 a96Var = (a96) this.b;
                y86 y86Var = (y86) this.c;
                TLRPC.InputPeer n1 = cq7.w1(a96Var.a).n1(qh7.F1(a96Var.v1));
                if (a96Var.u1 != 2) {
                    a96Var.x1 = n1;
                } else if (a96Var.v1 != a96Var.w1) {
                    y86Var.a(n1, a96Var.r1.size() > 1, false, false);
                }
                a96Var.dismiss();
                break;
            case 4:
                ma6 ma6Var = (ma6) this.b;
                e eVar = (e) this.c;
                ma6Var.U.dismiss();
                if (ma6Var.j0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i6 = ma6Var.g0;
                    if (i6 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i6 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    eq3 eq3Var = new eq3(bundle);
                    eq3Var.H2 = new v44(ma6Var, eq3Var, (byte) 12);
                    eVar.presentFragment(eq3Var);
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, ma6Var.g0);
                    e91 e91Var = new e91(bundle2);
                    e91Var.d = ma6Var.j0;
                    e91Var.g0();
                    eVar.presentFragment(e91Var);
                    break;
                }
            case 5:
                ro6[] ro6VarArr = (ro6[]) this.b;
                cc6[] cc6VarArr = (cc6[]) this.c;
                String str = LaunchActivity.I1;
                Integer num2 = (Integer) view.getTag();
                ro6VarArr[0] = ((cc6) view).getCurrentLocale();
                int i7 = 0;
                while (i7 < 2) {
                    cc6VarArr[i7].a.a(i7 == num2.intValue(), true);
                    i7++;
                }
                break;
            case 6:
                ph6 ph6Var = (ph6) this.b;
                Context context = (Context) this.c;
                e eVar2 = ph6Var.E2;
                int i8 = ph6Var.b2;
                if (i8 != 11 && i8 != 34) {
                    byte b4 = 26;
                    byte b5 = 25;
                    if (i8 != 19 && i8 != 32 && !ph6Var.f1()) {
                        if (i8 != 18 && i8 != 20 && i8 != 24 && i8 != 25 && i8 != 26 && i8 != 29 && i8 != 22 && i8 != 23 && i8 != 21 && i8 != 27 && i8 != 28 && i8 != 30 && i8 != 35) {
                            if (!yuc.h(ph6Var.a).p() && !cq7.w1(ph6Var.a).S3() && !ph6Var.H2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, ph6.h1(i8)));
                                    ph6Var.dismiss();
                                    break;
                                }
                            } else {
                                ph6Var.dismiss();
                                break;
                            }
                        } else {
                            cn.g(ph6Var.X0());
                            ph6Var.dismiss();
                            break;
                        }
                    } else {
                        yj1 yj1Var = ph6Var.W1;
                        if (yj1Var.b) {
                            if (!yuc.h(ph6Var.a).p() || !mq0.k()) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ph6Var.K0, context);
                                alertDialog$Builder.a.V = uo6.M0(2131746598, null);
                                alertDialog$Builder.a.X = cn.W2(uo6.M0(ph6Var.e1() ? 2131746596 : 2131746597, null));
                                alertDialog$Builder.j(uo6.M0(2131752075, null), new ah6(ph6Var, (byte) 0));
                                alertDialog$Builder.g(uo6.M0(2131752532, null), new bf5(b5));
                                alertDialog$Builder.o();
                                break;
                            } else {
                                wp0.i(ph6Var.U1, ph6Var);
                                break;
                            }
                        } else if (yj1Var.a) {
                            if (yj1Var.c == 0) {
                                if (!yj1Var.e || !mq0.k()) {
                                    ph6Var.V0();
                                    break;
                                } else {
                                    ph6Var.Z1 = true;
                                    ph6Var.r2.h0 = false;
                                    e eVar3 = ph6Var.q1;
                                    yj1 yj1Var2 = ph6Var.W1;
                                    cm9 cm9Var = new cm9(eVar3, yj1Var2.h, yj1Var2.k);
                                    cm9Var.show();
                                    cm9Var.J0 = new n1(ph6Var, b5);
                                    break;
                                }
                            } else {
                                ?? frameLayout = new FrameLayout(ph6Var.getContext());
                                yg0 yg0Var = new yg0(ph6Var.getContext());
                                yg0Var.setRoundRadius(cn.M(30.0f));
                                frameLayout.addView(yg0Var, eff.c(60.0f, 60));
                                frameLayout.setClipChildren(false);
                                Paint paint = new Paint(1);
                                paint.setColor(d7c.v0(null, d7c.b5, false));
                                frameLayout.addView(new eh6(ph6Var.getContext(), paint, ph6Var.getContext().getDrawable(R.drawable.filled_limit_boost)), eff.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                                ImageView imageView = new ImageView(ph6Var.getContext());
                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                f8c.s(imageView, d7c.g6, null, PorterDuff.Mode.SRC_ATOP);
                                frameLayout.addView(imageView, eff.e(24, 24, 17));
                                yg0 yg0Var2 = new yg0(ph6Var.getContext());
                                yg0Var2.setRoundRadius(cn.M(30.0f));
                                frameLayout.addView(yg0Var2, eff.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                                ?? frameLayout2 = new FrameLayout(ph6Var.getContext());
                                frameLayout2.addView(frameLayout, eff.e(-2, 60, 1));
                                frameLayout2.setClipChildren(false);
                                TextView textView = new TextView(context);
                                textView.setLetterSpacing(0.025f);
                                f8c.X(textView, d7c.d5, null);
                                textView.setTextSize(1, 16.0f);
                                frameLayout2.addView(textView, eff.t(-1, -2, 0, 24, 80, 24, 0));
                                le0 le0Var = new le0((z6c) null);
                                TLRPC.Chat O0 = cq7.w1(ph6Var.a).O0(Long.valueOf(-ph6Var.W1.c));
                                le0Var.p(O0);
                                yg0Var.g(O0, le0Var);
                                le0 le0Var2 = new le0((z6c) null);
                                TLRPC.Chat O02 = cq7.w1(ph6Var.a).O0(Long.valueOf(-ph6Var.U1));
                                le0Var2.p(O02);
                                yg0Var2.g(O02, le0Var2);
                                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                                alertDialog$Builder2.n(frameLayout2);
                                hd9.q("ReplaceBoostChannelDescription", null, 2131745832, new Object[]{O0.title, O02.title}, textView);
                                alertDialog$Builder2.j(uo6.M0(2131745834, null), new ah6(ph6Var, true ? 1 : 0));
                                alertDialog$Builder2.g(uo6.M0(2131752532, null), new bf5(b4));
                                alertDialog$Builder2.o();
                                break;
                            }
                        } else {
                            int i9 = yj1Var.f;
                            if (i9 != 0) {
                                wp0.g(i9);
                                break;
                            }
                        }
                    }
                }
                break;
            case 7:
                el.x((Context) this.c, uo6.M0(2131750800, null), uo6.M0(2131745066, null), -1L, new qi6((aj6) this.b, (byte) 0));
                break;
            case 8:
                aj6 aj6Var = (aj6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (aj6Var.e == null) {
                    xi6 xi6Var = aj6Var.f;
                    if (xi6Var.e.h) {
                        int i10 = -aj6Var.Q;
                        aj6Var.Q = i10;
                        cn.E3(i10, xi6Var, null);
                        break;
                    } else {
                        a4c a4cVar = (a4c) view;
                        Switch r3 = a4cVar.e;
                        a4cVar.setChecked(!r3.h);
                        aj6Var.r.setVisibility(r3.h ? 0 : 8);
                        cn.r(runnableArr[0]);
                        boolean z3 = r3.h;
                        xi6 xi6Var2 = aj6Var.f;
                        if (z3) {
                            xi6Var2.setChecked(false);
                            aj6Var.f.setCheckBoxIcon(R.drawable.permission_locked);
                            aj6Var.h.setText(uo6.M0(2131754154, null));
                            ti6 ti6Var = new ti6(aj6Var, true ? 1 : 0);
                            runnableArr[0] = ti6Var;
                            cn.h3(ti6Var, 60L);
                            break;
                        } else {
                            xi6Var2.setCheckBoxIcon(0);
                            aj6Var.h.setText(uo6.M0(2131754155, null));
                            ti6 ti6Var2 = new ti6(aj6Var, b3);
                            runnableArr[0] = ti6Var2;
                            cn.g3(ti6Var2);
                            break;
                        }
                    }
                }
                break;
            case 9:
                bq6 bq6Var = (bq6) this.b;
                bq6Var.J0((wp6) this.c);
                vp6 vp6Var = bq6Var.S0;
                if (vp6Var != null) {
                    vp6Var.dismiss();
                    break;
                }
                break;
            case 10:
                ns6 ns6Var = (ns6) this.b;
                Context context2 = (Context) this.c;
                String string = ns6Var.H.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    v5c v5cVar = new v5c();
                    v5cVar.a |= 256;
                    v5cVar.b = indexOf;
                    int i11 = lastIndexOf + 1;
                    v5cVar.c = i11;
                    spannableStringBuilder.setSpan(new w5c(v5cVar, 0), indexOf, i11, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.V = uo6.M0(2131748367, null);
                SpannableStringBuilder W2 = cn.W2(uo6.M0(2131748371, null));
                int i12 = ns6Var.K;
                int i13 = i12 / 86400;
                int i14 = i12 % 86400;
                int i15 = i14 / 3600;
                int i16 = (i14 % 3600) / 60;
                if (i13 == 0 && i15 == 0) {
                    i16 = Math.max(1, i16);
                }
                if (i13 == 0 || i15 == 0) {
                    b = 0;
                    a0 = (i15 == 0 || i16 == 0) ? i13 != 0 ? uo6.a0(null, null, 2131748373, uo6.G(i13, "Days", new Object[0])) : i15 != 0 ? uo6.a0(null, null, 2131748373, uo6.G(i13, "Hours", new Object[0])) : uo6.a0(null, null, 2131748373, uo6.G(i16, "Minutes", new Object[0])) : uo6.a0(null, null, 2131748374, uo6.G(i15, "Hours", new Object[0]), uo6.G(i16, "Minutes", new Object[0]));
                } else {
                    b = 0;
                    a0 = uo6.a0(null, null, 2131748374, uo6.G(i13, "Days", new Object[0]), uo6.G(i15, "Hours", new Object[0]));
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[b] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.X = cn.n0(W2, charSequenceArr);
                alertDialog$Builder3.j(uo6.M0(2131748375, null), new gs6(ns6Var, b));
                alertDialog$Builder3.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder3.o();
                break;
            case 11:
                vs6 vs6Var = (vs6) this.b;
                Context context3 = (Context) this.c;
                bv6 bv6Var = vs6Var.H;
                if (bv6Var.Z.getTag() == null) {
                    if (vs6Var.n.has_recovery) {
                        bv6Var.R1(0, true);
                        TLMethod_auth_requestPasswordRecovery tLMethod_auth_requestPasswordRecovery = new TLMethod_auth_requestPasswordRecovery();
                        i = ((e) bv6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_requestPasswordRecovery, new ts6(vs6Var, true ? 1 : 0), 10);
                        break;
                    } else {
                        cn.x1(vs6Var.a);
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                        alertDialog$Builder4.a.V = uo6.M0(2131745632, null);
                        alertDialog$Builder4.a.X = uo6.M0(2131745634, null);
                        alertDialog$Builder4.j(uo6.M0(2131751964, null), null);
                        alertDialog$Builder4.g(uo6.M0(2131745678, null), new gs6(vs6Var, true ? 1 : 0));
                        alertDialog$Builder4.o();
                        break;
                    }
                }
                break;
            case 12:
                fu6 fu6Var = (fu6) this.b;
                Context context4 = (Context) this.c;
                bv6 bv6Var2 = fu6Var.y0;
                if (bv6Var2.J == 4) {
                    if (!fu6Var.j0) {
                        e3b.m0(bv6Var2, new wd(b2), true);
                        break;
                    }
                } else {
                    Bundle bundle3 = fu6Var.u0;
                    if (bundle3 != null && (tL_auth_sentCode = fu6Var.v0) != null) {
                        bv6Var2.F1(bundle3, tL_auth_sentCode, true);
                        break;
                    } else if (!fu6Var.j0) {
                        du6 du6Var = fu6Var.w;
                        if ((du6Var == null || du6Var.getVisibility() == 8) && !fu6Var.o0) {
                            if (fu6Var.m0 == 0) {
                                TLMethod_auth_reportMissingCode tLMethod_auth_reportMissingCode = new TLMethod_auth_reportMissingCode();
                                tLMethod_auth_reportMissingCode.phone_number = fu6Var.d;
                                tLMethod_auth_reportMissingCode.phone_code_hash = fu6Var.c;
                                tLMethod_auth_reportMissingCode.mnc = "";
                                try {
                                    String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                    if (!TextUtils.isEmpty(networkOperator)) {
                                        networkOperator.substring(0, 3);
                                        tLMethod_auth_reportMissingCode.mnc = networkOperator.substring(3);
                                    }
                                } catch (Exception e) {
                                    rk4.g(e, true);
                                }
                                fu6Var.y0.getConnectionsManager().sendRequest(tLMethod_auth_reportMissingCode, null, 8);
                                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                                alertDialog$Builder5.a.V = uo6.M0(2131745632, null);
                                alertDialog$Builder5.a.X = cn.W2(uo6.a0(null, null, 2131751368, fu6Var.b));
                                alertDialog$Builder5.h(uo6.M0(2131751369, null), new v44(fu6Var, context4, (byte) 29));
                                alertDialog$Builder5.j(uo6.M0(2131751964, null), null);
                                alertDialog$Builder5.g(uo6.M0(2131751371, null), new tt6(fu6Var, true ? 1 : 0));
                                alertDialog$Builder5.o();
                                break;
                            } else if (fu6Var.y0.Z.getTag() == null) {
                                fu6Var.v();
                                break;
                            }
                        }
                    }
                }
                break;
            case 13:
                av6 av6Var = (av6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = av6Var.U;
                if (toast != null) {
                    toast.cancel();
                    av6Var.U = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i17 = av6Var.S;
                if (i17 <= 0 || currentTimeMillis - av6Var.T <= 1500) {
                    i2 = 0;
                    i3 = i17;
                } else {
                    i2 = 0;
                    av6Var.S = 0;
                    i3 = 0;
                }
                int i18 = i3 + 1;
                av6Var.S = i18;
                av6Var.T = currentTimeMillis;
                if (i18 >= 5) {
                    av6Var.S = i2;
                    av6Var.T = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(av6Var.getContext());
                    alertDialog$Builder6.a.V = uo6.M0(2131745042, null);
                    alertDialog$Builder6.e(new String[]{uo6.M0(e41.a ? 2131751562 : 2131751554, null), uo6.M0(2131751536, null)}, new j50(av6Var, b3));
                    alertDialog$Builder6.o();
                    break;
                } else if (i18 > 1) {
                    Toast makeText = Toast.makeText(context5, uo6.G(5 - i18, "DebugMenuLoginToast", new Object[0]), 0);
                    av6Var.U = makeText;
                    makeText.show();
                    break;
                }
                break;
            case 14:
                zj7 zj7Var = (zj7) this.b;
                qh7 qh7Var = (qh7) this.c;
                bk7 bk7Var = zj7Var.d;
                if (!bk7Var.k0(qh7Var)) {
                    bk7Var.getOrCreateStoryViewer().J(bk7Var.getParentActivity(), qh7Var.l, cpb.a(bk7Var.f));
                    break;
                }
                break;
            case 15:
                o08 o08Var = (o08) this.b;
                Runnable runnable = (Runnable) this.c;
                o08Var.finishPreviewFragment();
                runnable.run();
                break;
            case 16:
                a88 a88Var = (a88) this.b;
                f21 f21Var = (f21) this.c;
                if (!a88Var.f2) {
                    f21Var.run();
                    break;
                }
                break;
            case 17:
                h98 h98Var = (h98) this.b;
                cxc cxcVar = (cxc) this.c;
                d81 d81Var = h98Var.p1;
                if (d81Var.h0 && !d81Var.U) {
                    cn.x1(h98Var.m1);
                    cxcVar.a(Long.valueOf(h98Var.r1));
                    break;
                }
                break;
            case 18:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                passcodeActivity.h.setInputType((atomicBoolean.get() ? v28.Z1 : 128) | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                f8c.s(passcodeActivity.s, atomicBoolean.get() ? d7c.f6 : d7c.B6, null, PorterDuff.Mode.SRC_ATOP);
                break;
            case 19:
                ((p) this.b).w0(view, (String) this.c);
                break;
            case 20:
                jm8 jm8Var = (jm8) this.b;
                h01 h01Var = (h01) this.c;
                ((evb) jm8Var.u1).h(new a19(jm8Var.n0.f, 14, false));
                h01Var.dismiss();
                break;
            case 21:
                jm8 jm8Var2 = (jm8) this.b;
                tpb tpbVar = (tpb) this.c;
                nvb nvbVar = jm8Var2.n0;
                if (tpbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    long longValue = tpbVar.b.longValue();
                    Long l = tpbVar.b;
                    if (longValue >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (!tpbVar.e || (num = tpbVar.d) == null) {
                        nvbVar.L(new ProfileActivity(bundle4, null));
                        break;
                    } else {
                        bundle4.putInt("message_id", num.intValue());
                        nvbVar.L(new wx1(bundle4));
                        break;
                    }
                } else {
                    u51 Q = new b61(jm8Var2.G0, jm8Var2.f0).Q(R.raw.error, 36, uo6.M0(2131744114, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 22:
                em8 em8Var = (em8) this.b;
                uqb uqbVar = (uqb) this.c;
                jm8 jm8Var3 = em8Var.x;
                m54 alert = uqbVar.getAlert();
                if (alert != null && (fm8Var = jm8Var3.u1) != null) {
                    ((evb) fm8Var).h(alert);
                    jm8Var3.X0.a();
                    break;
                }
                break;
            case 23:
                mn8 mn8Var = (mn8) this.b;
                z6c z6cVar = (z6c) this.c;
                ArrayList arrayList = mn8Var.E1;
                ArrayList arrayList2 = mn8Var.F1;
                e eVar4 = mn8Var.r1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = mn8Var.G1;
                if (mn8Var.C1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(mn8Var.getContext());
                    alertDialog$Builder7.a.V = uo6.M0(2131754437, null);
                    alertDialog$Builder7.g(uo6.M0(2131752532, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{uo6.M0(2131751640, null), uo6.M0(2131754368, null)}, new in8(mn8Var));
                    alertDialog$Builder7.o();
                    break;
                } else {
                    StringBuilder sb = !tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", h03.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                    int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                    if (lastIndexOf2 >= 0) {
                        tL_userContact_old2.phone = null;
                        int size = arrayList2.size() - 1;
                        while (size >= 0) {
                            bn bnVar = (bn) arrayList2.get(size);
                            boolean z4 = bnVar.d;
                            ?? r4 = bnVar.a;
                            if (z4) {
                                if (tL_userContact_old2.phone == null) {
                                    tL_userContact_old2.phone = bnVar.c(z);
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
                            bn bnVar2 = (bn) arrayList.get(size2);
                            boolean z5 = bnVar2.d;
                            ArrayList arrayList3 = bnVar2.a;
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
                    boolean z6 = eVar4 instanceof wx1;
                    if (z6) {
                        wx1 wx1Var = (wx1) eVar4;
                        if (wx1Var.c8()) {
                            el.I(mn8Var.getContext(), wx1Var.a(), new cn8(mn8Var), z6cVar);
                            break;
                        }
                    }
                    el.X(mn8Var.a, z6 ? ((wx1) eVar4).a() : j, 1, new bi7(mn8Var, (byte) 15));
                    break;
                }
            case 24:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                d76 d76Var3 = (d76) this.c;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (photoViewer.V4 != null) {
                    d76Var3.v();
                    e eVar5 = photoViewer.o4;
                    if (eVar5 instanceof wx1) {
                        ((wx1) eVar5).ga(photoViewer.V4, false, true);
                    }
                    k31.t(photoViewer.I, Uri.parse(photoViewer.V4.T0), true, false, false, null, null, false, cq7.w1(photoViewer.X).r4.P2.f, false, false);
                    break;
                }
                break;
            case 25:
                a(view);
                break;
            case 26:
                ta2.v0((wx1) this.c, 41026, new bi7((yw8) this.b, (byte) 16), null);
                break;
            case 27:
                ((d76) this.b).N((d76) this.c);
                break;
            case 28:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                AlertDialog$Builder alertDialog$Builder8 = (AlertDialog$Builder) this.c;
                privacySettingsActivity.getClass();
                alertDialog$Builder8.a.M0.run();
                Integer num3 = (Integer) view.getTag();
                int i19 = num3.intValue() == 0 ? 30 : num3.intValue() == 1 ? 90 : num3.intValue() == 2 ? v28.L2 : num3.intValue() == 3 ? 365 : num3.intValue() == 4 ? 548 : num3.intValue() == 5 ? 730 : 0;
                ef efVar = new ef(3, null, privacySettingsActivity.getParentActivity());
                efVar.m0 = false;
                efVar.show();
                TLMethod_account_setAccountTTL tLMethod_account_setAccountTTL = new TLMethod_account_setAccountTTL();
                TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
                tLMethod_account_setAccountTTL.ttl = tL_accountDaysTTL;
                tL_accountDaysTTL.days = i19;
                privacySettingsActivity.getConnectionsManager().sendRequest(tLMethod_account_setAccountTTL, new q39(privacySettingsActivity, efVar, tLMethod_account_setAccountTTL, true ? 1 : 0));
                break;
            default:
                e49 e49Var = (e49) this.b;
                vi9 vi9Var2 = (vi9) this.c;
                boolean z7 = e49Var.w;
                e49Var.w = !z7;
                if (z7) {
                    vi9Var2.I(69);
                    vi9Var2.L(99);
                } else {
                    vi9Var2.I(36);
                    vi9Var2.L(69);
                }
                vi9Var2.start();
                break;
        }
    }
}
