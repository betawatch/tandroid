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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nv7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nv7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b6  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int b;
        vkb vkbVar;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        pic picVar;
        byte b2 = this.a;
        cj0 cj0Var = null;
        int i = 0;
        final byte b3 = 1;
        Object obj = this.b;
        switch (b2) {
            case 0:
                ((tqb) obj).setChecked(!r10.e.h);
                break;
            case 1:
                ((iz7) obj).onBackPressed();
                break;
            case 2:
                ((da5) obj).run();
                break;
            case 3:
                Pattern pattern = qj.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.S = of6.M0(2131750545, null);
                alertDialog$Builder.a.U = of6.M0(2131750544, null);
                alertDialog$Builder.j(of6.M0(2131751998, null), null);
                alertDialog$Builder.a.show();
                break;
            case 4:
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
            case 5:
                q38 q38Var = (q38) obj;
                if (!q38Var.a.getAnimatedDrawable().l0) {
                    q38Var.a.getAnimatedDrawable().J(0, false, false);
                    q38Var.a.d();
                    break;
                }
                break;
            case 6:
                ((PasskeysActivity) obj).e0(view);
                break;
            case 7:
                w58 w58Var = (w58) obj;
                if (!w58Var.K) {
                    int i2 = w58Var.N;
                    if ((i2 != 4 || w58Var.M != 2) && i2 != 0) {
                        w58Var.s();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + w58Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + w58Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + w58Var.L);
                            w58Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            qj.r0(w58Var.R, null, of6.M0(2131747917, null), null);
                            return;
                        }
                    }
                }
                break;
            case 8:
                ((gib) obj).S();
                break;
            case 9:
                ((vb8) obj).dismiss();
                break;
            case 10:
                vc8 vc8Var = (vc8) obj;
                bw1 bw1Var = vc8Var.I;
                if (bw1Var != null && bw1Var.W7()) {
                    qj.J(vc8Var.getParentActivity(), bw1Var.a(), new rc8(vc8Var, (byte) 3));
                    break;
                } else {
                    vc8Var.a0(vc8Var.b, vc8Var.c, true, 0);
                    vc8Var.finishFragment();
                    break;
                }
            case 11:
                kd8 kd8Var = (kd8) obj;
                kd8Var.d = kd8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                kd8Var.b(true);
                kd8Var.c.onClick(kd8Var);
                break;
            case 12:
                kd8 kd8Var2 = (kd8) view;
                int intValue = ((Integer) kd8Var2.getTag()).intValue();
                be8 be8Var = (be8) ((p30) obj).e;
                if (intValue == be8Var.E) {
                    be8Var.O = kd8Var2.getCurrentColor();
                } else {
                    be8Var.P = kd8Var2.getCurrentColor();
                }
                li4 li4Var = be8Var.m0;
                if (li4Var != null) {
                    li4Var.b(false, false, false);
                }
                be8Var.d();
                break;
            case 13:
                je8 je8Var = (je8) obj;
                bw1 bw1Var2 = je8Var.V;
                if (bw1Var2 != null && bw1Var2.W7()) {
                    qj.J(je8Var.getParentActivity(), bw1Var2.a(), new ce8(je8Var, b3));
                    break;
                } else {
                    je8Var.j0(0, true);
                    break;
                }
                break;
            case 14:
                me8 me8Var = (me8) obj;
                le8 le8Var = me8Var.d;
                if (le8Var != null) {
                    ((vc8) ((p30) ((h48) le8Var).b).e).Z(me8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 15:
                vh8 vh8Var = (vh8) obj;
                if (vh8Var != null) {
                    vh8Var.z(0, ol.M(64.0f), false);
                    break;
                }
                break;
            case 16:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((p30) obj).e;
                int indexOf = photoViewer.g7.indexOf(tag);
                gi8 gi8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = gi8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.q1.s(R);
                        if (R == 0) {
                            photoViewer.q1.g(0);
                        }
                        photoViewer.O2();
                        break;
                    }
                } else {
                    int D = gi8Var.D(indexOf, photoViewer.l0());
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
            case 17:
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((ri8) obj).a.E.url)));
                break;
            case 18:
                ((dj8) obj).s.getSwipeBack().b(true);
                break;
            case 19:
                ((ho1) obj).run();
                break;
            case 20:
                bn8 bn8Var = (bn8) obj;
                boolean[] zArr = bn8Var.x;
                CharSequence[] charSequenceArr = bn8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    en8 en8Var = (en8) view.getParent();
                    od9 H = bn8Var.c.H(en8Var);
                    if (H != null && (b = H.b()) != -1) {
                        int i3 = b - bn8Var.o0;
                        if (bn8Var.J && i3 < bn8Var.y) {
                            int i4 = -bn8Var.P;
                            bn8Var.P = i4;
                            ol.B3(i4, en8Var, null);
                            vx0.E.a();
                            break;
                        } else {
                            bn8Var.b.s(b);
                            int i5 = i3 + 1;
                            System.arraycopy(charSequenceArr, i5, charSequenceArr, i3, (charSequenceArr.length - 1) - i3);
                            System.arraycopy(zArr, i5, zArr, i3, (zArr.length - 1) - i3);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i6 = bn8Var.E - 1;
                            bn8Var.E = i6;
                            if (bn8Var.r != null) {
                                int[] iArr = new int[i6];
                                while (i < i6) {
                                    iArr[i] = bn8Var.r[i >= i3 ? i + 1 : i];
                                    i++;
                                }
                                bn8Var.r = iArr;
                            }
                            if (bn8Var.E == charSequenceArr.length - 1) {
                                bn8Var.b.i((bn8Var.o0 + charSequenceArr.length) - 1);
                            }
                            od9 L = bn8Var.c.L(b - 1);
                            EditTextBoldCursor textView = en8Var.getTextView();
                            if (L != null) {
                                View view2 = L.a;
                                if (view2 instanceof en8) {
                                    ((en8) view2).getTextView().requestFocus();
                                    textView.clearFocus();
                                    bn8Var.k0();
                                    bn8Var.v0();
                                    vkbVar = bn8Var.R;
                                    if (vkbVar != null) {
                                        vkbVar.f();
                                        bn8Var.R.setDelegate(null);
                                    }
                                    bn8Var.b.g(bn8Var.q0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                ol.u1(textView);
                                bn8Var.m0(true);
                            } else if (bn8Var.C0) {
                                bn8Var.m0(true);
                            }
                            textView.clearFocus();
                            bn8Var.k0();
                            bn8Var.v0();
                            vkbVar = bn8Var.R;
                            if (vkbVar != null) {
                            }
                            bn8Var.b.g(bn8Var.q0);
                        }
                    }
                }
                break;
            case 21:
                ((on8) obj).b(true);
                break;
            case 22:
                ((on8) ((yn0) obj).c).b(true);
                break;
            case 23:
                vn8 vn8Var = (vn8) ((yn8) obj);
                ao8 ao8Var = vn8Var.e.s;
                zn8 zn8Var = (zn8) vn8Var.getTag(R.id.object_tag);
                if (zn8Var.b.size() > 15) {
                    boolean z = zn8Var.e;
                    zn8Var.e = !z;
                    if (!z) {
                        zn8Var.f = 10;
                    }
                    ao8Var.y0(vn8Var);
                    ao8Var.i1.X(true);
                    break;
                }
                break;
            case 24:
                PremiumPreviewFragment.u0();
                PremiumPreviewFragment.o0(((pq8) obj).k2, null, "profile", null);
                break;
            case 25:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                zq8 zq8Var = (zq8) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                zq8 zq8Var2 = premiumPreviewFragment.f;
                if (zq8Var2 != null && (tL_premiumSubscriptionOption = zq8Var2.a) != null && tL_premiumSubscriptionOption.transaction != null) {
                    String str2 = aj0.h().f;
                    if (TextUtils.isEmpty(str2)) {
                        nf6.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        break;
                    } else {
                        cj0Var = new cj0();
                        cj0Var.b = str2;
                        cj0Var.a = (byte) 5;
                    }
                }
                PremiumPreviewFragment.o0(premiumPreviewFragment, zq8Var, "settings", cj0Var);
                break;
            case 26:
                final cr8 cr8Var = (cr8) obj;
                n8 n8Var = cr8Var.H2;
                if (!n8Var.a.R) {
                    n8Var.b(true);
                    String str3 = cr8Var.I2;
                    final Object[] objArr = null == true ? 1 : 0;
                    pic picVar2 = new pic() { // from class: br8
                        @Override // pic
                        public final void a(Object obj2) {
                            byte b5 = objArr;
                            cr8 cr8Var2 = cr8Var;
                            byte b6 = 0;
                            switch (b5) {
                                case 0:
                                    cr8Var2.H2.b(false);
                                    cr8Var2.dismiss();
                                    ol.e3(new ar8(cr8Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    cr8Var2.H2.b(false);
                                    vn0.c((TLRPC.TL_error) obj2, (FrameLayout) cr8Var2.b, cr8Var2.H0, new ar8(cr8Var2, b6));
                                    break;
                            }
                        }
                    };
                    pic picVar3 = new pic() { // from class: br8
                        @Override // pic
                        public final void a(Object obj2) {
                            byte b5 = b3;
                            cr8 cr8Var2 = cr8Var;
                            byte b6 = 0;
                            switch (b5) {
                                case 0:
                                    cr8Var2.H2.b(false);
                                    cr8Var2.dismiss();
                                    ol.e3(new ar8(cr8Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    cr8Var2.H2.b(false);
                                    vn0.c((TLRPC.TL_error) obj2, (FrameLayout) cr8Var2.b, cr8Var2.H0, new ar8(cr8Var2, b6));
                                    break;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(xgc.t0);
                    TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                    tL_payments_applyGiftCode.slug = str3;
                    connectionsManager.sendRequest(tL_payments_applyGiftCode, new eo0(picVar3, picVar2, null == true ? 1 : 0), 2);
                    break;
                }
                break;
            case 27:
                ((fr8) obj).dismiss();
                break;
            case 28:
                or8 or8Var = ((nr8) obj).y;
                if (or8Var.r && (picVar = or8Var.f) != null) {
                    picVar.a(5);
                    break;
                }
                break;
            default:
                PrivacyControlActivity privacyControlActivity = ((ts8) obj).d;
                privacyControlActivity.showDialog(new cq8((e) privacyControlActivity, 27, false));
                break;
        }
    }
}
