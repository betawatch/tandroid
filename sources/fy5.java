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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fy5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fy5(Object obj, Object obj2, byte b) {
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
            if (obj instanceof uu6) {
                uu6 uu6Var = (uu6) obj;
                if (!uu6Var.b || uu6Var.d()) {
                    uu6Var.z = Boolean.valueOf(!uu6Var.c());
                    photoViewer.k1.setPhotoState(uu6Var.c());
                    boolean c = uu6Var.c();
                    vm5 vm5Var = photoViewer.l1;
                    if (vm5Var != null) {
                        vm5Var.f(true);
                        photoViewer.l1 = null;
                    }
                    if (photoViewer.F != null) {
                        photoViewer.l1 = new vm5(photoViewer.F, 3);
                        SpannableStringBuilder append = new SpannableStringBuilder("x ").append((CharSequence) ii6.M0(c ? 2131746903 : 2131746902, null));
                        append.setSpan(new ip2(c ? R.drawable.menu_quality_hd_filled : R.drawable.menu_quality_sd_filled, 0), 0, 1, 33);
                        photoViewer.l1.u(append);
                        photoViewer.f0.addView(photoViewer.l1, j3f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                        photoViewer.l1.setTranslationY(photoViewer.Q0.getTranslationY());
                        photoViewer.l1.p(0.0f, (photoViewer.k1.getWidth() / 2.0f) + photoViewer.k1.getX() + photoViewer.I0.getX());
                        vm5 vm5Var2 = photoViewer.l1;
                        vm5Var2.r0 = new oh(vm5Var2, (byte) 6);
                        vm5Var2.d = 3500L;
                        vm5Var2.w();
                    }
                    hoa.d1 = uu6Var.c();
                    a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", hoa.d1).apply();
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
            v7c v7cVar = photoViewer.n1;
            if (v7cVar == null) {
                ul8 ul8Var = photoViewer.f0;
                v7cVar = new v7c(activity);
                v7cVar.d = new fub(v7cVar, (byte) 14);
                v7cVar.setBackgroundDrawable(eyb.Y(bm.M(3.0f), -871296751));
                v7cVar.setTextColor(-1);
                v7cVar.setTextSize(1, 14.0f);
                v7cVar.setPadding(bm.M(8.0f), bm.M(7.0f), bm.M(8.0f), bm.M(7.0f));
                v7cVar.setGravity(16);
                ul8Var.addView(v7cVar, j3f.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                v7cVar.setVisibility(8);
                photoViewer.n1 = v7cVar;
            }
            v7cVar.setText(ii6.M0(2131743141, "VideoQualityIsTooLow"));
            v7c v7cVar2 = photoViewer.n1;
            soc socVar = photoViewer.k1;
            fub fubVar = v7cVar2.d;
            if (socVar != null) {
                v7cVar2.a = socVar;
                v7cVar2.a();
                v7cVar2.c = true;
                bm.r(fubVar);
                bm.g3(fubVar, 2000L);
                ViewPropertyAnimator viewPropertyAnimator = v7cVar2.b;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.setListener(null);
                    v7cVar2.b.cancel();
                    v7cVar2.b = null;
                }
                if (v7cVar2.getVisibility() != 0) {
                    v7cVar2.setAlpha(0.0f);
                    v7cVar2.setVisibility(0);
                    ViewPropertyAnimator listener = v7cVar2.animate().setDuration(300L).alpha(1.0f).setListener(null);
                    v7cVar2.b = listener;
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
        bf8 bf8Var;
        long j;
        byte b = 2;
        boolean z = false;
        switch (this.a) {
            case 0:
                jy5 jy5Var = (jy5) this.b;
                hb9 hb9Var = (hb9) this.c;
                if (!om3.F4) {
                    om3.F4 = true;
                    boolean o = eyb.I.o();
                    boolean z2 = !o;
                    dyb O0 = !o ? eyb.O0("Night") : eyb.O0("Blue");
                    eyb.o = 0;
                    eyb.u1();
                    eyb.x();
                    eb9 eb9Var = jy5Var.w;
                    eb9Var.L(!o ? eb9Var.e[0] - 1 : 0);
                    hb9Var.d();
                    int[] iArr = {(hb9Var.getMeasuredWidth() / 2) + r8, (hb9Var.getMeasuredHeight() / 2) + r8};
                    hb9Var.getLocationInWindow(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    sv7.e().k(sv7.y4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z2), hb9Var);
                    hb9Var.setContentDescription(ii6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
            case 1:
                t06 t06Var = (t06) this.b;
                ((rj3) this.c).run();
                if (t06Var.Q) {
                    t06Var.v();
                    break;
                }
                break;
            case 2:
                t06 t06Var2 = (t06) this.b;
                iw6 iw6Var = (iw6) this.c;
                t06Var2.v();
                iw6Var.run();
                break;
            case 3:
                o26 o26Var = (o26) this.b;
                m26 m26Var = (m26) this.c;
                TLRPC.InputPeer j1 = mj7.s1(o26Var.a).j1(bb7.C1(o26Var.s1));
                if (o26Var.r1 != 2) {
                    o26Var.u1 = j1;
                } else if (o26Var.s1 != o26Var.t1) {
                    m26Var.a(j1, o26Var.o1.size() > 1, false, false);
                }
                o26Var.dismiss();
                break;
            case 4:
                b46 b46Var = (b46) this.b;
                e eVar = (e) this.c;
                b46Var.R.dismiss();
                if (b46Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i6 = b46Var.d0;
                    if (i6 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i6 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    om3 om3Var = new om3(bundle);
                    om3Var.E2 = new v64(b46Var, om3Var, (byte) 10);
                    eVar.presentFragment(om3Var);
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, b46Var.d0);
                    p71 p71Var = new p71(bundle2);
                    p71Var.d = b46Var.g0;
                    p71Var.a0();
                    eVar.presentFragment(p71Var);
                    break;
                }
            case 5:
                fi6[] fi6VarArr = (fi6[]) this.b;
                q56[] q56VarArr = (q56[]) this.c;
                String str = LaunchActivity.D1;
                Integer num2 = (Integer) view.getTag();
                fi6VarArr[0] = ((q56) view).getCurrentLocale();
                int i7 = 0;
                while (i7 < 2) {
                    q56VarArr[i7].a.a(i7 == num2.intValue(), true);
                    i7++;
                }
                break;
            case 6:
                cb6 cb6Var = (cb6) this.b;
                Context context = (Context) this.c;
                e eVar2 = cb6Var.B2;
                int i8 = cb6Var.Y1;
                if (i8 != 11 && i8 != 34) {
                    byte b2 = 22;
                    byte b3 = 25;
                    if (i8 != 19 && i8 != 32 && !cb6Var.e1()) {
                        if (i8 != 18 && i8 != 20 && i8 != 24 && i8 != 25 && i8 != 26 && i8 != 29 && i8 != 22 && i8 != 23 && i8 != 21 && i8 != 27 && i8 != 28 && i8 != 30 && i8 != 35) {
                            if (!glc.h(cb6Var.a).p() && !mj7.s1(cb6Var.a).N3() && !cb6Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, cb6.g1(i8)));
                                    cb6Var.dismiss();
                                    break;
                                }
                            } else {
                                cb6Var.dismiss();
                                break;
                            }
                        } else {
                            bm.g(cb6Var.W0());
                            cb6Var.dismiss();
                            break;
                        }
                    } else {
                        ii1 ii1Var = cb6Var.T1;
                        if (ii1Var.b) {
                            if (!glc.h(cb6Var.a).p() || !xo0.k()) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cb6Var.H0, context);
                                alertDialog$Builder.a.S = ii6.M0(2131746676, null);
                                alertDialog$Builder.a.U = bm.V2(ii6.M0(cb6Var.d1() ? 2131746674 : 2131746675, null));
                                alertDialog$Builder.j(ii6.M0(2131752111, null), new na6(cb6Var, (byte) 0));
                                alertDialog$Builder.g(ii6.M0(2131752564, null), new h95((byte) 21));
                                alertDialog$Builder.o();
                                break;
                            } else {
                                ho0.i(cb6Var.R1, cb6Var);
                                break;
                            }
                        } else if (ii1Var.a) {
                            if (ii1Var.c == 0) {
                                if (!ii1Var.e || !xo0.k()) {
                                    cb6Var.U0();
                                    break;
                                } else {
                                    cb6Var.W1 = true;
                                    cb6Var.o2.e0 = false;
                                    e eVar3 = cb6Var.n1;
                                    ii1 ii1Var2 = cb6Var.T1;
                                    le9 le9Var = new le9(eVar3, ii1Var2.h, ii1Var2.k);
                                    le9Var.show();
                                    le9Var.G0 = new o1(cb6Var, b3);
                                    break;
                                }
                            } else {
                                ?? frameLayout = new FrameLayout(cb6Var.getContext());
                                mf0 mf0Var = new mf0(cb6Var.getContext());
                                mf0Var.setRoundRadius(bm.M(30.0f));
                                frameLayout.addView(mf0Var, j3f.c(60.0f, 60));
                                frameLayout.setClipChildren(false);
                                Paint paint = new Paint(1);
                                paint.setColor(eyb.v0(null, eyb.b5, false));
                                frameLayout.addView(new ra6(cb6Var.getContext(), paint, cb6Var.getContext().getDrawable(R.drawable.filled_limit_boost)), j3f.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                                ImageView imageView = new ImageView(cb6Var.getContext());
                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                gzb.s(imageView, eyb.g6, null, PorterDuff.Mode.SRC_ATOP);
                                frameLayout.addView(imageView, j3f.e(24, 24, 17));
                                mf0 mf0Var2 = new mf0(cb6Var.getContext());
                                mf0Var2.setRoundRadius(bm.M(30.0f));
                                frameLayout.addView(mf0Var2, j3f.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                                ?? frameLayout2 = new FrameLayout(cb6Var.getContext());
                                frameLayout2.addView(frameLayout, j3f.e(-2, 60, 1));
                                frameLayout2.setClipChildren(false);
                                TextView textView = new TextView(context);
                                textView.setLetterSpacing(0.025f);
                                gzb.X(textView, eyb.d5, null);
                                textView.setTextSize(1, 16.0f);
                                frameLayout2.addView(textView, j3f.t(-1, -2, 0, 24, 80, 24, 0));
                                ad0 ad0Var = new ad0((ayb) null);
                                TLRPC.Chat M0 = mj7.s1(cb6Var.a).M0(Long.valueOf(-cb6Var.T1.c));
                                ad0Var.p(M0);
                                mf0Var.g(M0, ad0Var);
                                ad0 ad0Var2 = new ad0((ayb) null);
                                TLRPC.Chat M02 = mj7.s1(cb6Var.a).M0(Long.valueOf(-cb6Var.R1));
                                ad0Var2.p(M02);
                                mf0Var2.g(M02, ad0Var2);
                                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                                alertDialog$Builder2.n(frameLayout2);
                                qs9.q("ReplaceBoostChannelDescription", null, 2131745910, new Object[]{M0.title, M02.title}, textView);
                                alertDialog$Builder2.j(ii6.M0(2131745912, null), new na6(cb6Var, true ? 1 : 0));
                                alertDialog$Builder2.g(ii6.M0(2131752564, null), new h95(b2));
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
                dk.x((Context) this.c, ii6.M0(2131750836, null), ii6.M0(2131745144, null), -1L, new dc6((nc6) this.b, (byte) 0));
                break;
            case 8:
                nc6 nc6Var = (nc6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (nc6Var.e == null) {
                    kc6 kc6Var = nc6Var.f;
                    if (kc6Var.e.h) {
                        int i10 = -nc6Var.N;
                        nc6Var.N = i10;
                        bm.D3(i10, kc6Var, null);
                        break;
                    } else {
                        cvb cvbVar = (cvb) view;
                        Switch r3 = cvbVar.e;
                        cvbVar.setChecked(!r3.h);
                        nc6Var.r.setVisibility(r3.h ? 0 : 8);
                        bm.r(runnableArr[0]);
                        boolean z3 = r3.h;
                        kc6 kc6Var2 = nc6Var.f;
                        if (z3) {
                            kc6Var2.setChecked(false);
                            nc6Var.f.setCheckBoxIcon(R.drawable.permission_locked);
                            nc6Var.h.setText(ii6.M0(2131754186, null));
                            gc6 gc6Var = new gc6(nc6Var, true ? 1 : 0);
                            runnableArr[0] = gc6Var;
                            bm.g3(gc6Var, 60L);
                            break;
                        } else {
                            kc6Var2.setCheckBoxIcon(0);
                            nc6Var.h.setText(ii6.M0(2131754187, null));
                            gc6 gc6Var2 = new gc6(nc6Var, b);
                            runnableArr[0] = gc6Var2;
                            bm.f3(gc6Var2);
                            break;
                        }
                    }
                }
                break;
            case 9:
                oj6 oj6Var = (oj6) this.b;
                oj6Var.C0((jj6) this.c);
                ij6 ij6Var = oj6Var.P0;
                if (ij6Var != null) {
                    ij6Var.dismiss();
                    break;
                }
                break;
            case 10:
                yl6 yl6Var = (yl6) this.b;
                Context context2 = (Context) this.c;
                String string = yl6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    xwb xwbVar = new xwb();
                    xwbVar.a |= 256;
                    xwbVar.b = indexOf;
                    int i11 = lastIndexOf + 1;
                    xwbVar.c = i11;
                    spannableStringBuilder.setSpan(new ywb(xwbVar, 0), indexOf, i11, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = ii6.M0(2131748446, null);
                SpannableStringBuilder V2 = bm.V2(ii6.M0(2131748450, null));
                int i12 = yl6Var.H;
                int i13 = i12 / 86400;
                int i14 = i12 % 86400;
                int i15 = i14 / 3600;
                int i16 = (i14 % 3600) / 60;
                if (i13 == 0 && i15 == 0) {
                    i16 = Math.max(1, i16);
                }
                if (i13 == 0 || i15 == 0) {
                    c = 0;
                    a0 = (i15 == 0 || i16 == 0) ? i13 != 0 ? ii6.a0(null, null, 2131748452, ii6.G(i13, "Days", new Object[0])) : i15 != 0 ? ii6.a0(null, null, 2131748452, ii6.G(i13, "Hours", new Object[0])) : ii6.a0(null, null, 2131748452, ii6.G(i16, "Minutes", new Object[0])) : ii6.a0(null, null, 2131748453, ii6.G(i15, "Hours", new Object[0]), ii6.G(i16, "Minutes", new Object[0]));
                } else {
                    c = 0;
                    a0 = ii6.a0(null, null, 2131748453, ii6.G(i13, "Days", new Object[0]), ii6.G(i15, "Hours", new Object[0]));
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.U = bm.n0(V2, charSequenceArr);
                alertDialog$Builder3.j(ii6.M0(2131748454, null), new a65((Object) yl6Var, (byte) 26));
                alertDialog$Builder3.g(ii6.M0(2131752564, null), null);
                alertDialog$Builder3.o();
                break;
            case 11:
                gm6 gm6Var = (gm6) this.b;
                Context context3 = (Context) this.c;
                lo6 lo6Var = gm6Var.E;
                if (lo6Var.W.getTag() == null) {
                    if (gm6Var.n.has_recovery) {
                        lo6Var.C1(0, true);
                        TLRPC.TL_auth_requestPasswordRecovery tL_auth_requestPasswordRecovery = new TLRPC.TL_auth_requestPasswordRecovery();
                        i = ((e) lo6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_requestPasswordRecovery, new em6(gm6Var, true ? 1 : 0), 10);
                        break;
                    } else {
                        bm.w1(gm6Var.a);
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                        alertDialog$Builder4.a.S = ii6.M0(2131745710, null);
                        alertDialog$Builder4.a.U = ii6.M0(2131745712, null);
                        alertDialog$Builder4.j(ii6.M0(2131752000, null), null);
                        alertDialog$Builder4.g(ii6.M0(2131745756, null), new a65((Object) gm6Var, (byte) 27));
                        alertDialog$Builder4.o();
                        break;
                    }
                }
                break;
            case 12:
                pn6 pn6Var = (pn6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = pn6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = pn6Var.s0) != null) {
                    pn6Var.v0.r1(bundle3, tL_auth_sentCode, true);
                    break;
                } else if (!pn6Var.g0) {
                    nn6 nn6Var = pn6Var.w;
                    if ((nn6Var == null || nn6Var.getVisibility() == 8) && !pn6Var.l0) {
                        if (pn6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = pn6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = pn6Var.c;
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
                            pn6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = ii6.M0(2131745710, null);
                            alertDialog$Builder5.a.U = bm.V2(ii6.a0(null, null, 2131751404, pn6Var.b));
                            alertDialog$Builder5.h(ii6.M0(2131751405, null), new v64(pn6Var, context4, (byte) 27));
                            alertDialog$Builder5.j(ii6.M0(2131752000, null), null);
                            alertDialog$Builder5.g(ii6.M0(2131751407, null), new en6(pn6Var, true ? 1 : 0));
                            alertDialog$Builder5.o();
                            break;
                        } else if (pn6Var.v0.W.getTag() == null) {
                            pn6Var.v();
                            break;
                        }
                    }
                }
                break;
            case 13:
                ko6 ko6Var = (ko6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = ko6Var.R;
                if (toast != null) {
                    toast.cancel();
                    ko6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i17 = ko6Var.P;
                if (i17 <= 0 || currentTimeMillis - ko6Var.Q <= 1500) {
                    i2 = 0;
                    i3 = i17;
                } else {
                    i2 = 0;
                    ko6Var.P = 0;
                    i3 = 0;
                }
                int i18 = i3 + 1;
                ko6Var.P = i18;
                ko6Var.Q = currentTimeMillis;
                if (i18 >= 5) {
                    ko6Var.P = i2;
                    ko6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(ko6Var.getContext());
                    alertDialog$Builder6.a.S = ii6.M0(2131745120, null);
                    alertDialog$Builder6.e(new String[]{ii6.M0(o21.a ? 2131751598 : 2131751590, null), ii6.M0(2131751572, null)}, new y30(ko6Var, b));
                    alertDialog$Builder6.o();
                    break;
                } else if (i18 > 1) {
                    Toast makeText = Toast.makeText(context5, ii6.G(5 - i18, "DebugMenuLoginToast", new Object[0]), 0);
                    ko6Var.R = makeText;
                    makeText.show();
                    break;
                }
                break;
            case 14:
                kd7 kd7Var = (kd7) this.b;
                bb7 bb7Var = (bb7) this.c;
                md7 md7Var = kd7Var.d;
                if (!md7Var.e0(bb7Var)) {
                    md7Var.getOrCreateStoryViewer().J(md7Var.getParentActivity(), bb7Var.l, kgb.a(md7Var.f));
                    break;
                }
                break;
            case 15:
                nt7 nt7Var = (nt7) this.b;
                Runnable runnable = (Runnable) this.c;
                nt7Var.finishPreviewFragment();
                runnable.run();
                break;
            case 16:
                v08 v08Var = (v08) this.b;
                r01 r01Var = (r01) this.c;
                if (!v08Var.c2) {
                    r01Var.run();
                    break;
                }
                break;
            case 17:
                c28 c28Var = (c28) this.b;
                zmc zmcVar = (zmc) this.c;
                o61 o61Var = c28Var.m1;
                if (o61Var.e0 && !o61Var.R) {
                    bm.w1(c28Var.j1);
                    zmcVar.a(Long.valueOf(c28Var.o1));
                    break;
                }
                break;
            case 18:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                passcodeActivity.h.setInputType((atomicBoolean.get() ? sv7.Z1 : 128) | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                gzb.s(passcodeActivity.s, atomicBoolean.get() ? eyb.f6 : eyb.B6, null, PorterDuff.Mode.SRC_ATOP);
                break;
            case 19:
                ((p) this.b).p0(view, (String) this.c);
                break;
            case 20:
                ff8 ff8Var = (ff8) this.b;
                vy0 vy0Var = (vy0) this.c;
                ((hmb) ff8Var.r1).h(new st8(ff8Var.k0.f, 14, false));
                vy0Var.dismiss();
                break;
            case 21:
                ff8 ff8Var2 = (ff8) this.b;
                ahb ahbVar = (ahb) this.c;
                qmb qmbVar = ff8Var2.k0;
                if (ahbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    long longValue = ahbVar.b.longValue();
                    Long l = ahbVar.b;
                    if (longValue >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (!ahbVar.e || (num = ahbVar.d) == null) {
                        qmbVar.L(new ProfileActivity(bundle4, null));
                        break;
                    } else {
                        bundle4.putInt("message_id", num.intValue());
                        qmbVar.L(new gw1(bundle4));
                        break;
                    }
                } else {
                    e41 Q = new m41(ff8Var2.D0, ff8Var2.c0).Q(R.raw.error, 36, ii6.M0(2131744221, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 22:
                af8 af8Var = (af8) this.b;
                yhb yhbVar = (yhb) this.c;
                ff8 ff8Var3 = af8Var.x;
                m14 alert = yhbVar.getAlert();
                if (alert != null && (bf8Var = ff8Var3.r1) != null) {
                    ((hmb) bf8Var).h(alert);
                    ff8Var3.U0.a();
                    break;
                }
                break;
            case 23:
                ig8 ig8Var = (ig8) this.b;
                ayb aybVar = (ayb) this.c;
                ArrayList arrayList = ig8Var.B1;
                ArrayList arrayList2 = ig8Var.C1;
                e eVar4 = ig8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = ig8Var.D1;
                if (ig8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(ig8Var.getContext());
                    alertDialog$Builder7.a.S = ii6.M0(2131754437, null);
                    alertDialog$Builder7.g(ii6.M0(2131752564, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{ii6.M0(2131751676, null), ii6.M0(2131754368, null)}, new eg8(ig8Var));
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
                            dk.I(ig8Var.getContext(), gw1Var.a(), new yf8(ig8Var), aybVar);
                            break;
                        }
                    }
                    dk.X(ig8Var.a, z6 ? ((gw1) eVar4).a() : j, 1, new mb7(ig8Var, (byte) 15));
                    break;
                }
            case 24:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                t06 t06Var3 = (t06) this.c;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (photoViewer.S4 != null) {
                    t06Var3.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof gw1) {
                        ((gw1) eVar5).V9(photoViewer.S4, false, true);
                    }
                    v11.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, mj7.s1(photoViewer.U).n4.J2.f, false, false);
                    break;
                }
                break;
            case 25:
                a(view);
                break;
            case 26:
                v82.v0((gw1) this.c, 41026, new mb7((sp8) this.b, (byte) 16), null);
                break;
            case 27:
                ((t06) this.b).N((t06) this.c);
                break;
            case 28:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                AlertDialog$Builder alertDialog$Builder8 = (AlertDialog$Builder) this.c;
                privacySettingsActivity.getClass();
                alertDialog$Builder8.a.J0.run();
                Integer num3 = (Integer) view.getTag();
                int i19 = num3.intValue() == 0 ? 30 : num3.intValue() == 1 ? 90 : num3.intValue() == 2 ? sv7.L2 : num3.intValue() == 3 ? 365 : num3.intValue() == 4 ? 548 : num3.intValue() == 5 ? 730 : 0;
                de deVar = new de(3, null, privacySettingsActivity.getParentActivity());
                deVar.j0 = false;
                deVar.show();
                TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
                TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
                setaccountttl.ttl = tL_accountDaysTTL;
                tL_accountDaysTTL.days = i19;
                privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new iw8(privacySettingsActivity, deVar, setaccountttl, true ? 1 : 0));
                break;
            default:
                vw8 vw8Var = (vw8) this.b;
                eb9 eb9Var2 = (eb9) this.c;
                boolean z7 = vw8Var.w;
                vw8Var.w = !z7;
                if (z7) {
                    eb9Var2.I(69);
                    eb9Var2.L(99);
                } else {
                    eb9Var2.I(36);
                    eb9Var2.L(69);
                }
                eb9Var2.start();
                break;
        }
    }
}
