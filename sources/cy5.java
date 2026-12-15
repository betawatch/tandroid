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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cy5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cy5(Object obj, Object obj2, byte b) {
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
            if (obj instanceof qu6) {
                qu6 qu6Var = (qu6) obj;
                if (!qu6Var.b || qu6Var.d()) {
                    qu6Var.z = Boolean.valueOf(!qu6Var.c());
                    photoViewer.k1.setPhotoState(qu6Var.c());
                    boolean c = qu6Var.c();
                    sm5 sm5Var = photoViewer.l1;
                    if (sm5Var != null) {
                        sm5Var.f(true);
                        photoViewer.l1 = null;
                    }
                    if (photoViewer.F != null) {
                        photoViewer.l1 = new sm5(photoViewer.F, 3);
                        SpannableStringBuilder append = new SpannableStringBuilder("x ").append((CharSequence) fi6.M0(c ? 2131746903 : 2131746902, null));
                        append.setSpan(new ip2(c ? R.drawable.menu_quality_hd_filled : R.drawable.menu_quality_sd_filled, 0), 0, 1, 33);
                        photoViewer.l1.u(append);
                        photoViewer.f0.addView(photoViewer.l1, x2f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                        photoViewer.l1.setTranslationY(photoViewer.Q0.getTranslationY());
                        photoViewer.l1.p(0.0f, (photoViewer.k1.getWidth() / 2.0f) + photoViewer.k1.getX() + photoViewer.I0.getX());
                        sm5 sm5Var2 = photoViewer.l1;
                        sm5Var2.r0 = new oh(sm5Var2, (byte) 6);
                        sm5Var2.d = 3500L;
                        sm5Var2.w();
                    }
                    doa.d1 = qu6Var.c();
                    a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", doa.d1).apply();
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
            m7c m7cVar = photoViewer.n1;
            if (m7cVar == null) {
                ql8 ql8Var = photoViewer.f0;
                m7cVar = new m7c(activity);
                m7cVar.d = new vtb(m7cVar, (byte) 14);
                m7cVar.setBackgroundDrawable(vxb.Y(bm.M(3.0f), -871296751));
                m7cVar.setTextColor(-1);
                m7cVar.setTextSize(1, 14.0f);
                m7cVar.setPadding(bm.M(8.0f), bm.M(7.0f), bm.M(8.0f), bm.M(7.0f));
                m7cVar.setGravity(16);
                ql8Var.addView(m7cVar, x2f.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                m7cVar.setVisibility(8);
                photoViewer.n1 = m7cVar;
            }
            m7cVar.setText(fi6.M0(2131743141, "VideoQualityIsTooLow"));
            m7c m7cVar2 = photoViewer.n1;
            joc jocVar = photoViewer.k1;
            vtb vtbVar = m7cVar2.d;
            if (jocVar != null) {
                m7cVar2.a = jocVar;
                m7cVar2.a();
                m7cVar2.c = true;
                bm.r(vtbVar);
                bm.g3(vtbVar, 2000L);
                ViewPropertyAnimator viewPropertyAnimator = m7cVar2.b;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.setListener(null);
                    m7cVar2.b.cancel();
                    m7cVar2.b = null;
                }
                if (m7cVar2.getVisibility() != 0) {
                    m7cVar2.setAlpha(0.0f);
                    m7cVar2.setVisibility(0);
                    ViewPropertyAnimator listener = m7cVar2.animate().setDuration(300L).alpha(1.0f).setListener(null);
                    m7cVar2.b = listener;
                    listener.start();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v19, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r3v26, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r4v17, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r8v32, types: [java.util.ArrayList] */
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
        xe8 xe8Var;
        StringBuilder sb;
        long j;
        byte b;
        byte b2 = 14;
        byte b3 = 2;
        boolean z = false;
        byte b4 = 1;
        switch (this.a) {
            case 0:
                gy5 gy5Var = (gy5) this.b;
                db9 db9Var = (db9) this.c;
                if (!nm3.F4) {
                    nm3.F4 = true;
                    boolean o = vxb.I.o();
                    boolean z2 = !o;
                    uxb O0 = !o ? vxb.O0("Night") : vxb.O0("Blue");
                    vxb.o = 0;
                    vxb.u1();
                    vxb.x();
                    gy5Var.w.L(!o ? r1.e[0] - 1 : 0);
                    db9Var.d();
                    int[] iArr = {(db9Var.getMeasuredWidth() / 2) + r7, (db9Var.getMeasuredHeight() / 2) + r7};
                    db9Var.getLocationInWindow(iArr);
                    int i5 = iArr[0];
                    int i6 = iArr[1];
                    ov7.e().k(ov7.y4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z2), db9Var);
                    db9Var.setContentDescription(fi6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
            case 1:
                q06 q06Var = (q06) this.b;
                ((qj3) this.c).run();
                if (q06Var.Q) {
                    q06Var.v();
                    break;
                }
                break;
            case 2:
                q06 q06Var2 = (q06) this.b;
                ew6 ew6Var = (ew6) this.c;
                q06Var2.v();
                ew6Var.run();
                break;
            case 3:
                l26 l26Var = (l26) this.b;
                j26 j26Var = (j26) this.c;
                TLRPC.InputPeer j1 = ij7.s1(l26Var.a).j1(xa7.C1(l26Var.s1));
                if (l26Var.r1 != 2) {
                    l26Var.u1 = j1;
                } else if (l26Var.s1 != l26Var.t1) {
                    j26Var.a(j1, l26Var.o1.size() > 1, false, false);
                }
                l26Var.dismiss();
                break;
            case 4:
                y36 y36Var = (y36) this.b;
                e eVar = (e) this.c;
                y36Var.R.dismiss();
                if (y36Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i7 = y36Var.d0;
                    if (i7 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i7 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    nm3 nm3Var = new nm3(bundle);
                    nm3Var.E2 = new s64(y36Var, nm3Var, (byte) 10);
                    eVar.presentFragment(nm3Var);
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, y36Var.d0);
                    p71 p71Var = new p71(bundle2);
                    p71Var.d = y36Var.g0;
                    p71Var.a0();
                    eVar.presentFragment(p71Var);
                    break;
                }
            case 5:
                ci6[] ci6VarArr = (ci6[]) this.b;
                n56[] n56VarArr = (n56[]) this.c;
                String str = LaunchActivity.D1;
                Integer num2 = (Integer) view.getTag();
                ci6VarArr[0] = ((n56) view).getCurrentLocale();
                int i8 = 0;
                while (i8 < 2) {
                    n56VarArr[i8].a.a(i8 == num2.intValue(), true);
                    i8++;
                }
                break;
            case 6:
                za6 za6Var = (za6) this.b;
                Context context = (Context) this.c;
                e eVar2 = za6Var.B2;
                int i9 = za6Var.Y1;
                if (i9 != 11 && i9 != 34) {
                    byte b5 = 25;
                    if (i9 != 19 && i9 != 32 && !za6Var.e1()) {
                        if (i9 != 18 && i9 != 20 && i9 != 24 && i9 != 25 && i9 != 26 && i9 != 29 && i9 != 22 && i9 != 23 && i9 != 21 && i9 != 27 && i9 != 28 && i9 != 30 && i9 != 35) {
                            if (!wkc.h(za6Var.a).p() && !ij7.s1(za6Var.a).N3() && !za6Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, za6.g1(i9)));
                                    za6Var.dismiss();
                                    break;
                                }
                            } else {
                                za6Var.dismiss();
                                break;
                            }
                        } else {
                            bm.g(za6Var.W0());
                            za6Var.dismiss();
                            break;
                        }
                    } else {
                        ii1 ii1Var = za6Var.T1;
                        if (ii1Var.b) {
                            if (!wkc.h(za6Var.a).p() || !xo0.k()) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, za6Var.H0, context);
                                alertDialog$Builder.a.S = fi6.M0(2131746676, null);
                                alertDialog$Builder.a.U = bm.V2(fi6.M0(za6Var.d1() ? 2131746674 : 2131746675, null));
                                alertDialog$Builder.j(fi6.M0(2131752111, null), new ka6(za6Var, (byte) 0));
                                alertDialog$Builder.g(fi6.M0(2131752564, null), new e95((byte) 21));
                                alertDialog$Builder.o();
                                break;
                            } else {
                                ho0.i(za6Var.R1, za6Var);
                                break;
                            }
                        } else if (ii1Var.a) {
                            if (ii1Var.c == 0) {
                                if (!ii1Var.e || !xo0.k()) {
                                    za6Var.U0();
                                    break;
                                } else {
                                    za6Var.W1 = true;
                                    za6Var.o2.e0 = false;
                                    e eVar3 = za6Var.n1;
                                    ii1 ii1Var2 = za6Var.T1;
                                    he9 he9Var = new he9(eVar3, ii1Var2.h, ii1Var2.k);
                                    he9Var.show();
                                    he9Var.G0 = new o1(za6Var, b5);
                                    break;
                                }
                            } else {
                                ?? frameLayout = new FrameLayout(za6Var.getContext());
                                mf0 mf0Var = new mf0(za6Var.getContext());
                                mf0Var.setRoundRadius(bm.M(30.0f));
                                frameLayout.addView(mf0Var, x2f.c(60.0f, 60));
                                frameLayout.setClipChildren(false);
                                Paint paint = new Paint(1);
                                paint.setColor(vxb.v0(null, vxb.b5, false));
                                frameLayout.addView(new oa6(za6Var.getContext(), paint, za6Var.getContext().getDrawable(R.drawable.filled_limit_boost)), x2f.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                                ImageView imageView = new ImageView(za6Var.getContext());
                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                xyb.s(imageView, vxb.g6, null, PorterDuff.Mode.SRC_ATOP);
                                frameLayout.addView(imageView, x2f.e(24, 24, 17));
                                mf0 mf0Var2 = new mf0(za6Var.getContext());
                                mf0Var2.setRoundRadius(bm.M(30.0f));
                                frameLayout.addView(mf0Var2, x2f.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                                ?? frameLayout2 = new FrameLayout(za6Var.getContext());
                                frameLayout2.addView(frameLayout, x2f.e(-2, 60, 1));
                                frameLayout2.setClipChildren(false);
                                TextView textView = new TextView(context);
                                textView.setLetterSpacing(0.025f);
                                xyb.X(textView, vxb.d5, null);
                                textView.setTextSize(1, 16.0f);
                                frameLayout2.addView(textView, x2f.t(-1, -2, 0, 24, 80, 24, 0));
                                ad0 ad0Var = new ad0((rxb) null);
                                TLRPC.Chat M0 = ij7.s1(za6Var.a).M0(Long.valueOf(-za6Var.T1.c));
                                ad0Var.p(M0);
                                mf0Var.g(M0, ad0Var);
                                ad0 ad0Var2 = new ad0((rxb) null);
                                TLRPC.Chat M02 = ij7.s1(za6Var.a).M0(Long.valueOf(-za6Var.R1));
                                ad0Var2.p(M02);
                                mf0Var2.g(M02, ad0Var2);
                                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                                alertDialog$Builder2.n(frameLayout2);
                                ms9.q("ReplaceBoostChannelDescription", null, 2131745910, new Object[]{M0.title, M02.title}, textView);
                                alertDialog$Builder2.j(fi6.M0(2131745912, null), new ka6(za6Var, (byte) 1));
                                alertDialog$Builder2.g(fi6.M0(2131752564, null), new e95((byte) 22));
                                alertDialog$Builder2.o();
                                break;
                            }
                        } else {
                            int i10 = ii1Var.f;
                            if (i10 != 0) {
                                ho0.g(i10);
                                break;
                            }
                        }
                    }
                }
                break;
            case 7:
                dk.x((Context) this.c, fi6.M0(2131750836, null), fi6.M0(2131745144, null), -1L, new ac6((kc6) this.b, (byte) 0));
                break;
            case 8:
                kc6 kc6Var = (kc6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (kc6Var.e == null) {
                    hc6 hc6Var = kc6Var.f;
                    if (hc6Var.e.h) {
                        int i11 = -kc6Var.N;
                        kc6Var.N = i11;
                        bm.D3(i11, hc6Var, null);
                        break;
                    } else {
                        tub tubVar = (tub) view;
                        Switch r3 = tubVar.e;
                        tubVar.setChecked(!r3.h);
                        kc6Var.r.setVisibility(r3.h ? 0 : 8);
                        bm.r(runnableArr[0]);
                        boolean z3 = r3.h;
                        hc6 hc6Var2 = kc6Var.f;
                        if (z3) {
                            hc6Var2.setChecked(false);
                            kc6Var.f.setCheckBoxIcon(R.drawable.permission_locked);
                            kc6Var.h.setText(fi6.M0(2131754186, null));
                            dc6 dc6Var = new dc6(kc6Var, (byte) 1);
                            runnableArr[0] = dc6Var;
                            bm.g3(dc6Var, 60L);
                            break;
                        } else {
                            hc6Var2.setCheckBoxIcon(0);
                            kc6Var.h.setText(fi6.M0(2131754187, null));
                            dc6 dc6Var2 = new dc6(kc6Var, b3);
                            runnableArr[0] = dc6Var2;
                            bm.f3(dc6Var2);
                            break;
                        }
                    }
                }
                break;
            case 9:
                lj6 lj6Var = (lj6) this.b;
                lj6Var.C0((gj6) this.c);
                fj6 fj6Var = lj6Var.P0;
                if (fj6Var != null) {
                    fj6Var.dismiss();
                    break;
                }
                break;
            case 10:
                vl6 vl6Var = (vl6) this.b;
                Context context2 = (Context) this.c;
                String string = vl6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    owb owbVar = new owb();
                    owbVar.a |= 256;
                    owbVar.b = indexOf;
                    int i12 = lastIndexOf + 1;
                    owbVar.c = i12;
                    spannableStringBuilder.setSpan(new pwb(owbVar, 0), indexOf, i12, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = fi6.M0(2131748446, null);
                SpannableStringBuilder V2 = bm.V2(fi6.M0(2131748450, null));
                int i13 = vl6Var.H;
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
                        a0 = i14 != 0 ? fi6.a0(null, null, 2131748452, fi6.G(i14, "Days", new Object[0])) : i16 != 0 ? fi6.a0(null, null, 2131748452, fi6.G(i14, "Hours", new Object[0])) : fi6.a0(null, null, 2131748452, fi6.G(i17, "Minutes", new Object[0]));
                    } else {
                        c2 = 1;
                        a0 = fi6.a0(null, null, 2131748453, fi6.G(i16, "Hours", new Object[0]), fi6.G(i17, "Minutes", new Object[0]));
                    }
                } else {
                    c = 0;
                    a0 = fi6.a0(null, null, 2131748453, fi6.G(i14, "Days", new Object[0]), fi6.G(i16, "Hours", new Object[0]));
                    c2 = 1;
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[c2] = a0;
                alertDialog$Builder3.a.U = bm.n0(V2, charSequenceArr);
                alertDialog$Builder3.j(fi6.M0(2131748454, null), new x55((Object) vl6Var, (byte) 26));
                alertDialog$Builder3.g(fi6.M0(2131752564, null), null);
                alertDialog$Builder3.o();
                break;
            case 11:
                dm6 dm6Var = (dm6) this.b;
                Context context3 = (Context) this.c;
                io6 io6Var = dm6Var.E;
                if (io6Var.W.getTag() == null) {
                    if (dm6Var.n.has_recovery) {
                        io6Var.C1(0, true);
                        TLRPC.TL_auth_requestPasswordRecovery tL_auth_requestPasswordRecovery = new TLRPC.TL_auth_requestPasswordRecovery();
                        i = ((e) io6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_requestPasswordRecovery, new bm6(dm6Var, (byte) 1), 10);
                        break;
                    } else {
                        bm.w1(dm6Var.a);
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                        alertDialog$Builder4.a.S = fi6.M0(2131745710, null);
                        alertDialog$Builder4.a.U = fi6.M0(2131745712, null);
                        alertDialog$Builder4.j(fi6.M0(2131752000, null), null);
                        alertDialog$Builder4.g(fi6.M0(2131745756, null), new x55((Object) dm6Var, (byte) 27));
                        alertDialog$Builder4.o();
                        break;
                    }
                }
                break;
            case 12:
                mn6 mn6Var = (mn6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = mn6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = mn6Var.s0) != null) {
                    mn6Var.v0.r1(bundle3, tL_auth_sentCode, true);
                    break;
                } else if (!mn6Var.g0) {
                    kn6 kn6Var = mn6Var.w;
                    if ((kn6Var == null || kn6Var.getVisibility() == 8) && !mn6Var.l0) {
                        if (mn6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = mn6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = mn6Var.c;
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
                                zf4.g(e, true);
                            }
                            mn6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = fi6.M0(2131745710, null);
                            Object[] objArr = new Object[i2];
                            objArr[0] = mn6Var.b;
                            alertDialog$Builder5.a.U = bm.V2(fi6.a0(null, null, 2131751404, objArr));
                            alertDialog$Builder5.h(fi6.M0(2131751405, null), new s64(mn6Var, context4, (byte) 27));
                            alertDialog$Builder5.j(fi6.M0(2131752000, null), null);
                            alertDialog$Builder5.g(fi6.M0(2131751407, null), new bn6(mn6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            break;
                        } else if (mn6Var.v0.W.getTag() == null) {
                            mn6Var.v();
                            break;
                        }
                    }
                }
                break;
            case 13:
                ho6 ho6Var = (ho6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = ho6Var.R;
                if (toast != null) {
                    toast.cancel();
                    ho6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i18 = ho6Var.P;
                if (i18 <= 0 || currentTimeMillis - ho6Var.Q <= 1500) {
                    i3 = 0;
                    i4 = i18;
                } else {
                    i3 = 0;
                    ho6Var.P = 0;
                    i4 = 0;
                }
                int i19 = i4 + 1;
                ho6Var.P = i19;
                ho6Var.Q = currentTimeMillis;
                if (i19 >= 5) {
                    ho6Var.P = i3;
                    ho6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(ho6Var.getContext());
                    alertDialog$Builder6.a.S = fi6.M0(2131745120, null);
                    alertDialog$Builder6.e(new String[]{fi6.M0(o21.a ? 2131751598 : 2131751590, null), fi6.M0(2131751572, null)}, new y30(ho6Var, b3));
                    alertDialog$Builder6.o();
                    break;
                } else if (i19 > 1) {
                    Toast makeText = Toast.makeText(context5, fi6.G(5 - i19, "DebugMenuLoginToast", new Object[0]), 0);
                    ho6Var.R = makeText;
                    makeText.show();
                    break;
                }
                break;
            case 14:
                gd7 gd7Var = (gd7) this.b;
                xa7 xa7Var = (xa7) this.c;
                id7 id7Var = gd7Var.d;
                if (!id7Var.e0(xa7Var)) {
                    id7Var.getOrCreateStoryViewer().J(id7Var.getParentActivity(), xa7Var.l, ggb.a(id7Var.f));
                    break;
                }
                break;
            case 15:
                jt7 jt7Var = (jt7) this.b;
                Runnable runnable = (Runnable) this.c;
                jt7Var.finishPreviewFragment();
                runnable.run();
                break;
            case 16:
                r08 r08Var = (r08) this.b;
                r01 r01Var = (r01) this.c;
                if (!r08Var.c2) {
                    r01Var.run();
                    break;
                }
                break;
            case 17:
                y18 y18Var = (y18) this.b;
                qmc qmcVar = (qmc) this.c;
                o61 o61Var = y18Var.m1;
                if (o61Var.e0 && !o61Var.R) {
                    bm.w1(y18Var.j1);
                    qmcVar.a(Long.valueOf(y18Var.o1));
                    break;
                }
                break;
            case 18:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                passcodeActivity.h.setInputType((atomicBoolean.get() ? ov7.Z1 : 128) | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                xyb.s(passcodeActivity.s, atomicBoolean.get() ? vxb.f6 : vxb.B6, null, PorterDuff.Mode.SRC_ATOP);
                break;
            case 19:
                ((p) this.b).p0(view, (String) this.c);
                break;
            case 20:
                bf8 bf8Var = (bf8) this.b;
                vy0 vy0Var = (vy0) this.c;
                ((xlb) bf8Var.r1).h(new ot8(bf8Var.k0.f, 14, false));
                vy0Var.dismiss();
                break;
            case 21:
                bf8 bf8Var2 = (bf8) this.b;
                wgb wgbVar = (wgb) this.c;
                gmb gmbVar = bf8Var2.k0;
                if (wgbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    long longValue = wgbVar.b.longValue();
                    Long l = wgbVar.b;
                    if (longValue >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (!wgbVar.e || (num = wgbVar.d) == null) {
                        gmbVar.L(new ProfileActivity(bundle4, null));
                        break;
                    } else {
                        bundle4.putInt("message_id", num.intValue());
                        gmbVar.L(new gw1(bundle4));
                        break;
                    }
                } else {
                    e41 Q = new m41(bf8Var2.D0, bf8Var2.c0).Q(R.raw.error, 36, fi6.M0(2131744221, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 22:
                we8 we8Var = (we8) this.b;
                ohb ohbVar = (ohb) this.c;
                bf8 bf8Var3 = we8Var.x;
                j14 alert = ohbVar.getAlert();
                if (alert != null && (xe8Var = bf8Var3.r1) != null) {
                    ((xlb) xe8Var).h(alert);
                    bf8Var3.U0.a();
                    break;
                }
                break;
            case 23:
                eg8 eg8Var = (eg8) this.b;
                rxb rxbVar = (rxb) this.c;
                ArrayList arrayList = eg8Var.B1;
                ArrayList arrayList2 = eg8Var.C1;
                e eVar4 = eg8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = eg8Var.D1;
                if (eg8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(eg8Var.getContext());
                    alertDialog$Builder7.a.S = fi6.M0(2131754437, null);
                    alertDialog$Builder7.g(fi6.M0(2131752564, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{fi6.M0(2131751676, null), fi6.M0(2131754368, null)}, new ag8(eg8Var));
                    alertDialog$Builder7.o();
                    break;
                } else {
                    if (tL_userContact_old2.restriction_reason.isEmpty()) {
                        j = 0;
                        sb = new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", by2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                    } else {
                        sb = new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text);
                        j = 0;
                    }
                    int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                    if (lastIndexOf2 >= 0) {
                        tL_userContact_old2.phone = null;
                        int size = arrayList2.size() - 1;
                        while (size >= 0) {
                            am amVar = (am) arrayList2.get(size);
                            boolean z4 = amVar.d;
                            byte b6 = b4;
                            ?? r8 = amVar.a;
                            if (z4) {
                                if (tL_userContact_old2.phone == null) {
                                    tL_userContact_old2.phone = amVar.c(z);
                                }
                                for (?? r14 = z; r14 < r8.size(); r14++) {
                                    sb.insert(lastIndexOf2, ((String) r8.get(r14)) + "\n");
                                }
                            }
                            size--;
                            b4 = b6;
                            z = false;
                        }
                        b = b4;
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
                        b = 1;
                    }
                    boolean z6 = eVar4 instanceof gw1;
                    if (z6) {
                        gw1 gw1Var = (gw1) eVar4;
                        if (gw1Var.T7()) {
                            dk.I(eg8Var.getContext(), gw1Var.a(), new uf8(eg8Var), rxbVar);
                            break;
                        }
                    }
                    dk.X(eg8Var.a, z6 ? ((gw1) eVar4).a() : j, b, new lc7(eg8Var, b2));
                    break;
                }
            case 24:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                q06 q06Var3 = (q06) this.c;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (photoViewer.S4 != null) {
                    q06Var3.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof gw1) {
                        ((gw1) eVar5).V9(photoViewer.S4, false, true);
                    }
                    v11.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, ij7.s1(photoViewer.U).n4.J2.f, false, false);
                    break;
                }
                break;
            case 25:
                a(view);
                break;
            case 26:
                v82.v0((gw1) this.c, 41026, new lc7((op8) this.b, (byte) 15), null);
                break;
            case 27:
                ((q06) this.b).N((q06) this.c);
                break;
            case 28:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                AlertDialog$Builder alertDialog$Builder8 = (AlertDialog$Builder) this.c;
                privacySettingsActivity.getClass();
                alertDialog$Builder8.a.J0.run();
                Integer num3 = (Integer) view.getTag();
                int i20 = num3.intValue() == 0 ? 30 : num3.intValue() == 1 ? 90 : num3.intValue() == 2 ? ov7.L2 : num3.intValue() == 3 ? 365 : num3.intValue() == 4 ? 548 : num3.intValue() == 5 ? 730 : 0;
                de deVar = new de(3, null, privacySettingsActivity.getParentActivity());
                deVar.j0 = false;
                deVar.show();
                TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
                TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
                setaccountttl.ttl = tL_accountDaysTTL;
                tL_accountDaysTTL.days = i20;
                privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new ew8(privacySettingsActivity, deVar, setaccountttl, b4));
                break;
            default:
                rw8 rw8Var = (rw8) this.b;
                ab9 ab9Var = (ab9) this.c;
                boolean z7 = rw8Var.w;
                rw8Var.w = !z7;
                if (z7) {
                    ab9Var.I(69);
                    ab9Var.L(99);
                } else {
                    ab9Var.I(36);
                    ab9Var.L(69);
                }
                ab9Var.start();
                break;
        }
    }
}
