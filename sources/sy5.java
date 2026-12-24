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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sy5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sy5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(View view) {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Activity activity = (Activity) this.c;
        Drawable[] drawableArr = PhotoViewer.f9;
        if (photoViewer.L0() || photoViewer.r) {
            return;
        }
        int i = photoViewer.O4;
        if (i >= 0 && i < photoViewer.g7.size()) {
            Object obj = photoViewer.g7.get(photoViewer.O4);
            if (obj instanceof xv6) {
                xv6 xv6Var = (xv6) obj;
                if (!xv6Var.b || xv6Var.d()) {
                    xv6Var.z = Boolean.valueOf(!xv6Var.c());
                    photoViewer.k1.setPhotoState(xv6Var.c());
                    boolean c = xv6Var.c();
                    in5 in5Var = photoViewer.l1;
                    if (in5Var != null) {
                        in5Var.f(true);
                        photoViewer.l1 = null;
                    }
                    if (photoViewer.F != null) {
                        photoViewer.l1 = new in5(photoViewer.F, 3);
                        SpannableStringBuilder append = new SpannableStringBuilder("x ").append((CharSequence) wi6.M0(c ? 2131746853 : 2131746852, null));
                        append.setSpan(new gp2(c ? R.drawable.menu_quality_hd_filled : R.drawable.menu_quality_sd_filled, 0), 0, 1, 33);
                        photoViewer.l1.u(append);
                        photoViewer.f0.addView(photoViewer.l1, n6f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                        photoViewer.l1.setTranslationY(photoViewer.Q0.getTranslationY());
                        photoViewer.l1.p(0.0f, (photoViewer.k1.getWidth() / 2.0f) + photoViewer.k1.getX() + photoViewer.I0.getX());
                        in5 in5Var2 = photoViewer.l1;
                        in5Var2.r0 = new oh(in5Var2, (byte) 6);
                        in5Var2.d = 3500L;
                        in5Var2.x();
                    }
                    hqa.e1 = xv6Var.c();
                    a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", hqa.e1).apply();
                    return;
                }
            }
        }
        if (photoViewer.k1.getTag() != null) {
            photoViewer.i2(true);
            photoViewer.y1(1);
            return;
        }
        if (photoViewer.r8) {
            mac macVar = photoViewer.n1;
            if (macVar == null) {
                mn8 mn8Var = photoViewer.f0;
                macVar = new mac(activity);
                macVar.d = new eyb(macVar, (byte) 12);
                macVar.setBackgroundDrawable(p0c.Z(bm.M(3.0f), -871296751));
                macVar.setTextColor(-1);
                macVar.setTextSize(1, 14.0f);
                macVar.setPadding(bm.M(8.0f), bm.M(7.0f), bm.M(8.0f), bm.M(7.0f));
                macVar.setGravity(16);
                mn8Var.addView(macVar, n6f.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                macVar.setVisibility(8);
                photoViewer.n1 = macVar;
            }
            macVar.setText(wi6.M0(2131743060, "VideoQualityIsTooLow"));
            mac macVar2 = photoViewer.n1;
            zrc zrcVar = photoViewer.k1;
            eyb eybVar = macVar2.d;
            if (zrcVar != null) {
                macVar2.a = zrcVar;
                macVar2.a();
                macVar2.c = true;
                bm.r(eybVar);
                bm.h3(eybVar, 2000L);
                ViewPropertyAnimator viewPropertyAnimator = macVar2.b;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.setListener(null);
                    macVar2.b.cancel();
                    macVar2.b = null;
                }
                if (macVar2.getVisibility() != 0) {
                    macVar2.setAlpha(0.0f);
                    macVar2.setVisibility(0);
                    ViewPropertyAnimator listener = macVar2.animate().setDuration(300L).alpha(1.0f).setListener(null);
                    macVar2.b = listener;
                    listener.start();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10, types: [int] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v19, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r3v23, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r4v16, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        char c;
        String a0;
        int i;
        TLRPC.TL_auth_sentCode tL_auth_sentCode;
        int i2;
        int i3;
        Integer num;
        rg8 rg8Var;
        long j;
        byte b = 10;
        byte b2 = 4;
        byte b3 = 2;
        boolean z = false;
        switch (this.a) {
            case 0:
                wy5 wy5Var = (wy5) this.b;
                fd9 fd9Var = (fd9) this.c;
                if (!om3.F4) {
                    om3.F4 = true;
                    boolean o = p0c.I.o();
                    boolean z2 = !o;
                    o0c P0 = !o ? p0c.P0("Night") : p0c.P0("Blue");
                    p0c.o = 0;
                    p0c.u1();
                    p0c.x();
                    cd9 cd9Var = wy5Var.w;
                    cd9Var.L(!o ? cd9Var.e[0] - 1 : 0);
                    fd9Var.d();
                    int[] iArr = {(fd9Var.getMeasuredWidth() / 2) + r10, (fd9Var.getMeasuredHeight() / 2) + r10};
                    fd9Var.getLocationInWindow(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    xw7.e().k(xw7.B4, P0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z2), fd9Var);
                    fd9Var.setContentDescription(wi6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
            case 1:
                g16 g16Var = (g16) this.b;
                ((qj3) this.c).run();
                if (g16Var.Q) {
                    g16Var.v();
                    break;
                }
                break;
            case 2:
                g16 g16Var2 = (g16) this.b;
                kx6 kx6Var = (kx6) this.c;
                g16Var2.v();
                kx6Var.run();
                break;
            case 3:
                b36 b36Var = (b36) this.b;
                z26 z26Var = (z26) this.c;
                TLRPC.InputPeer l1 = pk7.u1(b36Var.a).l1(fc7.F1(b36Var.s1));
                if (b36Var.r1 != 2) {
                    b36Var.u1 = l1;
                } else if (b36Var.s1 != b36Var.t1) {
                    z26Var.a(l1, b36Var.o1.size() > 1, false, false);
                }
                b36Var.dismiss();
                break;
            case 4:
                o46 o46Var = (o46) this.b;
                e eVar = (e) this.c;
                o46Var.R.dismiss();
                if (o46Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i6 = o46Var.d0;
                    if (i6 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i6 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    om3 om3Var = new om3(bundle);
                    om3Var.E2 = new t64(o46Var, om3Var, b);
                    eVar.presentFragment(om3Var);
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, o46Var.d0);
                    m71 m71Var = new m71(bundle2);
                    m71Var.d = o46Var.g0;
                    m71Var.Z();
                    eVar.presentFragment(m71Var);
                    break;
                }
            case 5:
                ti6[] ti6VarArr = (ti6[]) this.b;
                e66[] e66VarArr = (e66[]) this.c;
                String str = LaunchActivity.G1;
                Integer num2 = (Integer) view.getTag();
                ti6VarArr[0] = ((e66) view).getCurrentLocale();
                int i7 = 0;
                while (i7 < 2) {
                    e66VarArr[i7].a.a(i7 == num2.intValue(), true);
                    i7++;
                }
                break;
            case 6:
                qb6 qb6Var = (qb6) this.b;
                Context context = (Context) this.c;
                e eVar2 = qb6Var.B2;
                int i8 = qb6Var.Y1;
                if (i8 != 11 && i8 != 34) {
                    byte b4 = 25;
                    byte b5 = 20;
                    if (i8 != 19 && i8 != 32 && !qb6Var.f1()) {
                        if (i8 != 18 && i8 != 20 && i8 != 24 && i8 != 25 && i8 != 26 && i8 != 29 && i8 != 22 && i8 != 23 && i8 != 21 && i8 != 27 && i8 != 28 && i8 != 30 && i8 != 35) {
                            if (!znc.h(qb6Var.a).p() && !pk7.u1(qb6Var.a).P3() && !qb6Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, qb6.h1(i8)));
                                    qb6Var.dismiss();
                                    break;
                                }
                            } else {
                                qb6Var.dismiss();
                                break;
                            }
                        } else {
                            bm.g(qb6Var.X0());
                            qb6Var.dismiss();
                            break;
                        }
                    } else {
                        fi1 fi1Var = qb6Var.T1;
                        if (fi1Var.b) {
                            if (!znc.h(qb6Var.a).p() || !vo0.k()) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qb6Var.H0, context);
                                alertDialog$Builder.a.S = wi6.M0(2131746626, null);
                                alertDialog$Builder.a.U = bm.W2(wi6.M0(qb6Var.e1() ? 2131746624 : 2131746625, null));
                                alertDialog$Builder.j(wi6.M0(2131752108, null), new bb6(qb6Var, (byte) 0));
                                alertDialog$Builder.g(wi6.M0(2131752564, null), new ad5(b5));
                                alertDialog$Builder.o();
                                break;
                            } else {
                                fo0.i(qb6Var.R1, qb6Var);
                                break;
                            }
                        } else if (fi1Var.a) {
                            if (fi1Var.c == 0) {
                                if (!fi1Var.e || !vo0.k()) {
                                    qb6Var.V0();
                                    break;
                                } else {
                                    qb6Var.W1 = true;
                                    qb6Var.o2.e0 = false;
                                    e eVar3 = qb6Var.n1;
                                    fi1 fi1Var2 = qb6Var.T1;
                                    ig9 ig9Var = new ig9(eVar3, fi1Var2.h, fi1Var2.k);
                                    ig9Var.show();
                                    ig9Var.G0 = new o1(qb6Var, b4);
                                    break;
                                }
                            } else {
                                ?? frameLayout = new FrameLayout(qb6Var.getContext());
                                mf0 mf0Var = new mf0(qb6Var.getContext());
                                mf0Var.setRoundRadius(bm.M(30.0f));
                                frameLayout.addView(mf0Var, n6f.c(60.0f, 60));
                                frameLayout.setClipChildren(false);
                                Paint paint = new Paint(1);
                                paint.setColor(p0c.v0(null, p0c.b5, false));
                                frameLayout.addView(new fb6(qb6Var.getContext(), paint, qb6Var.getContext().getDrawable(R.drawable.filled_limit_boost)), n6f.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                                ImageView imageView = new ImageView(qb6Var.getContext());
                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                r1c.s(imageView, p0c.g6, null, PorterDuff.Mode.SRC_ATOP);
                                frameLayout.addView(imageView, n6f.e(24, 24, 17));
                                mf0 mf0Var2 = new mf0(qb6Var.getContext());
                                mf0Var2.setRoundRadius(bm.M(30.0f));
                                frameLayout.addView(mf0Var2, n6f.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                                ?? frameLayout2 = new FrameLayout(qb6Var.getContext());
                                frameLayout2.addView(frameLayout, n6f.e(-2, 60, 1));
                                frameLayout2.setClipChildren(false);
                                TextView textView = new TextView(context);
                                textView.setLetterSpacing(0.025f);
                                r1c.X(textView, p0c.d5, null);
                                textView.setTextSize(1, 16.0f);
                                frameLayout2.addView(textView, n6f.t(-1, -2, 0, 24, 80, 24, 0));
                                ad0 ad0Var = new ad0((k0c) null);
                                TLRPC.Chat M0 = pk7.u1(qb6Var.a).M0(Long.valueOf(-qb6Var.T1.c));
                                ad0Var.p(M0);
                                mf0Var.g(M0, ad0Var);
                                ad0 ad0Var2 = new ad0((k0c) null);
                                TLRPC.Chat M02 = pk7.u1(qb6Var.a).M0(Long.valueOf(-qb6Var.R1));
                                ad0Var2.p(M02);
                                mf0Var2.g(M02, ad0Var2);
                                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                                alertDialog$Builder2.n(frameLayout2);
                                nu9.r("ReplaceBoostChannelDescription", null, 2131745860, new Object[]{M0.title, M02.title}, textView);
                                alertDialog$Builder2.j(wi6.M0(2131745862, null), new bb6(qb6Var, true ? 1 : 0));
                                alertDialog$Builder2.g(wi6.M0(2131752564, null), new ad5((byte) 21));
                                alertDialog$Builder2.o();
                                break;
                            }
                        } else {
                            int i9 = fi1Var.f;
                            if (i9 != 0) {
                                fo0.g(i9);
                                break;
                            }
                        }
                    }
                }
                break;
            case 7:
                dk.x((Context) this.c, wi6.M0(2131750833, null), wi6.M0(2131745094, null), -1L, new rc6((bd6) this.b, (byte) 0));
                break;
            case 8:
                bd6 bd6Var = (bd6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (bd6Var.e == null) {
                    yc6 yc6Var = bd6Var.f;
                    if (yc6Var.e.h) {
                        int i10 = -bd6Var.N;
                        bd6Var.N = i10;
                        bm.E3(i10, yc6Var, null);
                        break;
                    } else {
                        kxb kxbVar = (kxb) view;
                        Switch r3 = kxbVar.e;
                        kxbVar.setChecked(!r3.h);
                        bd6Var.r.setVisibility(r3.h ? 0 : 8);
                        bm.r(runnableArr[0]);
                        boolean z3 = r3.h;
                        yc6 yc6Var2 = bd6Var.f;
                        if (z3) {
                            yc6Var2.setChecked(false);
                            bd6Var.f.setCheckBoxIcon(R.drawable.permission_locked);
                            bd6Var.h.setText(wi6.M0(2131754186, null));
                            uc6 uc6Var = new uc6(bd6Var, true ? 1 : 0);
                            runnableArr[0] = uc6Var;
                            bm.h3(uc6Var, 60L);
                            break;
                        } else {
                            yc6Var2.setCheckBoxIcon(0);
                            bd6Var.h.setText(wi6.M0(2131754187, null));
                            uc6 uc6Var2 = new uc6(bd6Var, b3);
                            runnableArr[0] = uc6Var2;
                            bm.g3(uc6Var2);
                            break;
                        }
                    }
                }
                break;
            case 9:
                ck6 ck6Var = (ck6) this.b;
                ck6Var.C0((xj6) this.c);
                wj6 wj6Var = ck6Var.P0;
                if (wj6Var != null) {
                    wj6Var.dismiss();
                    break;
                }
                break;
            case 10:
                nm6 nm6Var = (nm6) this.b;
                Context context2 = (Context) this.c;
                String string = nm6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    gzb gzbVar = new gzb();
                    gzbVar.a |= 256;
                    gzbVar.b = indexOf;
                    int i11 = lastIndexOf + 1;
                    gzbVar.c = i11;
                    spannableStringBuilder.setSpan(new hzb(gzbVar, 0), indexOf, i11, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = wi6.M0(2131748397, null);
                SpannableStringBuilder W2 = bm.W2(wi6.M0(2131748401, null));
                int i12 = nm6Var.H;
                int i13 = i12 / 86400;
                int i14 = i12 % 86400;
                int i15 = i14 / 3600;
                int i16 = (i14 % 3600) / 60;
                if (i13 == 0 && i15 == 0) {
                    i16 = Math.max(1, i16);
                }
                if (i13 == 0 || i15 == 0) {
                    c = 0;
                    a0 = (i15 == 0 || i16 == 0) ? i13 != 0 ? wi6.a0(null, null, 2131748403, wi6.G(i13, "Days", new Object[0])) : i15 != 0 ? wi6.a0(null, null, 2131748403, wi6.G(i13, "Hours", new Object[0])) : wi6.a0(null, null, 2131748403, wi6.G(i16, "Minutes", new Object[0])) : wi6.a0(null, null, 2131748404, wi6.G(i15, "Hours", new Object[0]), wi6.G(i16, "Minutes", new Object[0]));
                } else {
                    c = 0;
                    a0 = wi6.a0(null, null, 2131748404, wi6.G(i13, "Days", new Object[0]), wi6.G(i15, "Hours", new Object[0]));
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.U = bm.n0(W2, charSequenceArr);
                alertDialog$Builder3.j(wi6.M0(2131748405, null), new c45((Object) nm6Var, (byte) 27));
                alertDialog$Builder3.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder3.o();
                break;
            case 11:
                vm6 vm6Var = (vm6) this.b;
                Context context3 = (Context) this.c;
                cp6 cp6Var = vm6Var.E;
                if (cp6Var.W.getTag() == null) {
                    if (vm6Var.n.has_recovery) {
                        cp6Var.K1(0, true);
                        TLMethod_auth_requestPasswordRecovery tLMethod_auth_requestPasswordRecovery = new TLMethod_auth_requestPasswordRecovery();
                        i = ((e) cp6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_requestPasswordRecovery, new tm6(vm6Var, true ? 1 : 0), 10);
                        break;
                    } else {
                        bm.x1(vm6Var.a);
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                        alertDialog$Builder4.a.S = wi6.M0(2131745660, null);
                        alertDialog$Builder4.a.U = wi6.M0(2131745662, null);
                        alertDialog$Builder4.j(wi6.M0(2131751997, null), null);
                        alertDialog$Builder4.g(wi6.M0(2131745706, null), new c45((Object) vm6Var, (byte) 28));
                        alertDialog$Builder4.o();
                        break;
                    }
                }
                break;
            case 12:
                fo6 fo6Var = (fo6) this.b;
                Context context4 = (Context) this.c;
                cp6 cp6Var2 = fo6Var.v0;
                if (cp6Var2.G == 4) {
                    if (!fo6Var.g0) {
                        mwa.f0(cp6Var2, new vc(b), true);
                        break;
                    }
                } else {
                    Bundle bundle3 = fo6Var.r0;
                    if (bundle3 != null && (tL_auth_sentCode = fo6Var.s0) != null) {
                        cp6Var2.y1(bundle3, tL_auth_sentCode, true);
                        break;
                    } else if (!fo6Var.g0) {
                        do6 do6Var = fo6Var.w;
                        if ((do6Var == null || do6Var.getVisibility() == 8) && !fo6Var.l0) {
                            if (fo6Var.j0 == 0) {
                                TLMethod_auth_reportMissingCode tLMethod_auth_reportMissingCode = new TLMethod_auth_reportMissingCode();
                                tLMethod_auth_reportMissingCode.phone_number = fo6Var.d;
                                tLMethod_auth_reportMissingCode.phone_code_hash = fo6Var.c;
                                tLMethod_auth_reportMissingCode.mnc = "";
                                try {
                                    String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                    if (!TextUtils.isEmpty(networkOperator)) {
                                        networkOperator.substring(0, 3);
                                        tLMethod_auth_reportMissingCode.mnc = networkOperator.substring(3);
                                    }
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                }
                                fo6Var.v0.getConnectionsManager().sendRequest(tLMethod_auth_reportMissingCode, null, 8);
                                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                                alertDialog$Builder5.a.S = wi6.M0(2131745660, null);
                                alertDialog$Builder5.a.U = bm.W2(wi6.a0(null, null, 2131751401, fo6Var.b));
                                alertDialog$Builder5.h(wi6.M0(2131751402, null), new t64(fo6Var, context4, (byte) 27));
                                alertDialog$Builder5.j(wi6.M0(2131751997, null), null);
                                alertDialog$Builder5.g(wi6.M0(2131751404, null), new tn6(fo6Var, true ? 1 : 0));
                                alertDialog$Builder5.o();
                                break;
                            } else if (fo6Var.v0.W.getTag() == null) {
                                fo6Var.v();
                                break;
                            }
                        }
                    }
                }
                break;
            case 13:
                bp6 bp6Var = (bp6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = bp6Var.R;
                if (toast != null) {
                    toast.cancel();
                    bp6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i17 = bp6Var.P;
                if (i17 <= 0 || currentTimeMillis - bp6Var.Q <= 1500) {
                    i2 = 0;
                    i3 = i17;
                } else {
                    i2 = 0;
                    bp6Var.P = 0;
                    i3 = 0;
                }
                int i18 = i3 + 1;
                bp6Var.P = i18;
                bp6Var.Q = currentTimeMillis;
                if (i18 >= 5) {
                    bp6Var.P = i2;
                    bp6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(bp6Var.getContext());
                    alertDialog$Builder6.a.S = wi6.M0(2131745070, null);
                    alertDialog$Builder6.e(new String[]{wi6.M0(l21.a ? 2131751595 : 2131751587, null), wi6.M0(2131751569, null)}, new y30(bp6Var, b3));
                    alertDialog$Builder6.o();
                    break;
                } else if (i18 > 1) {
                    Toast makeText = Toast.makeText(context5, wi6.G(5 - i18, "DebugMenuLoginToast", new Object[0]), 0);
                    bp6Var.R = makeText;
                    makeText.show();
                    break;
                }
                break;
            case 14:
                ne7 ne7Var = (ne7) this.b;
                fc7 fc7Var = (fc7) this.c;
                pe7 pe7Var = ne7Var.d;
                if (!pe7Var.d0(fc7Var)) {
                    pe7Var.getOrCreateStoryViewer().J(pe7Var.getParentActivity(), fc7Var.l, gib.a(pe7Var.f));
                    break;
                }
                break;
            case 15:
                su7 su7Var = (su7) this.b;
                Runnable runnable = (Runnable) this.c;
                su7Var.finishPreviewFragment();
                runnable.run();
                break;
            case 16:
                k28 k28Var = (k28) this.b;
                o01 o01Var = (o01) this.c;
                if (!k28Var.c2) {
                    o01Var.run();
                    break;
                }
                break;
            case 17:
                r38 r38Var = (r38) this.b;
                cqc cqcVar = (cqc) this.c;
                l61 l61Var = r38Var.m1;
                if (l61Var.e0 && !l61Var.R) {
                    bm.x1(r38Var.j1);
                    cqcVar.a(Long.valueOf(r38Var.o1));
                    break;
                }
                break;
            case 18:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                passcodeActivity.h.setInputType((atomicBoolean.get() ? xw7.Z1 : 128) | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                r1c.s(passcodeActivity.s, atomicBoolean.get() ? p0c.f6 : p0c.B6, null, PorterDuff.Mode.SRC_ATOP);
                break;
            case 19:
                ((p) this.b).p0(view, (String) this.c);
                break;
            case 20:
                vg8 vg8Var = (vg8) this.b;
                ry0 ry0Var = (ry0) this.c;
                ((hob) vg8Var.r1).h(new lv8(vg8Var.k0.f, 14, false));
                ry0Var.dismiss();
                break;
            case 21:
                vg8 vg8Var2 = (vg8) this.b;
                wib wibVar = (wib) this.c;
                qob qobVar = vg8Var2.k0;
                if (wibVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    long longValue = wibVar.b.longValue();
                    Long l = wibVar.b;
                    if (longValue >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (!wibVar.e || (num = wibVar.d) == null) {
                        qobVar.L(new ProfileActivity(bundle4, null));
                        break;
                    } else {
                        bundle4.putInt("message_id", num.intValue());
                        qobVar.L(new zv1(bundle4));
                        break;
                    }
                } else {
                    b41 Q = new j41(vg8Var2.D0, vg8Var2.c0).Q(R.raw.error, 36, wi6.M0(2131744142, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 22:
                qg8 qg8Var = (qg8) this.b;
                zjb zjbVar = (zjb) this.c;
                vg8 vg8Var3 = qg8Var.x;
                l14 alert = zjbVar.getAlert();
                if (alert != null && (rg8Var = vg8Var3.r1) != null) {
                    ((hob) rg8Var).h(alert);
                    vg8Var3.U0.a();
                    break;
                }
                break;
            case 23:
                zh8 zh8Var = (zh8) this.b;
                k0c k0cVar = (k0c) this.c;
                ArrayList arrayList = zh8Var.B1;
                ArrayList arrayList2 = zh8Var.C1;
                e eVar4 = zh8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = zh8Var.D1;
                if (zh8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(zh8Var.getContext());
                    alertDialog$Builder7.a.S = wi6.M0(2131754437, null);
                    alertDialog$Builder7.g(wi6.M0(2131752564, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{wi6.M0(2131751673, null), wi6.M0(2131754368, null)}, new uh8(zh8Var));
                    alertDialog$Builder7.o();
                    break;
                } else {
                    StringBuilder sb = !tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", yx2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                    int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                    if (lastIndexOf2 >= 0) {
                        tL_userContact_old2.phone = null;
                        int size = arrayList2.size() - 1;
                        while (size >= 0) {
                            am amVar = (am) arrayList2.get(size);
                            boolean z4 = amVar.d;
                            ?? r15 = amVar.a;
                            if (z4) {
                                if (tL_userContact_old2.phone == null) {
                                    tL_userContact_old2.phone = amVar.c(z);
                                }
                                for (?? r13 = z; r13 < r15.size(); r13++) {
                                    sb.insert(lastIndexOf2, ((String) r15.get(r13)) + "\n");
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
                    boolean z6 = eVar4 instanceof zv1;
                    if (z6) {
                        zv1 zv1Var = (zv1) eVar4;
                        if (zv1Var.U7()) {
                            dk.I(zh8Var.getContext(), zv1Var.a(), new oh8(zh8Var), k0cVar);
                            break;
                        }
                    }
                    dk.X(zh8Var.a, z6 ? ((zv1) eVar4).a() : j, 1, new qc7(zh8Var, (byte) 15));
                    break;
                }
            case 24:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                g16 g16Var3 = (g16) this.c;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (photoViewer.S4 != null) {
                    g16Var3.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof zv1) {
                        ((zv1) eVar5).X9(photoViewer.S4, false, true);
                    }
                    s11.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, pk7.u1(photoViewer.U).n4.P2.f, false, false);
                    break;
                }
                break;
            case 25:
                a(view);
                break;
            case 26:
                q82.v0((zv1) this.c, 41026, new qc7((kr8) this.b, (byte) 16), null);
                break;
            case 27:
                ((g16) this.b).N((g16) this.c);
                break;
            case 28:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                AlertDialog$Builder alertDialog$Builder8 = (AlertDialog$Builder) this.c;
                privacySettingsActivity.getClass();
                alertDialog$Builder8.a.J0.run();
                Integer num3 = (Integer) view.getTag();
                int i19 = num3.intValue() == 0 ? 30 : num3.intValue() == 1 ? 90 : num3.intValue() == 2 ? xw7.L2 : num3.intValue() == 3 ? 365 : num3.intValue() == 4 ? 548 : num3.intValue() == 5 ? 730 : 0;
                de deVar = new de(3, null, privacySettingsActivity.getParentActivity());
                deVar.j0 = false;
                deVar.show();
                TLMethod_account_setAccountTTL tLMethod_account_setAccountTTL = new TLMethod_account_setAccountTTL();
                TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
                tLMethod_account_setAccountTTL.ttl = tL_accountDaysTTL;
                tL_accountDaysTTL.days = i19;
                privacySettingsActivity.getConnectionsManager().sendRequest(tLMethod_account_setAccountTTL, new lc8(privacySettingsActivity, deVar, tLMethod_account_setAccountTTL, b2));
                break;
            default:
                my8 my8Var = (my8) this.b;
                cd9 cd9Var2 = (cd9) this.c;
                boolean z7 = my8Var.w;
                my8Var.w = !z7;
                if (z7) {
                    cd9Var2.I(69);
                    cd9Var2.L(99);
                } else {
                    cd9Var2.I(36);
                    cd9Var2.L(69);
                }
                cd9Var2.start();
                break;
        }
    }
}
