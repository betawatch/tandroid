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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r46 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r46(Object obj, Object obj2, byte b) {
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
            if (obj instanceof a27) {
                a27 a27Var = (a27) obj;
                if (!a27Var.b || a27Var.d()) {
                    a27Var.z = Boolean.valueOf(!a27Var.c());
                    photoViewer.n1.setPhotoState(a27Var.c());
                    boolean c = a27Var.c();
                    ws5 ws5Var = photoViewer.o1;
                    if (ws5Var != null) {
                        ws5Var.f(true);
                        photoViewer.o1 = null;
                    }
                    if (photoViewer.I != null) {
                        photoViewer.o1 = new ws5(photoViewer.I, 3);
                        SpannableStringBuilder append = new SpannableStringBuilder("x ").append((CharSequence) xo6.M0(c ? 2131746822 : 2131746821, null));
                        append.setSpan(new pr2(c ? R.drawable.menu_quality_hd_filled : R.drawable.menu_quality_sd_filled, 0), 0, 1, 33);
                        photoViewer.o1.v(append);
                        photoViewer.i0.addView(photoViewer.o1, mgf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                        photoViewer.o1.setTranslationY(photoViewer.T0.getTranslationY());
                        photoViewer.o1.q(0.0f, (photoViewer.n1.getWidth() / 2.0f) + photoViewer.n1.getX() + photoViewer.L0.getX());
                        ws5 ws5Var2 = photoViewer.o1;
                        ws5Var2.u0 = new pi(ws5Var2, (byte) 6);
                        ws5Var2.d = 3500L;
                        ws5Var2.y();
                    }
                    yxa.d1 = a27Var.c();
                    a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", yxa.d1).apply();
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
            kic kicVar = photoViewer.q1;
            if (kicVar == null) {
                yt8 yt8Var = photoViewer.i0;
                kicVar = new kic(activity);
                kicVar.d = new vub(kicVar, (byte) 23);
                kicVar.setBackgroundDrawable(l8c.Z(cn.M(3.0f), -871296751));
                kicVar.setTextColor(-1);
                kicVar.setTextSize(1, 14.0f);
                kicVar.setPadding(cn.M(8.0f), cn.M(7.0f), cn.M(8.0f), cn.M(7.0f));
                kicVar.setGravity(16);
                yt8Var.addView(kicVar, mgf.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                kicVar.setVisibility(8);
                photoViewer.q1 = kicVar;
            }
            kicVar.setText(xo6.M0(2131743029, "VideoQualityIsTooLow"));
            kic kicVar2 = photoViewer.q1;
            h0d h0dVar = photoViewer.n1;
            vub vubVar = kicVar2.d;
            if (h0dVar != null) {
                kicVar2.a = h0dVar;
                kicVar2.a();
                kicVar2.c = true;
                cn.r(vubVar);
                cn.h3(vubVar, 2000L);
                ViewPropertyAnimator viewPropertyAnimator = kicVar2.b;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.setListener(null);
                    kicVar2.b.cancel();
                    kicVar2.b = null;
                }
                if (kicVar2.getVisibility() != 0) {
                    kicVar2.setAlpha(0.0f);
                    kicVar2.setVisibility(0);
                    ViewPropertyAnimator listener = kicVar2.animate().setDuration(300L).alpha(1.0f).setListener(null);
                    kicVar2.b = listener;
                    listener.start();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11, types: [int] */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r2v19, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r3v23, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r4v17, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r6v28, types: [java.util.ArrayList] */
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
        fn8 fn8Var;
        StringBuilder sb;
        long j;
        int i5;
        byte b = 14;
        byte b2 = 4;
        byte b3 = 2;
        boolean z = false;
        int i6 = 1;
        switch (this.a) {
            case 0:
                w46 w46Var = (w46) this.b;
                yj9 yj9Var = (yj9) this.c;
                if (!gq3.I4) {
                    gq3.I4 = true;
                    boolean o = l8c.I.o();
                    boolean z2 = !o;
                    k8c Q0 = !o ? l8c.Q0("Night") : l8c.Q0("Blue");
                    l8c.o = 0;
                    l8c.v1();
                    l8c.x();
                    w46Var.w.L(!o ? r1.e[0] - 1 : 0);
                    yj9Var.d();
                    int[] iArr = {(yj9Var.getMeasuredWidth() / 2) + r8, (yj9Var.getMeasuredHeight() / 2) + r8};
                    yj9Var.getLocationInWindow(iArr);
                    int i7 = iArr[0];
                    int i8 = iArr[1];
                    j38.e().k(j38.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z2), yj9Var);
                    yj9Var.setContentDescription(xo6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
            case 1:
                g76 g76Var = (g76) this.b;
                ((kn3) this.c).run();
                if (g76Var.Q) {
                    g76Var.v();
                    break;
                }
                break;
            case 2:
                g76 g76Var2 = (g76) this.b;
                gp6 gp6Var = (gp6) this.c;
                g76Var2.v();
                gp6Var.run();
                break;
            case 3:
                d96 d96Var = (d96) this.b;
                b96 b96Var = (b96) this.c;
                TLRPC.InputPeer m1 = pq7.v1(d96Var.a).m1(fi7.F1(d96Var.v1));
                if (d96Var.u1 != 2) {
                    d96Var.x1 = m1;
                } else if (d96Var.v1 != d96Var.w1) {
                    b96Var.a(m1, d96Var.r1.size() > 1, false, false);
                }
                d96Var.dismiss();
                break;
            case 4:
                pa6 pa6Var = (pa6) this.b;
                e eVar = (e) this.c;
                pa6Var.U.dismiss();
                if (pa6Var.j0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i9 = pa6Var.g0;
                    if (i9 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i9 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    gq3 gq3Var = new gq3(bundle);
                    gq3Var.H2 = new x44(pa6Var, gq3Var, (byte) 12);
                    eVar.presentFragment(gq3Var);
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, pa6Var.g0);
                    g91 g91Var = new g91(bundle2);
                    g91Var.d = pa6Var.j0;
                    g91Var.g0();
                    eVar.presentFragment(g91Var);
                    break;
                }
            case 5:
                uo6[] uo6VarArr = (uo6[]) this.b;
                fc6[] fc6VarArr = (fc6[]) this.c;
                String str = LaunchActivity.J1;
                Integer num2 = (Integer) view.getTag();
                uo6VarArr[0] = ((fc6) view).getCurrentLocale();
                int i10 = 0;
                while (i10 < 2) {
                    fc6VarArr[i10].a.a(i10 == num2.intValue(), true);
                    i10++;
                }
                break;
            case 6:
                rh6 rh6Var = (rh6) this.b;
                Context context = (Context) this.c;
                e eVar2 = rh6Var.E2;
                int i11 = rh6Var.b2;
                if (i11 != 11 && i11 != 34) {
                    byte b4 = 24;
                    byte b5 = 25;
                    if (i11 != 19 && i11 != 32 && !rh6Var.f1()) {
                        if (i11 != 18 && i11 != 20 && i11 != 24 && i11 != 25 && i11 != 26 && i11 != 29 && i11 != 22 && i11 != 23 && i11 != 21 && i11 != 27 && i11 != 28 && i11 != 30 && i11 != 35) {
                            if (!hwc.h(rh6Var.a).p() && !pq7.v1(rh6Var.a).R3() && !rh6Var.H2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, rh6.h1(i11)));
                                    rh6Var.dismiss();
                                    break;
                                }
                            } else {
                                rh6Var.dismiss();
                                break;
                            }
                        } else {
                            cn.g(rh6Var.X0());
                            rh6Var.dismiss();
                            break;
                        }
                    } else {
                        ak1 ak1Var = rh6Var.W1;
                        if (ak1Var.b) {
                            if (!hwc.h(rh6Var.a).p() || !nq0.k()) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rh6Var.K0, context);
                                alertDialog$Builder.a.V = xo6.M0(2131746595, null);
                                alertDialog$Builder.a.X = cn.W2(xo6.M0(rh6Var.e1() ? 2131746593 : 2131746594, null));
                                alertDialog$Builder.j(xo6.M0(2131752075, null), new ch6(rh6Var, (byte) 0));
                                alertDialog$Builder.g(xo6.M0(2131752532, null), new ff5(b4));
                                alertDialog$Builder.o();
                                break;
                            } else {
                                xp0.i(rh6Var.U1, rh6Var);
                                break;
                            }
                        } else if (ak1Var.a) {
                            if (ak1Var.c == 0) {
                                if (!ak1Var.e || !nq0.k()) {
                                    rh6Var.V0();
                                    break;
                                } else {
                                    rh6Var.Z1 = true;
                                    rh6Var.r2.h0 = false;
                                    e eVar3 = rh6Var.q1;
                                    ak1 ak1Var2 = rh6Var.W1;
                                    cn9 cn9Var = new cn9(eVar3, ak1Var2.h, ak1Var2.k);
                                    cn9Var.show();
                                    cn9Var.J0 = new n1(rh6Var, b5);
                                    break;
                                }
                            } else {
                                ?? frameLayout = new FrameLayout(rh6Var.getContext());
                                yg0 yg0Var = new yg0(rh6Var.getContext());
                                yg0Var.setRoundRadius(cn.M(30.0f));
                                frameLayout.addView(yg0Var, mgf.c(60.0f, 60));
                                frameLayout.setClipChildren(false);
                                Paint paint = new Paint(1);
                                paint.setColor(l8c.v0(null, l8c.b5, false));
                                frameLayout.addView(new gh6(rh6Var.getContext(), paint, rh6Var.getContext().getDrawable(R.drawable.filled_limit_boost)), mgf.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                                ImageView imageView = new ImageView(rh6Var.getContext());
                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                n9c.s(imageView, l8c.g6, null, PorterDuff.Mode.SRC_ATOP);
                                frameLayout.addView(imageView, mgf.e(24, 24, 17));
                                yg0 yg0Var2 = new yg0(rh6Var.getContext());
                                yg0Var2.setRoundRadius(cn.M(30.0f));
                                frameLayout.addView(yg0Var2, mgf.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                                ?? frameLayout2 = new FrameLayout(rh6Var.getContext());
                                frameLayout2.addView(frameLayout, mgf.e(-2, 60, 1));
                                frameLayout2.setClipChildren(false);
                                TextView textView = new TextView(context);
                                textView.setLetterSpacing(0.025f);
                                n9c.X(textView, l8c.d5, null);
                                textView.setTextSize(1, 16.0f);
                                frameLayout2.addView(textView, mgf.t(-1, -2, 0, 24, 80, 24, 0));
                                le0 le0Var = new le0((h8c) null);
                                TLRPC.Chat N0 = pq7.v1(rh6Var.a).N0(Long.valueOf(-rh6Var.W1.c));
                                le0Var.p(N0);
                                yg0Var.g(N0, le0Var);
                                le0 le0Var2 = new le0((h8c) null);
                                TLRPC.Chat N02 = pq7.v1(rh6Var.a).N0(Long.valueOf(-rh6Var.U1));
                                le0Var2.p(N02);
                                yg0Var2.g(N02, le0Var2);
                                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                                alertDialog$Builder2.n(frameLayout2);
                                dg9.r("ReplaceBoostChannelDescription", null, 2131745829, new Object[]{N0.title, N02.title}, textView);
                                alertDialog$Builder2.j(xo6.M0(2131745831, null), new ch6(rh6Var, (byte) 1));
                                alertDialog$Builder2.g(xo6.M0(2131752532, null), new ff5(b5));
                                alertDialog$Builder2.o();
                                break;
                            }
                        } else {
                            int i12 = ak1Var.f;
                            if (i12 != 0) {
                                xp0.g(i12);
                                break;
                            }
                        }
                    }
                }
                break;
            case 7:
                el.x((Context) this.c, xo6.M0(2131750800, null), xo6.M0(2131745063, null), -1L, new si6((cj6) this.b, (byte) 0));
                break;
            case 8:
                cj6 cj6Var = (cj6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (cj6Var.e == null) {
                    zi6 zi6Var = cj6Var.f;
                    if (zi6Var.e.h) {
                        int i13 = -cj6Var.Q;
                        cj6Var.Q = i13;
                        cn.E3(i13, zi6Var, null);
                        break;
                    } else {
                        g5c g5cVar = (g5c) view;
                        Switch r3 = g5cVar.e;
                        g5cVar.setChecked(!r3.h);
                        cj6Var.r.setVisibility(r3.h ? 0 : 8);
                        cn.r(runnableArr[0]);
                        boolean z3 = r3.h;
                        zi6 zi6Var2 = cj6Var.f;
                        if (z3) {
                            zi6Var2.setChecked(false);
                            cj6Var.f.setCheckBoxIcon(R.drawable.permission_locked);
                            cj6Var.h.setText(xo6.M0(2131754154, null));
                            vi6 vi6Var = new vi6(cj6Var, (byte) 1);
                            runnableArr[0] = vi6Var;
                            cn.h3(vi6Var, 60L);
                            break;
                        } else {
                            zi6Var2.setCheckBoxIcon(0);
                            cj6Var.h.setText(xo6.M0(2131754155, null));
                            vi6 vi6Var2 = new vi6(cj6Var, b3);
                            runnableArr[0] = vi6Var2;
                            cn.g3(vi6Var2);
                            break;
                        }
                    }
                }
                break;
            case 9:
                eq6 eq6Var = (eq6) this.b;
                eq6Var.J0((zp6) this.c);
                yp6 yp6Var = eq6Var.S0;
                if (yp6Var != null) {
                    yp6Var.dismiss();
                    break;
                }
                break;
            case 10:
                ps6 ps6Var = (ps6) this.b;
                Context context2 = (Context) this.c;
                String string = ps6Var.H.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    c7c c7cVar = new c7c();
                    c7cVar.a |= 256;
                    c7cVar.b = indexOf;
                    int i14 = lastIndexOf + 1;
                    c7cVar.c = i14;
                    spannableStringBuilder.setSpan(new d7c(c7cVar, 0), indexOf, i14, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.V = xo6.M0(2131748364, null);
                SpannableStringBuilder W2 = cn.W2(xo6.M0(2131748368, null));
                int i15 = ps6Var.K;
                int i16 = i15 / 86400;
                int i17 = i15 % 86400;
                int i18 = i17 / 3600;
                int i19 = (i17 % 3600) / 60;
                if (i16 == 0 && i18 == 0) {
                    i19 = Math.max(1, i19);
                }
                if (i16 == 0 || i18 == 0) {
                    c = 0;
                    if (i18 == 0 || i19 == 0) {
                        c2 = 1;
                        a0 = i16 != 0 ? xo6.a0(null, null, 2131748370, xo6.G(i16, "Days", new Object[0])) : i18 != 0 ? xo6.a0(null, null, 2131748370, xo6.G(i16, "Hours", new Object[0])) : xo6.a0(null, null, 2131748370, xo6.G(i19, "Minutes", new Object[0]));
                    } else {
                        c2 = 1;
                        a0 = xo6.a0(null, null, 2131748371, xo6.G(i18, "Hours", new Object[0]), xo6.G(i19, "Minutes", new Object[0]));
                    }
                } else {
                    c = 0;
                    a0 = xo6.a0(null, null, 2131748371, xo6.G(i16, "Days", new Object[0]), xo6.G(i18, "Hours", new Object[0]));
                    c2 = 1;
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[c2] = a0;
                alertDialog$Builder3.a.X = cn.n0(W2, charSequenceArr);
                alertDialog$Builder3.j(xo6.M0(2131748372, null), new g75((Object) ps6Var, (byte) 29));
                alertDialog$Builder3.g(xo6.M0(2131752532, null), null);
                alertDialog$Builder3.o();
                break;
            case 11:
                ys6 ys6Var = (ys6) this.b;
                Context context3 = (Context) this.c;
                ev6 ev6Var = ys6Var.H;
                if (ev6Var.Z.getTag() == null) {
                    if (ys6Var.n.has_recovery) {
                        ev6Var.R1(0, true);
                        TLMethod_auth_requestPasswordRecovery tLMethod_auth_requestPasswordRecovery = new TLMethod_auth_requestPasswordRecovery();
                        i = ((e) ev6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_requestPasswordRecovery, new vs6(ys6Var, (byte) 1), 10);
                        break;
                    } else {
                        cn.x1(ys6Var.a);
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                        alertDialog$Builder4.a.V = xo6.M0(2131745629, null);
                        alertDialog$Builder4.a.X = xo6.M0(2131745631, null);
                        alertDialog$Builder4.j(xo6.M0(2131751964, null), null);
                        alertDialog$Builder4.g(xo6.M0(2131745675, null), new xs6(ys6Var, (byte) 0));
                        alertDialog$Builder4.o();
                        break;
                    }
                }
                break;
            case 12:
                iu6 iu6Var = (iu6) this.b;
                Context context4 = (Context) this.c;
                ev6 ev6Var2 = iu6Var.y0;
                if (ev6Var2.J == 4) {
                    if (!iu6Var.j0) {
                        e4b.m0(ev6Var2, new wd((byte) 10), true);
                        break;
                    }
                } else {
                    Bundle bundle3 = iu6Var.u0;
                    if (bundle3 != null && (tL_auth_sentCode = iu6Var.v0) != null) {
                        ev6Var2.F1(bundle3, tL_auth_sentCode, true);
                        break;
                    } else if (!iu6Var.j0) {
                        gu6 gu6Var = iu6Var.w;
                        if ((gu6Var == null || gu6Var.getVisibility() == 8) && !iu6Var.o0) {
                            if (iu6Var.m0 == 0) {
                                TLMethod_auth_reportMissingCode tLMethod_auth_reportMissingCode = new TLMethod_auth_reportMissingCode();
                                tLMethod_auth_reportMissingCode.phone_number = iu6Var.d;
                                tLMethod_auth_reportMissingCode.phone_code_hash = iu6Var.c;
                                tLMethod_auth_reportMissingCode.mnc = "";
                                try {
                                    String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                    if (!TextUtils.isEmpty(networkOperator)) {
                                        networkOperator.substring(0, 3);
                                        tLMethod_auth_reportMissingCode.mnc = networkOperator.substring(3);
                                    }
                                    i2 = 1;
                                } catch (Exception e) {
                                    i2 = 1;
                                    tk4.g(e, true);
                                }
                                iu6Var.y0.getConnectionsManager().sendRequest(tLMethod_auth_reportMissingCode, null, 8);
                                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                                alertDialog$Builder5.a.V = xo6.M0(2131745629, null);
                                Object[] objArr = new Object[i2];
                                objArr[0] = iu6Var.b;
                                alertDialog$Builder5.a.X = cn.W2(xo6.a0(null, null, 2131751368, objArr));
                                alertDialog$Builder5.h(xo6.M0(2131751369, null), new x44(iu6Var, context4, (byte) 29));
                                alertDialog$Builder5.j(xo6.M0(2131751964, null), null);
                                alertDialog$Builder5.g(xo6.M0(2131751371, null), new wt6(iu6Var, (byte) 1));
                                alertDialog$Builder5.o();
                                break;
                            } else if (iu6Var.y0.Z.getTag() == null) {
                                iu6Var.v();
                                break;
                            }
                        }
                    }
                }
                break;
            case 13:
                dv6 dv6Var = (dv6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = dv6Var.U;
                if (toast != null) {
                    toast.cancel();
                    dv6Var.U = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i20 = dv6Var.S;
                if (i20 <= 0 || currentTimeMillis - dv6Var.T <= 1500) {
                    i3 = 0;
                    i4 = i20;
                } else {
                    i3 = 0;
                    dv6Var.S = 0;
                    i4 = 0;
                }
                int i21 = i4 + 1;
                dv6Var.S = i21;
                dv6Var.T = currentTimeMillis;
                if (i21 >= 5) {
                    dv6Var.S = i3;
                    dv6Var.T = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(dv6Var.getContext());
                    alertDialog$Builder6.a.V = xo6.M0(2131745039, null);
                    alertDialog$Builder6.e(new String[]{xo6.M0(g41.a ? 2131751562 : 2131751554, null), xo6.M0(2131751536, null)}, new j50(dv6Var, b3));
                    alertDialog$Builder6.o();
                    break;
                } else if (i21 > 1) {
                    Toast makeText = Toast.makeText(context5, xo6.G(5 - i21, "DebugMenuLoginToast", new Object[0]), 0);
                    dv6Var.U = makeText;
                    makeText.show();
                    break;
                }
                break;
            case 14:
                ok7 ok7Var = (ok7) this.b;
                fi7 fi7Var = (fi7) this.c;
                qk7 qk7Var = ok7Var.d;
                if (!qk7Var.k0(fi7Var)) {
                    qk7Var.getOrCreateStoryViewer().J(qk7Var.getParentActivity(), fi7Var.l, cqb.a(qk7Var.f));
                    break;
                }
                break;
            case 15:
                c18 c18Var = (c18) this.b;
                Runnable runnable = (Runnable) this.c;
                c18Var.finishPreviewFragment();
                runnable.run();
                break;
            case 16:
                x88 x88Var = (x88) this.b;
                h21 h21Var = (h21) this.c;
                if (!x88Var.f2) {
                    h21Var.run();
                    break;
                }
                break;
            case 17:
                fa8 fa8Var = (fa8) this.b;
                kyc kycVar = (kyc) this.c;
                f81 f81Var = fa8Var.p1;
                if (f81Var.h0 && !f81Var.U) {
                    cn.x1(fa8Var.m1);
                    kycVar.a(Long.valueOf(fa8Var.r1));
                    break;
                }
                break;
            case 18:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                passcodeActivity.h.setInputType((atomicBoolean.get() ? j38.Z1 : 128) | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                n9c.s(passcodeActivity.s, atomicBoolean.get() ? l8c.f6 : l8c.B6, null, PorterDuff.Mode.SRC_ATOP);
                break;
            case 19:
                ((p) this.b).w0(view, (String) this.c);
                break;
            case 20:
                jn8 jn8Var = (jn8) this.b;
                i01 i01Var = (i01) this.c;
                ((cwb) jn8Var.u1).h(new z19(jn8Var.n0.f, 14, false));
                i01Var.dismiss();
                break;
            case 21:
                jn8 jn8Var2 = (jn8) this.b;
                sqb sqbVar = (sqb) this.c;
                lwb lwbVar = jn8Var2.n0;
                if (sqbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    long longValue = sqbVar.b.longValue();
                    Long l = sqbVar.b;
                    if (longValue >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (!sqbVar.e || (num = sqbVar.d) == null) {
                        lwbVar.L(new ProfileActivity(bundle4, null));
                        break;
                    } else {
                        bundle4.putInt("message_id", num.intValue());
                        lwbVar.L(new yx1(bundle4));
                        break;
                    }
                } else {
                    w51 Q = new d61(jn8Var2.G0, jn8Var2.f0).Q(R.raw.error, 36, xo6.M0(2131744111, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 22:
                en8 en8Var = (en8) this.b;
                trb trbVar = (trb) this.c;
                jn8 jn8Var3 = en8Var.x;
                o54 alert = trbVar.getAlert();
                if (alert != null && (fn8Var = jn8Var3.u1) != null) {
                    ((cwb) fn8Var).h(alert);
                    jn8Var3.X0.a();
                    break;
                }
                break;
            case 23:
                mo8 mo8Var = (mo8) this.b;
                h8c h8cVar = (h8c) this.c;
                ArrayList arrayList = mo8Var.E1;
                ArrayList arrayList2 = mo8Var.F1;
                e eVar4 = mo8Var.r1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = mo8Var.G1;
                if (mo8Var.C1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(mo8Var.getContext());
                    alertDialog$Builder7.a.V = xo6.M0(2131754437, null);
                    alertDialog$Builder7.g(xo6.M0(2131752532, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{xo6.M0(2131751640, null), xo6.M0(2131754368, null)}, new io8(mo8Var));
                    alertDialog$Builder7.o();
                    break;
                } else {
                    if (tL_userContact_old2.restriction_reason.isEmpty()) {
                        j = 0;
                        sb = new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", j03.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                    } else {
                        sb = new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text);
                        j = 0;
                    }
                    int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                    if (lastIndexOf2 >= 0) {
                        tL_userContact_old2.phone = null;
                        int size = arrayList2.size() - 1;
                        while (size >= 0) {
                            bn bnVar = (bn) arrayList2.get(size);
                            boolean z4 = bnVar.d;
                            int i22 = i6;
                            ?? r6 = bnVar.a;
                            if (z4) {
                                if (tL_userContact_old2.phone == null) {
                                    tL_userContact_old2.phone = bnVar.c(z);
                                }
                                for (?? r14 = z; r14 < r6.size(); r14++) {
                                    sb.insert(lastIndexOf2, ((String) r6.get(r14)) + "\n");
                                }
                            }
                            size--;
                            i6 = i22;
                            z = false;
                        }
                        i5 = i6;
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
                        i5 = 1;
                    }
                    boolean z6 = eVar4 instanceof yx1;
                    if (z6) {
                        yx1 yx1Var = (yx1) eVar4;
                        if (yx1Var.b8()) {
                            el.I(mo8Var.getContext(), yx1Var.a(), new co8(mo8Var), h8cVar);
                            break;
                        }
                    }
                    el.X(mo8Var.a, z6 ? ((yx1) eVar4).a() : j, i5, new sj7(mo8Var, b));
                    break;
                }
            case 24:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                g76 g76Var3 = (g76) this.c;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (photoViewer.V4 != null) {
                    g76Var3.v();
                    e eVar5 = photoViewer.o4;
                    if (eVar5 instanceof yx1) {
                        ((yx1) eVar5).fa(photoViewer.V4, false, true);
                    }
                    m31.t(photoViewer.I, Uri.parse(photoViewer.V4.T0), true, false, false, null, null, false, pq7.v1(photoViewer.X).r4.P2.f, false, false);
                    break;
                }
                break;
            case 25:
                a(view);
                break;
            case 26:
                va2.u0((yx1) this.c, 41026, new sj7((yx8) this.b, (byte) 15), null);
                break;
            case 27:
                ((g76) this.b).N((g76) this.c);
                break;
            case 28:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                AlertDialog$Builder alertDialog$Builder8 = (AlertDialog$Builder) this.c;
                privacySettingsActivity.getClass();
                alertDialog$Builder8.a.M0.run();
                Integer num3 = (Integer) view.getTag();
                int i23 = num3.intValue() == 0 ? 30 : num3.intValue() == 1 ? 90 : num3.intValue() == 2 ? j38.L2 : num3.intValue() == 3 ? 365 : num3.intValue() == 4 ? 548 : num3.intValue() == 5 ? 730 : 0;
                ef efVar = new ef(3, null, privacySettingsActivity.getParentActivity());
                efVar.m0 = false;
                efVar.show();
                TLMethod_account_setAccountTTL tLMethod_account_setAccountTTL = new TLMethod_account_setAccountTTL();
                TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
                tLMethod_account_setAccountTTL.ttl = tL_accountDaysTTL;
                tL_accountDaysTTL.days = i23;
                privacySettingsActivity.getConnectionsManager().sendRequest(tLMethod_account_setAccountTTL, new zi8(privacySettingsActivity, efVar, tLMethod_account_setAccountTTL, b2));
                break;
            default:
                d59 d59Var = (d59) this.b;
                vj9 vj9Var = (vj9) this.c;
                boolean z7 = d59Var.w;
                d59Var.w = !z7;
                if (z7) {
                    vj9Var.I(69);
                    vj9Var.L(99);
                } else {
                    vj9Var.I(36);
                    vj9Var.L(69);
                }
                vj9Var.start();
                break;
        }
    }
}
