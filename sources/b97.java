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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b97 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b97(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0193  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int b;
        aib aibVar;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        byte b2 = this.a;
        nnd nndVar = null;
        int i = 0;
        final byte b3 = 1;
        Object obj = this.b;
        switch (b2) {
            case 0:
                ((d97) obj).dismiss();
                break;
            case 1:
                ((qo7) obj).E0();
                break;
            case 2:
                ((xnb) obj).setChecked(!r10.e.h);
                break;
            case 3:
                ((rw7) obj).onBackPressed();
                break;
            case 4:
                ((d85) obj).run();
                break;
            case 5:
                Pattern pattern = jk.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.S = nd6.M0(2131750521, null);
                alertDialog$Builder.a.U = nd6.M0(2131750520, null);
                alertDialog$Builder.j(nd6.M0(2131751974, null), null);
                alertDialog$Builder.a.show();
                break;
            case 6:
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
            case 7:
                b18 b18Var = (b18) obj;
                if (!b18Var.a.getAnimatedDrawable().l0) {
                    b18Var.a.getAnimatedDrawable().I(0, false, false);
                    b18Var.a.d();
                    break;
                }
                break;
            case 8:
                ((PasskeysActivity) obj).e0(view);
                break;
            case 9:
                f38 f38Var = (f38) obj;
                if (!f38Var.K) {
                    int i2 = f38Var.N;
                    if ((i2 != 4 || f38Var.M != 2) && i2 != 0) {
                        f38Var.s();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + f38Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + f38Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + f38Var.L);
                            f38Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            jk.r0(f38Var.R, null, nd6.M0(2131747898, null), null);
                            return;
                        }
                    }
                }
                break;
            case 10:
                ((lfb) obj).S();
                break;
            case 11:
                ((f98) obj).dismiss();
                break;
            case 12:
                fa8 fa8Var = (fa8) obj;
                zv1 zv1Var = fa8Var.I;
                if (zv1Var != null && zv1Var.X7()) {
                    jk.I(fa8Var.getParentActivity(), zv1Var.a(), new ba8(fa8Var, (byte) 3));
                    break;
                } else {
                    fa8Var.a0(fa8Var.b, fa8Var.c, true, 0);
                    fa8Var.finishFragment();
                    break;
                }
            case 13:
                ua8 ua8Var = (ua8) obj;
                ua8Var.d = ua8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                ua8Var.b(true);
                ua8Var.c.onClick(ua8Var);
                break;
            case 14:
                ua8 ua8Var2 = (ua8) view;
                int intValue = ((Integer) ua8Var2.getTag()).intValue();
                kb8 kb8Var = (kb8) ((s30) obj).e;
                if (intValue == kb8Var.E) {
                    kb8Var.O = ua8Var2.getCurrentColor();
                } else {
                    kb8Var.P = ua8Var2.getCurrentColor();
                }
                vg4 vg4Var = kb8Var.m0;
                if (vg4Var != null) {
                    vg4Var.b(false, false, false);
                }
                kb8Var.e();
                break;
            case 15:
                sb8 sb8Var = (sb8) obj;
                zv1 zv1Var2 = sb8Var.V;
                if (zv1Var2 != null && zv1Var2.X7()) {
                    jk.I(sb8Var.getParentActivity(), zv1Var2.a(), new lb8(sb8Var, b3));
                    break;
                } else {
                    sb8Var.j0(0, true);
                    break;
                }
            case 16:
                vb8 vb8Var = (vb8) obj;
                ub8 ub8Var = vb8Var.d;
                if (ub8Var != null) {
                    ((fa8) ((s30) ((ez7) ub8Var).b).e).Z(vb8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 17:
                df8 df8Var = (df8) obj;
                if (df8Var != null) {
                    df8Var.z(0, hm.L(64.0f), false);
                    break;
                }
                break;
            case 18:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((s30) obj).e;
                int indexOf = photoViewer.g7.indexOf(tag);
                of8 of8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = of8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.q1.s(R);
                        if (R == 0) {
                            photoViewer.q1.g(0);
                        }
                        photoViewer.O2();
                        break;
                    }
                } else {
                    int D = of8Var.D(indexOf, photoViewer.l0());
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
            case 19:
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((zf8) obj).a.E.url)));
                break;
            case 20:
                ((kg8) obj).s.getSwipeBack().b(true);
                break;
            case 21:
                ((go1) obj).run();
                break;
            case 22:
                ik8 ik8Var = (ik8) obj;
                boolean[] zArr = ik8Var.x;
                CharSequence[] charSequenceArr = ik8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    lk8 lk8Var = (lk8) view.getParent();
                    xa9 H = ik8Var.c.H(lk8Var);
                    if (H != null && (b = H.b()) != -1) {
                        int i3 = b - ik8Var.o0;
                        if (ik8Var.J && i3 < ik8Var.y) {
                            int i4 = -ik8Var.P;
                            ik8Var.P = i4;
                            hm.A3(i4, lk8Var, null);
                            xx0.E.a();
                            break;
                        } else {
                            ik8Var.b.s(b);
                            int i5 = i3 + 1;
                            System.arraycopy(charSequenceArr, i5, charSequenceArr, i3, (charSequenceArr.length - 1) - i3);
                            System.arraycopy(zArr, i5, zArr, i3, (zArr.length - 1) - i3);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i6 = ik8Var.E - 1;
                            ik8Var.E = i6;
                            if (ik8Var.r != null) {
                                int[] iArr = new int[i6];
                                while (i < i6) {
                                    iArr[i] = ik8Var.r[i >= i3 ? i + 1 : i];
                                    i++;
                                }
                                ik8Var.r = iArr;
                            }
                            if (ik8Var.E == charSequenceArr.length - 1) {
                                ik8Var.b.i((ik8Var.o0 + charSequenceArr.length) - 1);
                            }
                            xa9 L = ik8Var.c.L(b - 1);
                            EditTextBoldCursor textView = lk8Var.getTextView();
                            if (L != null) {
                                View view2 = L.a;
                                if (view2 instanceof lk8) {
                                    ((lk8) view2).getTextView().requestFocus();
                                    textView.clearFocus();
                                    ik8Var.k0();
                                    ik8Var.v0();
                                    aibVar = ik8Var.R;
                                    if (aibVar != null) {
                                        aibVar.f();
                                        ik8Var.R.setDelegate(null);
                                    }
                                    ik8Var.b.g(ik8Var.q0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                hm.t1(textView);
                                ik8Var.m0(true);
                            } else if (ik8Var.C0) {
                                ik8Var.m0(true);
                            }
                            textView.clearFocus();
                            ik8Var.k0();
                            ik8Var.v0();
                            aibVar = ik8Var.R;
                            if (aibVar != null) {
                            }
                            ik8Var.b.g(ik8Var.q0);
                        }
                    }
                }
                break;
            case 23:
                ((vk8) obj).b(true);
                break;
            case 24:
                ((vk8) ((bo0) obj).c).b(true);
                break;
            case 25:
                bl8 bl8Var = (bl8) ((el8) obj);
                gl8 gl8Var = bl8Var.e.s;
                fl8 fl8Var = (fl8) bl8Var.getTag(R.id.object_tag);
                if (fl8Var.b.size() > 15) {
                    boolean z = fl8Var.e;
                    fl8Var.e = !z;
                    if (!z) {
                        fl8Var.f = 10;
                    }
                    gl8Var.E0(bl8Var);
                    gl8Var.m1.X(true);
                    break;
                }
                break;
            case 26:
                PremiumPreviewFragment.u0();
                PremiumPreviewFragment.o0(((wn8) obj).o2, null, "profile", null);
                break;
            case 27:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                go8 go8Var = (go8) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                go8 go8Var2 = premiumPreviewFragment.f;
                if (go8Var2 != null && (tL_premiumSubscriptionOption = go8Var2.a) != null && tL_premiumSubscriptionOption.transaction != null) {
                    String str2 = dj0.h().f;
                    if (TextUtils.isEmpty(str2)) {
                        no5.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        break;
                    } else {
                        nndVar = new nnd();
                        nndVar.b = str2;
                        nndVar.a = (byte) 5;
                    }
                }
                PremiumPreviewFragment.o0(premiumPreviewFragment, go8Var, "settings", nndVar);
                break;
            case 28:
                final jo8 jo8Var = (jo8) obj;
                n8 n8Var = jo8Var.L2;
                if (!n8Var.a.R) {
                    n8Var.b(true);
                    String str3 = jo8Var.M2;
                    final Object[] objArr = null == true ? 1 : 0;
                    rfc rfcVar = new rfc() { // from class: io8
                        @Override // rfc
                        public final void a(Object obj2) {
                            byte b5 = objArr;
                            jo8 jo8Var2 = jo8Var;
                            byte b6 = 0;
                            switch (b5) {
                                case 0:
                                    jo8Var2.L2.b(false);
                                    jo8Var2.dismiss();
                                    hm.d3(new ho8(jo8Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    jo8Var2.L2.b(false);
                                    yn0.c((TLRPC.TL_error) obj2, (FrameLayout) jo8Var2.b, jo8Var2.J0, new ho8(jo8Var2, b6));
                                    break;
                            }
                        }
                    };
                    rfc rfcVar2 = new rfc() { // from class: io8
                        @Override // rfc
                        public final void a(Object obj2) {
                            byte b5 = b3;
                            jo8 jo8Var2 = jo8Var;
                            byte b6 = 0;
                            switch (b5) {
                                case 0:
                                    jo8Var2.L2.b(false);
                                    jo8Var2.dismiss();
                                    hm.d3(new ho8(jo8Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    jo8Var2.L2.b(false);
                                    yn0.c((TLRPC.TL_error) obj2, (FrameLayout) jo8Var2.b, jo8Var2.J0, new ho8(jo8Var2, b6));
                                    break;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(aec.t0);
                    TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                    tL_payments_applyGiftCode.slug = str3;
                    connectionsManager.sendRequest(tL_payments_applyGiftCode, new ho0(rfcVar2, rfcVar, null == true ? 1 : 0), 2);
                    break;
                }
                break;
            default:
                ((mo8) obj).dismiss();
                break;
        }
    }
}
