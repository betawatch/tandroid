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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ov7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ov7(Object obj, byte b) {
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
        wkb wkbVar;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        qic qicVar;
        byte b2 = this.a;
        cj0 cj0Var = null;
        int i = 0;
        final byte b3 = 1;
        Object obj = this.b;
        switch (b2) {
            case 0:
                ((uqb) obj).setChecked(!r10.e.h);
                break;
            case 1:
                ((jz7) obj).onBackPressed();
                break;
            case 2:
                ((ea5) obj).run();
                break;
            case 3:
                Pattern pattern = qj.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.S = pf6.M0(2131750545, null);
                alertDialog$Builder.a.U = pf6.M0(2131750544, null);
                alertDialog$Builder.j(pf6.M0(2131751998, null), null);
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
                r38 r38Var = (r38) obj;
                if (!r38Var.a.getAnimatedDrawable().l0) {
                    r38Var.a.getAnimatedDrawable().I(0, false, false);
                    r38Var.a.d();
                    break;
                }
                break;
            case 6:
                ((PasskeysActivity) obj).e0(view);
                break;
            case 7:
                x58 x58Var = (x58) obj;
                if (!x58Var.K) {
                    int i2 = x58Var.N;
                    if ((i2 != 4 || x58Var.M != 2) && i2 != 0) {
                        x58Var.s();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + x58Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + x58Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + x58Var.L);
                            x58Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            qj.r0(x58Var.R, null, pf6.M0(2131747917, null), null);
                            return;
                        }
                    }
                }
                break;
            case 8:
                ((hib) obj).S();
                break;
            case 9:
                ((wb8) obj).dismiss();
                break;
            case 10:
                wc8 wc8Var = (wc8) obj;
                bw1 bw1Var = wc8Var.I;
                if (bw1Var != null && bw1Var.W7()) {
                    qj.J(wc8Var.getParentActivity(), bw1Var.a(), new sc8(wc8Var, (byte) 3));
                    break;
                } else {
                    wc8Var.a0(wc8Var.b, wc8Var.c, true, 0);
                    wc8Var.finishFragment();
                    break;
                }
            case 11:
                ld8 ld8Var = (ld8) obj;
                ld8Var.d = ld8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                ld8Var.b(true);
                ld8Var.c.onClick(ld8Var);
                break;
            case 12:
                ld8 ld8Var2 = (ld8) view;
                int intValue = ((Integer) ld8Var2.getTag()).intValue();
                ce8 ce8Var = (ce8) ((p30) obj).e;
                if (intValue == ce8Var.E) {
                    ce8Var.O = ld8Var2.getCurrentColor();
                } else {
                    ce8Var.P = ld8Var2.getCurrentColor();
                }
                mi4 mi4Var = ce8Var.m0;
                if (mi4Var != null) {
                    mi4Var.b(false, false, false);
                }
                ce8Var.d();
                break;
            case 13:
                ke8 ke8Var = (ke8) obj;
                bw1 bw1Var2 = ke8Var.V;
                if (bw1Var2 != null && bw1Var2.W7()) {
                    qj.J(ke8Var.getParentActivity(), bw1Var2.a(), new de8(ke8Var, b3));
                    break;
                } else {
                    ke8Var.j0(0, true);
                    break;
                }
                break;
            case 14:
                ne8 ne8Var = (ne8) obj;
                me8 me8Var = ne8Var.d;
                if (me8Var != null) {
                    ((wc8) ((p30) ((i48) me8Var).b).e).Z(ne8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 15:
                wh8 wh8Var = (wh8) obj;
                if (wh8Var != null) {
                    wh8Var.z(0, ol.M(64.0f), false);
                    break;
                }
                break;
            case 16:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((p30) obj).e;
                int indexOf = photoViewer.g7.indexOf(tag);
                hi8 hi8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = hi8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.q1.s(R);
                        if (R == 0) {
                            photoViewer.q1.g(0);
                        }
                        photoViewer.O2();
                        break;
                    }
                } else {
                    int D = hi8Var.D(indexOf, photoViewer.l0());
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
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((si8) obj).a.E.url)));
                break;
            case 18:
                ((ej8) obj).s.getSwipeBack().b(true);
                break;
            case 19:
                ((ho1) obj).run();
                break;
            case 20:
                cn8 cn8Var = (cn8) obj;
                boolean[] zArr = cn8Var.x;
                CharSequence[] charSequenceArr = cn8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    fn8 fn8Var = (fn8) view.getParent();
                    pd9 H = cn8Var.c.H(fn8Var);
                    if (H != null && (b = H.b()) != -1) {
                        int i3 = b - cn8Var.o0;
                        if (cn8Var.J && i3 < cn8Var.y) {
                            int i4 = -cn8Var.P;
                            cn8Var.P = i4;
                            ol.B3(i4, fn8Var, null);
                            vx0.E.a();
                            break;
                        } else {
                            cn8Var.b.s(b);
                            int i5 = i3 + 1;
                            System.arraycopy(charSequenceArr, i5, charSequenceArr, i3, (charSequenceArr.length - 1) - i3);
                            System.arraycopy(zArr, i5, zArr, i3, (zArr.length - 1) - i3);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i6 = cn8Var.E - 1;
                            cn8Var.E = i6;
                            if (cn8Var.r != null) {
                                int[] iArr = new int[i6];
                                while (i < i6) {
                                    iArr[i] = cn8Var.r[i >= i3 ? i + 1 : i];
                                    i++;
                                }
                                cn8Var.r = iArr;
                            }
                            if (cn8Var.E == charSequenceArr.length - 1) {
                                cn8Var.b.i((cn8Var.o0 + charSequenceArr.length) - 1);
                            }
                            pd9 L = cn8Var.c.L(b - 1);
                            EditTextBoldCursor textView = fn8Var.getTextView();
                            if (L != null) {
                                View view2 = L.a;
                                if (view2 instanceof fn8) {
                                    ((fn8) view2).getTextView().requestFocus();
                                    textView.clearFocus();
                                    cn8Var.k0();
                                    cn8Var.v0();
                                    wkbVar = cn8Var.R;
                                    if (wkbVar != null) {
                                        wkbVar.f();
                                        cn8Var.R.setDelegate(null);
                                    }
                                    cn8Var.b.g(cn8Var.q0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                ol.u1(textView);
                                cn8Var.m0(true);
                            } else if (cn8Var.C0) {
                                cn8Var.m0(true);
                            }
                            textView.clearFocus();
                            cn8Var.k0();
                            cn8Var.v0();
                            wkbVar = cn8Var.R;
                            if (wkbVar != null) {
                            }
                            cn8Var.b.g(cn8Var.q0);
                        }
                    }
                }
                break;
            case 21:
                ((pn8) obj).b(true);
                break;
            case 22:
                ((pn8) ((yn0) obj).c).b(true);
                break;
            case 23:
                wn8 wn8Var = (wn8) ((zn8) obj);
                bo8 bo8Var = wn8Var.e.s;
                ao8 ao8Var = (ao8) wn8Var.getTag(R.id.object_tag);
                if (ao8Var.b.size() > 15) {
                    boolean z = ao8Var.e;
                    ao8Var.e = !z;
                    if (!z) {
                        ao8Var.f = 10;
                    }
                    bo8Var.y0(wn8Var);
                    bo8Var.i1.X(true);
                    break;
                }
                break;
            case 24:
                PremiumPreviewFragment.u0();
                PremiumPreviewFragment.o0(((qq8) obj).k2, null, "profile", null);
                break;
            case 25:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                ar8 ar8Var = (ar8) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                ar8 ar8Var2 = premiumPreviewFragment.f;
                if (ar8Var2 != null && (tL_premiumSubscriptionOption = ar8Var2.a) != null && tL_premiumSubscriptionOption.transaction != null) {
                    String str2 = aj0.h().f;
                    if (TextUtils.isEmpty(str2)) {
                        of6.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        break;
                    } else {
                        cj0Var = new cj0();
                        cj0Var.b = str2;
                        cj0Var.a = (byte) 5;
                    }
                }
                PremiumPreviewFragment.o0(premiumPreviewFragment, ar8Var, "settings", cj0Var);
                break;
            case 26:
                final dr8 dr8Var = (dr8) obj;
                n8 n8Var = dr8Var.H2;
                if (!n8Var.a.R) {
                    n8Var.b(true);
                    String str3 = dr8Var.I2;
                    final Object[] objArr = null == true ? 1 : 0;
                    qic qicVar2 = new qic() { // from class: cr8
                        @Override // qic
                        public final void a(Object obj2) {
                            byte b5 = objArr;
                            dr8 dr8Var2 = dr8Var;
                            byte b6 = 0;
                            switch (b5) {
                                case 0:
                                    dr8Var2.H2.b(false);
                                    dr8Var2.dismiss();
                                    ol.e3(new br8(dr8Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    dr8Var2.H2.b(false);
                                    vn0.c((TLRPC.TL_error) obj2, (FrameLayout) dr8Var2.b, dr8Var2.H0, new br8(dr8Var2, b6));
                                    break;
                            }
                        }
                    };
                    qic qicVar3 = new qic() { // from class: cr8
                        @Override // qic
                        public final void a(Object obj2) {
                            byte b5 = b3;
                            dr8 dr8Var2 = dr8Var;
                            byte b6 = 0;
                            switch (b5) {
                                case 0:
                                    dr8Var2.H2.b(false);
                                    dr8Var2.dismiss();
                                    ol.e3(new br8(dr8Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    dr8Var2.H2.b(false);
                                    vn0.c((TLRPC.TL_error) obj2, (FrameLayout) dr8Var2.b, dr8Var2.H0, new br8(dr8Var2, b6));
                                    break;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ygc.t0);
                    TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                    tL_payments_applyGiftCode.slug = str3;
                    connectionsManager.sendRequest(tL_payments_applyGiftCode, new eo0(qicVar3, qicVar2, null == true ? 1 : 0), 2);
                    break;
                }
                break;
            case 27:
                ((gr8) obj).dismiss();
                break;
            case 28:
                pr8 pr8Var = ((or8) obj).y;
                if (pr8Var.r && (qicVar = pr8Var.f) != null) {
                    qicVar.a(5);
                    break;
                }
                break;
            default:
                PrivacyControlActivity privacyControlActivity = ((us8) obj).d;
                privacyControlActivity.showDialog(new dq8((e) privacyControlActivity, 27, false));
                break;
        }
    }
}
