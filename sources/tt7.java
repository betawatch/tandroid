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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tt7(Object obj, byte b) {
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
        xib xibVar;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        ngc ngcVar;
        byte b2 = this.a;
        tod todVar = null;
        int i = 0;
        final byte b3 = 1;
        Object obj = this.b;
        switch (b2) {
            case 0:
                ((tob) obj).setChecked(!r10.e.h);
                break;
            case 1:
                ((ox7) obj).onBackPressed();
                break;
            case 2:
                ((m85) obj).run();
                break;
            case 3:
                Pattern pattern = jj.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.S = xd6.M0(2131750545, null);
                alertDialog$Builder.a.U = xd6.M0(2131750544, null);
                alertDialog$Builder.j(xd6.M0(2131751998, null), null);
                alertDialog$Builder.a.show();
                break;
            case 4:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                byte b4 = passcodeActivity.y;
                if (b4 != 1) {
                    if (b4 == 2) {
                        passcodeActivity.t0();
                        break;
                    }
                } else if (!passcodeActivity.F) {
                    passcodeActivity.u0();
                    break;
                } else {
                    passcodeActivity.t0();
                    break;
                }
                break;
            case 5:
                x18 x18Var = (x18) obj;
                if (!x18Var.a.getAnimatedDrawable().l0) {
                    x18Var.a.getAnimatedDrawable().I(0, false, false);
                    x18Var.a.d();
                    break;
                }
                break;
            case 6:
                ((PasskeysActivity) obj).d0(view);
                break;
            case 7:
                c48 c48Var = (c48) obj;
                if (!c48Var.K) {
                    int i2 = c48Var.N;
                    if ((i2 != 4 || c48Var.M != 2) && i2 != 0) {
                        c48Var.s();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + c48Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + c48Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + c48Var.L);
                            c48Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            jj.r0(c48Var.R, null, xd6.M0(2131747922, null), null);
                            return;
                        }
                    }
                }
                break;
            case 8:
                ((jgb) obj).S();
                break;
            case 9:
                ((ba8) obj).dismiss();
                break;
            case 10:
                bb8 bb8Var = (bb8) obj;
                cv1 cv1Var = bb8Var.I;
                if (cv1Var != null && cv1Var.V7()) {
                    jj.I(bb8Var.getParentActivity(), cv1Var.a(), new xa8(bb8Var, (byte) 3));
                    break;
                } else {
                    bb8Var.Z(bb8Var.b, bb8Var.c, true, 0);
                    bb8Var.finishFragment();
                    break;
                }
            case 11:
                qb8 qb8Var = (qb8) obj;
                qb8Var.d = qb8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                qb8Var.b(true);
                qb8Var.c.onClick(qb8Var);
                break;
            case 12:
                qb8 qb8Var2 = (qb8) view;
                int intValue = ((Integer) qb8Var2.getTag()).intValue();
                hc8 hc8Var = (hc8) ((s20) obj).e;
                if (intValue == hc8Var.E) {
                    hc8Var.O = qb8Var2.getCurrentColor();
                } else {
                    hc8Var.P = qb8Var2.getCurrentColor();
                }
                ug4 ug4Var = hc8Var.m0;
                if (ug4Var != null) {
                    ug4Var.b(false, false, false);
                }
                hc8Var.e();
                break;
            case 13:
                qc8 qc8Var = (qc8) obj;
                cv1 cv1Var2 = qc8Var.V;
                if (cv1Var2 != null && cv1Var2.V7()) {
                    jj.I(qc8Var.getParentActivity(), cv1Var2.a(), new ic8(qc8Var, b3));
                    break;
                } else {
                    qc8Var.i0(0, true);
                    break;
                }
                break;
            case 14:
                tc8 tc8Var = (tc8) obj;
                sc8 sc8Var = tc8Var.d;
                if (sc8Var != null) {
                    ((bb8) ((s20) ((o28) sc8Var).b).e).Y(tc8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 15:
                bg8 bg8Var = (bg8) obj;
                if (bg8Var != null) {
                    bg8Var.z(0, hl.M(64.0f), false);
                    break;
                }
                break;
            case 16:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((s20) obj).e;
                int indexOf = photoViewer.g7.indexOf(tag);
                mg8 mg8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = mg8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.q1.s(R);
                        if (R == 0) {
                            photoViewer.q1.g(0);
                        }
                        photoViewer.O2();
                        break;
                    }
                } else {
                    int D = mg8Var.D(indexOf, photoViewer.l0());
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
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((xg8) obj).a.E.url)));
                break;
            case 18:
                ((jh8) obj).s.getSwipeBack().b(true);
                break;
            case 19:
                ((in1) obj).run();
                break;
            case 20:
                hl8 hl8Var = (hl8) obj;
                boolean[] zArr = hl8Var.x;
                CharSequence[] charSequenceArr = hl8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    kl8 kl8Var = (kl8) view.getParent();
                    ub9 H = hl8Var.c.H(kl8Var);
                    if (H != null && (b = H.b()) != -1) {
                        int i3 = b - hl8Var.o0;
                        if (hl8Var.J && i3 < hl8Var.y) {
                            int i4 = -hl8Var.P;
                            hl8Var.P = i4;
                            hl.B3(i4, kl8Var, null);
                            yw0.E.a();
                            break;
                        } else {
                            hl8Var.b.s(b);
                            int i5 = i3 + 1;
                            System.arraycopy(charSequenceArr, i5, charSequenceArr, i3, (charSequenceArr.length - 1) - i3);
                            System.arraycopy(zArr, i5, zArr, i3, (zArr.length - 1) - i3);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i6 = hl8Var.E - 1;
                            hl8Var.E = i6;
                            if (hl8Var.r != null) {
                                int[] iArr = new int[i6];
                                while (i < i6) {
                                    iArr[i] = hl8Var.r[i >= i3 ? i + 1 : i];
                                    i++;
                                }
                                hl8Var.r = iArr;
                            }
                            if (hl8Var.E == charSequenceArr.length - 1) {
                                hl8Var.b.i((hl8Var.o0 + charSequenceArr.length) - 1);
                            }
                            ub9 L = hl8Var.c.L(b - 1);
                            EditTextBoldCursor textView = kl8Var.getTextView();
                            if (L != null) {
                                View view2 = L.a;
                                if (view2 instanceof kl8) {
                                    ((kl8) view2).getTextView().requestFocus();
                                    textView.clearFocus();
                                    hl8Var.j0();
                                    hl8Var.u0();
                                    xibVar = hl8Var.R;
                                    if (xibVar != null) {
                                        xibVar.f();
                                        hl8Var.R.setDelegate(null);
                                    }
                                    hl8Var.b.g(hl8Var.q0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                hl.u1(textView);
                                hl8Var.l0(true);
                            } else if (hl8Var.C0) {
                                hl8Var.l0(true);
                            }
                            textView.clearFocus();
                            hl8Var.j0();
                            hl8Var.u0();
                            xibVar = hl8Var.R;
                            if (xibVar != null) {
                            }
                            hl8Var.b.g(hl8Var.q0);
                        }
                    }
                }
                break;
            case 21:
                ((ul8) obj).b(true);
                break;
            case 22:
                ((ul8) ((bn0) obj).c).b(true);
                break;
            case 23:
                bm8 bm8Var = (bm8) ((em8) obj);
                gm8 gm8Var = bm8Var.e.s;
                fm8 fm8Var = (fm8) bm8Var.getTag(R.id.object_tag);
                if (fm8Var.b.size() > 15) {
                    boolean z = fm8Var.e;
                    fm8Var.e = !z;
                    if (!z) {
                        fm8Var.f = 10;
                    }
                    gm8Var.E0(bm8Var);
                    gm8Var.m1.X(true);
                    break;
                }
                break;
            case 24:
                PremiumPreviewFragment.t0();
                PremiumPreviewFragment.n0(((wo8) obj).o2, null, "profile", null);
                break;
            case 25:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                gp8 gp8Var = (gp8) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                gp8 gp8Var2 = premiumPreviewFragment.f;
                if (gp8Var2 != null && (tL_premiumSubscriptionOption = gp8Var2.a) != null && tL_premiumSubscriptionOption.transaction != null) {
                    String str2 = di0.h().f;
                    if (TextUtils.isEmpty(str2)) {
                        wd6.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        break;
                    } else {
                        todVar = new tod();
                        todVar.b = str2;
                        todVar.a = (byte) 5;
                    }
                }
                PremiumPreviewFragment.n0(premiumPreviewFragment, gp8Var, "settings", todVar);
                break;
            case 26:
                final jp8 jp8Var = (jp8) obj;
                n8 n8Var = jp8Var.L2;
                if (!n8Var.a.R) {
                    n8Var.b(true);
                    String str3 = jp8Var.M2;
                    final Object[] objArr = null == true ? 1 : 0;
                    ngc ngcVar2 = new ngc() { // from class: ip8
                        @Override // ngc
                        public final void a(Object obj2) {
                            byte b5 = objArr;
                            jp8 jp8Var2 = jp8Var;
                            byte b6 = 0;
                            switch (b5) {
                                case 0:
                                    jp8Var2.L2.b(false);
                                    jp8Var2.dismiss();
                                    hl.e3(new hp8(jp8Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    jp8Var2.L2.b(false);
                                    ym0.c((TLRPC.TL_error) obj2, (FrameLayout) jp8Var2.b, jp8Var2.J0, new hp8(jp8Var2, b6));
                                    break;
                            }
                        }
                    };
                    ngc ngcVar3 = new ngc() { // from class: ip8
                        @Override // ngc
                        public final void a(Object obj2) {
                            byte b5 = b3;
                            jp8 jp8Var2 = jp8Var;
                            byte b6 = 0;
                            switch (b5) {
                                case 0:
                                    jp8Var2.L2.b(false);
                                    jp8Var2.dismiss();
                                    hl.e3(new hp8(jp8Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    jp8Var2.L2.b(false);
                                    ym0.c((TLRPC.TL_error) obj2, (FrameLayout) jp8Var2.b, jp8Var2.J0, new hp8(jp8Var2, b6));
                                    break;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(wec.t0);
                    TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                    tL_payments_applyGiftCode.slug = str3;
                    connectionsManager.sendRequest(tL_payments_applyGiftCode, new hn0(ngcVar3, ngcVar2, null == true ? 1 : 0), 2);
                    break;
                }
                break;
            case 27:
                ((mp8) obj).dismiss();
                break;
            case 28:
                vp8 vp8Var = ((up8) obj).y;
                if (vp8Var.r && (ngcVar = vp8Var.f) != null) {
                    ngcVar.a(5);
                    break;
                }
                break;
            default:
                PrivacyControlActivity privacyControlActivity = ((zq8) obj).d;
                privacyControlActivity.showDialog(new io8((e) privacyControlActivity, 27, false));
                break;
        }
    }
}
