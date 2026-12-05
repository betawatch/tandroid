// default package

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class is7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ is7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a7  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int b;
        jmb jmbVar;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        fkc fkcVar;
        byte b2 = this.a;
        dj0 dj0Var = null;
        int i = 0;
        final byte b3 = 1;
        Object obj = this.b;
        switch (b2) {
            case 0:
                ((ls7) obj).i0();
                break;
            case 1:
                ((hsb) obj).setChecked(!r10.e.h);
                break;
            case 2:
                ((r08) obj).onBackPressed();
                break;
            case 3:
                ((na5) obj).run();
                break;
            case 4:
                Pattern pattern = rj.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.S = ag6.M0(2131750545, null);
                alertDialog$Builder.a.U = ag6.M0(2131750544, null);
                alertDialog$Builder.j(ag6.M0(2131751998, null), null);
                alertDialog$Builder.a.show();
                break;
            case 5:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                byte b4 = passcodeActivity.y;
                if (b4 != 1) {
                    if (b4 == 2) {
                        passcodeActivity.u0();
                        break;
                    }
                } else if (!passcodeActivity.F) {
                    passcodeActivity.v0();
                    break;
                } else {
                    passcodeActivity.u0();
                    break;
                }
                break;
            case 6:
                z48 z48Var = (z48) obj;
                if (!z48Var.a.getAnimatedDrawable().l0) {
                    z48Var.a.getAnimatedDrawable().J(0, false, false);
                    z48Var.a.d();
                    break;
                }
                break;
            case 7:
                ((PasskeysActivity) obj).e0(view);
                break;
            case 8:
                g78 g78Var = (g78) obj;
                if (!g78Var.K) {
                    int i2 = g78Var.N;
                    if ((i2 != 4 || g78Var.M != 2) && i2 != 0) {
                        g78Var.s();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + g78Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + g78Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + g78Var.L);
                            g78Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            rj.r0(g78Var.R, null, ag6.M0(2131747877, null), null);
                            return;
                        }
                    }
                }
                break;
            case 9:
                ((ujb) obj).S();
                break;
            case 10:
                ((ed8) obj).dismiss();
                break;
            case 11:
                ee8 ee8Var = (ee8) obj;
                bw1 bw1Var = ee8Var.I;
                if (bw1Var != null && bw1Var.W7()) {
                    rj.J(ee8Var.getParentActivity(), bw1Var.a(), new ae8(ee8Var, (byte) 3));
                    break;
                } else {
                    ee8Var.a0(ee8Var.b, ee8Var.c, true, 0);
                    ee8Var.finishFragment();
                    break;
                }
            case 12:
                te8 te8Var = (te8) obj;
                te8Var.d = te8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                te8Var.b(true);
                te8Var.c.onClick(te8Var);
                break;
            case 13:
                te8 te8Var2 = (te8) view;
                int intValue = ((Integer) te8Var2.getTag()).intValue();
                kf8 kf8Var = (kf8) ((q30) obj).e;
                if (intValue == kf8Var.E) {
                    kf8Var.O = te8Var2.getCurrentColor();
                } else {
                    kf8Var.P = te8Var2.getCurrentColor();
                }
                vi4 vi4Var = kf8Var.m0;
                if (vi4Var != null) {
                    vi4Var.b(false, false, false);
                }
                kf8Var.d();
                break;
            case 14:
                sf8 sf8Var = (sf8) obj;
                bw1 bw1Var2 = sf8Var.V;
                if (bw1Var2 != null && bw1Var2.W7()) {
                    rj.J(sf8Var.getParentActivity(), bw1Var2.a(), new lf8(sf8Var, b3));
                    break;
                } else {
                    sf8Var.j0(0, true);
                    break;
                }
                break;
            case 15:
                vf8 vf8Var = (vf8) obj;
                uf8 uf8Var = vf8Var.d;
                if (uf8Var != null) {
                    ((ee8) ((q30) ((r58) uf8Var).b).e).Z(vf8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 16:
                dj8 dj8Var = (dj8) obj;
                if (dj8Var != null) {
                    dj8Var.z(0, pl.M(64.0f), false);
                    break;
                }
                break;
            case 17:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((q30) obj).e;
                int indexOf = photoViewer.g7.indexOf(tag);
                oj8 oj8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = oj8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.q1.s(R);
                        if (R == 0) {
                            photoViewer.q1.g(0);
                        }
                        photoViewer.O2();
                        break;
                    }
                } else {
                    int D = oj8Var.D(indexOf, photoViewer.l0());
                    boolean w = photoViewer.d.w(indexOf);
                    if (indexOf == photoViewer.O4) {
                        photoViewer.O0.b(w, true);
                    }
                    if (D >= 0) {
                        photoViewer.q1.s(D);
                        if (D == 0) {
                            photoViewer.q1.g(0);
                        }
                    }
                    photoViewer.O2();
                    break;
                }
                break;
            case 18:
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((ak8) obj).a.E.url)));
                break;
            case 19:
                ((mk8) obj).s.getSwipeBack().b(true);
                break;
            case 20:
                ((ho1) obj).run();
                break;
            case 21:
                jo8 jo8Var = (jo8) obj;
                boolean[] zArr = jo8Var.x;
                CharSequence[] charSequenceArr = jo8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    mo8 mo8Var = (mo8) view.getParent();
                    ue9 H = jo8Var.c.H(mo8Var);
                    if (H != null && (b = H.b()) != -1) {
                        int i3 = b - jo8Var.o0;
                        if (jo8Var.J && i3 < jo8Var.y) {
                            int i4 = -jo8Var.P;
                            jo8Var.P = i4;
                            pl.C3(i4, mo8Var, null);
                            wx0.E.a();
                            break;
                        } else {
                            jo8Var.b.s(b);
                            int i5 = i3 + 1;
                            System.arraycopy(charSequenceArr, i5, charSequenceArr, i3, (charSequenceArr.length - 1) - i3);
                            System.arraycopy(zArr, i5, zArr, i3, (zArr.length - 1) - i3);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i6 = jo8Var.E - 1;
                            jo8Var.E = i6;
                            if (jo8Var.r != null) {
                                int[] iArr = new int[i6];
                                while (i < i6) {
                                    iArr[i] = jo8Var.r[i >= i3 ? i + 1 : i];
                                    i++;
                                }
                                jo8Var.r = iArr;
                            }
                            if (jo8Var.E == charSequenceArr.length - 1) {
                                jo8Var.b.i((jo8Var.o0 + charSequenceArr.length) - 1);
                            }
                            ue9 L = jo8Var.c.L(b - 1);
                            EditTextBoldCursor textView = mo8Var.getTextView();
                            if (L != null) {
                                View view2 = L.a;
                                if (view2 instanceof mo8) {
                                    ((mo8) view2).getTextView().requestFocus();
                                    textView.clearFocus();
                                    jo8Var.k0();
                                    jo8Var.v0();
                                    jmbVar = jo8Var.R;
                                    if (jmbVar != null) {
                                        jmbVar.f();
                                        jo8Var.R.setDelegate(null);
                                    }
                                    jo8Var.b.g(jo8Var.q0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                pl.v1(textView);
                                jo8Var.m0(true);
                            } else if (jo8Var.C0) {
                                jo8Var.m0(true);
                            }
                            textView.clearFocus();
                            jo8Var.k0();
                            jo8Var.v0();
                            jmbVar = jo8Var.R;
                            if (jmbVar != null) {
                            }
                            jo8Var.b.g(jo8Var.q0);
                        }
                    }
                }
                break;
            case 22:
                ((xo8) obj).b(true);
                break;
            case 23:
                ((xo8) ((zn0) obj).c).b(true);
                break;
            case 24:
                ep8 ep8Var = (ep8) ((hp8) obj);
                jp8 jp8Var = ep8Var.e.s;
                ip8 ip8Var = (ip8) ep8Var.getTag(R.id.object_tag);
                if (ip8Var.b.size() > 15) {
                    boolean z = ip8Var.e;
                    ip8Var.e = !z;
                    if (!z) {
                        ip8Var.f = 10;
                    }
                    jp8Var.y0(ep8Var);
                    jp8Var.i1.X(true);
                    break;
                }
                break;
            case 25:
                PremiumPreviewFragment.u0();
                PremiumPreviewFragment.o0(((zr8) obj).k2, null, "profile", null);
                break;
            case 26:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                js8 js8Var = (js8) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                js8 js8Var2 = premiumPreviewFragment.f;
                if (js8Var2 != null && (tL_premiumSubscriptionOption = js8Var2.a) != null && tL_premiumSubscriptionOption.transaction != null) {
                    String str2 = bj0.h().f;
                    if (TextUtils.isEmpty(str2)) {
                        zf6.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        break;
                    } else {
                        dj0Var = new dj0();
                        dj0Var.b = str2;
                        dj0Var.a = (byte) 5;
                    }
                }
                PremiumPreviewFragment.o0(premiumPreviewFragment, js8Var, "settings", dj0Var);
                break;
            case 27:
                final ms8 ms8Var = (ms8) obj;
                o8 o8Var = ms8Var.H2;
                if (!o8Var.a.R) {
                    o8Var.b(true);
                    String str3 = ms8Var.I2;
                    final Object[] objArr = null == true ? 1 : 0;
                    fkc fkcVar2 = new fkc() { // from class: ls8
                        @Override // fkc
                        public final void a(Object obj2) {
                            byte b5 = objArr;
                            ms8 ms8Var2 = ms8Var;
                            byte b6 = 0;
                            switch (b5) {
                                case 0:
                                    ms8Var2.H2.b(false);
                                    ms8Var2.dismiss();
                                    pl.f3(new ks8(ms8Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    ms8Var2.H2.b(false);
                                    wn0.c((TLRPC.TL_error) obj2, (FrameLayout) ms8Var2.b, ms8Var2.H0, new ks8(ms8Var2, b6));
                                    break;
                            }
                        }
                    };
                    fkc fkcVar3 = new fkc() { // from class: ls8
                        @Override // fkc
                        public final void a(Object obj2) {
                            byte b5 = b3;
                            ms8 ms8Var2 = ms8Var;
                            byte b6 = 0;
                            switch (b5) {
                                case 0:
                                    ms8Var2.H2.b(false);
                                    ms8Var2.dismiss();
                                    pl.f3(new ks8(ms8Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    ms8Var2.H2.b(false);
                                    wn0.c((TLRPC.TL_error) obj2, (FrameLayout) ms8Var2.b, ms8Var2.H0, new ks8(ms8Var2, b6));
                                    break;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(nic.t0);
                    TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                    tL_payments_applyGiftCode.slug = str3;
                    connectionsManager.sendRequest(tL_payments_applyGiftCode, new fo0(fkcVar3, fkcVar2, null == true ? 1 : 0), 2);
                    break;
                }
                break;
            case 28:
                ((ps8) obj).dismiss();
                break;
            default:
                ys8 ys8Var = ((xs8) obj).y;
                if (ys8Var.r && (fkcVar = ys8Var.f) != null) {
                    fkcVar.a(5);
                    break;
                }
                break;
        }
    }
}
