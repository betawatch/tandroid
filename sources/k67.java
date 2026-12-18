// default package

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import java.util.Locale;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class k67 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k67(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0123  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int b;
        gxb gxbVar;
        byte b2 = this.a;
        byte b3 = 2;
        int i = 0;
        byte b4 = 1;
        Object obj = this.b;
        switch (b2) {
            case 0:
                ((o67) obj).dismiss();
                break;
            case 1:
                xh7 xh7Var = (xh7) obj;
                xh7.b(xh7Var.getContext(), xh7Var.a, xh7Var.n, false, xh7Var.y, new vf7(xh7Var, b3), xh7Var.c);
                break;
            case 2:
                ej7 ej7Var = (ej7) obj;
                long j = ej7Var.b;
                if (!ej7Var.n.B4()) {
                    if (ej7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) ej7Var.getParentLayout().getFragmentStack().get(ej7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof zw1) && ((zw1) eVar).e.id == j) {
                            ej7Var.finishFragment();
                            break;
                        }
                    }
                    Bundle i2 = ny6.i(j, "chat_id");
                    i2.putInt("message_id", ej7Var.c);
                    i2.putBoolean("need_remove_previous_same_chat_activity", false);
                    ej7Var.presentFragment(new zw1(i2));
                    break;
                }
                break;
            case 3:
                ((hj7) obj).dismiss();
                break;
            case 4:
                ((o08) obj).r0();
                break;
            case 5:
                ((f3c) obj).setChecked(!r10.e.h);
                break;
            case 6:
                ((m98) obj).onBackPressed();
                break;
            case 7:
                ((rh5) obj).run();
                break;
            case 8:
                Pattern pattern = ek.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.V = on6.M0(2131750547, null);
                alertDialog$Builder.a.X = on6.M0(2131750546, null);
                alertDialog$Builder.j(on6.M0(2131752000, null), null);
                alertDialog$Builder.a.show();
                break;
            case 9:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                byte b5 = passcodeActivity.y;
                if (b5 != 1) {
                    if (b5 == 2) {
                        passcodeActivity.C0();
                        break;
                    }
                } else if (!passcodeActivity.I) {
                    passcodeActivity.D0();
                    break;
                } else {
                    passcodeActivity.C0();
                    break;
                }
                break;
            case 10:
                yd8 yd8Var = (yd8) obj;
                if (!yd8Var.a.getAnimatedDrawable().m0) {
                    yd8Var.a.getAnimatedDrawable().J(0, false, false);
                    yd8Var.a.d();
                    break;
                }
                break;
            case 11:
                ((PasskeysActivity) obj).l0(view);
                break;
            case 12:
                hg8 hg8Var = (hg8) obj;
                if (!hg8Var.N) {
                    int i3 = hg8Var.Q;
                    if ((i3 != 4 || hg8Var.P != 2) && i3 != 0) {
                        hg8Var.s();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + hg8Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + hg8Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + hg8Var.O);
                            hg8Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            ek.r0(hg8Var.U, null, on6.M0(2131747809, null), null);
                            return;
                        }
                    }
                }
                break;
            case 13:
                ((kub) obj).S();
                break;
            case 14:
                ((fm8) obj).dismiss();
                break;
            case 15:
                fn8 fn8Var = (fn8) obj;
                zw1 zw1Var = fn8Var.L;
                if (zw1Var != null && zw1Var.a8()) {
                    ek.J(fn8Var.getParentActivity(), zw1Var.a(), new bn8(fn8Var, (byte) 3));
                    break;
                } else {
                    fn8Var.h0(fn8Var.b, fn8Var.c, true, 0);
                    fn8Var.finishFragment();
                    break;
                }
            case 16:
                un8 un8Var = (un8) obj;
                un8Var.d = un8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                un8Var.b(true);
                un8Var.c.onClick(un8Var);
                break;
            case 17:
                un8 un8Var2 = (un8) view;
                int intValue = ((Integer) un8Var2.getTag()).intValue();
                ko8 ko8Var = (ko8) ((w92) obj).e;
                if (intValue == ko8Var.H) {
                    ko8Var.R = un8Var2.getCurrentColor();
                } else {
                    ko8Var.S = un8Var2.getCurrentColor();
                }
                gn4 gn4Var = ko8Var.p0;
                if (gn4Var != null) {
                    gn4Var.b(false, false, false);
                }
                ko8Var.d();
                break;
            case 18:
                so8 so8Var = (so8) obj;
                zw1 zw1Var2 = so8Var.Y;
                if (zw1Var2 != null && zw1Var2.a8()) {
                    ek.J(so8Var.getParentActivity(), zw1Var2.a(), new lo8(so8Var, b4));
                    break;
                } else {
                    so8Var.q0(0, true);
                    break;
                }
            case 19:
                vo8 vo8Var = (vo8) obj;
                uo8 uo8Var = vo8Var.d;
                if (uo8Var != null) {
                    ((fn8) ((w92) ((td8) uo8Var).b).e).g0(vo8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 20:
                es8 es8Var = (es8) obj;
                if (es8Var != null) {
                    es8Var.z(0, cm.M(64.0f), false);
                    break;
                }
                break;
            case 21:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((w92) obj).e;
                int indexOf = photoViewer.j7.indexOf(tag);
                ps8 ps8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = ps8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.t1.s(R);
                        if (R == 0) {
                            photoViewer.t1.g(0);
                        }
                        photoViewer.O2();
                        break;
                    }
                } else {
                    int D = ps8Var.D(indexOf, photoViewer.k0());
                    boolean w = photoViewer.d.w(indexOf);
                    if (indexOf == photoViewer.R4) {
                        photoViewer.R0.b(w, true);
                    }
                    if (D >= 0) {
                        photoViewer.t1.s(D);
                        if (D == 0) {
                            photoViewer.t1.g(0);
                        }
                    }
                    photoViewer.O2();
                    break;
                }
                break;
            case 22:
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((at8) obj).a.H.url)));
                break;
            case 23:
                ((mt8) obj).s.getSwipeBack().b(true);
                break;
            case 24:
                ((jp1) obj).run();
                break;
            case 25:
                kx8 kx8Var = (kx8) obj;
                boolean[] zArr = kx8Var.x;
                CharSequence[] charSequenceArr = kx8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    nx8 nx8Var = (nx8) view.getParent();
                    co9 J = kx8Var.c.J(nx8Var);
                    if (J != null && (b = J.b()) != -1) {
                        int i4 = b - kx8Var.r0;
                        if (kx8Var.M && i4 < kx8Var.y) {
                            int i5 = -kx8Var.S;
                            kx8Var.S = i5;
                            cm.D3(i5, nx8Var, null);
                            uy0.H.a();
                            break;
                        } else {
                            kx8Var.b.s(b);
                            int i6 = i4 + 1;
                            System.arraycopy(charSequenceArr, i6, charSequenceArr, i4, (charSequenceArr.length - 1) - i4);
                            System.arraycopy(zArr, i6, zArr, i4, (zArr.length - 1) - i4);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i7 = kx8Var.H - 1;
                            kx8Var.H = i7;
                            if (kx8Var.r != null) {
                                int[] iArr = new int[i7];
                                while (i < i7) {
                                    iArr[i] = kx8Var.r[i >= i4 ? i + 1 : i];
                                    i++;
                                }
                                kx8Var.r = iArr;
                            }
                            if (kx8Var.H == charSequenceArr.length - 1) {
                                kx8Var.b.i((kx8Var.r0 + charSequenceArr.length) - 1);
                            }
                            co9 N = kx8Var.c.N(b - 1);
                            EditTextBoldCursor textView = nx8Var.getTextView();
                            if (N != null) {
                                View view2 = N.a;
                                if (view2 instanceof nx8) {
                                    ((nx8) view2).getTextView().requestFocus();
                                    textView.clearFocus();
                                    kx8Var.r0();
                                    kx8Var.D0();
                                    gxbVar = kx8Var.U;
                                    if (gxbVar != null) {
                                        gxbVar.f();
                                        kx8Var.U.setDelegate(null);
                                    }
                                    kx8Var.b.g(kx8Var.t0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                cm.w1(textView);
                                kx8Var.t0(true);
                            } else if (kx8Var.F0) {
                                kx8Var.t0(true);
                            }
                            textView.clearFocus();
                            kx8Var.r0();
                            kx8Var.D0();
                            gxbVar = kx8Var.U;
                            if (gxbVar != null) {
                            }
                            kx8Var.b.g(kx8Var.t0);
                        }
                    }
                }
                break;
            case 26:
                ((xx8) obj).b(true);
                break;
            case 27:
                ((xx8) ((ap0) obj).c).b(true);
                break;
            case 28:
                ey8 ey8Var = (ey8) ((hy8) obj);
                jy8 jy8Var = ey8Var.e.s;
                iy8 iy8Var = (iy8) ey8Var.getTag(R.id.object_tag);
                if (iy8Var.b.size() > 15) {
                    boolean z = iy8Var.e;
                    iy8Var.e = !z;
                    if (!z) {
                        iy8Var.f = 10;
                    }
                    jy8Var.x0(ey8Var);
                    jy8Var.l1.X(true);
                    break;
                }
                break;
            default:
                PremiumPreviewFragment.C0();
                PremiumPreviewFragment.v0(((z09) obj).n2, null, "profile", null);
                break;
        }
    }
}
