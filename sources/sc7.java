// default package

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sc7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sc7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int b;
        nnb nnbVar;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        byte b2 = this.a;
        nj0 nj0Var = null;
        int i = 0;
        final byte b3 = 1;
        Object obj = this.b;
        switch (b2) {
            case 0:
                zc7 zc7Var = (zc7) obj;
                long j = zc7Var.b;
                if (!zc7Var.n.x4()) {
                    if (zc7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) zc7Var.getParentLayout().getFragmentStack().get(zc7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof kw1) && ((kw1) eVar).e.id == j) {
                            zc7Var.finishFragment();
                            break;
                        }
                    }
                    Bundle k = j07.k(j, "chat_id");
                    k.putInt("message_id", zc7Var.c);
                    k.putBoolean("need_remove_previous_same_chat_activity", false);
                    zc7Var.presentFragment(new kw1(k));
                    break;
                }
                break;
            case 1:
                ((ad7) obj).dismiss();
                break;
            case 2:
                ((xt7) obj).k0();
                break;
            case 3:
                ((ktb) obj).setChecked(!r10.e.h);
                break;
            case 4:
                ((d28) obj).onBackPressed();
                break;
            case 5:
                ((yb5) obj).run();
                break;
            case 6:
                Pattern pattern = dk.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.S = kh6.M0(2131750546, null);
                alertDialog$Builder.a.U = kh6.M0(2131750545, null);
                alertDialog$Builder.j(kh6.M0(2131751999, null), null);
                alertDialog$Builder.a.show();
                break;
            case 7:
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
            case 8:
                n68 n68Var = (n68) obj;
                if (!n68Var.a.getAnimatedDrawable().l0) {
                    n68Var.a.getAnimatedDrawable().J(0, false, false);
                    n68Var.a.d();
                    break;
                }
                break;
            case 9:
                ((PasskeysActivity) obj).e0(view);
                break;
            case 10:
                s88 s88Var = (s88) obj;
                if (!s88Var.K) {
                    int i2 = s88Var.N;
                    if ((i2 != 4 || s88Var.M != 2) && i2 != 0) {
                        s88Var.s();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + s88Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + s88Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + s88Var.L);
                            s88Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            dk.r0(s88Var.R, null, kh6.M0(2131747869, null), null);
                            return;
                        }
                    }
                }
                break;
            case 11:
                ((zkb) obj).S();
                break;
            case 12:
                ((qe8) obj).dismiss();
                break;
            case 13:
                qf8 qf8Var = (qf8) obj;
                kw1 kw1Var = qf8Var.I;
                if (kw1Var != null && kw1Var.W7()) {
                    dk.J(qf8Var.getParentActivity(), kw1Var.a(), new mf8(qf8Var, (byte) 3));
                    break;
                } else {
                    qf8Var.a0(qf8Var.b, qf8Var.c, true, 0);
                    qf8Var.finishFragment();
                    break;
                }
                break;
            case 14:
                fg8 fg8Var = (fg8) obj;
                fg8Var.d = fg8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                fg8Var.b(true);
                fg8Var.c.onClick(fg8Var);
                break;
            case 15:
                fg8 fg8Var2 = (fg8) view;
                int intValue = ((Integer) fg8Var2.getTag()).intValue();
                wg8 wg8Var = (wg8) ((a40) obj).e;
                if (intValue == wg8Var.E) {
                    wg8Var.O = fg8Var2.getCurrentColor();
                } else {
                    wg8Var.P = fg8Var2.getCurrentColor();
                }
                dj4 dj4Var = wg8Var.m0;
                if (dj4Var != null) {
                    dj4Var.b(false, false, false);
                }
                wg8Var.e();
                break;
            case 16:
                eh8 eh8Var = (eh8) obj;
                kw1 kw1Var2 = eh8Var.V;
                if (kw1Var2 != null && kw1Var2.W7()) {
                    dk.J(eh8Var.getParentActivity(), kw1Var2.a(), new xg8(eh8Var, b3));
                    break;
                } else {
                    eh8Var.j0(0, true);
                    break;
                }
                break;
            case 17:
                hh8 hh8Var = (hh8) obj;
                gh8 gh8Var = hh8Var.d;
                if (gh8Var != null) {
                    ((qf8) ((a40) ((p68) gh8Var).b).e).Z(hh8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 18:
                sk8 sk8Var = (sk8) obj;
                if (sk8Var != null) {
                    sk8Var.z(0, bm.M(64.0f), false);
                    break;
                }
                break;
            case 19:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((a40) obj).e;
                int indexOf = photoViewer.g7.indexOf(tag);
                dl8 dl8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = dl8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.q1.s(R);
                        if (R == 0) {
                            photoViewer.q1.g(0);
                        }
                        photoViewer.O2();
                        break;
                    }
                } else {
                    int D = dl8Var.D(indexOf, photoViewer.l0());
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
            case 20:
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((ol8) obj).a.E.url)));
                break;
            case 21:
                ((am8) obj).s.getSwipeBack().b(true);
                break;
            case 22:
                ((so1) obj).run();
                break;
            case 23:
                xp8 xp8Var = (xp8) obj;
                boolean[] zArr = xp8Var.x;
                CharSequence[] charSequenceArr = xp8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    aq8 aq8Var = (aq8) view.getParent();
                    ig9 H = xp8Var.c.H(aq8Var);
                    if (H != null && (b = H.b()) != -1) {
                        int i3 = b - xp8Var.o0;
                        if (xp8Var.J && i3 < xp8Var.y) {
                            int i4 = -xp8Var.P;
                            xp8Var.P = i4;
                            bm.D3(i4, aq8Var, null);
                            gy0.E.a();
                            break;
                        } else {
                            xp8Var.b.s(b);
                            int i5 = i3 + 1;
                            System.arraycopy(charSequenceArr, i5, charSequenceArr, i3, (charSequenceArr.length - 1) - i3);
                            System.arraycopy(zArr, i5, zArr, i3, (zArr.length - 1) - i3);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i6 = xp8Var.E - 1;
                            xp8Var.E = i6;
                            if (xp8Var.r != null) {
                                int[] iArr = new int[i6];
                                while (i < i6) {
                                    iArr[i] = xp8Var.r[i >= i3 ? i + 1 : i];
                                    i++;
                                }
                                xp8Var.r = iArr;
                            }
                            if (xp8Var.E == charSequenceArr.length - 1) {
                                xp8Var.b.i((xp8Var.o0 + charSequenceArr.length) - 1);
                            }
                            ig9 L = xp8Var.c.L(b - 1);
                            EditTextBoldCursor textView = aq8Var.getTextView();
                            if (L != null) {
                                View view2 = L.a;
                                if (view2 instanceof aq8) {
                                    ((aq8) view2).getTextView().requestFocus();
                                    textView.clearFocus();
                                    xp8Var.k0();
                                    xp8Var.v0();
                                    nnbVar = xp8Var.R;
                                    if (nnbVar != null) {
                                        nnbVar.f();
                                        xp8Var.R.setDelegate(null);
                                    }
                                    xp8Var.b.g(xp8Var.q0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                bm.w1(textView);
                                xp8Var.m0(true);
                            } else if (xp8Var.C0) {
                                xp8Var.m0(true);
                            }
                            textView.clearFocus();
                            xp8Var.k0();
                            xp8Var.v0();
                            nnbVar = xp8Var.R;
                            if (nnbVar != null) {
                            }
                            xp8Var.b.g(xp8Var.q0);
                        }
                    }
                }
                break;
            case 24:
                ((kq8) obj).b(true);
                break;
            case 25:
                ((kq8) ((jo0) obj).c).b(true);
                break;
            case 26:
                rq8 rq8Var = (rq8) ((uq8) obj);
                wq8 wq8Var = rq8Var.e.s;
                vq8 vq8Var = (vq8) rq8Var.getTag(R.id.object_tag);
                if (vq8Var.b.size() > 15) {
                    boolean z = vq8Var.e;
                    vq8Var.e = !z;
                    if (!z) {
                        vq8Var.f = 10;
                    }
                    wq8Var.y0(rq8Var);
                    wq8Var.i1.X(true);
                    break;
                }
                break;
            case 27:
                PremiumPreviewFragment.u0();
                PremiumPreviewFragment.o0(((lt8) obj).k2, null, "profile", null);
                break;
            case 28:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                vt8 vt8Var = (vt8) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                vt8 vt8Var2 = premiumPreviewFragment.f;
                if (vt8Var2 != null && (tL_premiumSubscriptionOption = vt8Var2.a) != null && tL_premiumSubscriptionOption.transaction != null) {
                    String str2 = lj0.h().f;
                    if (TextUtils.isEmpty(str2)) {
                        jh6.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        break;
                    } else {
                        nj0Var = new nj0();
                        nj0Var.b = str2;
                        nj0Var.a = (byte) 5;
                    }
                }
                PremiumPreviewFragment.o0(premiumPreviewFragment, vt8Var, "settings", nj0Var);
                break;
            default:
                final yt8 yt8Var = (yt8) obj;
                p8 p8Var = yt8Var.H2;
                if (!p8Var.a.R) {
                    p8Var.b(true);
                    String str3 = yt8Var.I2;
                    final Object[] objArr = null == true ? 1 : 0;
                    glc glcVar = new glc() { // from class: xt8
                        @Override // glc
                        public final void a(Object obj2) {
                            byte b5 = objArr;
                            yt8 yt8Var2 = yt8Var;
                            byte b6 = 0;
                            switch (b5) {
                                case 0:
                                    yt8Var2.H2.b(false);
                                    yt8Var2.dismiss();
                                    bm.g3(new wt8(yt8Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    yt8Var2.H2.b(false);
                                    go0.c((TLRPC.TL_error) obj2, (FrameLayout) yt8Var2.b, yt8Var2.H0, new wt8(yt8Var2, b6));
                                    break;
                            }
                        }
                    };
                    glc glcVar2 = new glc() { // from class: xt8
                        @Override // glc
                        public final void a(Object obj2) {
                            byte b5 = b3;
                            yt8 yt8Var2 = yt8Var;
                            byte b6 = 0;
                            switch (b5) {
                                case 0:
                                    yt8Var2.H2.b(false);
                                    yt8Var2.dismiss();
                                    bm.g3(new wt8(yt8Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    yt8Var2.H2.b(false);
                                    go0.c((TLRPC.TL_error) obj2, (FrameLayout) yt8Var2.b, yt8Var2.H0, new wt8(yt8Var2, b6));
                                    break;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(njc.t0);
                    TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                    tL_payments_applyGiftCode.slug = str3;
                    connectionsManager.sendRequest(tL_payments_applyGiftCode, new po0(glcVar2, glcVar, null == true ? 1 : 0), 2);
                    break;
                }
                break;
        }
    }
}
