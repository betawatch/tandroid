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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dc7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dc7(Object obj, byte b) {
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
        bpb bpbVar;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        byte b2 = this.a;
        byte b3 = 2;
        oj0 oj0Var = null;
        int i = 0;
        byte b4 = 1;
        Object obj = this.b;
        switch (b2) {
            case 0:
                fc7 fc7Var = (fc7) obj;
                fc7.b(fc7Var.getContext(), fc7Var.a, fc7Var.n, false, fc7Var.y, new ca7(fc7Var, b3), fc7Var.c);
                break;
            case 1:
                ld7 ld7Var = (ld7) obj;
                long j = ld7Var.b;
                if (!ld7Var.n.y4()) {
                    if (ld7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) ld7Var.getParentLayout().getFragmentStack().get(ld7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof gw1) && ((gw1) eVar).e.id == j) {
                            ld7Var.finishFragment();
                            break;
                        }
                    }
                    Bundle k = d37.k(j, "chat_id");
                    k.putInt("message_id", ld7Var.c);
                    k.putBoolean("need_remove_previous_same_chat_activity", false);
                    ld7Var.presentFragment(new gw1(k));
                    break;
                }
                break;
            case 2:
                ((od7) obj).dismiss();
                break;
            case 3:
                ((lu7) obj).l0();
                break;
            case 4:
                ((avb) obj).setChecked(!r10.e.h);
                break;
            case 5:
                ((y28) obj).onBackPressed();
                break;
            case 6:
                ((vc5) obj).run();
                break;
            case 7:
                Pattern pattern = dk.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.S = hi6.M0(2131750547, null);
                alertDialog$Builder.a.U = hi6.M0(2131750546, null);
                alertDialog$Builder.j(hi6.M0(2131752000, null), null);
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
                g78 g78Var = (g78) obj;
                if (!g78Var.a.getAnimatedDrawable().l0) {
                    g78Var.a.getAnimatedDrawable().J(0, false, false);
                    g78Var.a.d();
                    break;
                }
                break;
            case 10:
                ((PasskeysActivity) obj).f0(view);
                break;
            case 11:
                n98 n98Var = (n98) obj;
                if (!n98Var.K) {
                    int i2 = n98Var.N;
                    if ((i2 != 4 || n98Var.M != 2) && i2 != 0) {
                        n98Var.s();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + n98Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + n98Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + n98Var.L);
                            n98Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            dk.r0(n98Var.R, null, hi6.M0(2131747845, null), null);
                            return;
                        }
                    }
                }
                break;
            case 12:
                ((nmb) obj).S();
                break;
            case 13:
                ((mf8) obj).dismiss();
                break;
            case 14:
                mg8 mg8Var = (mg8) obj;
                gw1 gw1Var = mg8Var.I;
                if (gw1Var != null && gw1Var.T7()) {
                    dk.J(mg8Var.getParentActivity(), gw1Var.a(), new ig8(mg8Var, (byte) 3));
                    break;
                } else {
                    mg8Var.b0(mg8Var.b, mg8Var.c, true, 0);
                    mg8Var.finishFragment();
                    break;
                }
                break;
            case 15:
                bh8 bh8Var = (bh8) obj;
                bh8Var.d = bh8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                bh8Var.b(true);
                bh8Var.c.onClick(bh8Var);
                break;
            case 16:
                bh8 bh8Var2 = (bh8) view;
                int intValue = ((Integer) bh8Var2.getTag()).intValue();
                rh8 rh8Var = (rh8) ((t82) obj).e;
                if (intValue == rh8Var.E) {
                    rh8Var.O = bh8Var2.getCurrentColor();
                } else {
                    rh8Var.P = bh8Var2.getCurrentColor();
                }
                rj4 rj4Var = rh8Var.m0;
                if (rj4Var != null) {
                    rj4Var.b(false, false, false);
                }
                rh8Var.d();
                break;
            case 17:
                zh8 zh8Var = (zh8) obj;
                gw1 gw1Var2 = zh8Var.V;
                if (gw1Var2 != null && gw1Var2.T7()) {
                    dk.J(zh8Var.getParentActivity(), gw1Var2.a(), new sh8(zh8Var, b4));
                    break;
                } else {
                    zh8Var.k0(0, true);
                    break;
                }
            case 18:
                ci8 ci8Var = (ci8) obj;
                bi8 bi8Var = ci8Var.d;
                if (bi8Var != null) {
                    ((mg8) ((t82) ((x78) bi8Var).b).e).a0(ci8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 19:
                ml8 ml8Var = (ml8) obj;
                if (ml8Var != null) {
                    ml8Var.z(0, bm.M(64.0f), false);
                    break;
                }
                break;
            case 20:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((t82) obj).e;
                int indexOf = photoViewer.g7.indexOf(tag);
                xl8 xl8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = xl8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.q1.s(R);
                        if (R == 0) {
                            photoViewer.q1.g(0);
                        }
                        photoViewer.O2();
                        break;
                    }
                } else {
                    int D = xl8Var.D(indexOf, photoViewer.l0());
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
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((im8) obj).a.E.url)));
                break;
            case 22:
                ((tm8) obj).s.getSwipeBack().b(true);
                break;
            case 23:
                ((oo1) obj).run();
                break;
            case 24:
                qq8 qq8Var = (qq8) obj;
                boolean[] zArr = qq8Var.x;
                CharSequence[] charSequenceArr = qq8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    tq8 tq8Var = (tq8) view.getParent();
                    eh9 I = qq8Var.c.I(tq8Var);
                    if (I != null && (b = I.b()) != -1) {
                        int i3 = b - qq8Var.o0;
                        if (qq8Var.J && i3 < qq8Var.y) {
                            int i4 = -qq8Var.P;
                            qq8Var.P = i4;
                            bm.D3(i4, tq8Var, null);
                            gy0.E.a();
                            break;
                        } else {
                            qq8Var.b.s(b);
                            int i5 = i3 + 1;
                            System.arraycopy(charSequenceArr, i5, charSequenceArr, i3, (charSequenceArr.length - 1) - i3);
                            System.arraycopy(zArr, i5, zArr, i3, (zArr.length - 1) - i3);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i6 = qq8Var.E - 1;
                            qq8Var.E = i6;
                            if (qq8Var.r != null) {
                                int[] iArr = new int[i6];
                                while (i < i6) {
                                    iArr[i] = qq8Var.r[i >= i3 ? i + 1 : i];
                                    i++;
                                }
                                qq8Var.r = iArr;
                            }
                            if (qq8Var.E == charSequenceArr.length - 1) {
                                qq8Var.b.i((qq8Var.o0 + charSequenceArr.length) - 1);
                            }
                            eh9 M = qq8Var.c.M(b - 1);
                            EditTextBoldCursor textView = tq8Var.getTextView();
                            if (M != null) {
                                View view2 = M.a;
                                if (view2 instanceof tq8) {
                                    ((tq8) view2).getTextView().requestFocus();
                                    textView.clearFocus();
                                    qq8Var.l0();
                                    qq8Var.w0();
                                    bpbVar = qq8Var.R;
                                    if (bpbVar != null) {
                                        bpbVar.f();
                                        qq8Var.R.setDelegate(null);
                                    }
                                    qq8Var.b.g(qq8Var.q0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                bm.w1(textView);
                                qq8Var.n0(true);
                            } else if (qq8Var.C0) {
                                qq8Var.n0(true);
                            }
                            textView.clearFocus();
                            qq8Var.l0();
                            qq8Var.w0();
                            bpbVar = qq8Var.R;
                            if (bpbVar != null) {
                            }
                            qq8Var.b.g(qq8Var.q0);
                        }
                    }
                }
                break;
            case 25:
                ((dr8) obj).b(true);
                break;
            case 26:
                ((dr8) ((ko0) obj).c).b(true);
                break;
            case 27:
                kr8 kr8Var = (kr8) ((nr8) obj);
                pr8 pr8Var = kr8Var.e.s;
                or8 or8Var = (or8) kr8Var.getTag(R.id.object_tag);
                if (or8Var.b.size() > 15) {
                    boolean z = or8Var.e;
                    or8Var.e = !z;
                    if (!z) {
                        or8Var.f = 10;
                    }
                    pr8Var.y0(kr8Var);
                    pr8Var.i1.X(true);
                    break;
                }
                break;
            case 28:
                PremiumPreviewFragment.v0();
                PremiumPreviewFragment.p0(((eu8) obj).k2, null, "profile", null);
                break;
            default:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                ou8 ou8Var = (ou8) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                ou8 ou8Var2 = premiumPreviewFragment.f;
                if (ou8Var2 != null && (tL_premiumSubscriptionOption = ou8Var2.a) != null && tL_premiumSubscriptionOption.transaction != null) {
                    String str2 = mj0.h().f;
                    if (TextUtils.isEmpty(str2)) {
                        gi6.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        break;
                    } else {
                        oj0Var = new oj0();
                        oj0Var.b = str2;
                        oj0Var.a = (byte) 5;
                    }
                }
                PremiumPreviewFragment.p0(premiumPreviewFragment, ou8Var, "settings", oj0Var);
                break;
        }
    }
}
