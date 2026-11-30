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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ls7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ls7(Object obj, byte b) {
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
        qhb qhbVar;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        gfc gfcVar;
        byte b2 = this.a;
        bnd bndVar = null;
        int i = 0;
        final byte b3 = 1;
        Object obj = this.b;
        switch (b2) {
            case 0:
                ((lnb) obj).setChecked(!r10.e.h);
                break;
            case 1:
                ((iw7) obj).onBackPressed();
                break;
            case 2:
                ((i75) obj).run();
                break;
            case 3:
                Pattern pattern = ij.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.S = sc6.M0(2131750545, null);
                alertDialog$Builder.a.U = sc6.M0(2131750544, null);
                alertDialog$Builder.j(sc6.M0(2131751998, null), null);
                alertDialog$Builder.a.show();
                break;
            case 4:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                byte b4 = passcodeActivity.y;
                if (b4 != 1) {
                    if (b4 == 2) {
                        passcodeActivity.s0();
                        break;
                    }
                } else if (!passcodeActivity.F) {
                    passcodeActivity.t0();
                    break;
                } else {
                    passcodeActivity.s0();
                    break;
                }
                break;
            case 5:
                q08 q08Var = (q08) obj;
                if (!q08Var.a.getAnimatedDrawable().l0) {
                    q08Var.a.getAnimatedDrawable().I(0, false, false);
                    q08Var.a.d();
                    break;
                }
                break;
            case 6:
                ((PasskeysActivity) obj).c0(view);
                break;
            case 7:
                v28 v28Var = (v28) obj;
                if (!v28Var.K) {
                    int i2 = v28Var.N;
                    if ((i2 != 4 || v28Var.M != 2) && i2 != 0) {
                        v28Var.s();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + v28Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + v28Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + v28Var.L);
                            v28Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            ij.r0(v28Var.R, null, sc6.M0(2131747922, null), null);
                            return;
                        }
                    }
                }
                break;
            case 8:
                ((cfb) obj).S();
                break;
            case 9:
                ((u88) obj).dismiss();
                break;
            case 10:
                u98 u98Var = (u98) obj;
                cv1 cv1Var = u98Var.G;
                if (cv1Var != null && cv1Var.W7()) {
                    ij.I(u98Var.getParentActivity(), cv1Var.a(), new q98(u98Var, null == true ? 1 : 0));
                    break;
                } else {
                    u98Var.Y(u98Var.b, u98Var.c, true, 0);
                    u98Var.finishFragment();
                    break;
                }
            case 11:
                ja8 ja8Var = (ja8) obj;
                ja8Var.d = ja8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                ja8Var.b(true);
                ja8Var.c.onClick(ja8Var);
                break;
            case 12:
                ja8 ja8Var2 = (ja8) view;
                int intValue = ((Integer) ja8Var2.getTag()).intValue();
                ab8 ab8Var = (ab8) ((s20) obj).e;
                if (intValue == ab8Var.E) {
                    ab8Var.O = ja8Var2.getCurrentColor();
                } else {
                    ab8Var.P = ja8Var2.getCurrentColor();
                }
                og4 og4Var = ab8Var.m0;
                if (og4Var != null) {
                    og4Var.b(false, false, false);
                }
                ab8Var.d();
                break;
            case 13:
                jb8 jb8Var = (jb8) obj;
                cv1 cv1Var2 = jb8Var.V;
                if (cv1Var2 != null && cv1Var2.W7()) {
                    ij.I(jb8Var.getParentActivity(), cv1Var2.a(), new bb8(jb8Var, b3));
                    break;
                } else {
                    jb8Var.h0(0, true);
                    break;
                }
                break;
            case 14:
                mb8 mb8Var = (mb8) obj;
                lb8 lb8Var = mb8Var.d;
                if (lb8Var != null) {
                    ((u98) ((s20) ((t08) lb8Var).b).e).X(mb8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 15:
                te8 te8Var = (te8) obj;
                if (te8Var != null) {
                    te8Var.z(0, gl.M(64.0f), false);
                    break;
                }
                break;
            case 16:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((s20) obj).e;
                int indexOf = photoViewer.f7.indexOf(tag);
                ef8 ef8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = ef8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.q1.s(R);
                        if (R == 0) {
                            photoViewer.q1.g(0);
                        }
                        photoViewer.O2();
                        break;
                    }
                } else {
                    int D = ef8Var.D(indexOf, photoViewer.k0());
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
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((pf8) obj).a.E.url)));
                break;
            case 18:
                ((bg8) obj).s.getSwipeBack().b(true);
                break;
            case 19:
                ((in1) obj).run();
                break;
            case 20:
                yj8 yj8Var = (yj8) obj;
                boolean[] zArr = yj8Var.x;
                CharSequence[] charSequenceArr = yj8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    bk8 bk8Var = (bk8) view.getParent();
                    na9 H = yj8Var.c.H(bk8Var);
                    if (H != null && (b = H.b()) != -1) {
                        int i3 = b - yj8Var.o0;
                        if (yj8Var.J && i3 < yj8Var.y) {
                            int i4 = -yj8Var.P;
                            yj8Var.P = i4;
                            gl.B3(i4, bk8Var, null);
                            yw0.E.a();
                            break;
                        } else {
                            yj8Var.b.s(b);
                            int i5 = i3 + 1;
                            System.arraycopy(charSequenceArr, i5, charSequenceArr, i3, (charSequenceArr.length - 1) - i3);
                            System.arraycopy(zArr, i5, zArr, i3, (zArr.length - 1) - i3);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i6 = yj8Var.E - 1;
                            yj8Var.E = i6;
                            if (yj8Var.r != null) {
                                int[] iArr = new int[i6];
                                while (i < i6) {
                                    iArr[i] = yj8Var.r[i >= i3 ? i + 1 : i];
                                    i++;
                                }
                                yj8Var.r = iArr;
                            }
                            if (yj8Var.E == charSequenceArr.length - 1) {
                                yj8Var.b.i((yj8Var.o0 + charSequenceArr.length) - 1);
                            }
                            na9 L = yj8Var.c.L(b - 1);
                            EditTextBoldCursor textView = bk8Var.getTextView();
                            if (L != null) {
                                View view2 = L.a;
                                if (view2 instanceof bk8) {
                                    ((bk8) view2).getTextView().requestFocus();
                                    textView.clearFocus();
                                    yj8Var.i0();
                                    yj8Var.t0();
                                    qhbVar = yj8Var.R;
                                    if (qhbVar != null) {
                                        qhbVar.f();
                                        yj8Var.R.setDelegate(null);
                                    }
                                    yj8Var.b.g(yj8Var.q0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                gl.u1(textView);
                                yj8Var.k0(true);
                            } else if (yj8Var.C0) {
                                yj8Var.k0(true);
                            }
                            textView.clearFocus();
                            yj8Var.i0();
                            yj8Var.t0();
                            qhbVar = yj8Var.R;
                            if (qhbVar != null) {
                            }
                            yj8Var.b.g(yj8Var.q0);
                        }
                    }
                }
                break;
            case 21:
                ((lk8) obj).b(true);
                break;
            case 22:
                ((lk8) ((bn0) obj).c).b(true);
                break;
            case 23:
                rk8 rk8Var = (rk8) ((uk8) obj);
                wk8 wk8Var = rk8Var.e.s;
                vk8 vk8Var = (vk8) rk8Var.getTag(R.id.object_tag);
                if (vk8Var.b.size() > 15) {
                    boolean z = vk8Var.e;
                    vk8Var.e = !z;
                    if (!z) {
                        vk8Var.f = 10;
                    }
                    wk8Var.E0(rk8Var);
                    wk8Var.m1.X(true);
                    break;
                }
                break;
            case 24:
                PremiumPreviewFragment.s0();
                PremiumPreviewFragment.m0(((on8) obj).o2, null, "profile", null);
                break;
            case 25:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                yn8 yn8Var = (yn8) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                yn8 yn8Var2 = premiumPreviewFragment.f;
                if (yn8Var2 != null && (tL_premiumSubscriptionOption = yn8Var2.a) != null && tL_premiumSubscriptionOption.transaction != null) {
                    String str2 = di0.h().f;
                    if (TextUtils.isEmpty(str2)) {
                        kr5.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        break;
                    } else {
                        bndVar = new bnd();
                        bndVar.b = str2;
                        bndVar.a = (byte) 5;
                    }
                }
                PremiumPreviewFragment.m0(premiumPreviewFragment, yn8Var, "settings", bndVar);
                break;
            case 26:
                final bo8 bo8Var = (bo8) obj;
                n8 n8Var = bo8Var.L2;
                if (!n8Var.a.R) {
                    n8Var.b(true);
                    String str3 = bo8Var.M2;
                    final Object[] objArr = null == true ? 1 : 0;
                    gfc gfcVar2 = new gfc() { // from class: ao8
                        @Override // gfc
                        public final void a(Object obj2) {
                            byte b5 = objArr;
                            bo8 bo8Var2 = bo8Var;
                            byte b6 = 0;
                            switch (b5) {
                                case 0:
                                    bo8Var2.L2.b(false);
                                    bo8Var2.dismiss();
                                    gl.e3(new zn8(bo8Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    bo8Var2.L2.b(false);
                                    ym0.c((TLRPC.TL_error) obj2, (FrameLayout) bo8Var2.b, bo8Var2.J0, new zn8(bo8Var2, b6));
                                    break;
                            }
                        }
                    };
                    gfc gfcVar3 = new gfc() { // from class: ao8
                        @Override // gfc
                        public final void a(Object obj2) {
                            byte b5 = b3;
                            bo8 bo8Var2 = bo8Var;
                            byte b6 = 0;
                            switch (b5) {
                                case 0:
                                    bo8Var2.L2.b(false);
                                    bo8Var2.dismiss();
                                    gl.e3(new zn8(bo8Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    bo8Var2.L2.b(false);
                                    ym0.c((TLRPC.TL_error) obj2, (FrameLayout) bo8Var2.b, bo8Var2.J0, new zn8(bo8Var2, b6));
                                    break;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(pdc.t0);
                    TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                    tL_payments_applyGiftCode.slug = str3;
                    connectionsManager.sendRequest(tL_payments_applyGiftCode, new hn0(gfcVar3, gfcVar2, null == true ? 1 : 0), 2);
                    break;
                }
                break;
            case 27:
                ((eo8) obj).dismiss();
                break;
            case 28:
                no8 no8Var = ((mo8) obj).y;
                if (no8Var.r && (gfcVar = no8Var.f) != null) {
                    gfcVar.a(5);
                    break;
                }
                break;
            default:
                PrivacyControlActivity privacyControlActivity = ((rp8) obj).d;
                privacyControlActivity.showDialog(new an8((e) privacyControlActivity, 27, false));
                break;
        }
    }
}
