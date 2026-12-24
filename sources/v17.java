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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v17 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v17(Object obj, byte b) {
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
        nrb nrbVar;
        byte b2 = this.a;
        byte b3 = 2;
        int i = 0;
        byte b4 = 1;
        Object obj = this.b;
        switch (b2) {
            case 0:
                ((z17) obj).dismiss();
                break;
            case 1:
                jd7 jd7Var = (jd7) obj;
                jd7.b(jd7Var.getContext(), jd7Var.a, jd7Var.n, false, jd7Var.y, new hb7(jd7Var, b3), jd7Var.c);
                break;
            case 2:
                pe7 pe7Var = (pe7) obj;
                long j = pe7Var.b;
                if (!pe7Var.n.G4()) {
                    if (pe7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) pe7Var.getParentLayout().getFragmentStack().get(pe7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof zv1) && ((zv1) eVar).e.id == j) {
                            pe7Var.finishFragment();
                            break;
                        }
                    }
                    Bundle k = j47.k(j, "chat_id");
                    k.putInt("message_id", pe7Var.c);
                    k.putBoolean("need_remove_previous_same_chat_activity", false);
                    pe7Var.presentFragment(new zv1(k));
                    break;
                }
                break;
            case 3:
                ((se7) obj).dismiss();
                break;
            case 4:
                ((rv7) obj).k0();
                break;
            case 5:
                ((kxb) obj).setChecked(!r10.e.h);
                break;
            case 6:
                ((o48) obj).onBackPressed();
                break;
            case 7:
                ((ga5) obj).run();
                break;
            case 8:
                Pattern pattern = dk.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.S = wi6.M0(2131750544, null);
                alertDialog$Builder.a.U = wi6.M0(2131750543, null);
                alertDialog$Builder.j(wi6.M0(2131751997, null), null);
                alertDialog$Builder.a.show();
                break;
            case 9:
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
            case 10:
                a98 a98Var = (a98) obj;
                if (!a98Var.a.getAnimatedDrawable().j0) {
                    a98Var.a.getAnimatedDrawable().J(0, false, false);
                    a98Var.a.d();
                    break;
                }
                break;
            case 11:
                ((PasskeysActivity) obj).e0(view);
                break;
            case 12:
                fb8 fb8Var = (fb8) obj;
                if (!fb8Var.K) {
                    int i2 = fb8Var.N;
                    if ((i2 != 4 || fb8Var.M != 2) && i2 != 0) {
                        fb8Var.s();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + fb8Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + fb8Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + fb8Var.L);
                            fb8Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            dk.r0(fb8Var.R, null, wi6.M0(2131747796, null), null);
                            return;
                        }
                    }
                }
                break;
            case 13:
                ((qob) obj).S();
                break;
            case 14:
                ((dh8) obj).dismiss();
                break;
            case 15:
                ei8 ei8Var = (ei8) obj;
                zv1 zv1Var = ei8Var.I;
                if (zv1Var != null && zv1Var.U7()) {
                    dk.J(ei8Var.getParentActivity(), zv1Var.a(), new ai8(ei8Var, (byte) 3));
                    break;
                } else {
                    ei8Var.a0(ei8Var.b, ei8Var.c, true, 0);
                    ei8Var.finishFragment();
                    break;
                }
            case 16:
                ti8 ti8Var = (ti8) obj;
                ti8Var.d = ti8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                ti8Var.b(true);
                ti8Var.c.onClick(ti8Var);
                break;
            case 17:
                ti8 ti8Var2 = (ti8) view;
                int intValue = ((Integer) ti8Var2.getTag()).intValue();
                jj8 jj8Var = (jj8) ((o82) obj).e;
                if (intValue == jj8Var.E) {
                    jj8Var.O = ti8Var2.getCurrentColor();
                } else {
                    jj8Var.P = ti8Var2.getCurrentColor();
                }
                oj4 oj4Var = jj8Var.m0;
                if (oj4Var != null) {
                    oj4Var.b(false, false, false);
                }
                jj8Var.d();
                break;
            case 18:
                rj8 rj8Var = (rj8) obj;
                zv1 zv1Var2 = rj8Var.V;
                if (zv1Var2 != null && zv1Var2.U7()) {
                    dk.J(rj8Var.getParentActivity(), zv1Var2.a(), new kj8(rj8Var, b4));
                    break;
                } else {
                    rj8Var.j0(0, true);
                    break;
                }
            case 19:
                uj8 uj8Var = (uj8) obj;
                tj8 tj8Var = uj8Var.d;
                if (tj8Var != null) {
                    ((ei8) ((o82) ((e78) tj8Var).b).e).Z(uj8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 20:
                fn8 fn8Var = (fn8) obj;
                if (fn8Var != null) {
                    fn8Var.z(0, bm.M(64.0f), false);
                    break;
                }
                break;
            case 21:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((o82) obj).e;
                int indexOf = photoViewer.g7.indexOf(tag);
                qn8 qn8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = qn8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.q1.s(R);
                        if (R == 0) {
                            photoViewer.q1.g(0);
                        }
                        photoViewer.P2();
                        break;
                    }
                } else {
                    int D = qn8Var.D(indexOf, photoViewer.l0());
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
                    photoViewer.P2();
                    break;
                }
                break;
            case 22:
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((bo8) obj).a.E.url)));
                break;
            case 23:
                ((mo8) obj).s.getSwipeBack().b(true);
                break;
            case 24:
                ((ko1) obj).run();
                break;
            case 25:
                js8 js8Var = (js8) obj;
                boolean[] zArr = js8Var.x;
                CharSequence[] charSequenceArr = js8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    ms8 ms8Var = (ms8) view.getParent();
                    cj9 J = js8Var.c.J(ms8Var);
                    if (J != null && (b = J.b()) != -1) {
                        int i3 = b - js8Var.o0;
                        if (js8Var.J && i3 < js8Var.y) {
                            int i4 = -js8Var.P;
                            js8Var.P = i4;
                            bm.E3(i4, ms8Var, null);
                            cy0.E.a();
                            break;
                        } else {
                            js8Var.b.s(b);
                            int i5 = i3 + 1;
                            System.arraycopy(charSequenceArr, i5, charSequenceArr, i3, (charSequenceArr.length - 1) - i3);
                            System.arraycopy(zArr, i5, zArr, i3, (zArr.length - 1) - i3);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i6 = js8Var.E - 1;
                            js8Var.E = i6;
                            if (js8Var.r != null) {
                                int[] iArr = new int[i6];
                                while (i < i6) {
                                    iArr[i] = js8Var.r[i >= i3 ? i + 1 : i];
                                    i++;
                                }
                                js8Var.r = iArr;
                            }
                            if (js8Var.E == charSequenceArr.length - 1) {
                                js8Var.b.i((js8Var.o0 + charSequenceArr.length) - 1);
                            }
                            cj9 N = js8Var.c.N(b - 1);
                            EditTextBoldCursor textView = ms8Var.getTextView();
                            if (N != null) {
                                View view2 = N.a;
                                if (view2 instanceof ms8) {
                                    ((ms8) view2).getTextView().requestFocus();
                                    textView.clearFocus();
                                    js8Var.k0();
                                    js8Var.w0();
                                    nrbVar = js8Var.R;
                                    if (nrbVar != null) {
                                        nrbVar.f();
                                        js8Var.R.setDelegate(null);
                                    }
                                    js8Var.b.g(js8Var.q0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                bm.x1(textView);
                                js8Var.m0(true);
                            } else if (js8Var.C0) {
                                js8Var.m0(true);
                            }
                            textView.clearFocus();
                            js8Var.k0();
                            js8Var.w0();
                            nrbVar = js8Var.R;
                            if (nrbVar != null) {
                            }
                            js8Var.b.g(js8Var.q0);
                        }
                    }
                }
                break;
            case 26:
                ((ws8) obj).b(true);
                break;
            case 27:
                ((ws8) ((io0) obj).c).b(true);
                break;
            case 28:
                dt8 dt8Var = (dt8) ((gt8) obj);
                it8 it8Var = dt8Var.e.s;
                ht8 ht8Var = (ht8) dt8Var.getTag(R.id.object_tag);
                if (ht8Var.b.size() > 15) {
                    boolean z = ht8Var.e;
                    ht8Var.e = !z;
                    if (!z) {
                        ht8Var.f = 10;
                    }
                    it8Var.z0(dt8Var);
                    it8Var.i1.X(true);
                    break;
                }
                break;
            default:
                PremiumPreviewFragment.v0();
                PremiumPreviewFragment.p0(((yv8) obj).k2, null, "profile", null);
                break;
        }
    }
}
