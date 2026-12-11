// default package

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import java.util.Locale;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fb7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fb7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x015e  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int b;
        jnb jnbVar;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        byte b2 = this.a;
        oj0 oj0Var = null;
        int i = 0;
        byte b3 = 1;
        Object obj = this.b;
        switch (b2) {
            case 0:
                hb7 hb7Var = (hb7) obj;
                hb7.b(hb7Var.getContext(), hb7Var.a, hb7Var.n, false, hb7Var.y, new qa7(hb7Var, b3), hb7Var.c);
                break;
            case 1:
                nc7 nc7Var = (nc7) obj;
                long j = nc7Var.b;
                if (!nc7Var.n.x4()) {
                    if (nc7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) nc7Var.getParentLayout().getFragmentStack().get(nc7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof hw1) && ((hw1) eVar).e.id == j) {
                            nc7Var.finishFragment();
                            break;
                        }
                    }
                    Bundle k = xz6.k(j, "chat_id");
                    k.putInt("message_id", nc7Var.c);
                    k.putBoolean("need_remove_previous_same_chat_activity", false);
                    nc7Var.presentFragment(new hw1(k));
                    break;
                }
                break;
            case 2:
                ((oc7) obj).dismiss();
                break;
            case 3:
                ((lt7) obj).l0();
                break;
            case 4:
                ((ftb) obj).setChecked(!r13.e.h);
                break;
            case 5:
                ((s18) obj).onBackPressed();
                break;
            case 6:
                ((yb5) obj).run();
                break;
            case 7:
                Pattern pattern = ck.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.S = jh6.M0(2131750547, null);
                alertDialog$Builder.a.U = jh6.M0(2131750546, null);
                alertDialog$Builder.j(jh6.M0(2131752000, null), null);
                alertDialog$Builder.a.show();
                break;
            case 8:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                byte b4 = passcodeActivity.y;
                if (b4 != 1) {
                    if (b4 == 2) {
                        passcodeActivity.v0();
                        break;
                    }
                } else if (!passcodeActivity.F) {
                    passcodeActivity.w0();
                    break;
                } else {
                    passcodeActivity.v0();
                    break;
                }
                break;
            case 9:
                c68 c68Var = (c68) obj;
                if (!c68Var.a.getAnimatedDrawable().l0) {
                    c68Var.a.getAnimatedDrawable().J(0, false, false);
                    c68Var.a.d();
                    break;
                }
                break;
            case 10:
                ((PasskeysActivity) obj).f0(view);
                break;
            case 11:
                i88 i88Var = (i88) obj;
                if (!i88Var.K) {
                    int i2 = i88Var.N;
                    if ((i2 != 4 || i88Var.M != 2) && i2 != 0) {
                        i88Var.s();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + i88Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + i88Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + i88Var.L);
                            i88Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            ck.r0(i88Var.R, null, jh6.M0(2131747861, null), null);
                            return;
                        }
                    }
                }
                break;
            case 12:
                ((ukb) obj).S();
                break;
            case 13:
                ((he8) obj).dismiss();
                break;
            case 14:
                hf8 hf8Var = (hf8) obj;
                hw1 hw1Var = hf8Var.I;
                if (hw1Var != null && hw1Var.X7()) {
                    ck.J(hf8Var.getParentActivity(), hw1Var.a(), new df8(hf8Var, (byte) 3));
                    break;
                } else {
                    hf8Var.b0(hf8Var.b, hf8Var.c, true, 0);
                    hf8Var.finishFragment();
                    break;
                }
                break;
            case 15:
                xf8 xf8Var = (xf8) obj;
                xf8Var.d = xf8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                xf8Var.b(true);
                xf8Var.c.onClick(xf8Var);
                break;
            case 16:
                xf8 xf8Var2 = (xf8) view;
                int intValue = ((Integer) xf8Var2.getTag()).intValue();
                ng8 ng8Var = (ng8) ((t82) obj).e;
                if (intValue == ng8Var.E) {
                    ng8Var.O = xf8Var2.getCurrentColor();
                } else {
                    ng8Var.P = xf8Var2.getCurrentColor();
                }
                cj4 cj4Var = ng8Var.m0;
                if (cj4Var != null) {
                    cj4Var.b(false, false, false);
                }
                ng8Var.e();
                break;
            case 17:
                vg8 vg8Var = (vg8) obj;
                hw1 hw1Var2 = vg8Var.V;
                if (hw1Var2 != null && hw1Var2.X7()) {
                    ck.J(vg8Var.getParentActivity(), hw1Var2.a(), new og8(vg8Var, b3));
                    break;
                } else {
                    vg8Var.k0(0, true);
                    break;
                }
            case 18:
                yg8 yg8Var = (yg8) obj;
                xg8 xg8Var = yg8Var.d;
                if (xg8Var != null) {
                    ((hf8) ((t82) ((e68) xg8Var).b).e).a0(yg8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 19:
                ik8 ik8Var = (ik8) obj;
                if (ik8Var != null) {
                    ik8Var.z(0, am.M(64.0f), false);
                    break;
                }
                break;
            case 20:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((t82) obj).e;
                int indexOf = photoViewer.g7.indexOf(tag);
                uk8 uk8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = uk8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.q1.r(R);
                        if (R == 0) {
                            photoViewer.q1.g(0);
                        }
                        photoViewer.O2();
                        break;
                    }
                } else {
                    int D = uk8Var.D(indexOf, photoViewer.l0());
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
            case 21:
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((fl8) obj).a.E.url)));
                break;
            case 22:
                ((ql8) obj).s.getSwipeBack().b(true);
                break;
            case 23:
                ((po1) obj).run();
                break;
            case 24:
                np8 np8Var = (np8) obj;
                boolean[] zArr = np8Var.x;
                CharSequence[] charSequenceArr = np8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    qp8 qp8Var = (qp8) view.getParent();
                    zf9 H = np8Var.c.H(qp8Var);
                    if (H != null && (b = H.b()) != -1) {
                        int i3 = b - np8Var.o0;
                        if (np8Var.J && i3 < np8Var.y) {
                            int i4 = -np8Var.P;
                            np8Var.P = i4;
                            am.D3(i4, qp8Var, null);
                            gy0.E.a();
                            break;
                        } else {
                            np8Var.b.r(b);
                            int i5 = i3 + 1;
                            System.arraycopy(charSequenceArr, i5, charSequenceArr, i3, (charSequenceArr.length - 1) - i3);
                            System.arraycopy(zArr, i5, zArr, i3, (zArr.length - 1) - i3);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i6 = np8Var.E - 1;
                            np8Var.E = i6;
                            if (np8Var.r != null) {
                                int[] iArr = new int[i6];
                                while (i < i6) {
                                    iArr[i] = np8Var.r[i >= i3 ? i + 1 : i];
                                    i++;
                                }
                                np8Var.r = iArr;
                            }
                            if (np8Var.E == charSequenceArr.length - 1) {
                                np8Var.b.i((np8Var.o0 + charSequenceArr.length) - 1);
                            }
                            zf9 L = np8Var.c.L(b - 1);
                            EditTextBoldCursor textView = qp8Var.getTextView();
                            if (L != null) {
                                View view2 = L.a;
                                if (view2 instanceof qp8) {
                                    ((qp8) view2).getTextView().requestFocus();
                                    textView.clearFocus();
                                    np8Var.l0();
                                    np8Var.w0();
                                    jnbVar = np8Var.R;
                                    if (jnbVar != null) {
                                        jnbVar.f();
                                        np8Var.R.setDelegate(null);
                                    }
                                    np8Var.b.g(np8Var.q0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                am.w1(textView);
                                np8Var.n0(true);
                            } else if (np8Var.C0) {
                                np8Var.n0(true);
                            }
                            textView.clearFocus();
                            np8Var.l0();
                            np8Var.w0();
                            jnbVar = np8Var.R;
                            if (jnbVar != null) {
                            }
                            np8Var.b.g(np8Var.q0);
                        }
                    }
                }
                break;
            case 25:
                ((aq8) obj).b(true);
                break;
            case 26:
                ((aq8) ((ko0) obj).c).b(true);
                break;
            case 27:
                hq8 hq8Var = (hq8) ((kq8) obj);
                mq8 mq8Var = hq8Var.e.s;
                lq8 lq8Var = (lq8) hq8Var.getTag(R.id.object_tag);
                if (lq8Var.b.size() > 15) {
                    boolean z = lq8Var.e;
                    lq8Var.e = !z;
                    if (!z) {
                        lq8Var.f = 10;
                    }
                    mq8Var.y0(hq8Var);
                    mq8Var.i1.X(true);
                    break;
                }
                break;
            case 28:
                PremiumPreviewFragment.v0();
                PremiumPreviewFragment.p0(((bt8) obj).k2, null, "profile", null);
                break;
            default:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                lt8 lt8Var = (lt8) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                lt8 lt8Var2 = premiumPreviewFragment.f;
                if (lt8Var2 != null && (tL_premiumSubscriptionOption = lt8Var2.a) != null && tL_premiumSubscriptionOption.transaction != null) {
                    String str2 = mj0.h().f;
                    if (TextUtils.isEmpty(str2)) {
                        ih6.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        break;
                    } else {
                        oj0Var = new oj0();
                        oj0Var.b = str2;
                        oj0Var.a = (byte) 5;
                    }
                }
                PremiumPreviewFragment.p0(premiumPreviewFragment, lt8Var, "settings", oj0Var);
                break;
        }
    }
}
