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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h46 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h46(Object obj, Object obj2, byte b) {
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
            if (obj instanceof f17) {
                f17 f17Var = (f17) obj;
                if (!f17Var.b || f17Var.d()) {
                    f17Var.z = Boolean.valueOf(!f17Var.c());
                    photoViewer.n1.setPhotoState(f17Var.c());
                    boolean c = f17Var.c();
                    ls5 ls5Var = photoViewer.o1;
                    if (ls5Var != null) {
                        ls5Var.f(true);
                        photoViewer.o1 = null;
                    }
                    if (photoViewer.I != null) {
                        photoViewer.o1 = new ls5(photoViewer.I, 3);
                        SpannableStringBuilder append = new SpannableStringBuilder("x ").append((CharSequence) oo6.M0(c ? 2131746825 : 2131746824, null));
                        append.setSpan(new gr2(c ? R.drawable.menu_quality_hd_filled : R.drawable.menu_quality_sd_filled, 0), 0, 1, 33);
                        photoViewer.o1.v(append);
                        photoViewer.i0.addView(photoViewer.o1, hyg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                        photoViewer.o1.setTranslationY(photoViewer.T0.getTranslationY());
                        photoViewer.o1.q(0.0f, (photoViewer.n1.getWidth() / 2.0f) + photoViewer.n1.getX() + photoViewer.L0.getX());
                        ls5 ls5Var2 = photoViewer.o1;
                        ls5Var2.u0 = new oi(ls5Var2, (byte) 6);
                        ls5Var2.d = 3500L;
                        ls5Var2.y();
                    }
                    pwa.d1 = f17Var.c();
                    a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", pwa.d1).apply();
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
            b0e b0eVar = photoViewer.q1;
            if (b0eVar == null) {
                us8 us8Var = photoViewer.i0;
                b0eVar = new b0e(activity);
                b0eVar.d = new ptb(b0eVar, (byte) 23);
                b0eVar.setBackgroundDrawable(fqd.Z(an.M(3.0f), -871296751));
                b0eVar.setTextColor(-1);
                b0eVar.setTextSize(1, 14.0f);
                b0eVar.setPadding(an.M(8.0f), an.M(7.0f), an.M(8.0f), an.M(7.0f));
                b0eVar.setGravity(16);
                us8Var.addView(b0eVar, hyg.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                b0eVar.setVisibility(8);
                photoViewer.q1 = b0eVar;
            }
            b0eVar.setText(oo6.M0(2131743032, "VideoQualityIsTooLow"));
            b0e b0eVar2 = photoViewer.q1;
            xhe xheVar = photoViewer.n1;
            ptb ptbVar = b0eVar2.d;
            if (xheVar != null) {
                b0eVar2.a = xheVar;
                b0eVar2.a();
                b0eVar2.c = true;
                an.r(ptbVar);
                an.i3(ptbVar, 2000L);
                ViewPropertyAnimator viewPropertyAnimator = b0eVar2.b;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.setListener(null);
                    b0eVar2.b.cancel();
                    b0eVar2.b = null;
                }
                if (b0eVar2.getVisibility() != 0) {
                    b0eVar2.setAlpha(0.0f);
                    b0eVar2.setVisibility(0);
                    ViewPropertyAnimator listener = b0eVar2.animate().setDuration(300L).alpha(1.0f).setListener(null);
                    b0eVar2.b = listener;
                    listener.start();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [int] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v19, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r3v22, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r4v17, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b;
        String a0;
        int i;
        TLRPC.TL_auth_sentCode tL_auth_sentCode;
        int i2;
        int i3;
        Integer num;
        bm8 bm8Var;
        long j;
        byte b2 = 10;
        byte b3 = 2;
        boolean z = false;
        switch (this.a) {
            case 0:
                m46 m46Var = (m46) this.b;
                ti9 ti9Var = (ti9) this.c;
                if (!yp3.I4) {
                    yp3.I4 = true;
                    boolean o = fqd.I.o();
                    boolean z2 = !o;
                    eqd Q0 = !o ? fqd.Q0("Night") : fqd.Q0("Blue");
                    fqd.o = 0;
                    fqd.v1();
                    fqd.x();
                    qi9 qi9Var = m46Var.w;
                    qi9Var.L(!o ? qi9Var.e[0] - 1 : 0);
                    ti9Var.d();
                    int[] iArr = {(ti9Var.getMeasuredWidth() / 2) + r10, (ti9Var.getMeasuredHeight() / 2) + r10};
                    ti9Var.getLocationInWindow(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    q28.e().k(q28.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z2), ti9Var);
                    ti9Var.setContentDescription(oo6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
            case 1:
                w66 w66Var = (w66) this.b;
                ((cn3) this.c).run();
                if (w66Var.Q) {
                    w66Var.v();
                    break;
                }
                break;
            case 2:
                w66 w66Var2 = (w66) this.b;
                xo6 xo6Var = (xo6) this.c;
                w66Var2.v();
                xo6Var.run();
                break;
            case 3:
                t86 t86Var = (t86) this.b;
                r86 r86Var = (r86) this.c;
                TLRPC.InputPeer n1 = wp7.w1(t86Var.a).n1(hh7.F1(t86Var.v1));
                if (t86Var.u1 != 2) {
                    t86Var.x1 = n1;
                } else if (t86Var.v1 != t86Var.w1) {
                    r86Var.a(n1, t86Var.r1.size() > 1, false, false);
                }
                t86Var.dismiss();
                break;
            case 4:
                fa6 fa6Var = (fa6) this.b;
                e eVar = (e) this.c;
                fa6Var.U.dismiss();
                if (fa6Var.j0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i6 = fa6Var.g0;
                    if (i6 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i6 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    yp3 yp3Var = new yp3(bundle);
                    yp3Var.H2 = new i04(fa6Var, yp3Var, (byte) 13);
                    eVar.presentFragment(yp3Var);
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, fa6Var.g0);
                    z81 z81Var = new z81(bundle2);
                    z81Var.d = fa6Var.j0;
                    z81Var.h0();
                    eVar.presentFragment(z81Var);
                    break;
                }
            case 5:
                lo6[] lo6VarArr = (lo6[]) this.b;
                vb6[] vb6VarArr = (vb6[]) this.c;
                String str = LaunchActivity.I1;
                Integer num2 = (Integer) view.getTag();
                lo6VarArr[0] = ((vb6) view).getCurrentLocale();
                int i7 = 0;
                while (i7 < 2) {
                    vb6VarArr[i7].a.a(i7 == num2.intValue(), true);
                    i7++;
                }
                break;
            case 6:
                ih6 ih6Var = (ih6) this.b;
                Context context = (Context) this.c;
                e eVar2 = ih6Var.E2;
                int i8 = ih6Var.b2;
                if (i8 != 11 && i8 != 34) {
                    byte b4 = 26;
                    byte b5 = 25;
                    if (i8 != 19 && i8 != 32 && !ih6Var.f1()) {
                        if (i8 != 18 && i8 != 20 && i8 != 24 && i8 != 25 && i8 != 26 && i8 != 29 && i8 != 22 && i8 != 23 && i8 != 21 && i8 != 27 && i8 != 28 && i8 != 30 && i8 != 35) {
                            if (!aee.h(ih6Var.a).p() && !wp7.w1(ih6Var.a).T3() && !ih6Var.H2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, ih6.h1(i8)));
                                    ih6Var.dismiss();
                                    break;
                                }
                            } else {
                                ih6Var.dismiss();
                                break;
                            }
                        } else {
                            an.g(ih6Var.X0());
                            ih6Var.dismiss();
                            break;
                        }
                    } else {
                        tj1 tj1Var = ih6Var.W1;
                        if (tj1Var.b) {
                            if (!aee.h(ih6Var.a).p() || !jq0.k()) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ih6Var.K0, context);
                                alertDialog$Builder.a.V = oo6.M0(2131746598, null);
                                alertDialog$Builder.a.X = an.X2(oo6.M0(ih6Var.e1() ? 2131746596 : 2131746597, null));
                                alertDialog$Builder.j(oo6.M0(2131752075, null), new tg6(ih6Var, (byte) 0));
                                alertDialog$Builder.g(oo6.M0(2131752532, null), new we5(b5));
                                alertDialog$Builder.o();
                                break;
                            } else {
                                tp0.i(ih6Var.U1, ih6Var);
                                break;
                            }
                        } else if (tj1Var.a) {
                            if (tj1Var.c == 0) {
                                if (!tj1Var.e || !jq0.k()) {
                                    ih6Var.V0();
                                    break;
                                } else {
                                    ih6Var.Z1 = true;
                                    ih6Var.r2.h0 = false;
                                    e eVar3 = ih6Var.q1;
                                    tj1 tj1Var2 = ih6Var.W1;
                                    xl9 xl9Var = new xl9(eVar3, tj1Var2.h, tj1Var2.k);
                                    xl9Var.show();
                                    xl9Var.J0 = new n1(ih6Var, b5);
                                    break;
                                }
                            } else {
                                ?? frameLayout = new FrameLayout(ih6Var.getContext());
                                vg0 vg0Var = new vg0(ih6Var.getContext());
                                vg0Var.setRoundRadius(an.M(30.0f));
                                frameLayout.addView(vg0Var, hyg.c(60.0f, 60));
                                frameLayout.setClipChildren(false);
                                Paint paint = new Paint(1);
                                paint.setColor(fqd.v0(null, fqd.b5, false));
                                frameLayout.addView(new xg6(ih6Var.getContext(), paint, ih6Var.getContext().getDrawable(R.drawable.filled_limit_boost)), hyg.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                                ImageView imageView = new ImageView(ih6Var.getContext());
                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                hrd.s(imageView, fqd.g6, null, PorterDuff.Mode.SRC_ATOP);
                                frameLayout.addView(imageView, hyg.e(24, 24, 17));
                                vg0 vg0Var2 = new vg0(ih6Var.getContext());
                                vg0Var2.setRoundRadius(an.M(30.0f));
                                frameLayout.addView(vg0Var2, hyg.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                                ?? frameLayout2 = new FrameLayout(ih6Var.getContext());
                                frameLayout2.addView(frameLayout, hyg.e(-2, 60, 1));
                                frameLayout2.setClipChildren(false);
                                TextView textView = new TextView(context);
                                textView.setLetterSpacing(0.025f);
                                hrd.X(textView, fqd.d5, null);
                                textView.setTextSize(1, 16.0f);
                                frameLayout2.addView(textView, hyg.t(-1, -2, 0, 24, 80, 24, 0));
                                je0 je0Var = new je0((bqd) null);
                                TLRPC.Chat O0 = wp7.w1(ih6Var.a).O0(Long.valueOf(-ih6Var.W1.c));
                                je0Var.p(O0);
                                vg0Var.g(O0, je0Var);
                                je0 je0Var2 = new je0((bqd) null);
                                TLRPC.Chat O02 = wp7.w1(ih6Var.a).O0(Long.valueOf(-ih6Var.U1));
                                je0Var2.p(O02);
                                vg0Var2.g(O02, je0Var2);
                                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                                alertDialog$Builder2.n(frameLayout2);
                                dd9.q("ReplaceBoostChannelDescription", null, 2131745832, new Object[]{O0.title, O02.title}, textView);
                                alertDialog$Builder2.j(oo6.M0(2131745834, null), new tg6(ih6Var, true ? 1 : 0));
                                alertDialog$Builder2.g(oo6.M0(2131752532, null), new we5(b4));
                                alertDialog$Builder2.o();
                                break;
                            }
                        } else {
                            int i9 = tj1Var.f;
                            if (i9 != 0) {
                                tp0.g(i9);
                                break;
                            }
                        }
                    }
                }
                break;
            case 7:
                dl.x((Context) this.c, oo6.M0(2131750800, null), oo6.M0(2131745066, null), -1L, new ki6((ui6) this.b, (byte) 0));
                break;
            case 8:
                ui6 ui6Var = (ui6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (ui6Var.e == null) {
                    ri6 ri6Var = ui6Var.f;
                    if (ri6Var.e.h) {
                        int i10 = -ui6Var.Q;
                        ui6Var.Q = i10;
                        an.F3(i10, ri6Var, null);
                        break;
                    } else {
                        cnd cndVar = (cnd) view;
                        Switch r3 = cndVar.e;
                        cndVar.setChecked(!r3.h);
                        ui6Var.r.setVisibility(r3.h ? 0 : 8);
                        an.r(runnableArr[0]);
                        boolean z3 = r3.h;
                        ri6 ri6Var2 = ui6Var.f;
                        if (z3) {
                            ri6Var2.setChecked(false);
                            ui6Var.f.setCheckBoxIcon(R.drawable.permission_locked);
                            ui6Var.h.setText(oo6.M0(2131754154, null));
                            ni6 ni6Var = new ni6(ui6Var, true ? 1 : 0);
                            runnableArr[0] = ni6Var;
                            an.i3(ni6Var, 60L);
                            break;
                        } else {
                            ri6Var2.setCheckBoxIcon(0);
                            ui6Var.h.setText(oo6.M0(2131754155, null));
                            ni6 ni6Var2 = new ni6(ui6Var, b3);
                            runnableArr[0] = ni6Var2;
                            an.h3(ni6Var2);
                            break;
                        }
                    }
                }
                break;
            case 9:
                vp6 vp6Var = (vp6) this.b;
                vp6Var.J0((qp6) this.c);
                pp6 pp6Var = vp6Var.S0;
                if (pp6Var != null) {
                    pp6Var.dismiss();
                    break;
                }
                break;
            case 10:
                hs6 hs6Var = (hs6) this.b;
                Context context2 = (Context) this.c;
                String string = hs6Var.H.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    xod xodVar = new xod();
                    xodVar.a |= 256;
                    xodVar.b = indexOf;
                    int i11 = lastIndexOf + 1;
                    xodVar.c = i11;
                    spannableStringBuilder.setSpan(new yod(xodVar, 0), indexOf, i11, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.V = oo6.M0(2131748367, null);
                SpannableStringBuilder X2 = an.X2(oo6.M0(2131748371, null));
                int i12 = hs6Var.K;
                int i13 = i12 / 86400;
                int i14 = i12 % 86400;
                int i15 = i14 / 3600;
                int i16 = (i14 % 3600) / 60;
                if (i13 == 0 && i15 == 0) {
                    i16 = Math.max(1, i16);
                }
                if (i13 == 0 || i15 == 0) {
                    b = 0;
                    a0 = (i15 == 0 || i16 == 0) ? i13 != 0 ? oo6.a0(null, null, 2131748373, oo6.G(i13, "Days", new Object[0])) : i15 != 0 ? oo6.a0(null, null, 2131748373, oo6.G(i13, "Hours", new Object[0])) : oo6.a0(null, null, 2131748373, oo6.G(i16, "Minutes", new Object[0])) : oo6.a0(null, null, 2131748374, oo6.G(i15, "Hours", new Object[0]), oo6.G(i16, "Minutes", new Object[0]));
                } else {
                    b = 0;
                    a0 = oo6.a0(null, null, 2131748374, oo6.G(i13, "Days", new Object[0]), oo6.G(i15, "Hours", new Object[0]));
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[b] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.X = an.n0(X2, charSequenceArr);
                alertDialog$Builder3.j(oo6.M0(2131748375, null), new as6(hs6Var, b));
                alertDialog$Builder3.g(oo6.M0(2131752532, null), null);
                alertDialog$Builder3.o();
                break;
            case 11:
                ps6 ps6Var = (ps6) this.b;
                Context context3 = (Context) this.c;
                vu6 vu6Var = ps6Var.H;
                if (vu6Var.Z.getTag() == null) {
                    if (ps6Var.n.has_recovery) {
                        vu6Var.R1(0, true);
                        sqc sqcVar = new sqc(b2);
                        i = ((e) vu6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(sqcVar, new ns6(ps6Var, true ? 1 : 0), 10);
                        break;
                    } else {
                        an.x1(ps6Var.a);
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                        alertDialog$Builder4.a.V = oo6.M0(2131745632, null);
                        alertDialog$Builder4.a.X = oo6.M0(2131745634, null);
                        alertDialog$Builder4.j(oo6.M0(2131751964, null), null);
                        alertDialog$Builder4.g(oo6.M0(2131745678, null), new as6(ps6Var, true ? 1 : 0));
                        alertDialog$Builder4.o();
                        break;
                    }
                }
                break;
            case 12:
                au6 au6Var = (au6) this.b;
                Context context4 = (Context) this.c;
                vu6 vu6Var2 = au6Var.y0;
                if (vu6Var2.J == 4) {
                    if (!au6Var.j0) {
                        x2b.n0(vu6Var2, new wd(b2), true);
                        break;
                    }
                } else {
                    Bundle bundle3 = au6Var.u0;
                    if (bundle3 != null && (tL_auth_sentCode = au6Var.v0) != null) {
                        vu6Var2.F1(bundle3, tL_auth_sentCode, true);
                        break;
                    } else if (!au6Var.j0) {
                        yt6 yt6Var = au6Var.w;
                        if ((yt6Var == null || yt6Var.getVisibility() == 8) && !au6Var.o0) {
                            if (au6Var.m0 == 0) {
                                jvc jvcVar = new jvc();
                                jvcVar.phone_number = au6Var.d;
                                jvcVar.phone_code_hash = au6Var.c;
                                jvcVar.mnc = "";
                                try {
                                    String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                    if (!TextUtils.isEmpty(networkOperator)) {
                                        networkOperator.substring(0, 3);
                                        jvcVar.mnc = networkOperator.substring(3);
                                    }
                                } catch (Exception e) {
                                    lk4.g(e, true);
                                }
                                au6Var.y0.getConnectionsManager().sendRequest(jvcVar, null, 8);
                                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                                alertDialog$Builder5.a.V = oo6.M0(2131745632, null);
                                alertDialog$Builder5.a.X = an.X2(oo6.a0(null, null, 2131751368, au6Var.b));
                                alertDialog$Builder5.h(oo6.M0(2131751369, null), new rt6(au6Var, context4, (byte) 0));
                                alertDialog$Builder5.j(oo6.M0(2131751964, null), null);
                                alertDialog$Builder5.g(oo6.M0(2131751371, null), new nt6(au6Var, true ? 1 : 0));
                                alertDialog$Builder5.o();
                                break;
                            } else if (au6Var.y0.Z.getTag() == null) {
                                au6Var.v();
                                break;
                            }
                        }
                    }
                }
                break;
            case 13:
                uu6 uu6Var = (uu6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = uu6Var.U;
                if (toast != null) {
                    toast.cancel();
                    uu6Var.U = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i17 = uu6Var.S;
                if (i17 <= 0 || currentTimeMillis - uu6Var.T <= 1500) {
                    i2 = 0;
                    i3 = i17;
                } else {
                    i2 = 0;
                    uu6Var.S = 0;
                    i3 = 0;
                }
                int i18 = i3 + 1;
                uu6Var.S = i18;
                uu6Var.T = currentTimeMillis;
                if (i18 >= 5) {
                    uu6Var.S = i2;
                    uu6Var.T = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(uu6Var.getContext());
                    alertDialog$Builder6.a.V = oo6.M0(2131745042, null);
                    alertDialog$Builder6.e(new String[]{oo6.M0(z31.a ? 2131751562 : 2131751554, null), oo6.M0(2131751536, null)}, new h50(uu6Var, b3));
                    alertDialog$Builder6.o();
                    break;
                } else if (i18 > 1) {
                    Toast makeText = Toast.makeText(context5, oo6.G(5 - i18, "DebugMenuLoginToast", new Object[0]), 0);
                    uu6Var.U = makeText;
                    makeText.show();
                    break;
                }
                break;
            case 14:
                qj7 qj7Var = (qj7) this.b;
                hh7 hh7Var = (hh7) this.c;
                sj7 sj7Var = qj7Var.d;
                if (!sj7Var.l0(hh7Var)) {
                    sj7Var.getOrCreateStoryViewer().J(sj7Var.getParentActivity(), hh7Var.l, vob.a(sj7Var.f));
                    break;
                }
                break;
            case 15:
                k08 k08Var = (k08) this.b;
                Runnable runnable = (Runnable) this.c;
                k08Var.finishPreviewFragment();
                runnable.run();
                break;
            case 16:
                v78 v78Var = (v78) this.b;
                a21 a21Var = (a21) this.c;
                if (!v78Var.f2) {
                    a21Var.run();
                    break;
                }
                break;
            case 17:
                c98 c98Var = (c98) this.b;
                ege egeVar = (ege) this.c;
                y71 y71Var = c98Var.p1;
                if (y71Var.h0 && !y71Var.U) {
                    an.x1(c98Var.m1);
                    egeVar.a(Long.valueOf(c98Var.r1));
                    break;
                }
                break;
            case 18:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                passcodeActivity.h.setInputType((atomicBoolean.get() ? q28.Z1 : 128) | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                hrd.s(passcodeActivity.s, atomicBoolean.get() ? fqd.f6 : fqd.B6, null, PorterDuff.Mode.SRC_ATOP);
                break;
            case 19:
                ((p) this.b).w0(view, (String) this.c);
                break;
            case 20:
                fm8 fm8Var = (fm8) this.b;
                d01 d01Var = (d01) this.c;
                ((xub) fm8Var.u1).h(new w09(fm8Var.n0.f, 14, false));
                d01Var.dismiss();
                break;
            case 21:
                fm8 fm8Var2 = (fm8) this.b;
                mpb mpbVar = (mpb) this.c;
                gvb gvbVar = fm8Var2.n0;
                if (mpbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    long longValue = mpbVar.b.longValue();
                    Long l = mpbVar.b;
                    if (longValue >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (!mpbVar.e || (num = mpbVar.d) == null) {
                        gvbVar.L(new ProfileActivity(bundle4, null));
                        break;
                    } else {
                        bundle4.putInt("message_id", num.intValue());
                        gvbVar.L(new qx1(bundle4));
                        break;
                    }
                } else {
                    p51 Q = new w51(fm8Var2.G0, fm8Var2.f0).Q(R.raw.error, 36, oo6.M0(2131744114, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 22:
                am8 am8Var = (am8) this.b;
                nqb nqbVar = (nqb) this.c;
                fm8 fm8Var3 = am8Var.x;
                h54 alert = nqbVar.getAlert();
                if (alert != null && (bm8Var = fm8Var3.u1) != null) {
                    ((xub) bm8Var).h(alert);
                    fm8Var3.X0.a();
                    break;
                }
                break;
            case 23:
                in8 in8Var = (in8) this.b;
                bqd bqdVar = (bqd) this.c;
                ArrayList arrayList = in8Var.E1;
                ArrayList arrayList2 = in8Var.F1;
                e eVar4 = in8Var.r1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = in8Var.G1;
                if (in8Var.C1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(in8Var.getContext());
                    alertDialog$Builder7.a.V = oo6.M0(2131754437, null);
                    alertDialog$Builder7.g(oo6.M0(2131752532, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{oo6.M0(2131751640, null), oo6.M0(2131754368, null)}, new en8(in8Var));
                    alertDialog$Builder7.o();
                    break;
                } else {
                    StringBuilder sb = !tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", a03.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                    int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                    if (lastIndexOf2 >= 0) {
                        tL_userContact_old2.phone = null;
                        int size = arrayList2.size() - 1;
                        while (size >= 0) {
                            zm zmVar = (zm) arrayList2.get(size);
                            boolean z4 = zmVar.d;
                            ?? r15 = zmVar.a;
                            if (z4) {
                                if (tL_userContact_old2.phone == null) {
                                    tL_userContact_old2.phone = zmVar.c(z);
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
                            zm zmVar2 = (zm) arrayList.get(size2);
                            boolean z5 = zmVar2.d;
                            ArrayList arrayList3 = zmVar2.a;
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
                    boolean z6 = eVar4 instanceof qx1;
                    if (z6) {
                        qx1 qx1Var = (qx1) eVar4;
                        if (qx1Var.f8()) {
                            dl.I(in8Var.getContext(), qx1Var.a(), new ym8(in8Var), bqdVar);
                            break;
                        }
                    }
                    dl.X(in8Var.a, z6 ? ((qx1) eVar4).a() : j, 1, new sh7(in8Var, (byte) 15));
                    break;
                }
            case 24:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                w66 w66Var3 = (w66) this.c;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (photoViewer.V4 != null) {
                    w66Var3.v();
                    e eVar5 = photoViewer.o4;
                    if (eVar5 instanceof qx1) {
                        ((qx1) eVar5).ja(photoViewer.V4, false, true);
                    }
                    f31.t(photoViewer.I, Uri.parse(photoViewer.V4.T0), true, false, false, null, null, false, wp7.w1(photoViewer.X).r4.Q2.f, false, false);
                    break;
                }
                break;
            case 25:
                a(view);
                break;
            case 26:
                na2.v0((qx1) this.c, 41026, new sh7((tw8) this.b, (byte) 16), null);
                break;
            case 27:
                ((w66) this.b).N((w66) this.c);
                break;
            case 28:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                AlertDialog$Builder alertDialog$Builder8 = (AlertDialog$Builder) this.c;
                privacySettingsActivity.getClass();
                alertDialog$Builder8.a.M0.run();
                Integer num3 = (Integer) view.getTag();
                int i19 = num3.intValue() == 0 ? 30 : num3.intValue() == 1 ? 90 : num3.intValue() == 2 ? q28.L2 : num3.intValue() == 3 ? 365 : num3.intValue() == 4 ? 548 : num3.intValue() == 5 ? 730 : 0;
                df dfVar = new df(3, null, privacySettingsActivity.getParentActivity());
                dfVar.m0 = false;
                dfVar.show();
                xsc xscVar = new xsc();
                b0c b0cVar = new b0c();
                xscVar.ttl = b0cVar;
                b0cVar.days = i19;
                privacySettingsActivity.getConnectionsManager().sendRequest(xscVar, new l39(privacySettingsActivity, dfVar, xscVar, true ? 1 : 0));
                break;
            default:
                z39 z39Var = (z39) this.b;
                qi9 qi9Var2 = (qi9) this.c;
                boolean z7 = z39Var.w;
                z39Var.w = !z7;
                if (z7) {
                    qi9Var2.I(69);
                    qi9Var2.L(99);
                } else {
                    qi9Var2.I(36);
                    qi9Var2.L(69);
                }
                qi9Var2.start();
                break;
        }
    }
}
