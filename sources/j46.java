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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j46 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j46(Object obj, Object obj2, byte b) {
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
            if (obj instanceof t17) {
                t17 t17Var = (t17) obj;
                if (!t17Var.b || t17Var.d()) {
                    t17Var.z = Boolean.valueOf(!t17Var.c());
                    photoViewer.n1.setPhotoState(t17Var.c());
                    boolean c = t17Var.c();
                    ns5 ns5Var = photoViewer.o1;
                    if (ns5Var != null) {
                        ns5Var.f(true);
                        photoViewer.o1 = null;
                    }
                    if (photoViewer.I != null) {
                        photoViewer.o1 = new ns5(photoViewer.I, 3);
                        SpannableStringBuilder append = new SpannableStringBuilder("x ").append((CharSequence) qo6.M0(c ? 2131746825 : 2131746824, null));
                        append.setSpan(new hr2(c ? R.drawable.menu_quality_hd_filled : R.drawable.menu_quality_sd_filled, 0), 0, 1, 33);
                        photoViewer.o1.v(append);
                        photoViewer.i0.addView(photoViewer.o1, tzg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                        photoViewer.o1.setTranslationY(photoViewer.T0.getTranslationY());
                        photoViewer.o1.q(0.0f, (photoViewer.n1.getWidth() / 2.0f) + photoViewer.n1.getX() + photoViewer.L0.getX());
                        ns5 ns5Var2 = photoViewer.o1;
                        ns5Var2.u0 = new oi(ns5Var2, (byte) 6);
                        ns5Var2.d = 3500L;
                        ns5Var2.y();
                    }
                    pxa.d1 = t17Var.c();
                    a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", pxa.d1).apply();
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
            n1e n1eVar = photoViewer.q1;
            if (n1eVar == null) {
                ut8 ut8Var = photoViewer.i0;
                n1eVar = new n1e(activity);
                n1eVar.d = new oub(n1eVar, (byte) 23);
                n1eVar.setBackgroundDrawable(ord.Z(an.M(3.0f), -871296751));
                n1eVar.setTextColor(-1);
                n1eVar.setTextSize(1, 14.0f);
                n1eVar.setPadding(an.M(8.0f), an.M(7.0f), an.M(8.0f), an.M(7.0f));
                n1eVar.setGravity(16);
                ut8Var.addView(n1eVar, tzg.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                n1eVar.setVisibility(8);
                photoViewer.q1 = n1eVar;
            }
            n1eVar.setText(qo6.M0(2131743032, "VideoQualityIsTooLow"));
            n1e n1eVar2 = photoViewer.q1;
            mje mjeVar = photoViewer.n1;
            oub oubVar = n1eVar2.d;
            if (mjeVar != null) {
                n1eVar2.a = mjeVar;
                n1eVar2.a();
                n1eVar2.c = true;
                an.r(oubVar);
                an.i3(oubVar, 2000L);
                ViewPropertyAnimator viewPropertyAnimator = n1eVar2.b;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.setListener(null);
                    n1eVar2.b.cancel();
                    n1eVar2.b = null;
                }
                if (n1eVar2.getVisibility() != 0) {
                    n1eVar2.setAlpha(0.0f);
                    n1eVar2.setVisibility(0);
                    ViewPropertyAnimator listener = n1eVar2.animate().setDuration(300L).alpha(1.0f).setListener(null);
                    n1eVar2.b = listener;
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
    /* JADX WARN: Type inference failed for: r4v18, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b;
        String a0;
        int i;
        TLRPC.TL_auth_sentCode tL_auth_sentCode;
        int i2;
        int i3;
        Integer num;
        bn8 bn8Var;
        long j;
        byte b2 = 10;
        byte b3 = 4;
        byte b4 = 2;
        boolean z = false;
        switch (this.a) {
            case 0:
                o46 o46Var = (o46) this.b;
                tj9 tj9Var = (tj9) this.c;
                if (!zp3.I4) {
                    zp3.I4 = true;
                    boolean o = ord.I.o();
                    boolean z2 = !o;
                    nrd Q0 = !o ? ord.Q0("Night") : ord.Q0("Blue");
                    ord.o = 0;
                    ord.v1();
                    ord.x();
                    qj9 qj9Var = o46Var.w;
                    qj9Var.L(!o ? qj9Var.e[0] - 1 : 0);
                    tj9Var.d();
                    int[] iArr = {(tj9Var.getMeasuredWidth() / 2) + r10, (tj9Var.getMeasuredHeight() / 2) + r10};
                    tj9Var.getLocationInWindow(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    e38.e().k(e38.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z2), tj9Var);
                    tj9Var.setContentDescription(qo6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
            case 1:
                y66 y66Var = (y66) this.b;
                ((dn3) this.c).run();
                if (y66Var.Q) {
                    y66Var.v();
                    break;
                }
                break;
            case 2:
                y66 y66Var2 = (y66) this.b;
                zo6 zo6Var = (zo6) this.c;
                y66Var2.v();
                zo6Var.run();
                break;
            case 3:
                v86 v86Var = (v86) this.b;
                t86 t86Var = (t86) this.c;
                TLRPC.InputPeer n1 = kq7.w1(v86Var.a).n1(vh7.F1(v86Var.v1));
                if (v86Var.u1 != 2) {
                    v86Var.x1 = n1;
                } else if (v86Var.v1 != v86Var.w1) {
                    t86Var.a(n1, v86Var.r1.size() > 1, false, false);
                }
                v86Var.dismiss();
                break;
            case 4:
                ha6 ha6Var = (ha6) this.b;
                e eVar = (e) this.c;
                ha6Var.U.dismiss();
                if (ha6Var.j0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i6 = ha6Var.g0;
                    if (i6 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i6 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    zp3 zp3Var = new zp3(bundle);
                    zp3Var.H2 = new j04(ha6Var, zp3Var, (byte) 13);
                    eVar.presentFragment(zp3Var);
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, ha6Var.g0);
                    a91 a91Var = new a91(bundle2);
                    a91Var.d = ha6Var.j0;
                    a91Var.h0();
                    eVar.presentFragment(a91Var);
                    break;
                }
            case 5:
                no6[] no6VarArr = (no6[]) this.b;
                xb6[] xb6VarArr = (xb6[]) this.c;
                String str = LaunchActivity.I1;
                Integer num2 = (Integer) view.getTag();
                no6VarArr[0] = ((xb6) view).getCurrentLocale();
                int i7 = 0;
                while (i7 < 2) {
                    xb6VarArr[i7].a.a(i7 == num2.intValue(), true);
                    i7++;
                }
                break;
            case 6:
                kh6 kh6Var = (kh6) this.b;
                Context context = (Context) this.c;
                e eVar2 = kh6Var.E2;
                int i8 = kh6Var.b2;
                if (i8 != 11 && i8 != 34) {
                    byte b5 = 24;
                    byte b6 = 25;
                    if (i8 != 19 && i8 != 32 && !kh6Var.f1()) {
                        if (i8 != 18 && i8 != 20 && i8 != 24 && i8 != 25 && i8 != 26 && i8 != 29 && i8 != 22 && i8 != 23 && i8 != 21 && i8 != 27 && i8 != 28 && i8 != 30 && i8 != 35) {
                            if (!mfe.h(kh6Var.a).p() && !kq7.w1(kh6Var.a).T3() && !kh6Var.H2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, kh6.h1(i8)));
                                    kh6Var.dismiss();
                                    break;
                                }
                            } else {
                                kh6Var.dismiss();
                                break;
                            }
                        } else {
                            an.g(kh6Var.X0());
                            kh6Var.dismiss();
                            break;
                        }
                    } else {
                        uj1 uj1Var = kh6Var.W1;
                        if (uj1Var.b) {
                            if (!mfe.h(kh6Var.a).p() || !jq0.k()) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kh6Var.K0, context);
                                alertDialog$Builder.a.V = qo6.M0(2131746598, null);
                                alertDialog$Builder.a.X = an.X2(qo6.M0(kh6Var.e1() ? 2131746596 : 2131746597, null));
                                alertDialog$Builder.j(qo6.M0(2131752075, null), new vg6(kh6Var, (byte) 0));
                                alertDialog$Builder.g(qo6.M0(2131752532, null), new ye5(b5));
                                alertDialog$Builder.o();
                                break;
                            } else {
                                tp0.i(kh6Var.U1, kh6Var);
                                break;
                            }
                        } else if (uj1Var.a) {
                            if (uj1Var.c == 0) {
                                if (!uj1Var.e || !jq0.k()) {
                                    kh6Var.V0();
                                    break;
                                } else {
                                    kh6Var.Z1 = true;
                                    kh6Var.r2.h0 = false;
                                    e eVar3 = kh6Var.q1;
                                    uj1 uj1Var2 = kh6Var.W1;
                                    wm9 wm9Var = new wm9(eVar3, uj1Var2.h, uj1Var2.k);
                                    wm9Var.show();
                                    wm9Var.J0 = new n1(kh6Var, b6);
                                    break;
                                }
                            } else {
                                ?? frameLayout = new FrameLayout(kh6Var.getContext());
                                vg0 vg0Var = new vg0(kh6Var.getContext());
                                vg0Var.setRoundRadius(an.M(30.0f));
                                frameLayout.addView(vg0Var, tzg.c(60.0f, 60));
                                frameLayout.setClipChildren(false);
                                Paint paint = new Paint(1);
                                paint.setColor(ord.v0(null, ord.b5, false));
                                frameLayout.addView(new zg6(kh6Var.getContext(), paint, kh6Var.getContext().getDrawable(R.drawable.filled_limit_boost)), tzg.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                                ImageView imageView = new ImageView(kh6Var.getContext());
                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                qsd.s(imageView, ord.g6, null, PorterDuff.Mode.SRC_ATOP);
                                frameLayout.addView(imageView, tzg.e(24, 24, 17));
                                vg0 vg0Var2 = new vg0(kh6Var.getContext());
                                vg0Var2.setRoundRadius(an.M(30.0f));
                                frameLayout.addView(vg0Var2, tzg.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                                ?? frameLayout2 = new FrameLayout(kh6Var.getContext());
                                frameLayout2.addView(frameLayout, tzg.e(-2, 60, 1));
                                frameLayout2.setClipChildren(false);
                                TextView textView = new TextView(context);
                                textView.setLetterSpacing(0.025f);
                                qsd.X(textView, ord.d5, null);
                                textView.setTextSize(1, 16.0f);
                                frameLayout2.addView(textView, tzg.t(-1, -2, 0, 24, 80, 24, 0));
                                je0 je0Var = new je0((krd) null);
                                TLRPC.Chat O0 = kq7.w1(kh6Var.a).O0(Long.valueOf(-kh6Var.W1.c));
                                je0Var.p(O0);
                                vg0Var.g(O0, je0Var);
                                je0 je0Var2 = new je0((krd) null);
                                TLRPC.Chat O02 = kq7.w1(kh6Var.a).O0(Long.valueOf(-kh6Var.U1));
                                je0Var2.p(O02);
                                vg0Var2.g(O02, je0Var2);
                                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                                alertDialog$Builder2.n(frameLayout2);
                                de9.q("ReplaceBoostChannelDescription", null, 2131745832, new Object[]{O0.title, O02.title}, textView);
                                alertDialog$Builder2.j(qo6.M0(2131745834, null), new vg6(kh6Var, true ? 1 : 0));
                                alertDialog$Builder2.g(qo6.M0(2131752532, null), new ye5(b6));
                                alertDialog$Builder2.o();
                                break;
                            }
                        } else {
                            int i9 = uj1Var.f;
                            if (i9 != 0) {
                                tp0.g(i9);
                                break;
                            }
                        }
                    }
                }
                break;
            case 7:
                dl.x((Context) this.c, qo6.M0(2131750800, null), qo6.M0(2131745066, null), -1L, new mi6((wi6) this.b, (byte) 0));
                break;
            case 8:
                wi6 wi6Var = (wi6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (wi6Var.e == null) {
                    ti6 ti6Var = wi6Var.f;
                    if (ti6Var.e.h) {
                        int i10 = -wi6Var.Q;
                        wi6Var.Q = i10;
                        an.F3(i10, ti6Var, null);
                        break;
                    } else {
                        lod lodVar = (lod) view;
                        Switch r3 = lodVar.e;
                        lodVar.setChecked(!r3.h);
                        wi6Var.r.setVisibility(r3.h ? 0 : 8);
                        an.r(runnableArr[0]);
                        boolean z3 = r3.h;
                        ti6 ti6Var2 = wi6Var.f;
                        if (z3) {
                            ti6Var2.setChecked(false);
                            wi6Var.f.setCheckBoxIcon(R.drawable.permission_locked);
                            wi6Var.h.setText(qo6.M0(2131754154, null));
                            pi6 pi6Var = new pi6(wi6Var, true ? 1 : 0);
                            runnableArr[0] = pi6Var;
                            an.i3(pi6Var, 60L);
                            break;
                        } else {
                            ti6Var2.setCheckBoxIcon(0);
                            wi6Var.h.setText(qo6.M0(2131754155, null));
                            pi6 pi6Var2 = new pi6(wi6Var, b4);
                            runnableArr[0] = pi6Var2;
                            an.h3(pi6Var2);
                            break;
                        }
                    }
                }
                break;
            case 9:
                xp6 xp6Var = (xp6) this.b;
                xp6Var.J0((sp6) this.c);
                rp6 rp6Var = xp6Var.S0;
                if (rp6Var != null) {
                    rp6Var.dismiss();
                    break;
                }
                break;
            case 10:
                js6 js6Var = (js6) this.b;
                Context context2 = (Context) this.c;
                String string = js6Var.H.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    gqd gqdVar = new gqd();
                    gqdVar.a |= 256;
                    gqdVar.b = indexOf;
                    int i11 = lastIndexOf + 1;
                    gqdVar.c = i11;
                    spannableStringBuilder.setSpan(new hqd(gqdVar, 0), indexOf, i11, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.V = qo6.M0(2131748367, null);
                SpannableStringBuilder X2 = an.X2(qo6.M0(2131748371, null));
                int i12 = js6Var.K;
                int i13 = i12 / 86400;
                int i14 = i12 % 86400;
                int i15 = i14 / 3600;
                int i16 = (i14 % 3600) / 60;
                if (i13 == 0 && i15 == 0) {
                    i16 = Math.max(1, i16);
                }
                if (i13 == 0 || i15 == 0) {
                    b = 0;
                    a0 = (i15 == 0 || i16 == 0) ? i13 != 0 ? qo6.a0(null, null, 2131748373, qo6.G(i13, "Days", new Object[0])) : i15 != 0 ? qo6.a0(null, null, 2131748373, qo6.G(i13, "Hours", new Object[0])) : qo6.a0(null, null, 2131748373, qo6.G(i16, "Minutes", new Object[0])) : qo6.a0(null, null, 2131748374, qo6.G(i15, "Hours", new Object[0]), qo6.G(i16, "Minutes", new Object[0]));
                } else {
                    b = 0;
                    a0 = qo6.a0(null, null, 2131748374, qo6.G(i13, "Days", new Object[0]), qo6.G(i15, "Hours", new Object[0]));
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[b] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.X = an.n0(X2, charSequenceArr);
                alertDialog$Builder3.j(qo6.M0(2131748375, null), new cs6(js6Var, b));
                alertDialog$Builder3.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder3.o();
                break;
            case 11:
                rs6 rs6Var = (rs6) this.b;
                Context context3 = (Context) this.c;
                xu6 xu6Var = rs6Var.H;
                if (xu6Var.Z.getTag() == null) {
                    if (rs6Var.n.has_recovery) {
                        xu6Var.R1(0, true);
                        asc ascVar = new asc(b2);
                        i = ((e) xu6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(ascVar, new ps6(rs6Var, true ? 1 : 0), 10);
                        break;
                    } else {
                        an.x1(rs6Var.a);
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                        alertDialog$Builder4.a.V = qo6.M0(2131745632, null);
                        alertDialog$Builder4.a.X = qo6.M0(2131745634, null);
                        alertDialog$Builder4.j(qo6.M0(2131751964, null), null);
                        alertDialog$Builder4.g(qo6.M0(2131745678, null), new cs6(rs6Var, true ? 1 : 0));
                        alertDialog$Builder4.o();
                        break;
                    }
                }
                break;
            case 12:
                cu6 cu6Var = (cu6) this.b;
                Context context4 = (Context) this.c;
                xu6 xu6Var2 = cu6Var.y0;
                if (xu6Var2.J == 4) {
                    if (!cu6Var.j0) {
                        w3b.n0(xu6Var2, new wd(b2), true);
                        break;
                    }
                } else {
                    Bundle bundle3 = cu6Var.u0;
                    if (bundle3 != null && (tL_auth_sentCode = cu6Var.v0) != null) {
                        xu6Var2.F1(bundle3, tL_auth_sentCode, true);
                        break;
                    } else if (!cu6Var.j0) {
                        au6 au6Var = cu6Var.w;
                        if ((au6Var == null || au6Var.getVisibility() == 8) && !cu6Var.o0) {
                            if (cu6Var.m0 == 0) {
                                rwc rwcVar = new rwc();
                                rwcVar.phone_number = cu6Var.d;
                                rwcVar.phone_code_hash = cu6Var.c;
                                rwcVar.mnc = "";
                                try {
                                    String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                    if (!TextUtils.isEmpty(networkOperator)) {
                                        networkOperator.substring(0, 3);
                                        rwcVar.mnc = networkOperator.substring(3);
                                    }
                                } catch (Exception e) {
                                    mk4.g(e, true);
                                }
                                cu6Var.y0.getConnectionsManager().sendRequest(rwcVar, null, 8);
                                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                                alertDialog$Builder5.a.V = qo6.M0(2131745632, null);
                                alertDialog$Builder5.a.X = an.X2(qo6.a0(null, null, 2131751368, cu6Var.b));
                                alertDialog$Builder5.h(qo6.M0(2131751369, null), new tt6(cu6Var, context4, (byte) 0));
                                alertDialog$Builder5.j(qo6.M0(2131751964, null), null);
                                alertDialog$Builder5.g(qo6.M0(2131751371, null), new pt6(cu6Var, true ? 1 : 0));
                                alertDialog$Builder5.o();
                                break;
                            } else if (cu6Var.y0.Z.getTag() == null) {
                                cu6Var.v();
                                break;
                            }
                        }
                    }
                }
                break;
            case 13:
                wu6 wu6Var = (wu6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = wu6Var.U;
                if (toast != null) {
                    toast.cancel();
                    wu6Var.U = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i17 = wu6Var.S;
                if (i17 <= 0 || currentTimeMillis - wu6Var.T <= 1500) {
                    i2 = 0;
                    i3 = i17;
                } else {
                    i2 = 0;
                    wu6Var.S = 0;
                    i3 = 0;
                }
                int i18 = i3 + 1;
                wu6Var.S = i18;
                wu6Var.T = currentTimeMillis;
                if (i18 >= 5) {
                    wu6Var.S = i2;
                    wu6Var.T = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(wu6Var.getContext());
                    alertDialog$Builder6.a.V = qo6.M0(2131745042, null);
                    alertDialog$Builder6.e(new String[]{qo6.M0(a41.a ? 2131751562 : 2131751554, null), qo6.M0(2131751536, null)}, new h50(wu6Var, b4));
                    alertDialog$Builder6.o();
                    break;
                } else if (i18 > 1) {
                    Toast makeText = Toast.makeText(context5, qo6.G(5 - i18, "DebugMenuLoginToast", new Object[0]), 0);
                    wu6Var.U = makeText;
                    makeText.show();
                    break;
                }
                break;
            case 14:
                ek7 ek7Var = (ek7) this.b;
                vh7 vh7Var = (vh7) this.c;
                gk7 gk7Var = ek7Var.d;
                if (!gk7Var.l0(vh7Var)) {
                    gk7Var.getOrCreateStoryViewer().J(gk7Var.getParentActivity(), vh7Var.l, vpb.a(gk7Var.f));
                    break;
                }
                break;
            case 15:
                y08 y08Var = (y08) this.b;
                Runnable runnable = (Runnable) this.c;
                y08Var.finishPreviewFragment();
                runnable.run();
                break;
            case 16:
                s88 s88Var = (s88) this.b;
                b21 b21Var = (b21) this.c;
                if (!s88Var.f2) {
                    b21Var.run();
                    break;
                }
                break;
            case 17:
                aa8 aa8Var = (aa8) this.b;
                qhe qheVar = (qhe) this.c;
                z71 z71Var = aa8Var.p1;
                if (z71Var.h0 && !z71Var.U) {
                    an.x1(aa8Var.m1);
                    qheVar.a(Long.valueOf(aa8Var.r1));
                    break;
                }
                break;
            case 18:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                passcodeActivity.h.setInputType((atomicBoolean.get() ? e38.Z1 : 128) | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                qsd.s(passcodeActivity.s, atomicBoolean.get() ? ord.f6 : ord.B6, null, PorterDuff.Mode.SRC_ATOP);
                break;
            case 19:
                ((p) this.b).w0(view, (String) this.c);
                break;
            case 20:
                fn8 fn8Var = (fn8) this.b;
                d01 d01Var = (d01) this.c;
                ((vvb) fn8Var.u1).h(new w19(fn8Var.n0.f, 14, false));
                d01Var.dismiss();
                break;
            case 21:
                fn8 fn8Var2 = (fn8) this.b;
                lqb lqbVar = (lqb) this.c;
                ewb ewbVar = fn8Var2.n0;
                if (lqbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    long longValue = lqbVar.b.longValue();
                    Long l = lqbVar.b;
                    if (longValue >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (!lqbVar.e || (num = lqbVar.d) == null) {
                        ewbVar.L(new ProfileActivity(bundle4, null));
                        break;
                    } else {
                        bundle4.putInt("message_id", num.intValue());
                        ewbVar.L(new rx1(bundle4));
                        break;
                    }
                } else {
                    q51 Q = new x51(fn8Var2.G0, fn8Var2.f0).Q(R.raw.error, 36, qo6.M0(2131744114, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 22:
                an8 an8Var = (an8) this.b;
                mrb mrbVar = (mrb) this.c;
                fn8 fn8Var3 = an8Var.x;
                i54 alert = mrbVar.getAlert();
                if (alert != null && (bn8Var = fn8Var3.u1) != null) {
                    ((vvb) bn8Var).h(alert);
                    fn8Var3.X0.a();
                    break;
                }
                break;
            case 23:
                io8 io8Var = (io8) this.b;
                krd krdVar = (krd) this.c;
                ArrayList arrayList = io8Var.E1;
                ArrayList arrayList2 = io8Var.F1;
                e eVar4 = io8Var.r1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = io8Var.G1;
                if (io8Var.C1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(io8Var.getContext());
                    alertDialog$Builder7.a.V = qo6.M0(2131754437, null);
                    alertDialog$Builder7.g(qo6.M0(2131752532, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{qo6.M0(2131751640, null), qo6.M0(2131754368, null)}, new eo8(io8Var));
                    alertDialog$Builder7.o();
                    break;
                } else {
                    StringBuilder sb = !tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", b03.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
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
                    boolean z6 = eVar4 instanceof rx1;
                    if (z6) {
                        rx1 rx1Var = (rx1) eVar4;
                        if (rx1Var.f8()) {
                            dl.I(io8Var.getContext(), rx1Var.a(), new yn8(io8Var), krdVar);
                            break;
                        }
                    }
                    dl.X(io8Var.a, z6 ? ((rx1) eVar4).a() : j, 1, new gi7(io8Var, (byte) 15));
                    break;
                }
            case 24:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                y66 y66Var3 = (y66) this.c;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (photoViewer.V4 != null) {
                    y66Var3.v();
                    e eVar5 = photoViewer.o4;
                    if (eVar5 instanceof rx1) {
                        ((rx1) eVar5).ja(photoViewer.V4, false, true);
                    }
                    g31.t(photoViewer.I, Uri.parse(photoViewer.V4.T0), true, false, false, null, null, false, kq7.w1(photoViewer.X).r4.R2.f, false, false);
                    break;
                }
                break;
            case 25:
                a(view);
                break;
            case 26:
                oa2.v0((rx1) this.c, 41026, new gi7((tx8) this.b, (byte) 16), null);
                break;
            case 27:
                ((y66) this.b).N((y66) this.c);
                break;
            case 28:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                AlertDialog$Builder alertDialog$Builder8 = (AlertDialog$Builder) this.c;
                privacySettingsActivity.getClass();
                alertDialog$Builder8.a.M0.run();
                Integer num3 = (Integer) view.getTag();
                int i19 = num3.intValue() == 0 ? 30 : num3.intValue() == 1 ? 90 : num3.intValue() == 2 ? e38.L2 : num3.intValue() == 3 ? 365 : num3.intValue() == 4 ? 548 : num3.intValue() == 5 ? 730 : 0;
                df dfVar = new df(3, null, privacySettingsActivity.getParentActivity());
                dfVar.m0 = false;
                dfVar.show();
                fuc fucVar = new fuc();
                i1c i1cVar = new i1c();
                fucVar.ttl = i1cVar;
                i1cVar.days = i19;
                privacySettingsActivity.getConnectionsManager().sendRequest(fucVar, new ui8(privacySettingsActivity, dfVar, fucVar, b3));
                break;
            default:
                y49 y49Var = (y49) this.b;
                qj9 qj9Var2 = (qj9) this.c;
                boolean z7 = y49Var.w;
                y49Var.w = !z7;
                if (z7) {
                    qj9Var2.I(69);
                    qj9Var2.L(99);
                } else {
                    qj9Var2.I(36);
                    qj9Var2.L(69);
                }
                qj9Var2.start();
                break;
        }
    }
}
