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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p68 implements py4, elc, NativeLifecycleLock.NativePointerCallable, bb6, gh8, ig8, OnSuccessListener, vd, gm0, ab4, n8, gz7, alc, ip6, v46, wa9, xe9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p68(hh3 hh3Var, ih9 ih9Var) {
        this.a = (byte) 29;
        this.b = hh3Var;
    }

    @Override // n8
    public final void b() {
        ((kq8) this.b).e();
    }

    @Override // ip6
    public final boolean c(jp6 jp6Var, boolean z) {
        wv8 wv8Var = (wv8) this.b;
        if (!z) {
            return true;
        }
        wv8Var.d.Z((Long) jp6Var.getTag(), jp6Var);
        return true;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        AudioSource lambda$createAudioSource$5;
        lambda$createAudioSource$5 = PeerConnectionFactory.lambda$createAudioSource$5((MediaConstraints) this.b, j);
        return lambda$createAudioSource$5;
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        ub9 ub9Var;
        vb9 vb9Var = (vb9) this.b;
        ArrayList arrayList = vb9Var.n;
        if (vb9Var.f.d(i) != 0 || (ub9Var = vb9Var.G) == null) {
            return true;
        }
        ub9Var.i(pa7.C1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
        return true;
    }

    @Override // bb6
    public final void e() {
        ((qe8) this.b).y0(true);
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                yv5 I0 = bm.I0(sbdVar, false);
                premiumPreviewFragment.p0 = I0;
                premiumPreviewFragment.a.setPadding(0, I0.b, 0, bm.M(48.0f) + premiumPreviewFragment.p0.d);
                hf9 hf9Var = premiumPreviewFragment.a;
                yv5 yv5Var = premiumPreviewFragment.p0;
                bm.y3(hf9Var, yv5Var.a, 0, yv5Var.c, 0);
                tt8 tt8Var = premiumPreviewFragment.V;
                yv5 yv5Var2 = premiumPreviewFragment.p0;
                tt8Var.setPadding(yv5Var2.a, 0, yv5Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.K;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.p0.a;
                    int M = bm.M(14.0f);
                    yv5 yv5Var3 = premiumPreviewFragment.p0;
                    frameLayout.setPadding(i, M, yv5Var3.c, yv5Var3.d);
                }
                break;
            default:
                d49 d49Var = (d49) obj;
                d49Var.I = sbdVar.a.f(647);
                d49Var.h.requestLayout();
                break;
        }
        return sbd.b;
    }

    @Override // alc
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((pv8) this.b).d;
        if (num.intValue() != 0) {
            return kh6.E(num2.intValue(), ',');
        }
        if (privacyControlActivity.getUserConfig().p()) {
            return kh6.H(',', "Stars", num2.intValue());
        }
        if (privacyControlActivity.B0 == null) {
            SpannableString spannableString = new SpannableString("l");
            wo2 wo2Var = new wo2(R.drawable.msg_mini_lock3, 0);
            float M = bm.M(2.0f);
            float M2 = bm.M(1.0f);
            wo2Var.r = M;
            wo2Var.s = M2;
            spannableString.setSpan(wo2Var, 0, 1, 33);
            privacyControlActivity.B0 = spannableString;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) privacyControlActivity.B0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) kh6.H(',', "Stars", num2.intValue()));
        return spannableStringBuilder;
    }

    @Override // py4
    public final Object h(Object obj) {
        return Float.valueOf(((fo4) this.b).a / 100.0f);
    }

    @Override // elc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                ((PasskeysActivity) obj3).d0((sgc) obj, (View) obj2);
                break;
            case 14:
                nr8 nr8Var = (nr8) obj3;
                Object obj4 = ((sgc) obj).H;
                if (obj4 instanceof pa7) {
                    pa7 pa7Var = (pa7) obj4;
                    Bundle bundle = new Bundle();
                    long B0 = pa7.B0(pa7Var.k);
                    TLRPC.Message message = pa7Var.k;
                    if (B0 >= 0) {
                        bundle.putLong("user_id", pa7.B0(message));
                    } else {
                        bundle.putLong("chat_id", -pa7.B0(message));
                    }
                    bundle.putInt("message_id", pa7Var.f1());
                    kw1 kw1Var = new kw1(bundle);
                    e eVar = nr8Var.a;
                    bm3.B3(kw1Var, pa7Var);
                    eVar.presentFragment(kw1Var);
                    break;
                }
                break;
            default:
                hf9.T0((Canvas) obj, (RectF) obj2, ((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), ((hf9) obj3).o2);
                break;
        }
    }

    @Override // ig8
    public final void k(int i, int i2) {
        wg8 wg8Var = (wg8) ((a40) this.b).e;
        if (i == wg8Var.b) {
            wg8Var.H = i2;
        } else if (i == wg8Var.r) {
            wg8Var.Q = i2;
        } else if (i == wg8Var.d) {
            wg8Var.J = i2;
        } else if (i == wg8Var.c) {
            wg8Var.I = i2;
        } else if (i == wg8Var.f) {
            wg8Var.K = i2;
        } else if (i == wg8Var.e) {
            wg8Var.L = i2;
        } else if (i == wg8Var.w) {
            wg8Var.S = i2;
        } else if (i == wg8Var.s) {
            wg8Var.R = i2;
        } else if (i == wg8Var.x) {
            wg8Var.T = i2;
        } else if (i == wg8Var.y) {
            wg8Var.V = i2;
        } else if (i == wg8Var.h) {
            wg8Var.M = i2;
        } else if (i == wg8Var.n) {
            wg8Var.N = i2;
        }
        dj4 dj4Var = wg8Var.m0;
        if (dj4Var != null) {
            dj4Var.b(true, false, false);
        }
        wg8Var.e();
    }

    @Override // v46
    public final void l(Exception exc) {
        ou ouVar = (ou) this.b;
        RectF rectF = ProfileActivity.s7;
        mf4.e("mlkit: failed to detect language in selection", exc);
        ouVar.run();
    }

    @Override // vd
    public final void m(de deVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) ((w41) obj).c;
                try {
                    bm.u2(photoViewer.S4, photoViewer.E, photoViewer.w2, true);
                    photoViewer.B(false, false);
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 10:
                ((xp8) obj).finishFragment();
                break;
            case 11:
                ((rp8) obj).a.S.p();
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
                    mf4.g(e2, true);
                    return;
                }
            case 19:
                RectF rectF = ProfileActivity.s7;
                ((dx8) obj).a(1);
                break;
            case 23:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((k68) obj).c;
                ArrayList arrayList = proxyListActivity.F;
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    bna.i((ana) obj2);
                }
                if (bna.w1 == null) {
                    proxyListActivity.d = false;
                }
                dv7.e().n(proxyListActivity, dv7.F4);
                dv7.e().k(dv7.F4, new Object[0]);
                dv7.e().b(proxyListActivity, dv7.F4);
                proxyListActivity.h0(true);
                a40 a40Var = proxyListActivity.a;
                if (a40Var != null) {
                    if (bna.w1 == null) {
                        i2 = proxyListActivity.useProxyRow;
                        a40Var.h(i2, 0);
                    }
                    proxyListActivity.a.F();
                    break;
                }
                break;
            default:
                e99 e99Var = (e99) ((vv8) obj).b;
                i3 = ((e) e99Var).currentAccount;
                i99 f = i99.f(i3);
                ArrayList arrayList2 = e99Var.b;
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
                        h99 c = f.c(((Integer) arrayList2.get(i8)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        TLRPC.TL_messages_deleteQuickReplyShortcut tL_messages_deleteQuickReplyShortcut = new TLRPC.TL_messages_deleteQuickReplyShortcut();
                        tL_messages_deleteQuickReplyShortcut.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i6).sendRequest(tL_messages_deleteQuickReplyShortcut, new wg2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i6).sendRequest(new TL_account.updateBusinessGreetingMessage(), null);
                            TLRPC.UserFull Y1 = xi7.s1(i6).Y1(njc.h(i6).e());
                            if (Y1 != null) {
                                Y1.flags2 &= -5;
                                Y1.business_greeting_message = null;
                                ml7.a0(i6).m2(Y1, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i6).sendRequest(new TL_account.updateBusinessAwayMessage(), null);
                            TLRPC.UserFull Y12 = xi7.s1(i6).Y1(njc.h(i6).e());
                            if (Y12 != null) {
                                Y12.flags2 &= -9;
                                Y12.business_away_message = null;
                                ml7.a0(i6).m2(Y12, true);
                            }
                        }
                    }
                    f.l();
                    ml7 a0 = ml7.a0(i6);
                    a0.a.b(new z51(a0, arrayList2, (byte) 24));
                    dv7.f(i6).k(dv7.H1, new Object[0]);
                }
                e99Var.e0();
                break;
        }
    }

    @Override // gm0
    public final void o(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                ((xl8) obj).j(canvas, i);
                break;
            default:
                p99 p99Var = (p99) obj;
                canvas.save();
                RectF rectF = p99Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + bm.M(30.0f));
                p99Var.f(canvas, true, i);
                canvas.restore();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        qh8 qh8Var = (qh8) this.b;
        qh8Var.E0 = true;
        qh8Var.D0 = false;
    }

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        yo8 yo8Var = (yo8) this.b;
        qua quaVar = yo8Var.f;
        it4.d(quaVar, yo8Var.I.e);
        int i2 = nwb.A6;
        kw1 kw1Var = yo8Var.d;
        quaVar.setTextColor(vo2.f(yo8Var.J.e, nwb.w0(i2, kw1Var.getResourceProvider()), nwb.w0(nwb.p7, kw1Var.getResourceProvider())));
    }

    public /* synthetic */ p68(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // bb6
    public final void a() {
    }

    @Override // bb6
    public final void f() {
    }

    @Override // bb6
    public final void j() {
    }

    @Override // ab4
    public final void D(float f, int i) {
    }
}
