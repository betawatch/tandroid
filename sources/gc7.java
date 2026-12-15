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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gc7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gc7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x015f  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int b;
        hpb hpbVar;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        byte b2 = this.a;
        byte b3 = 3;
        oj0 oj0Var = null;
        int i = 0;
        byte b4 = 1;
        Object obj = this.b;
        switch (b2) {
            case 0:
                ic7 ic7Var = (ic7) obj;
                ic7.b(ic7Var.getContext(), ic7Var.a, ic7Var.n, false, ic7Var.y, new da7(ic7Var, (byte) 3), ic7Var.c);
                break;
            case 1:
                od7 od7Var = (od7) obj;
                long j = od7Var.b;
                if (!od7Var.n.y4()) {
                    if (od7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) od7Var.getParentLayout().getFragmentStack().get(od7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof gw1) && ((gw1) eVar).e.id == j) {
                            od7Var.finishFragment();
                            break;
                        }
                    }
                    Bundle k = g37.k(j, "chat_id");
                    k.putInt("message_id", od7Var.c);
                    k.putBoolean("need_remove_previous_same_chat_activity", false);
                    od7Var.presentFragment(new gw1(k));
                    break;
                }
                break;
            case 2:
                ((rd7) obj).dismiss();
                break;
            case 3:
                ((ou7) obj).l0();
                break;
            case 4:
                ((evb) obj).setChecked(!r10.e.h);
                break;
            case 5:
                ((c38) obj).onBackPressed();
                break;
            case 6:
                ((yc5) obj).run();
                break;
            case 7:
                Pattern pattern = dk.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.S = ki6.M0(2131750547, null);
                alertDialog$Builder.a.U = ki6.M0(2131750546, null);
                alertDialog$Builder.j(ki6.M0(2131752000, null), null);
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
                j78 j78Var = (j78) obj;
                if (!j78Var.a.getAnimatedDrawable().l0) {
                    j78Var.a.getAnimatedDrawable().J(0, false, false);
                    j78Var.a.d();
                    break;
                }
                break;
            case 10:
                ((PasskeysActivity) obj).f0(view);
                break;
            case 11:
                q98 q98Var = (q98) obj;
                if (!q98Var.K) {
                    int i2 = q98Var.N;
                    if ((i2 != 4 || q98Var.M != 2) && i2 != 0) {
                        q98Var.s();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + q98Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + q98Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + q98Var.L);
                            q98Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            dk.r0(q98Var.R, null, ki6.M0(2131747845, null), null);
                            return;
                        }
                    }
                }
                break;
            case 12:
                ((smb) obj).S();
                break;
            case 13:
                ((pf8) obj).dismiss();
                break;
            case 14:
                pg8 pg8Var = (pg8) obj;
                gw1 gw1Var = pg8Var.I;
                if (gw1Var != null && gw1Var.T7()) {
                    dk.J(pg8Var.getParentActivity(), gw1Var.a(), new lg8(pg8Var, b3));
                    break;
                } else {
                    pg8Var.b0(pg8Var.b, pg8Var.c, true, 0);
                    pg8Var.finishFragment();
                    break;
                }
                break;
            case 15:
                eh8 eh8Var = (eh8) obj;
                eh8Var.d = eh8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                eh8Var.b(true);
                eh8Var.c.onClick(eh8Var);
                break;
            case 16:
                eh8 eh8Var2 = (eh8) view;
                int intValue = ((Integer) eh8Var2.getTag()).intValue();
                uh8 uh8Var = (uh8) ((t82) obj).e;
                if (intValue == uh8Var.E) {
                    uh8Var.O = eh8Var2.getCurrentColor();
                } else {
                    uh8Var.P = eh8Var2.getCurrentColor();
                }
                sj4 sj4Var = uh8Var.m0;
                if (sj4Var != null) {
                    sj4Var.b(false, false, false);
                }
                uh8Var.d();
                break;
            case 17:
                ci8 ci8Var = (ci8) obj;
                gw1 gw1Var2 = ci8Var.V;
                if (gw1Var2 != null && gw1Var2.T7()) {
                    dk.J(ci8Var.getParentActivity(), gw1Var2.a(), new vh8(ci8Var, b4));
                    break;
                } else {
                    ci8Var.k0(0, true);
                    break;
                }
            case 18:
                fi8 fi8Var = (fi8) obj;
                ei8 ei8Var = fi8Var.d;
                if (ei8Var != null) {
                    ((pg8) ((t82) ((a88) ei8Var).b).e).a0(fi8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 19:
                pl8 pl8Var = (pl8) obj;
                if (pl8Var != null) {
                    pl8Var.z(0, bm.M(64.0f), false);
                    break;
                }
                break;
            case 20:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((t82) obj).e;
                int indexOf = photoViewer.g7.indexOf(tag);
                am8 am8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = am8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.q1.s(R);
                        if (R == 0) {
                            photoViewer.q1.g(0);
                        }
                        photoViewer.O2();
                        break;
                    }
                } else {
                    int D = am8Var.D(indexOf, photoViewer.l0());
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
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((lm8) obj).a.E.url)));
                break;
            case 22:
                ((wm8) obj).s.getSwipeBack().b(true);
                break;
            case 23:
                ((oo1) obj).run();
                break;
            case 24:
                tq8 tq8Var = (tq8) obj;
                boolean[] zArr = tq8Var.x;
                CharSequence[] charSequenceArr = tq8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    wq8 wq8Var = (wq8) view.getParent();
                    hh9 I = tq8Var.c.I(wq8Var);
                    if (I != null && (b = I.b()) != -1) {
                        int i3 = b - tq8Var.o0;
                        if (tq8Var.J && i3 < tq8Var.y) {
                            int i4 = -tq8Var.P;
                            tq8Var.P = i4;
                            bm.D3(i4, wq8Var, null);
                            gy0.E.a();
                            break;
                        } else {
                            tq8Var.b.s(b);
                            int i5 = i3 + 1;
                            System.arraycopy(charSequenceArr, i5, charSequenceArr, i3, (charSequenceArr.length - 1) - i3);
                            System.arraycopy(zArr, i5, zArr, i3, (zArr.length - 1) - i3);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i6 = tq8Var.E - 1;
                            tq8Var.E = i6;
                            if (tq8Var.r != null) {
                                int[] iArr = new int[i6];
                                while (i < i6) {
                                    iArr[i] = tq8Var.r[i >= i3 ? i + 1 : i];
                                    i++;
                                }
                                tq8Var.r = iArr;
                            }
                            if (tq8Var.E == charSequenceArr.length - 1) {
                                tq8Var.b.i((tq8Var.o0 + charSequenceArr.length) - 1);
                            }
                            hh9 M = tq8Var.c.M(b - 1);
                            EditTextBoldCursor textView = wq8Var.getTextView();
                            if (M != null) {
                                View view2 = M.a;
                                if (view2 instanceof wq8) {
                                    ((wq8) view2).getTextView().requestFocus();
                                    textView.clearFocus();
                                    tq8Var.l0();
                                    tq8Var.w0();
                                    hpbVar = tq8Var.R;
                                    if (hpbVar != null) {
                                        hpbVar.f();
                                        tq8Var.R.setDelegate(null);
                                    }
                                    tq8Var.b.g(tq8Var.q0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                bm.w1(textView);
                                tq8Var.n0(true);
                            } else if (tq8Var.C0) {
                                tq8Var.n0(true);
                            }
                            textView.clearFocus();
                            tq8Var.l0();
                            tq8Var.w0();
                            hpbVar = tq8Var.R;
                            if (hpbVar != null) {
                            }
                            tq8Var.b.g(tq8Var.q0);
                        }
                    }
                }
                break;
            case 25:
                ((gr8) obj).b(true);
                break;
            case 26:
                ((gr8) ((ko0) obj).c).b(true);
                break;
            case 27:
                nr8 nr8Var = (nr8) ((qr8) obj);
                sr8 sr8Var = nr8Var.e.s;
                rr8 rr8Var = (rr8) nr8Var.getTag(R.id.object_tag);
                if (rr8Var.b.size() > 15) {
                    boolean z = rr8Var.e;
                    rr8Var.e = !z;
                    if (!z) {
                        rr8Var.f = 10;
                    }
                    sr8Var.y0(nr8Var);
                    sr8Var.i1.X(true);
                    break;
                }
                break;
            case 28:
                PremiumPreviewFragment.v0();
                PremiumPreviewFragment.p0(((hu8) obj).k2, null, "profile", null);
                break;
            default:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                ru8 ru8Var = (ru8) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                ru8 ru8Var2 = premiumPreviewFragment.f;
                if (ru8Var2 != null && (tL_premiumSubscriptionOption = ru8Var2.a) != null && tL_premiumSubscriptionOption.transaction != null) {
                    String str2 = mj0.h().f;
                    if (TextUtils.isEmpty(str2)) {
                        ji6.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        break;
                    } else {
                        oj0Var = new oj0();
                        oj0Var.b = str2;
                        oj0Var.a = (byte) 5;
                    }
                }
                PremiumPreviewFragment.p0(premiumPreviewFragment, ru8Var, "settings", oj0Var);
                break;
        }
    }
}
