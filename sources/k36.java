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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k36 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k36(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(View view) {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Activity activity = (Activity) this.c;
        Drawable[] drawableArr = PhotoViewer.i9;
        if (photoViewer.K0() || photoViewer.r) {
            return;
        }
        int i = photoViewer.R4;
        if (i >= 0 && i < photoViewer.j7.size()) {
            Object obj = photoViewer.j7.get(photoViewer.R4);
            if (obj instanceof p07) {
                p07 p07Var = (p07) obj;
                if (!p07Var.b || p07Var.d()) {
                    p07Var.z = Boolean.valueOf(!p07Var.c());
                    photoViewer.n1.setPhotoState(p07Var.c());
                    boolean c = p07Var.c();
                    pr5 pr5Var = photoViewer.o1;
                    if (pr5Var != null) {
                        pr5Var.f(true);
                        photoViewer.o1 = null;
                    }
                    if (photoViewer.I != null) {
                        photoViewer.o1 = new pr5(photoViewer.I, 3);
                        SpannableStringBuilder append = new SpannableStringBuilder("x ").append((CharSequence) on6.M0(c ? 2131746867 : 2131746866, null));
                        append.setSpan(new mq2(c ? R.drawable.menu_quality_hd_filled : R.drawable.menu_quality_sd_filled, 0), 0, 1, 33);
                        photoViewer.o1.v(append);
                        photoViewer.i0.addView(photoViewer.o1, zdf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                        photoViewer.o1.setTranslationY(photoViewer.T0.getTranslationY());
                        photoViewer.o1.q(0.0f, (photoViewer.n1.getWidth() / 2.0f) + photoViewer.n1.getX() + photoViewer.L0.getX());
                        pr5 pr5Var2 = photoViewer.o1;
                        pr5Var2.u0 = new ph(pr5Var2, (byte) 6);
                        pr5Var2.d = 3500L;
                        pr5Var2.x();
                    }
                    hwa.d1 = p07Var.c();
                    a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", hwa.d1).apply();
                    return;
                }
            }
        }
        if (photoViewer.n1.getTag() != null) {
            photoViewer.h2(true);
            photoViewer.x1(1);
            return;
        }
        if (photoViewer.u8) {
            egc egcVar = photoViewer.q1;
            if (egcVar == null) {
                ls8 ls8Var = photoViewer.i0;
                egcVar = new egc(activity);
                egcVar.d = new stb(egcVar, (byte) 20);
                egcVar.setBackgroundDrawable(j6c.Y(cm.M(3.0f), -871296751));
                egcVar.setTextColor(-1);
                egcVar.setTextSize(1, 14.0f);
                egcVar.setPadding(cm.M(8.0f), cm.M(7.0f), cm.M(8.0f), cm.M(7.0f));
                egcVar.setGravity(16);
                ls8Var.addView(egcVar, zdf.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                egcVar.setVisibility(8);
                photoViewer.q1 = egcVar;
            }
            egcVar.setText(on6.M0(2131743105, "VideoQualityIsTooLow"));
            egc egcVar2 = photoViewer.q1;
            vxc vxcVar = photoViewer.n1;
            stb stbVar = egcVar2.d;
            if (vxcVar != null) {
                egcVar2.a = vxcVar;
                egcVar2.a();
                egcVar2.c = true;
                cm.r(stbVar);
                cm.g3(stbVar, 2000L);
                ViewPropertyAnimator viewPropertyAnimator = egcVar2.b;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.setListener(null);
                    egcVar2.b.cancel();
                    egcVar2.b = null;
                }
                if (egcVar2.getVisibility() != 0) {
                    egcVar2.setAlpha(0.0f);
                    egcVar2.setVisibility(0);
                    ViewPropertyAnimator listener = egcVar2.animate().setDuration(300L).alpha(1.0f).setListener(null);
                    egcVar2.b = listener;
                    listener.start();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v19, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r3v27, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r4v23, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r9v43, types: [java.util.ArrayList] */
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
        tl8 tl8Var;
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
                o36 o36Var = (o36) this.b;
                ei9 ei9Var = (ei9) this.c;
                if (!bp3.I4) {
                    bp3.I4 = true;
                    boolean o = j6c.I.o();
                    boolean z2 = !o;
                    i6c O0 = !o ? j6c.O0("Night") : j6c.O0("Blue");
                    j6c.o = 0;
                    j6c.u1();
                    j6c.x();
                    o36Var.w.L(!o ? r1.e[0] - 1 : 0);
                    ei9Var.d();
                    int[] iArr = {(ei9Var.getMeasuredWidth() / 2) + r8, (ei9Var.getMeasuredHeight() / 2) + r8};
                    ei9Var.getLocationInWindow(iArr);
                    int i7 = iArr[0];
                    int i8 = iArr[1];
                    v18.e().k(v18.y4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z2), ei9Var);
                    ei9Var.setContentDescription(on6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
            case 1:
                y56 y56Var = (y56) this.b;
                ((fm3) this.c).run();
                if (y56Var.Q) {
                    y56Var.v();
                    break;
                }
                break;
            case 2:
                y56 y56Var2 = (y56) this.b;
                xn6 xn6Var = (xn6) this.c;
                y56Var2.v();
                xn6Var.run();
                break;
            case 3:
                v76 v76Var = (v76) this.b;
                t76 t76Var = (t76) this.c;
                TLRPC.InputPeer j1 = ep7.s1(v76Var.a).j1(ug7.C1(v76Var.v1));
                if (v76Var.u1 != 2) {
                    v76Var.x1 = j1;
                } else if (v76Var.v1 != v76Var.w1) {
                    t76Var.a(j1, v76Var.r1.size() > 1, false, false);
                }
                v76Var.dismiss();
                break;
            case 4:
                h96 h96Var = (h96) this.b;
                e eVar = (e) this.c;
                h96Var.U.dismiss();
                if (h96Var.j0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i9 = h96Var.g0;
                    if (i9 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i9 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    bp3 bp3Var = new bp3(bundle);
                    bp3Var.H2 = new p34(h96Var, bp3Var, (byte) 12);
                    eVar.presentFragment(bp3Var);
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, h96Var.g0);
                    g81 g81Var = new g81(bundle2);
                    g81Var.d = h96Var.j0;
                    g81Var.g0();
                    eVar.presentFragment(g81Var);
                    break;
                }
            case 5:
                ln6[] ln6VarArr = (ln6[]) this.b;
                xa6[] xa6VarArr = (xa6[]) this.c;
                String str = LaunchActivity.G1;
                Integer num2 = (Integer) view.getTag();
                ln6VarArr[0] = ((xa6) view).getCurrentLocale();
                int i10 = 0;
                while (i10 < 2) {
                    xa6VarArr[i10].a.a(i10 == num2.intValue(), true);
                    i10++;
                }
                break;
            case 6:
                ig6 ig6Var = (ig6) this.b;
                Context context = (Context) this.c;
                e eVar2 = ig6Var.E2;
                int i11 = ig6Var.b2;
                if (i11 != 11 && i11 != 34) {
                    byte b4 = 25;
                    if (i11 != 19 && i11 != 32 && !ig6Var.e1()) {
                        if (i11 != 18 && i11 != 20 && i11 != 24 && i11 != 25 && i11 != 26 && i11 != 29 && i11 != 22 && i11 != 23 && i11 != 21 && i11 != 27 && i11 != 28 && i11 != 30 && i11 != 35) {
                            if (!ztc.h(ig6Var.a).p() && !ep7.s1(ig6Var.a).N3() && !ig6Var.H2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, ig6.g1(i11)));
                                    ig6Var.dismiss();
                                    break;
                                }
                            } else {
                                ig6Var.dismiss();
                                break;
                            }
                        } else {
                            cm.g(ig6Var.W0());
                            ig6Var.dismiss();
                            break;
                        }
                    } else {
                        cj1 cj1Var = ig6Var.W1;
                        if (cj1Var.b) {
                            if (!ztc.h(ig6Var.a).p() || !np0.k()) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ig6Var.K0, context);
                                alertDialog$Builder.a.V = on6.M0(2131746640, null);
                                alertDialog$Builder.a.X = cm.V2(on6.M0(ig6Var.d1() ? 2131746638 : 2131746639, null));
                                alertDialog$Builder.j(on6.M0(2131752111, null), new tf6(ig6Var, (byte) 0));
                                alertDialog$Builder.g(on6.M0(2131752564, null), new wd5((byte) 24));
                                alertDialog$Builder.o();
                                break;
                            } else {
                                xo0.i(ig6Var.U1, ig6Var);
                                break;
                            }
                        } else if (cj1Var.a) {
                            if (cj1Var.c == 0) {
                                if (!cj1Var.e || !np0.k()) {
                                    ig6Var.U0();
                                    break;
                                } else {
                                    ig6Var.Z1 = true;
                                    ig6Var.r2.h0 = false;
                                    e eVar3 = ig6Var.q1;
                                    cj1 cj1Var2 = ig6Var.W1;
                                    il9 il9Var = new il9(eVar3, cj1Var2.h, cj1Var2.k);
                                    il9Var.show();
                                    il9Var.J0 = new n1(ig6Var, b4);
                                    break;
                                }
                            } else {
                                ?? frameLayout = new FrameLayout(ig6Var.getContext());
                                xf0 xf0Var = new xf0(ig6Var.getContext());
                                xf0Var.setRoundRadius(cm.M(30.0f));
                                frameLayout.addView(xf0Var, zdf.c(60.0f, 60));
                                frameLayout.setClipChildren(false);
                                Paint paint = new Paint(1);
                                paint.setColor(j6c.v0(null, j6c.b5, false));
                                frameLayout.addView(new xf6(ig6Var.getContext(), paint, ig6Var.getContext().getDrawable(R.drawable.filled_limit_boost)), zdf.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                                ImageView imageView = new ImageView(ig6Var.getContext());
                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                m7c.s(imageView, j6c.g6, null, PorterDuff.Mode.SRC_ATOP);
                                frameLayout.addView(imageView, zdf.e(24, 24, 17));
                                xf0 xf0Var2 = new xf0(ig6Var.getContext());
                                xf0Var2.setRoundRadius(cm.M(30.0f));
                                frameLayout.addView(xf0Var2, zdf.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                                ?? frameLayout2 = new FrameLayout(ig6Var.getContext());
                                frameLayout2.addView(frameLayout, zdf.e(-2, 60, 1));
                                frameLayout2.setClipChildren(false);
                                TextView textView = new TextView(context);
                                textView.setLetterSpacing(0.025f);
                                m7c.X(textView, j6c.d5, null);
                                textView.setTextSize(1, 16.0f);
                                frameLayout2.addView(textView, zdf.t(-1, -2, 0, 24, 80, 24, 0));
                                ld0 ld0Var = new ld0((f6c) null);
                                TLRPC.Chat M0 = ep7.s1(ig6Var.a).M0(Long.valueOf(-ig6Var.W1.c));
                                ld0Var.p(M0);
                                xf0Var.g(M0, ld0Var);
                                ld0 ld0Var2 = new ld0((f6c) null);
                                TLRPC.Chat M02 = ep7.s1(ig6Var.a).M0(Long.valueOf(-ig6Var.U1));
                                ld0Var2.p(M02);
                                xf0Var2.g(M02, ld0Var2);
                                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                                alertDialog$Builder2.n(frameLayout2);
                                le9.r("ReplaceBoostChannelDescription", null, 2131745874, new Object[]{M0.title, M02.title}, textView);
                                alertDialog$Builder2.j(on6.M0(2131745876, null), new tf6(ig6Var, (byte) 1));
                                alertDialog$Builder2.g(on6.M0(2131752564, null), new wd5(b4));
                                alertDialog$Builder2.o();
                                break;
                            }
                        } else {
                            int i12 = cj1Var.f;
                            if (i12 != 0) {
                                xo0.g(i12);
                                break;
                            }
                        }
                    }
                }
                break;
            case 7:
                ek.x((Context) this.c, on6.M0(2131750836, null), on6.M0(2131745108, null), -1L, new jh6((th6) this.b, (byte) 0));
                break;
            case 8:
                th6 th6Var = (th6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (th6Var.e == null) {
                    qh6 qh6Var = th6Var.f;
                    if (qh6Var.e.h) {
                        int i13 = -th6Var.Q;
                        th6Var.Q = i13;
                        cm.D3(i13, qh6Var, null);
                        break;
                    } else {
                        f3c f3cVar = (f3c) view;
                        Switch r3 = f3cVar.e;
                        f3cVar.setChecked(!r3.h);
                        th6Var.r.setVisibility(r3.h ? 0 : 8);
                        cm.r(runnableArr[0]);
                        boolean z3 = r3.h;
                        qh6 qh6Var2 = th6Var.f;
                        if (z3) {
                            qh6Var2.setChecked(false);
                            th6Var.f.setCheckBoxIcon(R.drawable.permission_locked);
                            th6Var.h.setText(on6.M0(2131754186, null));
                            mh6 mh6Var = new mh6(th6Var, (byte) 1);
                            runnableArr[0] = mh6Var;
                            cm.g3(mh6Var, 60L);
                            break;
                        } else {
                            qh6Var2.setCheckBoxIcon(0);
                            th6Var.h.setText(on6.M0(2131754187, null));
                            mh6 mh6Var2 = new mh6(th6Var, b3);
                            runnableArr[0] = mh6Var2;
                            cm.f3(mh6Var2);
                            break;
                        }
                    }
                }
                break;
            case 9:
                vo6 vo6Var = (vo6) this.b;
                vo6Var.J0((qo6) this.c);
                po6 po6Var = vo6Var.S0;
                if (po6Var != null) {
                    po6Var.dismiss();
                    break;
                }
                break;
            case 10:
                fr6 fr6Var = (fr6) this.b;
                Context context2 = (Context) this.c;
                String string = fr6Var.H.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    a5c a5cVar = new a5c();
                    a5cVar.a |= 256;
                    a5cVar.b = indexOf;
                    int i14 = lastIndexOf + 1;
                    a5cVar.c = i14;
                    spannableStringBuilder.setSpan(new b5c(a5cVar, 0), indexOf, i14, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.V = on6.M0(2131748410, null);
                SpannableStringBuilder V2 = cm.V2(on6.M0(2131748414, null));
                int i15 = fr6Var.K;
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
                        a0 = i16 != 0 ? on6.a0(null, null, 2131748416, on6.G(i16, "Days", new Object[0])) : i18 != 0 ? on6.a0(null, null, 2131748416, on6.G(i16, "Hours", new Object[0])) : on6.a0(null, null, 2131748416, on6.G(i19, "Minutes", new Object[0]));
                    } else {
                        c2 = 1;
                        a0 = on6.a0(null, null, 2131748417, on6.G(i18, "Hours", new Object[0]), on6.G(i19, "Minutes", new Object[0]));
                    }
                } else {
                    c = 0;
                    a0 = on6.a0(null, null, 2131748417, on6.G(i16, "Days", new Object[0]), on6.G(i18, "Hours", new Object[0]));
                    c2 = 1;
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[c2] = a0;
                alertDialog$Builder3.a.X = cm.n0(V2, charSequenceArr);
                alertDialog$Builder3.j(on6.M0(2131748418, null), new qa5((Object) fr6Var, (byte) 26));
                alertDialog$Builder3.g(on6.M0(2131752564, null), null);
                alertDialog$Builder3.o();
                break;
            case 11:
                nr6 nr6Var = (nr6) this.b;
                Context context3 = (Context) this.c;
                ut6 ut6Var = nr6Var.H;
                if (ut6Var.Z.getTag() == null) {
                    if (nr6Var.n.has_recovery) {
                        ut6Var.J1(0, true);
                        TLRPC.TL_auth_requestPasswordRecovery tL_auth_requestPasswordRecovery = new TLRPC.TL_auth_requestPasswordRecovery();
                        i = ((e) ut6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_requestPasswordRecovery, new lr6(nr6Var, (byte) 1), 10);
                        break;
                    } else {
                        cm.w1(nr6Var.a);
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                        alertDialog$Builder4.a.V = on6.M0(2131745674, null);
                        alertDialog$Builder4.a.X = on6.M0(2131745676, null);
                        alertDialog$Builder4.j(on6.M0(2131752000, null), null);
                        alertDialog$Builder4.g(on6.M0(2131745720, null), new qa5((Object) nr6Var, (byte) 27));
                        alertDialog$Builder4.o();
                        break;
                    }
                }
                break;
            case 12:
                ys6 ys6Var = (ys6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = ys6Var.u0;
                if (bundle3 != null && (tL_auth_sentCode = ys6Var.v0) != null) {
                    ys6Var.y0.y1(bundle3, tL_auth_sentCode, true);
                    break;
                } else if (!ys6Var.j0) {
                    ws6 ws6Var = ys6Var.w;
                    if ((ws6Var == null || ws6Var.getVisibility() == 8) && !ys6Var.o0) {
                        if (ys6Var.m0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = ys6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = ys6Var.c;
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
                                pj4.g(e, true);
                            }
                            ys6Var.y0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.V = on6.M0(2131745674, null);
                            Object[] objArr = new Object[i2];
                            objArr[0] = ys6Var.b;
                            alertDialog$Builder5.a.X = cm.V2(on6.a0(null, null, 2131751404, objArr));
                            alertDialog$Builder5.h(on6.M0(2131751405, null), new p34(ys6Var, context4, (byte) 29));
                            alertDialog$Builder5.j(on6.M0(2131752000, null), null);
                            alertDialog$Builder5.g(on6.M0(2131751407, null), new ls6(ys6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            break;
                        } else if (ys6Var.y0.Z.getTag() == null) {
                            ys6Var.v();
                            break;
                        }
                    }
                }
                break;
            case 13:
                tt6 tt6Var = (tt6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = tt6Var.U;
                if (toast != null) {
                    toast.cancel();
                    tt6Var.U = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i20 = tt6Var.S;
                if (i20 <= 0 || currentTimeMillis - tt6Var.T <= 1500) {
                    i3 = 0;
                    i4 = i20;
                } else {
                    i3 = 0;
                    tt6Var.S = 0;
                    i4 = 0;
                }
                int i21 = i4 + 1;
                tt6Var.S = i21;
                tt6Var.T = currentTimeMillis;
                if (i21 >= 5) {
                    tt6Var.S = i3;
                    tt6Var.T = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(tt6Var.getContext());
                    alertDialog$Builder6.a.V = on6.M0(2131745084, null);
                    alertDialog$Builder6.e(new String[]{on6.M0(g31.a ? 2131751598 : 2131751590, null), on6.M0(2131751572, null)}, new i40(tt6Var, b3));
                    alertDialog$Builder6.o();
                    break;
                } else if (i21 > 1) {
                    Toast makeText = Toast.makeText(context5, on6.G(5 - i21, "DebugMenuLoginToast", new Object[0]), 0);
                    tt6Var.U = makeText;
                    makeText.show();
                    break;
                }
                break;
            case 14:
                cj7 cj7Var = (cj7) this.b;
                ug7 ug7Var = (ug7) this.c;
                ej7 ej7Var = cj7Var.d;
                if (!ej7Var.k0(ug7Var)) {
                    ej7Var.getOrCreateStoryViewer().J(ej7Var.getParentActivity(), ug7Var.l, dob.a(ej7Var.f));
                    break;
                }
                break;
            case 15:
                pz7 pz7Var = (pz7) this.b;
                Runnable runnable = (Runnable) this.c;
                pz7Var.finishPreviewFragment();
                runnable.run();
                break;
            case 16:
                i78 i78Var = (i78) this.b;
                h11 h11Var = (h11) this.c;
                if (!i78Var.f2) {
                    h11Var.run();
                    break;
                }
                break;
            case 17:
                q88 q88Var = (q88) this.b;
                yvc yvcVar = (yvc) this.c;
                f71 f71Var = q88Var.p1;
                if (f71Var.h0 && !f71Var.U) {
                    cm.w1(q88Var.m1);
                    yvcVar.a(Long.valueOf(q88Var.r1));
                    break;
                }
                break;
            case 18:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                passcodeActivity.h.setInputType((atomicBoolean.get() ? v18.Z1 : 128) | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                m7c.s(passcodeActivity.s, atomicBoolean.get() ? j6c.f6 : j6c.B6, null, PorterDuff.Mode.SRC_ATOP);
                break;
            case 19:
                ((p) this.b).v0(view, (String) this.c);
                break;
            case 20:
                xl8 xl8Var = (xl8) this.b;
                jz0 jz0Var = (jz0) this.c;
                ((bub) xl8Var.u1).h(new m09(xl8Var.n0.f, 14, false));
                jz0Var.dismiss();
                break;
            case 21:
                xl8 xl8Var2 = (xl8) this.b;
                uob uobVar = (uob) this.c;
                kub kubVar = xl8Var2.n0;
                if (uobVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    long longValue = uobVar.b.longValue();
                    Long l = uobVar.b;
                    if (longValue >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (!uobVar.e || (num = uobVar.d) == null) {
                        kubVar.L(new ProfileActivity(bundle4, null));
                        break;
                    } else {
                        bundle4.putInt("message_id", num.intValue());
                        kubVar.L(new zw1(bundle4));
                        break;
                    }
                } else {
                    w41 Q = new d51(xl8Var2.G0, xl8Var2.f0).Q(R.raw.error, 36, on6.M0(2131744185, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 22:
                sl8 sl8Var = (sl8) this.b;
                spb spbVar = (spb) this.c;
                xl8 xl8Var3 = sl8Var.x;
                h44 alert = spbVar.getAlert();
                if (alert != null && (tl8Var = xl8Var3.u1) != null) {
                    ((bub) tl8Var).h(alert);
                    xl8Var3.X0.a();
                    break;
                }
                break;
            case 23:
                an8 an8Var = (an8) this.b;
                f6c f6cVar = (f6c) this.c;
                ArrayList arrayList = an8Var.E1;
                ArrayList arrayList2 = an8Var.F1;
                e eVar4 = an8Var.r1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = an8Var.G1;
                if (an8Var.C1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(an8Var.getContext());
                    alertDialog$Builder7.a.V = on6.M0(2131754437, null);
                    alertDialog$Builder7.g(on6.M0(2131752564, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{on6.M0(2131751676, null), on6.M0(2131754368, null)}, new wm8(an8Var));
                    alertDialog$Builder7.o();
                    break;
                } else {
                    if (tL_userContact_old2.restriction_reason.isEmpty()) {
                        j = 0;
                        sb = new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", gz2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                    } else {
                        sb = new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text);
                        j = 0;
                    }
                    int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                    if (lastIndexOf2 >= 0) {
                        tL_userContact_old2.phone = null;
                        int size = arrayList2.size() - 1;
                        while (size >= 0) {
                            bm bmVar = (bm) arrayList2.get(size);
                            boolean z4 = bmVar.d;
                            int i22 = i6;
                            ?? r9 = bmVar.a;
                            if (z4) {
                                if (tL_userContact_old2.phone == null) {
                                    tL_userContact_old2.phone = bmVar.c(z);
                                }
                                for (?? r14 = z; r14 < r9.size(); r14++) {
                                    sb.insert(lastIndexOf2, ((String) r9.get(r14)) + "\n");
                                }
                            }
                            size--;
                            i6 = i22;
                            z = false;
                        }
                        i5 = i6;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            bm bmVar2 = (bm) arrayList.get(size2);
                            boolean z5 = bmVar2.d;
                            ArrayList arrayList3 = bmVar2.a;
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
                    boolean z6 = eVar4 instanceof zw1;
                    if (z6) {
                        zw1 zw1Var = (zw1) eVar4;
                        if (zw1Var.a8()) {
                            ek.I(an8Var.getContext(), zw1Var.a(), new qm8(an8Var), f6cVar);
                            break;
                        }
                    }
                    ek.X(an8Var.a, z6 ? ((zw1) eVar4).a() : j, i5, new hi7(an8Var, b));
                    break;
                }
            case 24:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                y56 y56Var3 = (y56) this.c;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (photoViewer.V4 != null) {
                    y56Var3.v();
                    e eVar5 = photoViewer.o4;
                    if (eVar5 instanceof zw1) {
                        ((zw1) eVar5).ca(photoViewer.V4, false, true);
                    }
                    l21.t(photoViewer.I, Uri.parse(photoViewer.V4.T0), true, false, false, null, null, false, ep7.s1(photoViewer.X).q4.K2.f, false, false);
                    break;
                }
                break;
            case 25:
                a(view);
                break;
            case 26:
                y92.u0((zw1) this.c, 41026, new hi7((lw8) this.b, (byte) 15), null);
                break;
            case 27:
                ((y56) this.b).N((y56) this.c);
                break;
            case 28:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                AlertDialog$Builder alertDialog$Builder8 = (AlertDialog$Builder) this.c;
                privacySettingsActivity.getClass();
                alertDialog$Builder8.a.M0.run();
                Integer num3 = (Integer) view.getTag();
                int i23 = num3.intValue() == 0 ? 30 : num3.intValue() == 1 ? 90 : num3.intValue() == 2 ? v18.L2 : num3.intValue() == 3 ? 365 : num3.intValue() == 4 ? 548 : num3.intValue() == 5 ? 730 : 0;
                ee eeVar = new ee(3, null, privacySettingsActivity.getParentActivity());
                eeVar.m0 = false;
                eeVar.show();
                TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
                TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
                setaccountttl.ttl = tL_accountDaysTTL;
                tL_accountDaysTTL.days = i23;
                privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new nh8(privacySettingsActivity, eeVar, setaccountttl, b2));
                break;
            default:
                q39 q39Var = (q39) this.b;
                bi9 bi9Var = (bi9) this.c;
                boolean z7 = q39Var.w;
                q39Var.w = !z7;
                if (z7) {
                    bi9Var.I(69);
                    bi9Var.L(99);
                } else {
                    bi9Var.I(36);
                    bi9Var.L(69);
                }
                bi9Var.start();
                break;
        }
    }
}
