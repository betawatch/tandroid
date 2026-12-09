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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ix5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ix5(Object obj, Object obj2, byte b) {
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
            if (obj instanceof hu6) {
                hu6 hu6Var = (hu6) obj;
                if (!hu6Var.b || hu6Var.d()) {
                    hu6Var.z = Boolean.valueOf(!hu6Var.c());
                    photoViewer.k1.setPhotoState(hu6Var.c());
                    boolean c = hu6Var.c();
                    yl5 yl5Var = photoViewer.l1;
                    if (yl5Var != null) {
                        yl5Var.f(true);
                        photoViewer.l1 = null;
                    }
                    if (photoViewer.F != null) {
                        photoViewer.l1 = new yl5(photoViewer.F, 3);
                        SpannableStringBuilder append = new SpannableStringBuilder("x ").append((CharSequence) kh6.M0(c ? 2131746927 : 2131746926, null));
                        append.setSpan(new wo2(c ? R.drawable.menu_quality_hd_filled : R.drawable.menu_quality_sd_filled, 0), 0, 1, 33);
                        photoViewer.l1.u(append);
                        photoViewer.f0.addView(photoViewer.l1, k1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                        photoViewer.l1.setTranslationY(photoViewer.Q0.getTranslationY());
                        photoViewer.l1.p(0.0f, (photoViewer.k1.getWidth() / 2.0f) + photoViewer.k1.getX() + photoViewer.I0.getX());
                        yl5 yl5Var2 = photoViewer.l1;
                        yl5Var2.r0 = new oh(yl5Var2, (byte) 6);
                        yl5Var2.d = 3500L;
                        yl5Var2.w();
                    }
                    bna.c1 = hu6Var.c();
                    a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", bna.c1).apply();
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
            z5c z5cVar = photoViewer.n1;
            if (z5cVar == null) {
                zk8 zk8Var = photoViewer.f0;
                z5cVar = new z5c(activity);
                z5cVar.d = new psb(z5cVar, (byte) 13);
                z5cVar.setBackgroundDrawable(nwb.b0(bm.M(3.0f), -871296751));
                z5cVar.setTextColor(-1);
                z5cVar.setTextSize(1, 14.0f);
                z5cVar.setPadding(bm.M(8.0f), bm.M(7.0f), bm.M(8.0f), bm.M(7.0f));
                z5cVar.setGravity(16);
                zk8Var.addView(z5cVar, k1f.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                z5cVar.setVisibility(8);
                photoViewer.n1 = z5cVar;
            }
            z5cVar.setText(kh6.M0(2131743171, "VideoQualityIsTooLow"));
            z5c z5cVar2 = photoViewer.n1;
            anc ancVar = photoViewer.k1;
            psb psbVar = z5cVar2.d;
            if (ancVar != null) {
                z5cVar2.a = ancVar;
                z5cVar2.a();
                z5cVar2.c = true;
                bm.r(psbVar);
                bm.g3(psbVar, 2000L);
                ViewPropertyAnimator viewPropertyAnimator = z5cVar2.b;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.setListener(null);
                    z5cVar2.b.cancel();
                    z5cVar2.b = null;
                }
                if (z5cVar2.getVisibility() != 0) {
                    z5cVar2.setAlpha(0.0f);
                    z5cVar2.setVisibility(0);
                    ViewPropertyAnimator listener = z5cVar2.animate().setDuration(300L).alpha(1.0f).setListener(null);
                    z5cVar2.b = listener;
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
        ee8 ee8Var;
        long j;
        byte b = 14;
        byte b2 = 2;
        boolean z = false;
        switch (this.a) {
            case 0:
                mx5 mx5Var = (mx5) this.b;
                la9 la9Var = (la9) this.c;
                if (!bm3.F4) {
                    bm3.F4 = true;
                    boolean o = nwb.I.o();
                    boolean z2 = !o;
                    mwb P0 = !o ? nwb.P0("Night") : nwb.P0("Blue");
                    nwb.o = 0;
                    nwb.w1();
                    nwb.A();
                    ia9 ia9Var = mx5Var.w;
                    ia9Var.L(!o ? ia9Var.e[0] - 1 : 0);
                    la9Var.d();
                    int[] iArr = {(la9Var.getMeasuredWidth() / 2) + r8, (la9Var.getMeasuredHeight() / 2) + r8};
                    la9Var.getLocationInWindow(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    dv7.e().k(dv7.y4, P0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z2), la9Var);
                    la9Var.setContentDescription(kh6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
            case 1:
                wz5 wz5Var = (wz5) this.b;
                ((fj3) this.c).run();
                if (wz5Var.Q) {
                    wz5Var.v();
                    break;
                }
                break;
            case 2:
                wz5 wz5Var2 = (wz5) this.b;
                vv6 vv6Var = (vv6) this.c;
                wz5Var2.v();
                vv6Var.run();
                break;
            case 3:
                r16 r16Var = (r16) this.b;
                p16 p16Var = (p16) this.c;
                TLRPC.InputPeer j1 = xi7.s1(r16Var.a).j1(pa7.C1(r16Var.s1));
                if (r16Var.r1 != 2) {
                    r16Var.u1 = j1;
                } else if (r16Var.s1 != r16Var.t1) {
                    p16Var.a(j1, r16Var.o1.size() > 1, false, false);
                }
                r16Var.dismiss();
                break;
            case 4:
                e36 e36Var = (e36) this.b;
                e eVar = (e) this.c;
                e36Var.R.dismiss();
                if (e36Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i6 = e36Var.d0;
                    if (i6 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i6 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    bm3 bm3Var = new bm3(bundle);
                    bm3Var.E2 = new g64(e36Var, bm3Var, (byte) 9);
                    eVar.presentFragment(bm3Var);
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, e36Var.d0);
                    m71 m71Var = new m71(bundle2);
                    m71Var.d = e36Var.g0;
                    m71Var.Z();
                    eVar.presentFragment(m71Var);
                    break;
                }
            case 5:
                hh6[] hh6VarArr = (hh6[]) this.b;
                u46[] u46VarArr = (u46[]) this.c;
                String str = LaunchActivity.C1;
                Integer num2 = (Integer) view.getTag();
                hh6VarArr[0] = ((u46) view).getCurrentLocale();
                int i7 = 0;
                while (i7 < 2) {
                    u46VarArr[i7].a.a(i7 == num2.intValue(), true);
                    i7++;
                }
                break;
            case 6:
                fa6 fa6Var = (fa6) this.b;
                Context context = (Context) this.c;
                e eVar2 = fa6Var.B2;
                int i8 = fa6Var.Y1;
                if (i8 != 11 && i8 != 34) {
                    byte b3 = 20;
                    if (i8 != 19 && i8 != 32 && !fa6Var.e1()) {
                        if (i8 != 18 && i8 != 20 && i8 != 24 && i8 != 25 && i8 != 26 && i8 != 29 && i8 != 22 && i8 != 23 && i8 != 21 && i8 != 27 && i8 != 28 && i8 != 30 && i8 != 35) {
                            if (!njc.h(fa6Var.a).p() && !xi7.s1(fa6Var.a).N3() && !fa6Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, fa6.g1(i8)));
                                    fa6Var.dismiss();
                                    break;
                                }
                            } else {
                                fa6Var.dismiss();
                                break;
                            }
                        } else {
                            bm.g(fa6Var.W0());
                            fa6Var.dismiss();
                            break;
                        }
                    } else {
                        hi1 hi1Var = fa6Var.T1;
                        if (hi1Var.b) {
                            if (!njc.h(fa6Var.a).p() || !wo0.k()) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, fa6Var.H0, context);
                                alertDialog$Builder.a.S = kh6.M0(2131746700, null);
                                alertDialog$Builder.a.U = bm.V2(kh6.M0(fa6Var.d1() ? 2131746698 : 2131746699, null));
                                alertDialog$Builder.j(kh6.M0(2131752110, null), new q96(fa6Var, (byte) 0));
                                alertDialog$Builder.g(kh6.M0(2131752563, null), new pb5(b3));
                                alertDialog$Builder.o();
                                break;
                            } else {
                                go0.i(fa6Var.R1, fa6Var);
                                break;
                            }
                        } else if (hi1Var.a) {
                            if (hi1Var.c == 0) {
                                if (!hi1Var.e || !wo0.k()) {
                                    fa6Var.U0();
                                    break;
                                } else {
                                    fa6Var.W1 = true;
                                    fa6Var.o2.e0 = false;
                                    e eVar3 = fa6Var.n1;
                                    hi1 hi1Var2 = fa6Var.T1;
                                    od9 od9Var = new od9(eVar3, hi1Var2.h, hi1Var2.k);
                                    od9Var.show();
                                    od9Var.G0 = new o1(fa6Var, (byte) 25);
                                    break;
                                }
                            } else {
                                ?? frameLayout = new FrameLayout(fa6Var.getContext());
                                lf0 lf0Var = new lf0(fa6Var.getContext());
                                lf0Var.setRoundRadius(bm.M(30.0f));
                                frameLayout.addView(lf0Var, k1f.c(60.0f, 60));
                                frameLayout.setClipChildren(false);
                                Paint paint = new Paint(1);
                                paint.setColor(nwb.x0(null, nwb.h5, false));
                                frameLayout.addView(new u96(fa6Var.getContext(), paint, fa6Var.getContext().getDrawable(R.drawable.filled_limit_boost)), k1f.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                                ImageView imageView = new ImageView(fa6Var.getContext());
                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                lxb.s(imageView, nwb.m6, null, PorterDuff.Mode.SRC_ATOP);
                                frameLayout.addView(imageView, k1f.e(24, 24, 17));
                                lf0 lf0Var2 = new lf0(fa6Var.getContext());
                                lf0Var2.setRoundRadius(bm.M(30.0f));
                                frameLayout.addView(lf0Var2, k1f.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                                ?? frameLayout2 = new FrameLayout(fa6Var.getContext());
                                frameLayout2.addView(frameLayout, k1f.e(-2, 60, 1));
                                frameLayout2.setClipChildren(false);
                                TextView textView = new TextView(context);
                                textView.setLetterSpacing(0.025f);
                                lxb.X(textView, nwb.j5, null);
                                textView.setTextSize(1, 16.0f);
                                frameLayout2.addView(textView, k1f.t(-1, -2, 0, 24, 80, 24, 0));
                                zc0 zc0Var = new zc0((iwb) null);
                                TLRPC.Chat M0 = xi7.s1(fa6Var.a).M0(Long.valueOf(-fa6Var.T1.c));
                                zc0Var.p(M0);
                                lf0Var.g(M0, zc0Var);
                                zc0 zc0Var2 = new zc0((iwb) null);
                                TLRPC.Chat M02 = xi7.s1(fa6Var.a).M0(Long.valueOf(-fa6Var.R1));
                                zc0Var2.p(M02);
                                lf0Var2.g(M02, zc0Var2);
                                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                                alertDialog$Builder2.n(frameLayout2);
                                op9.r("ReplaceBoostChannelDescription", null, 2131745934, new Object[]{M0.title, M02.title}, textView);
                                alertDialog$Builder2.j(kh6.M0(2131745936, null), new q96(fa6Var, true ? 1 : 0));
                                alertDialog$Builder2.g(kh6.M0(2131752563, null), new pb5((byte) 21));
                                alertDialog$Builder2.o();
                                break;
                            }
                        } else {
                            int i9 = hi1Var.f;
                            if (i9 != 0) {
                                go0.g(i9);
                                break;
                            }
                        }
                    }
                }
                break;
            case 7:
                dk.x((Context) this.c, kh6.M0(2131750835, null), kh6.M0(2131745174, null), -1L, new fb6((pb6) this.b, (byte) 0));
                break;
            case 8:
                pb6 pb6Var = (pb6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (pb6Var.e == null) {
                    mb6 mb6Var = pb6Var.f;
                    if (mb6Var.e.h) {
                        int i10 = -pb6Var.N;
                        pb6Var.N = i10;
                        bm.D3(i10, mb6Var, null);
                        break;
                    } else {
                        ktb ktbVar = (ktb) view;
                        Switch r4 = ktbVar.e;
                        ktbVar.setChecked(!r4.h);
                        pb6Var.r.setVisibility(r4.h ? 0 : 8);
                        bm.r(runnableArr[0]);
                        boolean z3 = r4.h;
                        mb6 mb6Var2 = pb6Var.f;
                        if (z3) {
                            mb6Var2.setChecked(false);
                            pb6Var.f.setCheckBoxIcon(R.drawable.permission_locked);
                            pb6Var.h.setText(kh6.M0(2131754186, null));
                            ib6 ib6Var = new ib6(pb6Var, true ? 1 : 0);
                            runnableArr[0] = ib6Var;
                            bm.g3(ib6Var, 60L);
                            break;
                        } else {
                            mb6Var2.setCheckBoxIcon(0);
                            pb6Var.h.setText(kh6.M0(2131754187, null));
                            ib6 ib6Var2 = new ib6(pb6Var, b2);
                            runnableArr[0] = ib6Var2;
                            bm.f3(ib6Var2);
                            break;
                        }
                    }
                }
                break;
            case 9:
                qi6 qi6Var = (qi6) this.b;
                qi6Var.B0((li6) this.c);
                ki6 ki6Var = qi6Var.P0;
                if (ki6Var != null) {
                    ki6Var.dismiss();
                    break;
                }
                break;
            case 10:
                al6 al6Var = (al6) this.b;
                Context context2 = (Context) this.c;
                String string = al6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    fvb fvbVar = new fvb();
                    fvbVar.a |= 256;
                    fvbVar.b = indexOf;
                    int i11 = lastIndexOf + 1;
                    fvbVar.c = i11;
                    spannableStringBuilder.setSpan(new gvb(fvbVar, 0), indexOf, i11, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = kh6.M0(2131748463, null);
                SpannableStringBuilder V2 = bm.V2(kh6.M0(2131748467, null));
                int i12 = al6Var.H;
                int i13 = i12 / 86400;
                int i14 = i12 % 86400;
                int i15 = i14 / 3600;
                int i16 = (i14 % 3600) / 60;
                if (i13 == 0 && i15 == 0) {
                    i16 = Math.max(1, i16);
                }
                if (i13 == 0 || i15 == 0) {
                    c = 0;
                    a0 = (i15 == 0 || i16 == 0) ? i13 != 0 ? kh6.a0(null, null, 2131748469, kh6.G(i13, "Days", new Object[0])) : i15 != 0 ? kh6.a0(null, null, 2131748469, kh6.G(i13, "Hours", new Object[0])) : kh6.a0(null, null, 2131748469, kh6.G(i16, "Minutes", new Object[0])) : kh6.a0(null, null, 2131748470, kh6.G(i15, "Hours", new Object[0]), kh6.G(i16, "Minutes", new Object[0]));
                } else {
                    c = 0;
                    a0 = kh6.a0(null, null, 2131748470, kh6.G(i13, "Days", new Object[0]), kh6.G(i15, "Hours", new Object[0]));
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.U = bm.n0(V2, charSequenceArr);
                alertDialog$Builder3.j(kh6.M0(2131748471, null), new c35((Object) al6Var, (byte) 27));
                alertDialog$Builder3.g(kh6.M0(2131752563, null), null);
                alertDialog$Builder3.o();
                break;
            case 11:
                il6 il6Var = (il6) this.b;
                Context context3 = (Context) this.c;
                nn6 nn6Var = il6Var.E;
                if (nn6Var.W.getTag() == null) {
                    if (il6Var.n.has_recovery) {
                        nn6Var.B1(0, true);
                        TLRPC.TL_auth_requestPasswordRecovery tL_auth_requestPasswordRecovery = new TLRPC.TL_auth_requestPasswordRecovery();
                        i = ((e) nn6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_requestPasswordRecovery, new gl6(il6Var, true ? 1 : 0), 10);
                        break;
                    } else {
                        bm.w1(il6Var.a);
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                        alertDialog$Builder4.a.S = kh6.M0(2131745734, null);
                        alertDialog$Builder4.a.U = kh6.M0(2131745736, null);
                        alertDialog$Builder4.j(kh6.M0(2131751999, null), null);
                        alertDialog$Builder4.g(kh6.M0(2131745780, null), new c35((Object) il6Var, (byte) 28));
                        alertDialog$Builder4.o();
                        break;
                    }
                }
                break;
            case 12:
                rm6 rm6Var = (rm6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = rm6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = rm6Var.s0) != null) {
                    rm6Var.v0.q1(bundle3, tL_auth_sentCode, true);
                    break;
                } else if (!rm6Var.g0) {
                    pm6 pm6Var = rm6Var.w;
                    if ((pm6Var == null || pm6Var.getVisibility() == 8) && !rm6Var.l0) {
                        if (rm6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = rm6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = rm6Var.c;
                            tL_auth_reportMissingCode.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tL_auth_reportMissingCode.mnc = networkOperator.substring(3);
                                }
                            } catch (Exception e) {
                                mf4.g(e, true);
                            }
                            rm6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = kh6.M0(2131745734, null);
                            alertDialog$Builder5.a.U = bm.V2(kh6.a0(null, null, 2131751403, rm6Var.b));
                            alertDialog$Builder5.h(kh6.M0(2131751404, null), new g64(rm6Var, context4, (byte) 26));
                            alertDialog$Builder5.j(kh6.M0(2131751999, null), null);
                            alertDialog$Builder5.g(kh6.M0(2131751406, null), new gm6(rm6Var, true ? 1 : 0));
                            alertDialog$Builder5.o();
                            break;
                        } else if (rm6Var.v0.W.getTag() == null) {
                            rm6Var.v();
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
                    alertDialog$Builder6.a.S = kh6.M0(2131745150, null);
                    alertDialog$Builder6.e(new String[]{kh6.M0(o21.a ? 2131751597 : 2131751589, null), kh6.M0(2131751571, null)}, new z30(mn6Var, b2));
                    alertDialog$Builder6.o();
                    break;
                } else if (i18 > 1) {
                    Toast makeText = Toast.makeText(context5, kh6.G(5 - i18, "DebugMenuLoginToast", new Object[0]), 0);
                    mn6Var.R = makeText;
                    makeText.show();
                    break;
                }
                break;
            case 14:
                xc7 xc7Var = (xc7) this.b;
                pa7 pa7Var = (pa7) this.c;
                zc7 zc7Var = xc7Var.d;
                if (!zc7Var.d0(pa7Var)) {
                    zc7Var.getOrCreateStoryViewer().J(zc7Var.getParentActivity(), pa7Var.l, zeb.a(zc7Var.f));
                    break;
                }
                break;
            case 15:
                zs7 zs7Var = (zs7) this.b;
                Runnable runnable = (Runnable) this.c;
                zs7Var.finishPreviewFragment();
                runnable.run();
                break;
            case 16:
                f08 f08Var = (f08) this.b;
                r01 r01Var = (r01) this.c;
                if (!f08Var.c2) {
                    r01Var.run();
                    break;
                }
                break;
            case 17:
                h18 h18Var = (h18) this.b;
                glc glcVar = (glc) this.c;
                l61 l61Var = h18Var.m1;
                if (l61Var.e0 && !l61Var.R) {
                    bm.w1(h18Var.j1);
                    glcVar.a(Long.valueOf(h18Var.o1));
                    break;
                }
                break;
            case 18:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                passcodeActivity.h.setInputType((atomicBoolean.get() ? dv7.Z1 : 128) | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                lxb.s(passcodeActivity.s, atomicBoolean.get() ? nwb.l6 : nwb.H6, null, PorterDuff.Mode.SRC_ATOP);
                break;
            case 19:
                ((p) this.b).o0(view, (String) this.c);
                break;
            case 20:
                ie8 ie8Var = (ie8) this.b;
                vy0 vy0Var = (vy0) this.c;
                ((qkb) ie8Var.q1).h(new ys8(ie8Var.j0.f, 14, false));
                vy0Var.dismiss();
                break;
            case 21:
                ie8 ie8Var2 = (ie8) this.b;
                pfb pfbVar = (pfb) this.c;
                zkb zkbVar = ie8Var2.j0;
                if (pfbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    long longValue = pfbVar.b.longValue();
                    Long l = pfbVar.b;
                    if (longValue >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (!pfbVar.e || (num = pfbVar.d) == null) {
                        zkbVar.L(new ProfileActivity(bundle4, null));
                        break;
                    } else {
                        bundle4.putInt("message_id", num.intValue());
                        zkbVar.L(new kw1(bundle4));
                        break;
                    }
                } else {
                    e41 Q = new m41(ie8Var2.C0, ie8Var2.b0).Q(R.raw.error, 36, kh6.M0(2131744251, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 22:
                de8 de8Var = (de8) this.b;
                hgb hgbVar = (hgb) this.c;
                ie8 ie8Var3 = de8Var.x;
                y04 alert = hgbVar.getAlert();
                if (alert != null && (ee8Var = ie8Var3.q1) != null) {
                    ((qkb) ee8Var).h(alert);
                    ie8Var3.T0.a();
                    break;
                }
                break;
            case 23:
                lf8 lf8Var = (lf8) this.b;
                iwb iwbVar = (iwb) this.c;
                ArrayList arrayList = lf8Var.B1;
                ArrayList arrayList2 = lf8Var.C1;
                e eVar4 = lf8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = lf8Var.D1;
                if (lf8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(lf8Var.getContext());
                    alertDialog$Builder7.a.S = kh6.M0(2131754437, null);
                    alertDialog$Builder7.g(kh6.M0(2131752563, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{kh6.M0(2131751675, null), kh6.M0(2131754368, null)}, new hf8(lf8Var));
                    alertDialog$Builder7.o();
                    break;
                } else {
                    StringBuilder sb = !tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", sx2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                    int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                    if (lastIndexOf2 >= 0) {
                        tL_userContact_old2.phone = null;
                        int size = arrayList2.size() - 1;
                        while (size >= 0) {
                            am amVar = (am) arrayList2.get(size);
                            boolean z4 = amVar.d;
                            ?? r6 = amVar.a;
                            if (z4) {
                                if (tL_userContact_old2.phone == null) {
                                    tL_userContact_old2.phone = amVar.c(z);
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
                    boolean z6 = eVar4 instanceof kw1;
                    if (z6) {
                        kw1 kw1Var = (kw1) eVar4;
                        if (kw1Var.W7()) {
                            dk.I(lf8Var.getContext(), kw1Var.a(), new bf8(lf8Var), iwbVar);
                            break;
                        }
                    }
                    dk.X(lf8Var.a, z6 ? ((kw1) eVar4).a() : j, 1, new io7(lf8Var, (byte) 13));
                    break;
                }
            case 24:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                wz5 wz5Var3 = (wz5) this.c;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (photoViewer.S4 != null) {
                    wz5Var3.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof kw1) {
                        ((kw1) eVar5).Y9(photoViewer.S4, false, true);
                    }
                    v11.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, xi7.s1(photoViewer.U).n4.L2.f, false, false);
                    break;
                }
                break;
            case 25:
                a(view);
                break;
            case 26:
                x82.u0((kw1) this.c, 41026, new io7((yo8) this.b, b), null);
                break;
            case 27:
                ((wz5) this.b).N((wz5) this.c);
                break;
            case 28:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                AlertDialog$Builder alertDialog$Builder8 = (AlertDialog$Builder) this.c;
                privacySettingsActivity.getClass();
                alertDialog$Builder8.a.J0.run();
                Integer num3 = (Integer) view.getTag();
                int i19 = num3.intValue() == 0 ? 30 : num3.intValue() == 1 ? 90 : num3.intValue() == 2 ? dv7.L2 : num3.intValue() == 3 ? 365 : num3.intValue() == 4 ? 548 : num3.intValue() == 5 ? 730 : 0;
                de deVar = new de(3, null, privacySettingsActivity.getParentActivity());
                deVar.j0 = false;
                deVar.show();
                TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
                TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
                setaccountttl.ttl = tL_accountDaysTTL;
                tL_accountDaysTTL.days = i19;
                privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new ov8(privacySettingsActivity, deVar, setaccountttl, true ? 1 : 0));
                break;
            default:
                bw8 bw8Var = (bw8) this.b;
                ia9 ia9Var2 = (ia9) this.c;
                boolean z7 = bw8Var.w;
                bw8Var.w = !z7;
                if (z7) {
                    ia9Var2.I(69);
                    ia9Var2.L(99);
                } else {
                    ia9Var2.I(36);
                    ia9Var2.L(69);
                }
                ia9Var2.start();
                break;
        }
    }
}
