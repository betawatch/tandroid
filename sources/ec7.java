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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ec7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ec7(Object obj, byte b) {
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
        fpb fpbVar;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        byte b2 = this.a;
        byte b3 = 2;
        oj0 oj0Var = null;
        int i = 0;
        byte b4 = 1;
        Object obj = this.b;
        switch (b2) {
            case 0:
                gc7 gc7Var = (gc7) obj;
                gc7.b(gc7Var.getContext(), gc7Var.a, gc7Var.n, false, gc7Var.y, new da7(gc7Var, b3), gc7Var.c);
                break;
            case 1:
                md7 md7Var = (md7) obj;
                long j = md7Var.b;
                if (!md7Var.n.y4()) {
                    if (md7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) md7Var.getParentLayout().getFragmentStack().get(md7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof gw1) && ((gw1) eVar).e.id == j) {
                            md7Var.finishFragment();
                            break;
                        }
                    }
                    Bundle k = e37.k(j, "chat_id");
                    k.putInt("message_id", md7Var.c);
                    k.putBoolean("need_remove_previous_same_chat_activity", false);
                    md7Var.presentFragment(new gw1(k));
                    break;
                }
                break;
            case 2:
                ((pd7) obj).dismiss();
                break;
            case 3:
                ((mu7) obj).l0();
                break;
            case 4:
                ((cvb) obj).setChecked(!r10.e.h);
                break;
            case 5:
                ((z28) obj).onBackPressed();
                break;
            case 6:
                ((wc5) obj).run();
                break;
            case 7:
                Pattern pattern = dk.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.S = ii6.M0(2131750547, null);
                alertDialog$Builder.a.U = ii6.M0(2131750546, null);
                alertDialog$Builder.j(ii6.M0(2131752000, null), null);
                alertDialog$Builder.a.show();
                break;
            case 8:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                byte b5 = passcodeActivity.y;
                if (b5 != 1) {
                    if (b5 == 2) {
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
                h78 h78Var = (h78) obj;
                if (!h78Var.a.getAnimatedDrawable().l0) {
                    h78Var.a.getAnimatedDrawable().J(0, false, false);
                    h78Var.a.d();
                    break;
                }
                break;
            case 10:
                ((PasskeysActivity) obj).f0(view);
                break;
            case 11:
                o98 o98Var = (o98) obj;
                if (!o98Var.K) {
                    int i2 = o98Var.N;
                    if ((i2 != 4 || o98Var.M != 2) && i2 != 0) {
                        o98Var.s();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + o98Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + o98Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + o98Var.L);
                            o98Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            dk.r0(o98Var.R, null, ii6.M0(2131747845, null), null);
                            return;
                        }
                    }
                }
                break;
            case 12:
                ((qmb) obj).S();
                break;
            case 13:
                ((nf8) obj).dismiss();
                break;
            case 14:
                ng8 ng8Var = (ng8) obj;
                gw1 gw1Var = ng8Var.I;
                if (gw1Var != null && gw1Var.T7()) {
                    dk.J(ng8Var.getParentActivity(), gw1Var.a(), new jg8(ng8Var, (byte) 3));
                    break;
                } else {
                    ng8Var.b0(ng8Var.b, ng8Var.c, true, 0);
                    ng8Var.finishFragment();
                    break;
                }
                break;
            case 15:
                ch8 ch8Var = (ch8) obj;
                ch8Var.d = ch8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                ch8Var.b(true);
                ch8Var.c.onClick(ch8Var);
                break;
            case 16:
                ch8 ch8Var2 = (ch8) view;
                int intValue = ((Integer) ch8Var2.getTag()).intValue();
                sh8 sh8Var = (sh8) ((t82) obj).e;
                if (intValue == sh8Var.E) {
                    sh8Var.O = ch8Var2.getCurrentColor();
                } else {
                    sh8Var.P = ch8Var2.getCurrentColor();
                }
                sj4 sj4Var = sh8Var.m0;
                if (sj4Var != null) {
                    sj4Var.b(false, false, false);
                }
                sh8Var.d();
                break;
            case 17:
                ai8 ai8Var = (ai8) obj;
                gw1 gw1Var2 = ai8Var.V;
                if (gw1Var2 != null && gw1Var2.T7()) {
                    dk.J(ai8Var.getParentActivity(), gw1Var2.a(), new th8(ai8Var, b4));
                    break;
                } else {
                    ai8Var.k0(0, true);
                    break;
                }
            case 18:
                di8 di8Var = (di8) obj;
                ci8 ci8Var = di8Var.d;
                if (ci8Var != null) {
                    ((ng8) ((t82) ((y78) ci8Var).b).e).a0(di8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 19:
                nl8 nl8Var = (nl8) obj;
                if (nl8Var != null) {
                    nl8Var.z(0, bm.M(64.0f), false);
                    break;
                }
                break;
            case 20:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((t82) obj).e;
                int indexOf = photoViewer.g7.indexOf(tag);
                yl8 yl8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = yl8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.q1.s(R);
                        if (R == 0) {
                            photoViewer.q1.g(0);
                        }
                        photoViewer.O2();
                        break;
                    }
                } else {
                    int D = yl8Var.D(indexOf, photoViewer.l0());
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
            case 21:
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((jm8) obj).a.E.url)));
                break;
            case 22:
                ((um8) obj).s.getSwipeBack().b(true);
                break;
            case 23:
                ((oo1) obj).run();
                break;
            case 24:
                rq8 rq8Var = (rq8) obj;
                boolean[] zArr = rq8Var.x;
                CharSequence[] charSequenceArr = rq8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    uq8 uq8Var = (uq8) view.getParent();
                    fh9 I = rq8Var.c.I(uq8Var);
                    if (I != null && (b = I.b()) != -1) {
                        int i3 = b - rq8Var.o0;
                        if (rq8Var.J && i3 < rq8Var.y) {
                            int i4 = -rq8Var.P;
                            rq8Var.P = i4;
                            bm.D3(i4, uq8Var, null);
                            gy0.E.a();
                            break;
                        } else {
                            rq8Var.b.s(b);
                            int i5 = i3 + 1;
                            System.arraycopy(charSequenceArr, i5, charSequenceArr, i3, (charSequenceArr.length - 1) - i3);
                            System.arraycopy(zArr, i5, zArr, i3, (zArr.length - 1) - i3);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i6 = rq8Var.E - 1;
                            rq8Var.E = i6;
                            if (rq8Var.r != null) {
                                int[] iArr = new int[i6];
                                while (i < i6) {
                                    iArr[i] = rq8Var.r[i >= i3 ? i + 1 : i];
                                    i++;
                                }
                                rq8Var.r = iArr;
                            }
                            if (rq8Var.E == charSequenceArr.length - 1) {
                                rq8Var.b.i((rq8Var.o0 + charSequenceArr.length) - 1);
                            }
                            fh9 M = rq8Var.c.M(b - 1);
                            EditTextBoldCursor textView = uq8Var.getTextView();
                            if (M != null) {
                                View view2 = M.a;
                                if (view2 instanceof uq8) {
                                    ((uq8) view2).getTextView().requestFocus();
                                    textView.clearFocus();
                                    rq8Var.l0();
                                    rq8Var.w0();
                                    fpbVar = rq8Var.R;
                                    if (fpbVar != null) {
                                        fpbVar.f();
                                        rq8Var.R.setDelegate(null);
                                    }
                                    rq8Var.b.g(rq8Var.q0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                bm.w1(textView);
                                rq8Var.n0(true);
                            } else if (rq8Var.C0) {
                                rq8Var.n0(true);
                            }
                            textView.clearFocus();
                            rq8Var.l0();
                            rq8Var.w0();
                            fpbVar = rq8Var.R;
                            if (fpbVar != null) {
                            }
                            rq8Var.b.g(rq8Var.q0);
                        }
                    }
                }
                break;
            case 25:
                ((er8) obj).b(true);
                break;
            case 26:
                ((er8) ((ko0) obj).c).b(true);
                break;
            case 27:
                lr8 lr8Var = (lr8) ((or8) obj);
                qr8 qr8Var = lr8Var.e.s;
                pr8 pr8Var = (pr8) lr8Var.getTag(R.id.object_tag);
                if (pr8Var.b.size() > 15) {
                    boolean z = pr8Var.e;
                    pr8Var.e = !z;
                    if (!z) {
                        pr8Var.f = 10;
                    }
                    qr8Var.y0(lr8Var);
                    qr8Var.i1.X(true);
                    break;
                }
                break;
            case 28:
                PremiumPreviewFragment.v0();
                PremiumPreviewFragment.p0(((fu8) obj).k2, null, "profile", null);
                break;
            default:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                pu8 pu8Var = (pu8) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                pu8 pu8Var2 = premiumPreviewFragment.f;
                if (pu8Var2 != null && (tL_premiumSubscriptionOption = pu8Var2.a) != null && tL_premiumSubscriptionOption.transaction != null) {
                    String str2 = mj0.h().f;
                    if (TextUtils.isEmpty(str2)) {
                        hi6.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        break;
                    } else {
                        oj0Var = new oj0();
                        oj0Var.b = str2;
                        oj0Var.a = (byte) 5;
                    }
                }
                PremiumPreviewFragment.p0(premiumPreviewFragment, pu8Var, "settings", oj0Var);
                break;
        }
    }
}
