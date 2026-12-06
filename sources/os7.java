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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class os7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ os7(Object obj, byte b) {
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
        rmb rmbVar;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        mkc mkcVar;
        byte b2 = this.a;
        ij0 ij0Var = null;
        int i = 0;
        final byte b3 = 1;
        Object obj = this.b;
        switch (b2) {
            case 0:
                ((ss7) obj).k0();
                break;
            case 1:
                ((osb) obj).setChecked(!r10.e.h);
                break;
            case 2:
                ((y08) obj).onBackPressed();
                break;
            case 3:
                ((ta5) obj).run();
                break;
            case 4:
                Pattern pattern = xj.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.S = fg6.M0(2131750546, null);
                alertDialog$Builder.a.U = fg6.M0(2131750545, null);
                alertDialog$Builder.j(fg6.M0(2131751999, null), null);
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
                g58 g58Var = (g58) obj;
                if (!g58Var.a.getAnimatedDrawable().l0) {
                    g58Var.a.getAnimatedDrawable().J(0, false, false);
                    g58Var.a.d();
                    break;
                }
                break;
            case 7:
                ((PasskeysActivity) obj).e0(view);
                break;
            case 8:
                n78 n78Var = (n78) obj;
                if (!n78Var.K) {
                    int i2 = n78Var.N;
                    if ((i2 != 4 || n78Var.M != 2) && i2 != 0) {
                        n78Var.s();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + n78Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + n78Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + n78Var.L);
                            n78Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            xj.r0(n78Var.R, null, fg6.M0(2131747878, null), null);
                            return;
                        }
                    }
                }
                break;
            case 9:
                ((dkb) obj).S();
                break;
            case 10:
                ((ld8) obj).dismiss();
                break;
            case 11:
                le8 le8Var = (le8) obj;
                gw1 gw1Var = le8Var.I;
                if (gw1Var != null && gw1Var.W7()) {
                    xj.J(le8Var.getParentActivity(), gw1Var.a(), new he8(le8Var, (byte) 3));
                    break;
                } else {
                    le8Var.a0(le8Var.b, le8Var.c, true, 0);
                    le8Var.finishFragment();
                    break;
                }
            case 12:
                af8 af8Var = (af8) obj;
                af8Var.d = af8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                af8Var.b(true);
                af8Var.c.onClick(af8Var);
                break;
            case 13:
                af8 af8Var2 = (af8) view;
                int intValue = ((Integer) af8Var2.getTag()).intValue();
                rf8 rf8Var = (rf8) ((v30) obj).e;
                if (intValue == rf8Var.E) {
                    rf8Var.O = af8Var2.getCurrentColor();
                } else {
                    rf8Var.P = af8Var2.getCurrentColor();
                }
                zi4 zi4Var = rf8Var.m0;
                if (zi4Var != null) {
                    zi4Var.b(false, false, false);
                }
                rf8Var.d();
                break;
            case 14:
                zf8 zf8Var = (zf8) obj;
                gw1 gw1Var2 = zf8Var.V;
                if (gw1Var2 != null && gw1Var2.W7()) {
                    xj.J(zf8Var.getParentActivity(), gw1Var2.a(), new sf8(zf8Var, b3));
                    break;
                } else {
                    zf8Var.j0(0, true);
                    break;
                }
                break;
            case 15:
                cg8 cg8Var = (cg8) obj;
                bg8 bg8Var = cg8Var.d;
                if (bg8Var != null) {
                    ((le8) ((v30) ((z58) bg8Var).b).e).Z(cg8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 16:
                lj8 lj8Var = (lj8) obj;
                if (lj8Var != null) {
                    lj8Var.z(0, ul.M(64.0f), false);
                    break;
                }
                break;
            case 17:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((v30) obj).e;
                int indexOf = photoViewer.g7.indexOf(tag);
                wj8 wj8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = wj8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.q1.r(R);
                        if (R == 0) {
                            photoViewer.q1.g(0);
                        }
                        photoViewer.O2();
                        break;
                    }
                } else {
                    int D = wj8Var.D(indexOf, photoViewer.l0());
                    boolean w = photoViewer.d.w(indexOf);
                    if (indexOf == photoViewer.O4) {
                        photoViewer.O0.b(w, true);
                    }
                    if (D >= 0) {
                        photoViewer.q1.r(D);
                        if (D == 0) {
                            photoViewer.q1.g(0);
                        }
                    }
                    photoViewer.O2();
                    break;
                }
                break;
            case 18:
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((ik8) obj).a.E.url)));
                break;
            case 19:
                ((tk8) obj).s.getSwipeBack().b(true);
                break;
            case 20:
                ((no1) obj).run();
                break;
            case 21:
                qo8 qo8Var = (qo8) obj;
                boolean[] zArr = qo8Var.x;
                CharSequence[] charSequenceArr = qo8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    to8 to8Var = (to8) view.getParent();
                    ef9 H = qo8Var.c.H(to8Var);
                    if (H != null && (b = H.b()) != -1) {
                        int i3 = b - qo8Var.o0;
                        if (qo8Var.J && i3 < qo8Var.y) {
                            int i4 = -qo8Var.P;
                            qo8Var.P = i4;
                            ul.C3(i4, to8Var, null);
                            by0.E.a();
                            break;
                        } else {
                            qo8Var.b.r(b);
                            int i5 = i3 + 1;
                            System.arraycopy(charSequenceArr, i5, charSequenceArr, i3, (charSequenceArr.length - 1) - i3);
                            System.arraycopy(zArr, i5, zArr, i3, (zArr.length - 1) - i3);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i6 = qo8Var.E - 1;
                            qo8Var.E = i6;
                            if (qo8Var.r != null) {
                                int[] iArr = new int[i6];
                                while (i < i6) {
                                    iArr[i] = qo8Var.r[i >= i3 ? i + 1 : i];
                                    i++;
                                }
                                qo8Var.r = iArr;
                            }
                            if (qo8Var.E == charSequenceArr.length - 1) {
                                qo8Var.b.i((qo8Var.o0 + charSequenceArr.length) - 1);
                            }
                            ef9 L = qo8Var.c.L(b - 1);
                            EditTextBoldCursor textView = to8Var.getTextView();
                            if (L != null) {
                                View view2 = L.a;
                                if (view2 instanceof to8) {
                                    ((to8) view2).getTextView().requestFocus();
                                    textView.clearFocus();
                                    qo8Var.k0();
                                    qo8Var.v0();
                                    rmbVar = qo8Var.R;
                                    if (rmbVar != null) {
                                        rmbVar.f();
                                        qo8Var.R.setDelegate(null);
                                    }
                                    qo8Var.b.g(qo8Var.q0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                ul.v1(textView);
                                qo8Var.m0(true);
                            } else if (qo8Var.C0) {
                                qo8Var.m0(true);
                            }
                            textView.clearFocus();
                            qo8Var.k0();
                            qo8Var.v0();
                            rmbVar = qo8Var.R;
                            if (rmbVar != null) {
                            }
                            qo8Var.b.g(qo8Var.q0);
                        }
                    }
                }
                break;
            case 22:
                ((fp8) obj).b(true);
                break;
            case 23:
                ((fp8) ((eo0) obj).c).b(true);
                break;
            case 24:
                mp8 mp8Var = (mp8) ((pp8) obj);
                rp8 rp8Var = mp8Var.e.s;
                qp8 qp8Var = (qp8) mp8Var.getTag(R.id.object_tag);
                if (qp8Var.b.size() > 15) {
                    boolean z = qp8Var.e;
                    qp8Var.e = !z;
                    if (!z) {
                        qp8Var.f = 10;
                    }
                    rp8Var.y0(mp8Var);
                    rp8Var.i1.X(true);
                    break;
                }
                break;
            case 25:
                PremiumPreviewFragment.u0();
                PremiumPreviewFragment.o0(((gs8) obj).k2, null, "profile", null);
                break;
            case 26:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                qs8 qs8Var = (qs8) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                qs8 qs8Var2 = premiumPreviewFragment.f;
                if (qs8Var2 != null && (tL_premiumSubscriptionOption = qs8Var2.a) != null && tL_premiumSubscriptionOption.transaction != null) {
                    String str2 = gj0.h().f;
                    if (TextUtils.isEmpty(str2)) {
                        eg6.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        break;
                    } else {
                        ij0Var = new ij0();
                        ij0Var.b = str2;
                        ij0Var.a = (byte) 5;
                    }
                }
                PremiumPreviewFragment.o0(premiumPreviewFragment, qs8Var, "settings", ij0Var);
                break;
            case 27:
                final ts8 ts8Var = (ts8) obj;
                p8 p8Var = ts8Var.H2;
                if (!p8Var.a.R) {
                    p8Var.b(true);
                    String str3 = ts8Var.I2;
                    final Object[] objArr = null == true ? 1 : 0;
                    mkc mkcVar2 = new mkc() { // from class: ss8
                        @Override // mkc
                        public final void a(Object obj2) {
                            byte b5 = objArr;
                            ts8 ts8Var2 = ts8Var;
                            byte b6 = 0;
                            switch (b5) {
                                case 0:
                                    ts8Var2.H2.b(false);
                                    ts8Var2.dismiss();
                                    ul.f3(new rs8(ts8Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    ts8Var2.H2.b(false);
                                    bo0.c((TLRPC.TL_error) obj2, (FrameLayout) ts8Var2.b, ts8Var2.H0, new rs8(ts8Var2, b6));
                                    break;
                            }
                        }
                    };
                    mkc mkcVar3 = new mkc() { // from class: ss8
                        @Override // mkc
                        public final void a(Object obj2) {
                            byte b5 = b3;
                            ts8 ts8Var2 = ts8Var;
                            byte b6 = 0;
                            switch (b5) {
                                case 0:
                                    ts8Var2.H2.b(false);
                                    ts8Var2.dismiss();
                                    ul.f3(new rs8(ts8Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    ts8Var2.H2.b(false);
                                    bo0.c((TLRPC.TL_error) obj2, (FrameLayout) ts8Var2.b, ts8Var2.H0, new rs8(ts8Var2, b6));
                                    break;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(uic.t0);
                    TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                    tL_payments_applyGiftCode.slug = str3;
                    connectionsManager.sendRequest(tL_payments_applyGiftCode, new ko0(mkcVar3, mkcVar2, null == true ? 1 : 0), 2);
                    break;
                }
                break;
            case 28:
                ((ws8) obj).dismiss();
                break;
            default:
                ft8 ft8Var = ((et8) obj).y;
                if (ft8Var.r && (mkcVar = ft8Var.f) != null) {
                    mkcVar.a(5);
                    break;
                }
                break;
        }
    }
}
