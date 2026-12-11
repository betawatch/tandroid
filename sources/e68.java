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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class e68 implements ny4, vkc, NativeLifecycleLock.NativePointerCallable, ab6, xg8, zf8, OnSuccessListener, ud, hm0, za4, n8, ty7, rkc, hp6, s46, na9, oe9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e68(gh3 gh3Var, zg9 zg9Var) {
        this.a = (byte) 29;
        this.b = gh3Var;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                xv5 I0 = am.I0(kbdVar, false);
                premiumPreviewFragment.p0 = I0;
                premiumPreviewFragment.a.setPadding(0, I0.b, 0, am.M(48.0f) + premiumPreviewFragment.p0.d);
                ye9 ye9Var = premiumPreviewFragment.a;
                xv5 xv5Var = premiumPreviewFragment.p0;
                am.y3(ye9Var, xv5Var.a, 0, xv5Var.c, 0);
                jt8 jt8Var = premiumPreviewFragment.V;
                xv5 xv5Var2 = premiumPreviewFragment.p0;
                jt8Var.setPadding(xv5Var2.a, 0, xv5Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.K;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.p0.a;
                    int M = am.M(14.0f);
                    xv5 xv5Var3 = premiumPreviewFragment.p0;
                    frameLayout.setPadding(i, M, xv5Var3.c, xv5Var3.d);
                }
                break;
            default:
                s39 s39Var = (s39) obj;
                s39Var.I = kbdVar.a.f(647);
                s39Var.h.requestLayout();
                break;
        }
        return kbd.b;
    }

    @Override // n8
    public final void b() {
        ((aq8) this.b).e();
    }

    @Override // hp6
    public final boolean c(ip6 ip6Var, boolean z) {
        nv8 nv8Var = (nv8) this.b;
        if (!z) {
            return true;
        }
        nv8Var.d.a0((Long) ip6Var.getTag(), ip6Var);
        return true;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        AudioSource lambda$createAudioSource$5;
        lambda$createAudioSource$5 = PeerConnectionFactory.lambda$createAudioSource$5((MediaConstraints) this.b, j);
        return lambda$createAudioSource$5;
    }

    @Override // oe9
    public final boolean d(int i, View view) {
        lb9 lb9Var;
        mb9 mb9Var = (mb9) this.b;
        ArrayList arrayList = mb9Var.n;
        if (mb9Var.f.d(i) != 0 || (lb9Var = mb9Var.G) == null) {
            return true;
        }
        lb9Var.i(ca7.C1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
        return true;
    }

    @Override // ab6
    public final void e() {
        ((he8) this.b).y0(true);
    }

    @Override // rkc
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((gv8) this.b).d;
        if (num.intValue() != 0) {
            return jh6.E(num2.intValue(), ',');
        }
        if (privacyControlActivity.getUserConfig().p()) {
            return jh6.H(',', "Stars", num2.intValue());
        }
        if (privacyControlActivity.B0 == null) {
            SpannableString spannableString = new SpannableString("l");
            wo2 wo2Var = new wo2(R.drawable.msg_mini_lock3, 0);
            float M = am.M(2.0f);
            float M2 = am.M(1.0f);
            wo2Var.r = M;
            wo2Var.s = M2;
            spannableString.setSpan(wo2Var, 0, 1, 33);
            privacyControlActivity.B0 = spannableString;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) privacyControlActivity.B0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) jh6.H(',', "Stars", num2.intValue()));
        return spannableStringBuilder;
    }

    @Override // vkc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                ((PasskeysActivity) obj3).e0((ggc) obj, (View) obj2);
                break;
            case 14:
                dr8 dr8Var = (dr8) obj3;
                Object obj4 = ((ggc) obj).H;
                if (obj4 instanceof ca7) {
                    ca7 ca7Var = (ca7) obj4;
                    Bundle bundle = new Bundle();
                    long B0 = ca7.B0(ca7Var.k);
                    TLRPC.Message message = ca7Var.k;
                    if (B0 >= 0) {
                        bundle.putLong("user_id", ca7.B0(message));
                    } else {
                        bundle.putLong("chat_id", -ca7.B0(message));
                    }
                    bundle.putInt("message_id", ca7Var.f1());
                    hw1 hw1Var = new hw1(bundle);
                    e eVar = dr8Var.a;
                    am3.C3(hw1Var, ca7Var);
                    eVar.presentFragment(hw1Var);
                    break;
                }
                break;
            default:
                ye9.T0((Canvas) obj, (RectF) obj2, ((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), ((ye9) obj3).o2);
                break;
        }
    }

    @Override // ny4
    public final Object j(Object obj) {
        return Float.valueOf(((eo4) this.b).a / 100.0f);
    }

    @Override // zf8
    public final void k(int i, int i2) {
        ng8 ng8Var = (ng8) ((t82) this.b).e;
        if (i == ng8Var.b) {
            ng8Var.H = i2;
        } else if (i == ng8Var.r) {
            ng8Var.Q = i2;
        } else if (i == ng8Var.d) {
            ng8Var.J = i2;
        } else if (i == ng8Var.c) {
            ng8Var.I = i2;
        } else if (i == ng8Var.f) {
            ng8Var.K = i2;
        } else if (i == ng8Var.e) {
            ng8Var.L = i2;
        } else if (i == ng8Var.w) {
            ng8Var.S = i2;
        } else if (i == ng8Var.s) {
            ng8Var.R = i2;
        } else if (i == ng8Var.x) {
            ng8Var.T = i2;
        } else if (i == ng8Var.y) {
            ng8Var.V = i2;
        } else if (i == ng8Var.h) {
            ng8Var.M = i2;
        } else if (i == ng8Var.n) {
            ng8Var.N = i2;
        }
        cj4 cj4Var = ng8Var.m0;
        if (cj4Var != null) {
            cj4Var.b(true, false, false);
        }
        ng8Var.e();
    }

    @Override // hm0
    public final void m(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                ((nl8) obj).j(canvas, i);
                break;
            default:
                g99 g99Var = (g99) obj;
                canvas.save();
                RectF rectF = g99Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + am.M(30.0f));
                g99Var.f(canvas, true, i);
                canvas.restore();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        hh8 hh8Var = (hh8) this.b;
        hh8Var.E0 = true;
        hh8Var.D0 = false;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) ((w41) obj).c;
                try {
                    am.u2(photoViewer.S4, photoViewer.E, photoViewer.w2, true);
                    photoViewer.A(false, false);
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 10:
                ((np8) obj).finishFragment();
                break;
            case 11:
                ((hp8) obj).a.S.p();
                break;
            case 13:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                int i4 = PopupNotificationActivity.c0;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    popupNotificationActivity.startActivity(intent);
                    break;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            case 19:
                RectF rectF = ProfileActivity.s7;
                ((uw8) obj).a(1);
                break;
            case 23:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((z58) obj).c;
                ArrayList arrayList = proxyListActivity.F;
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    uma.i((tma) obj2);
                }
                if (uma.w1 == null) {
                    proxyListActivity.d = false;
                }
                ru7.e().n(proxyListActivity, ru7.F4);
                ru7.e().k(ru7.F4, new Object[0]);
                ru7.e().b(proxyListActivity, ru7.F4);
                proxyListActivity.i0(true);
                t82 t82Var = proxyListActivity.a;
                if (t82Var != null) {
                    if (uma.w1 == null) {
                        i2 = proxyListActivity.useProxyRow;
                        t82Var.h(i2, 0);
                    }
                    proxyListActivity.a.F();
                    break;
                }
                break;
            default:
                v89 v89Var = (v89) ((mv8) obj).b;
                i3 = ((e) v89Var).currentAccount;
                z89 f = z89.f(i3);
                ArrayList arrayList2 = v89Var.b;
                int i6 = f.a;
                int i7 = 0;
                while (i7 < arrayList2.size()) {
                    if (f.c(((Integer) arrayList2.get(i7)).intValue()) == null) {
                        arrayList2.remove(i7);
                        i7--;
                    }
                    i7++;
                }
                if (!arrayList2.isEmpty()) {
                    for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                        y89 c = f.c(((Integer) arrayList2.get(i8)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        TLRPC.TL_messages_deleteQuickReplyShortcut tL_messages_deleteQuickReplyShortcut = new TLRPC.TL_messages_deleteQuickReplyShortcut();
                        tL_messages_deleteQuickReplyShortcut.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i6).sendRequest(tL_messages_deleteQuickReplyShortcut, new vg2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i6).sendRequest(new TL_account.updateBusinessGreetingMessage(), null);
                            TLRPC.UserFull Y1 = li7.s1(i6).Y1(djc.h(i6).e());
                            if (Y1 != null) {
                                Y1.flags2 &= -5;
                                Y1.business_greeting_message = null;
                                zk7.a0(i6).m2(Y1, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i6).sendRequest(new TL_account.updateBusinessAwayMessage(), null);
                            TLRPC.UserFull Y12 = li7.s1(i6).Y1(djc.h(i6).e());
                            if (Y12 != null) {
                                Y12.flags2 &= -9;
                                Y12.business_away_message = null;
                                zk7.a0(i6).m2(Y12, true);
                            }
                        }
                    }
                    f.l();
                    zk7 a0 = zk7.a0(i6);
                    a0.a.b(new z51(a0, arrayList2, (byte) 24));
                    ru7.f(i6).k(ru7.H1, new Object[0]);
                }
                v89Var.f0();
                break;
        }
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        oo8 oo8Var = (oo8) this.b;
        kua kuaVar = oo8Var.f;
        gt4.d(kuaVar, oo8Var.I.e);
        int i2 = jwb.A6;
        hw1 hw1Var = oo8Var.d;
        kuaVar.setTextColor(vo2.f(oo8Var.J.e, jwb.w0(i2, hw1Var.getResourceProvider()), jwb.w0(jwb.p7, hw1Var.getResourceProvider())));
    }

    @Override // s46
    public final void r(Exception exc) {
        ou ouVar = (ou) this.b;
        RectF rectF = ProfileActivity.s7;
        lf4.e("mlkit: failed to detect language in selection", exc);
        ouVar.run();
    }

    public /* synthetic */ e68(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ab6
    public final void a() {
    }

    @Override // ab6
    public final void f() {
    }

    @Override // ab6
    public final void h() {
    }

    @Override // za4
    public final void I(float f, int i) {
    }
}
