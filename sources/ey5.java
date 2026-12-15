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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ey5(Object obj, Object obj2, byte b) {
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
            if (obj instanceof tu6) {
                tu6 tu6Var = (tu6) obj;
                if (!tu6Var.b || tu6Var.d()) {
                    tu6Var.z = Boolean.valueOf(!tu6Var.c());
                    photoViewer.k1.setPhotoState(tu6Var.c());
                    boolean c = tu6Var.c();
                    um5 um5Var = photoViewer.l1;
                    if (um5Var != null) {
                        um5Var.f(true);
                        photoViewer.l1 = null;
                    }
                    if (photoViewer.F != null) {
                        photoViewer.l1 = new um5(photoViewer.F, 3);
                        SpannableStringBuilder append = new SpannableStringBuilder("x ").append((CharSequence) hi6.M0(c ? 2131746903 : 2131746902, null));
                        append.setSpan(new ip2(c ? R.drawable.menu_quality_hd_filled : R.drawable.menu_quality_sd_filled, 0), 0, 1, 33);
                        photoViewer.l1.u(append);
                        photoViewer.f0.addView(photoViewer.l1, h3f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                        photoViewer.l1.setTranslationY(photoViewer.Q0.getTranslationY());
                        photoViewer.l1.p(0.0f, (photoViewer.k1.getWidth() / 2.0f) + photoViewer.k1.getX() + photoViewer.I0.getX());
                        um5 um5Var2 = photoViewer.l1;
                        um5Var2.r0 = new oh(um5Var2, (byte) 6);
                        um5Var2.d = 3500L;
                        um5Var2.w();
                    }
                    goa.d1 = tu6Var.c();
                    a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", goa.d1).apply();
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
            t7c t7cVar = photoViewer.n1;
            if (t7cVar == null) {
                tl8 tl8Var = photoViewer.f0;
                t7cVar = new t7c(activity);
                t7cVar.d = new cub(t7cVar, (byte) 14);
                t7cVar.setBackgroundDrawable(cyb.Y(bm.M(3.0f), -871296751));
                t7cVar.setTextColor(-1);
                t7cVar.setTextSize(1, 14.0f);
                t7cVar.setPadding(bm.M(8.0f), bm.M(7.0f), bm.M(8.0f), bm.M(7.0f));
                t7cVar.setGravity(16);
                tl8Var.addView(t7cVar, h3f.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                t7cVar.setVisibility(8);
                photoViewer.n1 = t7cVar;
            }
            t7cVar.setText(hi6.M0(2131743141, "VideoQualityIsTooLow"));
            t7c t7cVar2 = photoViewer.n1;
            qoc qocVar = photoViewer.k1;
            cub cubVar = t7cVar2.d;
            if (qocVar != null) {
                t7cVar2.a = qocVar;
                t7cVar2.a();
                t7cVar2.c = true;
                bm.r(cubVar);
                bm.g3(cubVar, 2000L);
                ViewPropertyAnimator viewPropertyAnimator = t7cVar2.b;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.setListener(null);
                    t7cVar2.b.cancel();
                    t7cVar2.b = null;
                }
                if (t7cVar2.getVisibility() != 0) {
                    t7cVar2.setAlpha(0.0f);
                    t7cVar2.setVisibility(0);
                    ViewPropertyAnimator listener = t7cVar2.animate().setDuration(300L).alpha(1.0f).setListener(null);
                    t7cVar2.b = listener;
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
        af8 af8Var;
        long j;
        byte b = 2;
        boolean z = false;
        switch (this.a) {
            case 0:
                iy5 iy5Var = (iy5) this.b;
                gb9 gb9Var = (gb9) this.c;
                if (!om3.F4) {
                    om3.F4 = true;
                    boolean o = cyb.I.o();
                    boolean z2 = !o;
                    byb O0 = !o ? cyb.O0("Night") : cyb.O0("Blue");
                    cyb.o = 0;
                    cyb.u1();
                    cyb.x();
                    db9 db9Var = iy5Var.w;
                    db9Var.L(!o ? db9Var.e[0] - 1 : 0);
                    gb9Var.d();
                    int[] iArr = {(gb9Var.getMeasuredWidth() / 2) + r8, (gb9Var.getMeasuredHeight() / 2) + r8};
                    gb9Var.getLocationInWindow(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    rv7.e().k(rv7.y4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z2), gb9Var);
                    gb9Var.setContentDescription(hi6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
            case 1:
                s06 s06Var = (s06) this.b;
                ((rj3) this.c).run();
                if (s06Var.Q) {
                    s06Var.v();
                    break;
                }
                break;
            case 2:
                s06 s06Var2 = (s06) this.b;
                hw6 hw6Var = (hw6) this.c;
                s06Var2.v();
                hw6Var.run();
                break;
            case 3:
                n26 n26Var = (n26) this.b;
                l26 l26Var = (l26) this.c;
                TLRPC.InputPeer j1 = lj7.s1(n26Var.a).j1(ab7.C1(n26Var.s1));
                if (n26Var.r1 != 2) {
                    n26Var.u1 = j1;
                } else if (n26Var.s1 != n26Var.t1) {
                    l26Var.a(j1, n26Var.o1.size() > 1, false, false);
                }
                n26Var.dismiss();
                break;
            case 4:
                a46 a46Var = (a46) this.b;
                e eVar = (e) this.c;
                a46Var.R.dismiss();
                if (a46Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i6 = a46Var.d0;
                    if (i6 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i6 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    om3 om3Var = new om3(bundle);
                    om3Var.E2 = new u64(a46Var, om3Var, (byte) 10);
                    eVar.presentFragment(om3Var);
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, a46Var.d0);
                    p71 p71Var = new p71(bundle2);
                    p71Var.d = a46Var.g0;
                    p71Var.a0();
                    eVar.presentFragment(p71Var);
                    break;
                }
            case 5:
                ei6[] ei6VarArr = (ei6[]) this.b;
                p56[] p56VarArr = (p56[]) this.c;
                String str = LaunchActivity.D1;
                Integer num2 = (Integer) view.getTag();
                ei6VarArr[0] = ((p56) view).getCurrentLocale();
                int i7 = 0;
                while (i7 < 2) {
                    p56VarArr[i7].a.a(i7 == num2.intValue(), true);
                    i7++;
                }
                break;
            case 6:
                bb6 bb6Var = (bb6) this.b;
                Context context = (Context) this.c;
                e eVar2 = bb6Var.B2;
                int i8 = bb6Var.Y1;
                if (i8 != 11 && i8 != 34) {
                    byte b2 = 22;
                    byte b3 = 25;
                    if (i8 != 19 && i8 != 32 && !bb6Var.e1()) {
                        if (i8 != 18 && i8 != 20 && i8 != 24 && i8 != 25 && i8 != 26 && i8 != 29 && i8 != 22 && i8 != 23 && i8 != 21 && i8 != 27 && i8 != 28 && i8 != 30 && i8 != 35) {
                            if (!dlc.h(bb6Var.a).p() && !lj7.s1(bb6Var.a).N3() && !bb6Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, bb6.g1(i8)));
                                    bb6Var.dismiss();
                                    break;
                                }
                            } else {
                                bb6Var.dismiss();
                                break;
                            }
                        } else {
                            bm.g(bb6Var.W0());
                            bb6Var.dismiss();
                            break;
                        }
                    } else {
                        ii1 ii1Var = bb6Var.T1;
                        if (ii1Var.b) {
                            if (!dlc.h(bb6Var.a).p() || !xo0.k()) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bb6Var.H0, context);
                                alertDialog$Builder.a.S = hi6.M0(2131746676, null);
                                alertDialog$Builder.a.U = bm.V2(hi6.M0(bb6Var.d1() ? 2131746674 : 2131746675, null));
                                alertDialog$Builder.j(hi6.M0(2131752111, null), new ma6(bb6Var, (byte) 0));
                                alertDialog$Builder.g(hi6.M0(2131752564, null), new g95((byte) 21));
                                alertDialog$Builder.o();
                                break;
                            } else {
                                ho0.i(bb6Var.R1, bb6Var);
                                break;
                            }
                        } else if (ii1Var.a) {
                            if (ii1Var.c == 0) {
                                if (!ii1Var.e || !xo0.k()) {
                                    bb6Var.U0();
                                    break;
                                } else {
                                    bb6Var.W1 = true;
                                    bb6Var.o2.e0 = false;
                                    e eVar3 = bb6Var.n1;
                                    ii1 ii1Var2 = bb6Var.T1;
                                    ke9 ke9Var = new ke9(eVar3, ii1Var2.h, ii1Var2.k);
                                    ke9Var.show();
                                    ke9Var.G0 = new o1(bb6Var, b3);
                                    break;
                                }
                            } else {
                                ?? frameLayout = new FrameLayout(bb6Var.getContext());
                                mf0 mf0Var = new mf0(bb6Var.getContext());
                                mf0Var.setRoundRadius(bm.M(30.0f));
                                frameLayout.addView(mf0Var, h3f.c(60.0f, 60));
                                frameLayout.setClipChildren(false);
                                Paint paint = new Paint(1);
                                paint.setColor(cyb.v0(null, cyb.b5, false));
                                frameLayout.addView(new qa6(bb6Var.getContext(), paint, bb6Var.getContext().getDrawable(R.drawable.filled_limit_boost)), h3f.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                                ImageView imageView = new ImageView(bb6Var.getContext());
                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                ezb.s(imageView, cyb.g6, null, PorterDuff.Mode.SRC_ATOP);
                                frameLayout.addView(imageView, h3f.e(24, 24, 17));
                                mf0 mf0Var2 = new mf0(bb6Var.getContext());
                                mf0Var2.setRoundRadius(bm.M(30.0f));
                                frameLayout.addView(mf0Var2, h3f.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                                ?? frameLayout2 = new FrameLayout(bb6Var.getContext());
                                frameLayout2.addView(frameLayout, h3f.e(-2, 60, 1));
                                frameLayout2.setClipChildren(false);
                                TextView textView = new TextView(context);
                                textView.setLetterSpacing(0.025f);
                                ezb.X(textView, cyb.d5, null);
                                textView.setTextSize(1, 16.0f);
                                frameLayout2.addView(textView, h3f.t(-1, -2, 0, 24, 80, 24, 0));
                                ad0 ad0Var = new ad0((yxb) null);
                                TLRPC.Chat M0 = lj7.s1(bb6Var.a).M0(Long.valueOf(-bb6Var.T1.c));
                                ad0Var.p(M0);
                                mf0Var.g(M0, ad0Var);
                                ad0 ad0Var2 = new ad0((yxb) null);
                                TLRPC.Chat M02 = lj7.s1(bb6Var.a).M0(Long.valueOf(-bb6Var.R1));
                                ad0Var2.p(M02);
                                mf0Var2.g(M02, ad0Var2);
                                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                                alertDialog$Builder2.n(frameLayout2);
                                ps9.q("ReplaceBoostChannelDescription", null, 2131745910, new Object[]{M0.title, M02.title}, textView);
                                alertDialog$Builder2.j(hi6.M0(2131745912, null), new ma6(bb6Var, true ? 1 : 0));
                                alertDialog$Builder2.g(hi6.M0(2131752564, null), new g95(b2));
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
                dk.x((Context) this.c, hi6.M0(2131750836, null), hi6.M0(2131745144, null), -1L, new cc6((mc6) this.b, (byte) 0));
                break;
            case 8:
                mc6 mc6Var = (mc6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (mc6Var.e == null) {
                    jc6 jc6Var = mc6Var.f;
                    if (jc6Var.e.h) {
                        int i10 = -mc6Var.N;
                        mc6Var.N = i10;
                        bm.D3(i10, jc6Var, null);
                        break;
                    } else {
                        avb avbVar = (avb) view;
                        Switch r3 = avbVar.e;
                        avbVar.setChecked(!r3.h);
                        mc6Var.r.setVisibility(r3.h ? 0 : 8);
                        bm.r(runnableArr[0]);
                        boolean z3 = r3.h;
                        jc6 jc6Var2 = mc6Var.f;
                        if (z3) {
                            jc6Var2.setChecked(false);
                            mc6Var.f.setCheckBoxIcon(R.drawable.permission_locked);
                            mc6Var.h.setText(hi6.M0(2131754186, null));
                            fc6 fc6Var = new fc6(mc6Var, true ? 1 : 0);
                            runnableArr[0] = fc6Var;
                            bm.g3(fc6Var, 60L);
                            break;
                        } else {
                            jc6Var2.setCheckBoxIcon(0);
                            mc6Var.h.setText(hi6.M0(2131754187, null));
                            fc6 fc6Var2 = new fc6(mc6Var, b);
                            runnableArr[0] = fc6Var2;
                            bm.f3(fc6Var2);
                            break;
                        }
                    }
                }
                break;
            case 9:
                nj6 nj6Var = (nj6) this.b;
                nj6Var.C0((ij6) this.c);
                hj6 hj6Var = nj6Var.P0;
                if (hj6Var != null) {
                    hj6Var.dismiss();
                    break;
                }
                break;
            case 10:
                xl6 xl6Var = (xl6) this.b;
                Context context2 = (Context) this.c;
                String string = xl6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    vwb vwbVar = new vwb();
                    vwbVar.a |= 256;
                    vwbVar.b = indexOf;
                    int i11 = lastIndexOf + 1;
                    vwbVar.c = i11;
                    spannableStringBuilder.setSpan(new wwb(vwbVar, 0), indexOf, i11, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = hi6.M0(2131748446, null);
                SpannableStringBuilder V2 = bm.V2(hi6.M0(2131748450, null));
                int i12 = xl6Var.H;
                int i13 = i12 / 86400;
                int i14 = i12 % 86400;
                int i15 = i14 / 3600;
                int i16 = (i14 % 3600) / 60;
                if (i13 == 0 && i15 == 0) {
                    i16 = Math.max(1, i16);
                }
                if (i13 == 0 || i15 == 0) {
                    c = 0;
                    a0 = (i15 == 0 || i16 == 0) ? i13 != 0 ? hi6.a0(null, null, 2131748452, hi6.G(i13, "Days", new Object[0])) : i15 != 0 ? hi6.a0(null, null, 2131748452, hi6.G(i13, "Hours", new Object[0])) : hi6.a0(null, null, 2131748452, hi6.G(i16, "Minutes", new Object[0])) : hi6.a0(null, null, 2131748453, hi6.G(i15, "Hours", new Object[0]), hi6.G(i16, "Minutes", new Object[0]));
                } else {
                    c = 0;
                    a0 = hi6.a0(null, null, 2131748453, hi6.G(i13, "Days", new Object[0]), hi6.G(i15, "Hours", new Object[0]));
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.U = bm.n0(V2, charSequenceArr);
                alertDialog$Builder3.j(hi6.M0(2131748454, null), new z55((Object) xl6Var, (byte) 26));
                alertDialog$Builder3.g(hi6.M0(2131752564, null), null);
                alertDialog$Builder3.o();
                break;
            case 11:
                fm6 fm6Var = (fm6) this.b;
                Context context3 = (Context) this.c;
                ko6 ko6Var = fm6Var.E;
                if (ko6Var.W.getTag() == null) {
                    if (fm6Var.n.has_recovery) {
                        ko6Var.C1(0, true);
                        TLRPC.TL_auth_requestPasswordRecovery tL_auth_requestPasswordRecovery = new TLRPC.TL_auth_requestPasswordRecovery();
                        i = ((e) ko6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_requestPasswordRecovery, new dm6(fm6Var, true ? 1 : 0), 10);
                        break;
                    } else {
                        bm.w1(fm6Var.a);
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                        alertDialog$Builder4.a.S = hi6.M0(2131745710, null);
                        alertDialog$Builder4.a.U = hi6.M0(2131745712, null);
                        alertDialog$Builder4.j(hi6.M0(2131752000, null), null);
                        alertDialog$Builder4.g(hi6.M0(2131745756, null), new z55((Object) fm6Var, (byte) 27));
                        alertDialog$Builder4.o();
                        break;
                    }
                }
                break;
            case 12:
                on6 on6Var = (on6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = on6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = on6Var.s0) != null) {
                    on6Var.v0.r1(bundle3, tL_auth_sentCode, true);
                    break;
                } else if (!on6Var.g0) {
                    mn6 mn6Var = on6Var.w;
                    if ((mn6Var == null || mn6Var.getVisibility() == 8) && !on6Var.l0) {
                        if (on6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = on6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = on6Var.c;
                            tL_auth_reportMissingCode.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tL_auth_reportMissingCode.mnc = networkOperator.substring(3);
                                }
                            } catch (Exception e) {
                                bg4.g(e, true);
                            }
                            on6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = hi6.M0(2131745710, null);
                            alertDialog$Builder5.a.U = bm.V2(hi6.a0(null, null, 2131751404, on6Var.b));
                            alertDialog$Builder5.h(hi6.M0(2131751405, null), new u64(on6Var, context4, (byte) 27));
                            alertDialog$Builder5.j(hi6.M0(2131752000, null), null);
                            alertDialog$Builder5.g(hi6.M0(2131751407, null), new dn6(on6Var, true ? 1 : 0));
                            alertDialog$Builder5.o();
                            break;
                        } else if (on6Var.v0.W.getTag() == null) {
                            on6Var.v();
                            break;
                        }
                    }
                }
                break;
            case 13:
                jo6 jo6Var = (jo6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = jo6Var.R;
                if (toast != null) {
                    toast.cancel();
                    jo6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i17 = jo6Var.P;
                if (i17 <= 0 || currentTimeMillis - jo6Var.Q <= 1500) {
                    i2 = 0;
                    i3 = i17;
                } else {
                    i2 = 0;
                    jo6Var.P = 0;
                    i3 = 0;
                }
                int i18 = i3 + 1;
                jo6Var.P = i18;
                jo6Var.Q = currentTimeMillis;
                if (i18 >= 5) {
                    jo6Var.P = i2;
                    jo6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(jo6Var.getContext());
                    alertDialog$Builder6.a.S = hi6.M0(2131745120, null);
                    alertDialog$Builder6.e(new String[]{hi6.M0(o21.a ? 2131751598 : 2131751590, null), hi6.M0(2131751572, null)}, new y30(jo6Var, b));
                    alertDialog$Builder6.o();
                    break;
                } else if (i18 > 1) {
                    Toast makeText = Toast.makeText(context5, hi6.G(5 - i18, "DebugMenuLoginToast", new Object[0]), 0);
                    jo6Var.R = makeText;
                    makeText.show();
                    break;
                }
                break;
            case 14:
                jd7 jd7Var = (jd7) this.b;
                ab7 ab7Var = (ab7) this.c;
                ld7 ld7Var = jd7Var.d;
                if (!ld7Var.e0(ab7Var)) {
                    ld7Var.getOrCreateStoryViewer().J(ld7Var.getParentActivity(), ab7Var.l, jgb.a(ld7Var.f));
                    break;
                }
                break;
            case 15:
                mt7 mt7Var = (mt7) this.b;
                Runnable runnable = (Runnable) this.c;
                mt7Var.finishPreviewFragment();
                runnable.run();
                break;
            case 16:
                u08 u08Var = (u08) this.b;
                r01 r01Var = (r01) this.c;
                if (!u08Var.c2) {
                    r01Var.run();
                    break;
                }
                break;
            case 17:
                b28 b28Var = (b28) this.b;
                xmc xmcVar = (xmc) this.c;
                o61 o61Var = b28Var.m1;
                if (o61Var.e0 && !o61Var.R) {
                    bm.w1(b28Var.j1);
                    xmcVar.a(Long.valueOf(b28Var.o1));
                    break;
                }
                break;
            case 18:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                passcodeActivity.h.setInputType((atomicBoolean.get() ? rv7.Z1 : 128) | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                ezb.s(passcodeActivity.s, atomicBoolean.get() ? cyb.f6 : cyb.B6, null, PorterDuff.Mode.SRC_ATOP);
                break;
            case 19:
                ((p) this.b).p0(view, (String) this.c);
                break;
            case 20:
                ef8 ef8Var = (ef8) this.b;
                vy0 vy0Var = (vy0) this.c;
                ((emb) ef8Var.r1).h(new rt8(ef8Var.k0.f, 14, false));
                vy0Var.dismiss();
                break;
            case 21:
                ef8 ef8Var2 = (ef8) this.b;
                zgb zgbVar = (zgb) this.c;
                nmb nmbVar = ef8Var2.k0;
                if (zgbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    long longValue = zgbVar.b.longValue();
                    Long l = zgbVar.b;
                    if (longValue >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (!zgbVar.e || (num = zgbVar.d) == null) {
                        nmbVar.L(new ProfileActivity(bundle4, null));
                        break;
                    } else {
                        bundle4.putInt("message_id", num.intValue());
                        nmbVar.L(new gw1(bundle4));
                        break;
                    }
                } else {
                    e41 Q = new m41(ef8Var2.D0, ef8Var2.c0).Q(R.raw.error, 36, hi6.M0(2131744221, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 22:
                ze8 ze8Var = (ze8) this.b;
                vhb vhbVar = (vhb) this.c;
                ef8 ef8Var3 = ze8Var.x;
                l14 alert = vhbVar.getAlert();
                if (alert != null && (af8Var = ef8Var3.r1) != null) {
                    ((emb) af8Var).h(alert);
                    ef8Var3.U0.a();
                    break;
                }
                break;
            case 23:
                hg8 hg8Var = (hg8) this.b;
                yxb yxbVar = (yxb) this.c;
                ArrayList arrayList = hg8Var.B1;
                ArrayList arrayList2 = hg8Var.C1;
                e eVar4 = hg8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = hg8Var.D1;
                if (hg8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(hg8Var.getContext());
                    alertDialog$Builder7.a.S = hi6.M0(2131754437, null);
                    alertDialog$Builder7.g(hi6.M0(2131752564, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{hi6.M0(2131751676, null), hi6.M0(2131754368, null)}, new dg8(hg8Var));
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
                            dk.I(hg8Var.getContext(), gw1Var.a(), new xf8(hg8Var), yxbVar);
                            break;
                        }
                    }
                    dk.X(hg8Var.a, z6 ? ((gw1) eVar4).a() : j, 1, new lb7(hg8Var, (byte) 15));
                    break;
                }
            case 24:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                s06 s06Var3 = (s06) this.c;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (photoViewer.S4 != null) {
                    s06Var3.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof gw1) {
                        ((gw1) eVar5).V9(photoViewer.S4, false, true);
                    }
                    v11.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, lj7.s1(photoViewer.U).n4.J2.f, false, false);
                    break;
                }
                break;
            case 25:
                a(view);
                break;
            case 26:
                v82.v0((gw1) this.c, 41026, new lb7((rp8) this.b, (byte) 16), null);
                break;
            case 27:
                ((s06) this.b).N((s06) this.c);
                break;
            case 28:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                AlertDialog$Builder alertDialog$Builder8 = (AlertDialog$Builder) this.c;
                privacySettingsActivity.getClass();
                alertDialog$Builder8.a.J0.run();
                Integer num3 = (Integer) view.getTag();
                int i19 = num3.intValue() == 0 ? 30 : num3.intValue() == 1 ? 90 : num3.intValue() == 2 ? rv7.L2 : num3.intValue() == 3 ? 365 : num3.intValue() == 4 ? 548 : num3.intValue() == 5 ? 730 : 0;
                de deVar = new de(3, null, privacySettingsActivity.getParentActivity());
                deVar.j0 = false;
                deVar.show();
                TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
                TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
                setaccountttl.ttl = tL_accountDaysTTL;
                tL_accountDaysTTL.days = i19;
                privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new hw8(privacySettingsActivity, deVar, setaccountttl, true ? 1 : 0));
                break;
            default:
                uw8 uw8Var = (uw8) this.b;
                db9 db9Var2 = (db9) this.c;
                boolean z7 = uw8Var.w;
                uw8Var.w = !z7;
                if (z7) {
                    db9Var2.I(69);
                    db9Var2.L(99);
                } else {
                    db9Var2.I(36);
                    db9Var2.L(69);
                }
                db9Var2.start();
                break;
        }
    }
}
