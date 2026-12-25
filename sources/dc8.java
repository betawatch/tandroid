// default package

import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_updateBusinessAwayMessage;
import org.telegram.tlgen.TLMethod_account_updateBusinessGreetingMessage;
import org.telegram.tlgen.TLMethod_messages_deleteQuickReplyShortcut;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.webrtc.AudioSource;
import org.webrtc.MediaConstraints;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class dc8 implements lf1, we, j45, axc, NativeLifecycleLock.NativePointerCallable, mi6, ip8, io8, OnSuccessListener, xn0, fg4, n8, a78, wwc, vw6, dc6, kj9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dc8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // n8
    public final void b() {
        ((ky8) this.b).e();
    }

    @Override // vw6
    public final boolean c(ww6 ww6Var, boolean z) {
        z39 z39Var = (z39) this.b;
        if (!z) {
            return true;
        }
        z39Var.d.g0((Long) ww6Var.getTag(), ww6Var);
        return true;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        AudioSource lambda$createAudioSource$5;
        lambda$createAudioSource$5 = PeerConnectionFactory.lambda$createAudioSource$5((MediaConstraints) this.b, j);
        return lambda$createAudioSource$5;
    }

    @Override // mi6
    public final void d() {
        ((rm8) this.b).z0(true);
    }

    @Override // io8
    public final void g(int i, int i2) {
        xo8 xo8Var = (xo8) ((ra2) this.b).e;
        if (i == xo8Var.b) {
            xo8Var.K = i2;
        } else if (i == xo8Var.r) {
            xo8Var.T = i2;
        } else if (i == xo8Var.d) {
            xo8Var.M = i2;
        } else if (i == xo8Var.c) {
            xo8Var.L = i2;
        } else if (i == xo8Var.f) {
            xo8Var.N = i2;
        } else if (i == xo8Var.e) {
            xo8Var.O = i2;
        } else if (i == xo8Var.w) {
            xo8Var.V = i2;
        } else if (i == xo8Var.s) {
            xo8Var.U = i2;
        } else if (i == xo8Var.x) {
            xo8Var.W = i2;
        } else if (i == xo8Var.y) {
            xo8Var.b0 = i2;
        } else if (i == xo8Var.h) {
            xo8Var.P = i2;
        } else if (i == xo8Var.n) {
            xo8Var.Q = i2;
        }
        io4 io4Var = xo8Var.p0;
        if (io4Var != null) {
            io4Var.b(true, false, false);
        }
        xo8Var.d();
    }

    @Override // lf1
    public final long get() {
        return ((ci3) this.b).K();
    }

    @Override // wwc
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((r39) this.b).d;
        if (num.intValue() != 0) {
            return uo6.E(num2.intValue(), ',');
        }
        if (privacyControlActivity.getUserConfig().p()) {
            return uo6.H(',', "Stars", num2.intValue());
        }
        if (privacyControlActivity.E0 == null) {
            SpannableString spannableString = new SpannableString("l");
            nr2 nr2Var = new nr2(R.drawable.msg_mini_lock3, 0);
            float M = cn.M(2.0f);
            float M2 = cn.M(1.0f);
            nr2Var.r = M;
            nr2Var.s = M2;
            spannableString.setSpan(nr2Var, 0, 1, 33);
            privacyControlActivity.E0 = spannableString;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) privacyControlActivity.E0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) uo6.H(',', "Stars", num2.intValue()));
        return spannableStringBuilder;
    }

    @Override // dc6
    public final void j(Exception exc) {
        rv rvVar = (rv) this.b;
        RectF rectF = ProfileActivity.o7;
        rk4.e("mlkit: failed to detect language in selection", exc);
        rvVar.run();
    }

    @Override // j45
    public final Object l(Object obj) {
        return Float.valueOf(((rt4) this.b).a / 100.0f);
    }

    @Override // axc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 4:
                ((PasskeysActivity) obj3).k0((yrc) obj, (View) obj2);
                break;
            default:
                oz8 oz8Var = (oz8) obj3;
                Object obj4 = ((yrc) obj).H;
                if (obj4 instanceof qh7) {
                    qh7 qh7Var = (qh7) obj4;
                    Bundle bundle = new Bundle();
                    long E0 = qh7.E0(qh7Var.k);
                    TLRPC.Message message = qh7Var.k;
                    if (E0 >= 0) {
                        bundle.putLong("user_id", qh7.E0(message));
                    } else {
                        bundle.putLong("chat_id", -qh7.E0(message));
                    }
                    bundle.putInt("message_id", qh7Var.i1());
                    wx1 wx1Var = new wx1(bundle);
                    e eVar = oz8Var.a;
                    eq3.J3(wx1Var, qh7Var);
                    eVar.presentFragment(wx1Var);
                    break;
                }
                break;
        }
    }

    @Override // xn0
    public final void n(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                ((vt8) obj).j(canvas, i);
                break;
            default:
                ci9 ci9Var = (ci9) obj;
                canvas.save();
                RectF rectF = ci9Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + cn.M(30.0f));
                ci9Var.f(canvas, true, i);
                canvas.restore();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        sp8 sp8Var = (sp8) this.b;
        sp8Var.H0 = true;
        sp8Var.G0 = false;
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        yw8 yw8Var = (yw8) this.b;
        q4b q4bVar = yw8Var.f;
        uy4.d(q4bVar, yw8Var.L.e);
        int i2 = d7c.u6;
        wx1 wx1Var = yw8Var.d;
        q4bVar.setTextColor(mr2.f(yw8Var.M.e, d7c.u0(i2, wx1Var.getResourceProvider()), d7c.u0(d7c.j7, wx1Var.getResourceProvider())));
    }

    @Override // we
    public final void y(ef efVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((rc8) obj).a.Z1.p();
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                xwa.q = "";
                xwa.v = false;
                xwa.z();
                passcodeActivity.getMediaDataController().p();
                int childCount = passcodeActivity.c.getChildCount();
                int i4 = 0;
                while (true) {
                    if (i4 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i4);
                        if (childAt instanceof u5c) {
                            f8c.X(((u5c) childAt).getTextView(), d7c.y6, null);
                        } else {
                            i4++;
                        }
                    }
                }
                v28.e().k(53, new Object[0]);
                passcodeActivity.finishFragment();
                break;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) ((l61) obj).c;
                try {
                    cn.v2(photoViewer.V4, photoViewer.H, photoViewer.z2, true);
                    photoViewer.C(false, false);
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 13:
                ((xx8) obj).finishFragment();
                break;
            case 14:
                ((rx8) obj).a.V.p();
                break;
            case 16:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                int i5 = PopupNotificationActivity.f0;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    popupNotificationActivity.startActivity(intent);
                    break;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            case 22:
                RectF rectF = ProfileActivity.o7;
                ((f69) obj).a(1);
                break;
            case 26:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((je8) obj).c;
                ArrayList arrayList = proxyListActivity.I;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    xwa.i((wwa) obj2);
                }
                if (xwa.x1 == null) {
                    proxyListActivity.d = false;
                }
                v28.e().n(proxyListActivity, v28.J4);
                v28.e().k(v28.J4, new Object[0]);
                v28.e().b(proxyListActivity, v28.J4);
                proxyListActivity.o0(true);
                ra2 ra2Var = proxyListActivity.a;
                if (ra2Var != null) {
                    if (xwa.x1 == null) {
                        i2 = proxyListActivity.useProxyRow;
                        ra2Var.h(i2, 0);
                    }
                    proxyListActivity.a.F();
                    break;
                }
                break;
            default:
                rh9 rh9Var = (rh9) ((y39) obj).b;
                i3 = ((e) rh9Var).currentAccount;
                vh9 f = vh9.f(i3);
                ArrayList arrayList2 = rh9Var.b;
                int i7 = f.a;
                int i8 = 0;
                while (i8 < arrayList2.size()) {
                    if (f.c(((Integer) arrayList2.get(i8)).intValue()) == null) {
                        arrayList2.remove(i8);
                        i8--;
                    }
                    i8++;
                }
                if (!arrayList2.isEmpty()) {
                    for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                        uh9 c = f.c(((Integer) arrayList2.get(i9)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        TLMethod_messages_deleteQuickReplyShortcut tLMethod_messages_deleteQuickReplyShortcut = new TLMethod_messages_deleteQuickReplyShortcut();
                        tLMethod_messages_deleteQuickReplyShortcut.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i7).sendRequest(tLMethod_messages_deleteQuickReplyShortcut, new jj2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i7).sendRequest(new TLMethod_account_updateBusinessGreetingMessage(), null);
                            TLRPC.UserFull c2 = cq7.w1(i7).c2(yuc.h(i7).e());
                            if (c2 != null) {
                                c2.flags2 &= -5;
                                c2.business_greeting_message = null;
                                qs7.a0(i7).p2(c2, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i7).sendRequest(new TLMethod_account_updateBusinessAwayMessage(), null);
                            TLRPC.UserFull c22 = cq7.w1(i7).c2(yuc.h(i7).e());
                            if (c22 != null) {
                                c22.flags2 &= -9;
                                c22.business_away_message = null;
                                qs7.a0(i7).p2(c22, true);
                            }
                        }
                    }
                    f.l();
                    qs7 a0 = qs7.a0(i7);
                    a0.a.b(new o71(a0, arrayList2, (byte) 24));
                    v28.f(i7).k(v28.H1, new Object[0]);
                }
                rh9Var.l0();
                break;
        }
    }

    @Override // a78
    public final ipd z1(View view, ipd ipdVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                x26 J0 = cn.J0(ipdVar, false);
                premiumPreviewFragment.s0 = J0;
                premiumPreviewFragment.a.setPadding(0, J0.b, 0, cn.M(48.0f) + premiumPreviewFragment.s0.d);
                un9 un9Var = premiumPreviewFragment.a;
                x26 x26Var = premiumPreviewFragment.s0;
                cn.z3(un9Var, x26Var.a, 0, x26Var.c, 0);
                v19 v19Var = premiumPreviewFragment.Y;
                x26 x26Var2 = premiumPreviewFragment.s0;
                v19Var.setPadding(x26Var2.a, 0, x26Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.N;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.s0.a;
                    int M = cn.M(14.0f);
                    x26 x26Var3 = premiumPreviewFragment.s0;
                    frameLayout.setPadding(i, M, x26Var3.c, x26Var3.d);
                }
                break;
            default:
                kc9 kc9Var = (kc9) obj;
                kc9Var.L = ipdVar.a.f(647);
                kc9Var.h.requestLayout();
                break;
        }
        return ipd.b;
    }

    @Override // mi6
    public final void a() {
    }

    @Override // mi6
    public final void e() {
    }

    @Override // mi6
    public final void f() {
    }

    @Override // fg4
    public final void u0(float f, int i) {
    }
}
