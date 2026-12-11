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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gx5(Object obj, Object obj2, byte b) {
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
            if (obj instanceof vt6) {
                vt6 vt6Var = (vt6) obj;
                if (!vt6Var.b || vt6Var.d()) {
                    vt6Var.z = Boolean.valueOf(!vt6Var.c());
                    photoViewer.k1.setPhotoState(vt6Var.c());
                    boolean c = vt6Var.c();
                    xl5 xl5Var = photoViewer.l1;
                    if (xl5Var != null) {
                        xl5Var.f(true);
                        photoViewer.l1 = null;
                    }
                    if (photoViewer.F != null) {
                        photoViewer.l1 = new xl5(photoViewer.F, 3);
                        SpannableStringBuilder append = new SpannableStringBuilder("x ").append((CharSequence) jh6.M0(c ? 2131746919 : 2131746918, null));
                        append.setSpan(new wo2(c ? R.drawable.menu_quality_hd_filled : R.drawable.menu_quality_sd_filled, 0), 0, 1, 33);
                        photoViewer.l1.u(append);
                        photoViewer.f0.addView(photoViewer.l1, b1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                        photoViewer.l1.setTranslationY(photoViewer.Q0.getTranslationY());
                        photoViewer.l1.p(0.0f, (photoViewer.k1.getWidth() / 2.0f) + photoViewer.k1.getX() + photoViewer.I0.getX());
                        xl5 xl5Var2 = photoViewer.l1;
                        xl5Var2.r0 = new nh(xl5Var2, (byte) 6);
                        xl5Var2.d = 3500L;
                        xl5Var2.w();
                    }
                    uma.c1 = vt6Var.c();
                    a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", uma.c1).apply();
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
            t5c t5cVar = photoViewer.n1;
            if (t5cVar == null) {
                qk8 qk8Var = photoViewer.f0;
                t5cVar = new t5c(activity);
                t5cVar.d = new hub(t5cVar, (byte) 11);
                t5cVar.setBackgroundDrawable(jwb.b0(am.M(3.0f), -871296751));
                t5cVar.setTextColor(-1);
                t5cVar.setTextSize(1, 14.0f);
                t5cVar.setPadding(am.M(8.0f), am.M(7.0f), am.M(8.0f), am.M(7.0f));
                t5cVar.setGravity(16);
                qk8Var.addView(t5cVar, b1f.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                t5cVar.setVisibility(8);
                photoViewer.n1 = t5cVar;
            }
            t5cVar.setText(jh6.M0(2131743157, "VideoQualityIsTooLow"));
            t5c t5cVar2 = photoViewer.n1;
            qmc qmcVar = photoViewer.k1;
            hub hubVar = t5cVar2.d;
            if (qmcVar != null) {
                t5cVar2.a = qmcVar;
                t5cVar2.a();
                t5cVar2.c = true;
                am.r(hubVar);
                am.g3(hubVar, 2000L);
                ViewPropertyAnimator viewPropertyAnimator = t5cVar2.b;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.setListener(null);
                    t5cVar2.b.cancel();
                    t5cVar2.b = null;
                }
                if (t5cVar2.getVisibility() != 0) {
                    t5cVar2.setAlpha(0.0f);
                    t5cVar2.setVisibility(0);
                    ViewPropertyAnimator listener = t5cVar2.animate().setDuration(300L).alpha(1.0f).setListener(null);
                    t5cVar2.b = listener;
                    listener.start();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v19, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r3v26, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r4v15, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r5v63 */
    /* JADX WARN: Type inference failed for: r5v64, types: [int] */
    /* JADX WARN: Type inference failed for: r5v67 */
    /* JADX WARN: Type inference failed for: r6v34, types: [java.util.ArrayList] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        char c;
        String a0;
        int i;
        TLRPC.TL_auth_sentCode tL_auth_sentCode;
        int i2;
        int i3;
        Integer num;
        vd8 vd8Var;
        long j;
        byte b = 14;
        byte b2 = 2;
        boolean z = false;
        switch (this.a) {
            case 0:
                kx5 kx5Var = (kx5) this.b;
                ca9 ca9Var = (ca9) this.c;
                if (!am3.F4) {
                    am3.F4 = true;
                    boolean o = jwb.I.o();
                    boolean z2 = !o;
                    iwb P0 = !o ? jwb.P0("Night") : jwb.P0("Blue");
                    jwb.o = 0;
                    jwb.w1();
                    jwb.A();
                    z99 z99Var = kx5Var.w;
                    z99Var.L(!o ? z99Var.e[0] - 1 : 0);
                    ca9Var.d();
                    int[] iArr = {(ca9Var.getMeasuredWidth() / 2) + r8, (ca9Var.getMeasuredHeight() / 2) + r8};
                    ca9Var.getLocationInWindow(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    ru7.e().k(ru7.y4, P0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z2), ca9Var);
                    ca9Var.setContentDescription(jh6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
            case 1:
                uz5 uz5Var = (uz5) this.b;
                ((ej3) this.c).run();
                if (uz5Var.Q) {
                    uz5Var.v();
                    break;
                }
                break;
            case 2:
                uz5 uz5Var2 = (uz5) this.b;
                jv6 jv6Var = (jv6) this.c;
                uz5Var2.v();
                jv6Var.run();
                break;
            case 3:
                p16 p16Var = (p16) this.b;
                n16 n16Var = (n16) this.c;
                TLRPC.InputPeer j1 = li7.s1(p16Var.a).j1(ca7.C1(p16Var.s1));
                if (p16Var.r1 != 2) {
                    p16Var.u1 = j1;
                } else if (p16Var.s1 != p16Var.t1) {
                    n16Var.a(j1, p16Var.o1.size() > 1, false, false);
                }
                p16Var.dismiss();
                break;
            case 4:
                c36 c36Var = (c36) this.b;
                e eVar = (e) this.c;
                c36Var.R.dismiss();
                if (c36Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i6 = c36Var.d0;
                    if (i6 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i6 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    am3 am3Var = new am3(bundle);
                    am3Var.E2 = new e64(c36Var, am3Var, (byte) 9);
                    eVar.presentFragment(am3Var);
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, c36Var.d0);
                    m71 m71Var = new m71(bundle2);
                    m71Var.d = c36Var.g0;
                    m71Var.a0();
                    eVar.presentFragment(m71Var);
                    break;
                }
            case 5:
                gh6[] gh6VarArr = (gh6[]) this.b;
                r46[] r46VarArr = (r46[]) this.c;
                String str = LaunchActivity.D1;
                Integer num2 = (Integer) view.getTag();
                gh6VarArr[0] = ((r46) view).getCurrentLocale();
                int i7 = 0;
                while (i7 < 2) {
                    r46VarArr[i7].a.a(i7 == num2.intValue(), true);
                    i7++;
                }
                break;
            case 6:
                da6 da6Var = (da6) this.b;
                Context context = (Context) this.c;
                e eVar2 = da6Var.B2;
                int i8 = da6Var.Y1;
                if (i8 != 11 && i8 != 34) {
                    byte b3 = 20;
                    if (i8 != 19 && i8 != 32 && !da6Var.e1()) {
                        if (i8 != 18 && i8 != 20 && i8 != 24 && i8 != 25 && i8 != 26 && i8 != 29 && i8 != 22 && i8 != 23 && i8 != 21 && i8 != 27 && i8 != 28 && i8 != 30 && i8 != 35) {
                            if (!djc.h(da6Var.a).p() && !li7.s1(da6Var.a).N3() && !da6Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, da6.g1(i8)));
                                    da6Var.dismiss();
                                    break;
                                }
                            } else {
                                da6Var.dismiss();
                                break;
                            }
                        } else {
                            am.g(da6Var.W0());
                            da6Var.dismiss();
                            break;
                        }
                    } else {
                        fi1 fi1Var = da6Var.T1;
                        if (fi1Var.b) {
                            if (!djc.h(da6Var.a).p() || !xo0.k()) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, da6Var.H0, context);
                                alertDialog$Builder.a.S = jh6.M0(2131746692, null);
                                alertDialog$Builder.a.U = am.V2(jh6.M0(da6Var.d1() ? 2131746690 : 2131746691, null));
                                alertDialog$Builder.j(jh6.M0(2131752111, null), new o96(da6Var, (byte) 0));
                                alertDialog$Builder.g(jh6.M0(2131752564, null), new pb5(b3));
                                alertDialog$Builder.o();
                                break;
                            } else {
                                ho0.i(da6Var.R1, da6Var);
                                break;
                            }
                        } else if (fi1Var.a) {
                            if (fi1Var.c == 0) {
                                if (!fi1Var.e || !xo0.k()) {
                                    da6Var.U0();
                                    break;
                                } else {
                                    da6Var.W1 = true;
                                    da6Var.o2.e0 = false;
                                    e eVar3 = da6Var.n1;
                                    fi1 fi1Var2 = da6Var.T1;
                                    fd9 fd9Var = new fd9(eVar3, fi1Var2.h, fi1Var2.k);
                                    fd9Var.show();
                                    fd9Var.G0 = new o1(da6Var, (byte) 25);
                                    break;
                                }
                            } else {
                                ?? frameLayout = new FrameLayout(da6Var.getContext());
                                lf0 lf0Var = new lf0(da6Var.getContext());
                                lf0Var.setRoundRadius(am.M(30.0f));
                                frameLayout.addView(lf0Var, b1f.c(60.0f, 60));
                                frameLayout.setClipChildren(false);
                                Paint paint = new Paint(1);
                                paint.setColor(jwb.x0(null, jwb.h5, false));
                                frameLayout.addView(new s96(da6Var.getContext(), paint, da6Var.getContext().getDrawable(R.drawable.filled_limit_boost)), b1f.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                                ImageView imageView = new ImageView(da6Var.getContext());
                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                hxb.s(imageView, jwb.m6, null, PorterDuff.Mode.SRC_ATOP);
                                frameLayout.addView(imageView, b1f.e(24, 24, 17));
                                lf0 lf0Var2 = new lf0(da6Var.getContext());
                                lf0Var2.setRoundRadius(am.M(30.0f));
                                frameLayout.addView(lf0Var2, b1f.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                                ?? frameLayout2 = new FrameLayout(da6Var.getContext());
                                frameLayout2.addView(frameLayout, b1f.e(-2, 60, 1));
                                frameLayout2.setClipChildren(false);
                                TextView textView = new TextView(context);
                                textView.setLetterSpacing(0.025f);
                                hxb.X(textView, jwb.j5, null);
                                textView.setTextSize(1, 16.0f);
                                frameLayout2.addView(textView, b1f.t(-1, -2, 0, 24, 80, 24, 0));
                                zc0 zc0Var = new zc0((ewb) null);
                                TLRPC.Chat M0 = li7.s1(da6Var.a).M0(Long.valueOf(-da6Var.T1.c));
                                zc0Var.p(M0);
                                lf0Var.g(M0, zc0Var);
                                zc0 zc0Var2 = new zc0((ewb) null);
                                TLRPC.Chat M02 = li7.s1(da6Var.a).M0(Long.valueOf(-da6Var.R1));
                                zc0Var2.p(M02);
                                lf0Var2.g(M02, zc0Var2);
                                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                                alertDialog$Builder2.n(frameLayout2);
                                gp9.r("ReplaceBoostChannelDescription", null, 2131745926, new Object[]{M0.title, M02.title}, textView);
                                alertDialog$Builder2.j(jh6.M0(2131745928, null), new o96(da6Var, true ? 1 : 0));
                                alertDialog$Builder2.g(jh6.M0(2131752564, null), new pb5((byte) 21));
                                alertDialog$Builder2.o();
                                break;
                            }
                        } else {
                            int i9 = fi1Var.f;
                            if (i9 != 0) {
                                ho0.g(i9);
                                break;
                            }
                        }
                    }
                }
                break;
            case 7:
                ck.x((Context) this.c, jh6.M0(2131750836, null), jh6.M0(2131745160, null), -1L, new eb6((ob6) this.b, (byte) 0));
                break;
            case 8:
                ob6 ob6Var = (ob6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (ob6Var.e == null) {
                    lb6 lb6Var = ob6Var.f;
                    if (lb6Var.e.h) {
                        int i10 = -ob6Var.N;
                        ob6Var.N = i10;
                        am.D3(i10, lb6Var, null);
                        break;
                    } else {
                        ftb ftbVar = (ftb) view;
                        Switch r4 = ftbVar.e;
                        ftbVar.setChecked(!r4.h);
                        ob6Var.r.setVisibility(r4.h ? 0 : 8);
                        am.r(runnableArr[0]);
                        boolean z3 = r4.h;
                        lb6 lb6Var2 = ob6Var.f;
                        if (z3) {
                            lb6Var2.setChecked(false);
                            ob6Var.f.setCheckBoxIcon(R.drawable.permission_locked);
                            ob6Var.h.setText(jh6.M0(2131754186, null));
                            hb6 hb6Var = new hb6(ob6Var, true ? 1 : 0);
                            runnableArr[0] = hb6Var;
                            am.g3(hb6Var, 60L);
                            break;
                        } else {
                            lb6Var2.setCheckBoxIcon(0);
                            ob6Var.h.setText(jh6.M0(2131754187, null));
                            hb6 hb6Var2 = new hb6(ob6Var, b2);
                            runnableArr[0] = hb6Var2;
                            am.f3(hb6Var2);
                            break;
                        }
                    }
                }
                break;
            case 9:
                pi6 pi6Var = (pi6) this.b;
                pi6Var.C0((ki6) this.c);
                ji6 ji6Var = pi6Var.P0;
                if (ji6Var != null) {
                    ji6Var.dismiss();
                    break;
                }
                break;
            case 10:
                zk6 zk6Var = (zk6) this.b;
                Context context2 = (Context) this.c;
                String string = zk6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    bvb bvbVar = new bvb();
                    bvbVar.a |= 256;
                    bvbVar.b = indexOf;
                    int i11 = lastIndexOf + 1;
                    bvbVar.c = i11;
                    spannableStringBuilder.setSpan(new cvb(bvbVar, 0), indexOf, i11, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = jh6.M0(2131748455, null);
                SpannableStringBuilder V2 = am.V2(jh6.M0(2131748459, null));
                int i12 = zk6Var.H;
                int i13 = i12 / 86400;
                int i14 = i12 % 86400;
                int i15 = i14 / 3600;
                int i16 = (i14 % 3600) / 60;
                if (i13 == 0 && i15 == 0) {
                    i16 = Math.max(1, i16);
                }
                if (i13 == 0 || i15 == 0) {
                    c = 0;
                    a0 = (i15 == 0 || i16 == 0) ? i13 != 0 ? jh6.a0(null, null, 2131748461, jh6.G(i13, "Days", new Object[0])) : i15 != 0 ? jh6.a0(null, null, 2131748461, jh6.G(i13, "Hours", new Object[0])) : jh6.a0(null, null, 2131748461, jh6.G(i16, "Minutes", new Object[0])) : jh6.a0(null, null, 2131748462, jh6.G(i15, "Hours", new Object[0]), jh6.G(i16, "Minutes", new Object[0]));
                } else {
                    c = 0;
                    a0 = jh6.a0(null, null, 2131748462, jh6.G(i13, "Days", new Object[0]), jh6.G(i15, "Hours", new Object[0]));
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.U = am.n0(V2, charSequenceArr);
                alertDialog$Builder3.j(jh6.M0(2131748463, null), new c35((Object) zk6Var, (byte) 27));
                alertDialog$Builder3.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder3.o();
                break;
            case 11:
                hl6 hl6Var = (hl6) this.b;
                Context context3 = (Context) this.c;
                nn6 nn6Var = hl6Var.E;
                if (nn6Var.W.getTag() == null) {
                    if (hl6Var.n.has_recovery) {
                        nn6Var.C1(0, true);
                        TLRPC.TL_auth_requestPasswordRecovery tL_auth_requestPasswordRecovery = new TLRPC.TL_auth_requestPasswordRecovery();
                        i = ((e) nn6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_requestPasswordRecovery, new fl6(hl6Var, true ? 1 : 0), 10);
                        break;
                    } else {
                        am.w1(hl6Var.a);
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                        alertDialog$Builder4.a.S = jh6.M0(2131745726, null);
                        alertDialog$Builder4.a.U = jh6.M0(2131745728, null);
                        alertDialog$Builder4.j(jh6.M0(2131752000, null), null);
                        alertDialog$Builder4.g(jh6.M0(2131745772, null), new c35((Object) hl6Var, (byte) 28));
                        alertDialog$Builder4.o();
                        break;
                    }
                }
                break;
            case 12:
                qm6 qm6Var = (qm6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = qm6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = qm6Var.s0) != null) {
                    qm6Var.v0.r1(bundle3, tL_auth_sentCode, true);
                    break;
                } else if (!qm6Var.g0) {
                    om6 om6Var = qm6Var.w;
                    if ((om6Var == null || om6Var.getVisibility() == 8) && !qm6Var.l0) {
                        if (qm6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = qm6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = qm6Var.c;
                            tL_auth_reportMissingCode.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tL_auth_reportMissingCode.mnc = networkOperator.substring(3);
                                }
                            } catch (Exception e) {
                                lf4.g(e, true);
                            }
                            qm6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = jh6.M0(2131745726, null);
                            alertDialog$Builder5.a.U = am.V2(jh6.a0(null, null, 2131751404, qm6Var.b));
                            alertDialog$Builder5.h(jh6.M0(2131751405, null), new e64(qm6Var, context4, (byte) 26));
                            alertDialog$Builder5.j(jh6.M0(2131752000, null), null);
                            alertDialog$Builder5.g(jh6.M0(2131751407, null), new fm6(qm6Var, true ? 1 : 0));
                            alertDialog$Builder5.o();
                            break;
                        } else if (qm6Var.v0.W.getTag() == null) {
                            qm6Var.v();
                            break;
                        }
                    }
                }
                break;
            case 13:
                mn6 mn6Var = (mn6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = mn6Var.R;
                if (toast != null) {
                    toast.cancel();
                    mn6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i17 = mn6Var.P;
                if (i17 <= 0 || currentTimeMillis - mn6Var.Q <= 1500) {
                    i2 = 0;
                    i3 = i17;
                } else {
                    i2 = 0;
                    mn6Var.P = 0;
                    i3 = 0;
                }
                int i18 = i3 + 1;
                mn6Var.P = i18;
                mn6Var.Q = currentTimeMillis;
                if (i18 >= 5) {
                    mn6Var.P = i2;
                    mn6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(mn6Var.getContext());
                    alertDialog$Builder6.a.S = jh6.M0(2131745136, null);
                    alertDialog$Builder6.e(new String[]{jh6.M0(o21.a ? 2131751598 : 2131751590, null), jh6.M0(2131751572, null)}, new y30(mn6Var, b2));
                    alertDialog$Builder6.o();
                    break;
                } else if (i18 > 1) {
                    Toast makeText = Toast.makeText(context5, jh6.G(5 - i18, "DebugMenuLoginToast", new Object[0]), 0);
                    mn6Var.R = makeText;
                    makeText.show();
                    break;
                }
                break;
            case 14:
                lc7 lc7Var = (lc7) this.b;
                ca7 ca7Var = (ca7) this.c;
                nc7 nc7Var = lc7Var.d;
                if (!nc7Var.e0(ca7Var)) {
                    nc7Var.getOrCreateStoryViewer().J(nc7Var.getParentActivity(), ca7Var.l, ueb.a(nc7Var.f));
                    break;
                }
                break;
            case 15:
                ms7 ms7Var = (ms7) this.b;
                Runnable runnable = (Runnable) this.c;
                ms7Var.finishPreviewFragment();
                runnable.run();
                break;
            case 16:
                sz7 sz7Var = (sz7) this.b;
                r01 r01Var = (r01) this.c;
                if (!sz7Var.c2) {
                    r01Var.run();
                    break;
                }
                break;
            case 17:
                w08 w08Var = (w08) this.b;
                xkc xkcVar = (xkc) this.c;
                l61 l61Var = w08Var.m1;
                if (l61Var.e0 && !l61Var.R) {
                    am.w1(w08Var.j1);
                    xkcVar.a(Long.valueOf(w08Var.o1));
                    break;
                }
                break;
            case 18:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                passcodeActivity.h.setInputType((atomicBoolean.get() ? ru7.Z1 : 128) | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                hxb.s(passcodeActivity.s, atomicBoolean.get() ? jwb.l6 : jwb.H6, null, PorterDuff.Mode.SRC_ATOP);
                break;
            case 19:
                ((p) this.b).p0(view, (String) this.c);
                break;
            case 20:
                zd8 zd8Var = (zd8) this.b;
                vy0 vy0Var = (vy0) this.c;
                ((lkb) zd8Var.q1).h(new os8(zd8Var.j0.f, 14, false));
                vy0Var.dismiss();
                break;
            case 21:
                zd8 zd8Var2 = (zd8) this.b;
                kfb kfbVar = (kfb) this.c;
                ukb ukbVar = zd8Var2.j0;
                if (kfbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    long longValue = kfbVar.b.longValue();
                    Long l = kfbVar.b;
                    if (longValue >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (!kfbVar.e || (num = kfbVar.d) == null) {
                        ukbVar.L(new ProfileActivity(bundle4, null));
                        break;
                    } else {
                        bundle4.putInt("message_id", num.intValue());
                        ukbVar.L(new hw1(bundle4));
                        break;
                    }
                } else {
                    e41 Q = new m41(zd8Var2.C0, zd8Var2.b0).Q(R.raw.error, 36, jh6.M0(2131744237, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 22:
                ud8 ud8Var = (ud8) this.b;
                cgb cgbVar = (cgb) this.c;
                zd8 zd8Var3 = ud8Var.x;
                w04 alert = cgbVar.getAlert();
                if (alert != null && (vd8Var = zd8Var3.q1) != null) {
                    ((lkb) vd8Var).h(alert);
                    zd8Var3.T0.a();
                    break;
                }
                break;
            case 23:
                cf8 cf8Var = (cf8) this.b;
                ewb ewbVar = (ewb) this.c;
                ArrayList arrayList = cf8Var.B1;
                ArrayList arrayList2 = cf8Var.C1;
                e eVar4 = cf8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = cf8Var.D1;
                if (cf8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(cf8Var.getContext());
                    alertDialog$Builder7.a.S = jh6.M0(2131754437, null);
                    alertDialog$Builder7.g(jh6.M0(2131752564, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{jh6.M0(2131751676, null), jh6.M0(2131754368, null)}, new ye8(cf8Var));
                    alertDialog$Builder7.o();
                    break;
                } else {
                    StringBuilder sb = !tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", px2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                    int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                    if (lastIndexOf2 >= 0) {
                        tL_userContact_old2.phone = null;
                        int size = arrayList2.size() - 1;
                        while (size >= 0) {
                            zl zlVar = (zl) arrayList2.get(size);
                            boolean z4 = zlVar.d;
                            ?? r6 = zlVar.a;
                            if (z4) {
                                if (tL_userContact_old2.phone == null) {
                                    tL_userContact_old2.phone = zlVar.c(z);
                                }
                                for (?? r5 = z; r5 < r6.size(); r5++) {
                                    sb.insert(lastIndexOf2, ((String) r6.get(r5)) + "\n");
                                }
                            }
                            size--;
                            z = false;
                        }
                        j = 0;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            zl zlVar2 = (zl) arrayList.get(size2);
                            boolean z5 = zlVar2.d;
                            ArrayList arrayList3 = zlVar2.a;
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
                    boolean z6 = eVar4 instanceof hw1;
                    if (z6) {
                        hw1 hw1Var = (hw1) eVar4;
                        if (hw1Var.X7()) {
                            ck.I(cf8Var.getContext(), hw1Var.a(), new se8(cf8Var), ewbVar);
                            break;
                        }
                    }
                    ck.X(cf8Var.a, z6 ? ((hw1) eVar4).a() : j, 1, new vn7(cf8Var, (byte) 13));
                    break;
                }
            case 24:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                uz5 uz5Var3 = (uz5) this.c;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (photoViewer.S4 != null) {
                    uz5Var3.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof hw1) {
                        ((hw1) eVar5).Z9(photoViewer.S4, false, true);
                    }
                    v11.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, li7.s1(photoViewer.U).n4.K2.f, false, false);
                    break;
                }
                break;
            case 25:
                a(view);
                break;
            case 26:
                v82.u0((hw1) this.c, 41026, new vn7((oo8) this.b, b), null);
                break;
            case 27:
                ((uz5) this.b).N((uz5) this.c);
                break;
            case 28:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                AlertDialog$Builder alertDialog$Builder8 = (AlertDialog$Builder) this.c;
                privacySettingsActivity.getClass();
                alertDialog$Builder8.a.J0.run();
                Integer num3 = (Integer) view.getTag();
                int i19 = num3.intValue() == 0 ? 30 : num3.intValue() == 1 ? 90 : num3.intValue() == 2 ? ru7.L2 : num3.intValue() == 3 ? 365 : num3.intValue() == 4 ? 548 : num3.intValue() == 5 ? 730 : 0;
                ce ceVar = new ce(3, null, privacySettingsActivity.getParentActivity());
                ceVar.j0 = false;
                ceVar.show();
                TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
                TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
                setaccountttl.ttl = tL_accountDaysTTL;
                tL_accountDaysTTL.days = i19;
                privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new fv8(privacySettingsActivity, ceVar, setaccountttl, true ? 1 : 0));
                break;
            default:
                sv8 sv8Var = (sv8) this.b;
                z99 z99Var2 = (z99) this.c;
                boolean z7 = sv8Var.w;
                sv8Var.w = !z7;
                if (z7) {
                    z99Var2.I(69);
                    z99Var2.L(99);
                } else {
                    z99Var2.I(36);
                    z99Var2.L(69);
                }
                z99Var2.start();
                break;
        }
    }
}
