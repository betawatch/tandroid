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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h48 implements nic, NativeLifecycleLock.NativePointerCallable, e96, le8, nd8, OnSuccessListener, md, wl0, sa4, l8, kw7, jic, jn6, z26, y79, bc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h48(wg3 wg3Var, oe9 oe9Var) {
        this.a = (byte) 28;
        this.b = wg3Var;
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        cm8 cm8Var = (cm8) this.b;
        tra traVar = cm8Var.f;
        qs4.d(traVar, cm8Var.I.e);
        int i2 = wtb.A6;
        bw1 bw1Var = cm8Var.d;
        traVar.setTextColor(lo2.f(cm8Var.J.e, wtb.v0(i2, bw1Var.getResourceProvider()), wtb.v0(wtb.p7, bw1Var.getResourceProvider())));
    }

    @Override // jn6
    public final boolean a(kn6 kn6Var, boolean z) {
        bt8 bt8Var = (bt8) this.b;
        if (!z) {
            return true;
        }
        bt8Var.d.Z((Long) kn6Var.getTag(), kn6Var);
        return true;
    }

    @Override // bc9
    public final boolean c(int i, View view) {
        w89 w89Var;
        x89 x89Var = (x89) this.b;
        ArrayList arrayList = x89Var.n;
        if (x89Var.f.d(i) != 0 || (w89Var = x89Var.G) == null) {
            return true;
        }
        w89Var.k(s87.B1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
        return true;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        AudioSource lambda$createAudioSource$5;
        lambda$createAudioSource$5 = PeerConnectionFactory.lambda$createAudioSource$5((MediaConstraints) this.b, j);
        return lambda$createAudioSource$5;
    }

    @Override // l8
    public final void d() {
        ((on8) this.b).e();
    }

    @Override // e96
    public final void e() {
        ((vb8) this.b).y0(true);
    }

    @Override // nic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((PasskeysActivity) obj3).d0((bec) obj, (View) obj2);
                break;
            case 13:
                ro8 ro8Var = (ro8) obj3;
                Object obj4 = ((bec) obj).H;
                if (obj4 instanceof s87) {
                    s87 s87Var = (s87) obj4;
                    Bundle bundle = new Bundle();
                    long B0 = s87.B0(s87Var.k);
                    TLRPC.Message message = s87Var.k;
                    if (B0 >= 0) {
                        bundle.putLong("user_id", s87.B0(message));
                    } else {
                        bundle.putLong("chat_id", -s87.B0(message));
                    }
                    bundle.putInt("message_id", s87Var.e1());
                    bw1 bw1Var = new bw1(bundle);
                    e eVar = ro8Var.a;
                    rl3.C3(bw1Var, s87Var);
                    eVar.presentFragment(bw1Var);
                    break;
                }
                break;
            case 27:
                ((lc9) obj3).S0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                break;
            default:
                wg9 wg9Var = (wg9) obj3;
                bec becVar = (bec) obj;
                xg9 xg9Var = wg9Var.w;
                if (becVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = wg9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption == null) {
                        TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = wg9Var.c;
                        if (tL_reportResultChooseOption == null) {
                            TLRPC.TL_reportResultAddComment tL_reportResultAddComment = wg9Var.d;
                            if (tL_reportResultAddComment == null) {
                                CharSequence charSequence = becVar.m;
                                int i = xg9.r1;
                                xg9Var.F0(charSequence, null, null);
                                break;
                            } else {
                                byte[] bArr = tL_reportResultAddComment.option;
                                if (bArr != null) {
                                    int i2 = xg9.r1;
                                    xg9Var.F0(null, bArr, null);
                                    break;
                                }
                            }
                        } else {
                            TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(becVar.d);
                            if (tL_messageReportOption != null) {
                                String str = tL_messageReportOption.text;
                                byte[] bArr2 = tL_messageReportOption.option;
                                int i3 = xg9.r1;
                                xg9Var.F0(str, bArr2, null);
                                break;
                            }
                        }
                    } else {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(becVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str2 = tL_sponsoredMessageReportOption.text;
                            byte[] bArr3 = tL_sponsoredMessageReportOption.option;
                            int i4 = xg9.r1;
                            xg9Var.F0(str2, bArr3, null);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // jic
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((ts8) this.b).d;
        if (num.intValue() != 0) {
            return of6.E(num2.intValue(), ',');
        }
        if (privacyControlActivity.getUserConfig().p()) {
            return of6.H(',', "Stars", num2.intValue());
        }
        if (privacyControlActivity.B0 == null) {
            SpannableString spannableString = new SpannableString("l");
            mo2 mo2Var = new mo2(R.drawable.msg_mini_lock3, 0);
            float M = ol.M(2.0f);
            float M2 = ol.M(1.0f);
            mo2Var.r = M;
            mo2Var.s = M2;
            spannableString.setSpan(mo2Var, 0, 1, 33);
            privacyControlActivity.B0 = spannableString;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) privacyControlActivity.B0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) of6.H(',', "Stars", num2.intValue()));
        return spannableStringBuilder;
    }

    @Override // nd8
    public final void k(int i, int i2) {
        be8 be8Var = (be8) ((p30) this.b).e;
        if (i == be8Var.b) {
            be8Var.H = i2;
        } else if (i == be8Var.r) {
            be8Var.Q = i2;
        } else if (i == be8Var.d) {
            be8Var.J = i2;
        } else if (i == be8Var.c) {
            be8Var.I = i2;
        } else if (i == be8Var.f) {
            be8Var.K = i2;
        } else if (i == be8Var.e) {
            be8Var.L = i2;
        } else if (i == be8Var.w) {
            be8Var.S = i2;
        } else if (i == be8Var.s) {
            be8Var.R = i2;
        } else if (i == be8Var.x) {
            be8Var.T = i2;
        } else if (i == be8Var.y) {
            be8Var.V = i2;
        } else if (i == be8Var.h) {
            be8Var.M = i2;
        } else if (i == be8Var.n) {
            be8Var.N = i2;
        }
        li4 li4Var = be8Var.m0;
        if (li4Var != null) {
            li4Var.b(true, false, false);
        }
        be8Var.d();
    }

    @Override // z26
    public final void l(Exception exc) {
        du duVar = (du) this.b;
        RectF rectF = ProfileActivity.Z6;
        ue4.e("mlkit: failed to detect language in selection", exc);
        duVar.run();
    }

    @Override // wl0
    public final void m(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                ((aj8) obj).j(canvas, i);
                break;
            default:
                r69 r69Var = (r69) obj;
                canvas.save();
                RectF rectF = r69Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + ol.M(30.0f));
                r69Var.f(canvas, true, i);
                canvas.restore();
                break;
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                PhotoViewer photoViewer = (PhotoViewer) ((l41) obj).c;
                try {
                    ol.s2(photoViewer.S4, photoViewer.E, photoViewer.w2, true);
                    photoViewer.z(false, false);
                    break;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 9:
                ((bn8) obj).finishFragment();
                break;
            case 10:
                ((vm8) obj).a.S.p();
                break;
            case 12:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                int i4 = PopupNotificationActivity.c0;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    popupNotificationActivity.startActivity(intent);
                    break;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
            case 18:
                RectF rectF = ProfileActivity.Z6;
                ((lu8) obj).a(1);
                break;
            case 22:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((n38) obj).c;
                ArrayList arrayList = proxyListActivity.F;
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    lka.i((kka) obj2);
                }
                if (lka.w1 == null) {
                    proxyListActivity.d = false;
                }
                ds7.e().n(proxyListActivity, ds7.D4);
                ds7.e().k(ds7.D4, new Object[0]);
                ds7.e().b(proxyListActivity, ds7.D4);
                proxyListActivity.h0(true);
                p30 p30Var = proxyListActivity.a;
                if (p30Var != null) {
                    if (lka.w1 == null) {
                        i2 = proxyListActivity.useProxyRow;
                        p30Var.h(i2, 0);
                    }
                    proxyListActivity.a.F();
                    break;
                }
                break;
            default:
                g69 g69Var = (g69) ((at8) obj).b;
                i3 = ((e) g69Var).currentAccount;
                k69 f = k69.f(i3);
                ArrayList arrayList2 = g69Var.b;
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
                        j69 c = f.c(((Integer) arrayList2.get(i8)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        TLRPC.TL_messages_deleteQuickReplyShortcut tL_messages_deleteQuickReplyShortcut = new TLRPC.TL_messages_deleteQuickReplyShortcut();
                        tL_messages_deleteQuickReplyShortcut.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i6).sendRequest(tL_messages_deleteQuickReplyShortcut, new ng2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i6).sendRequest(new TL_account.updateBusinessGreetingMessage(), null);
                            TLRPC.UserFull Y1 = yg7.s1(i6).Y1(xgc.h(i6).e());
                            if (Y1 != null) {
                                Y1.flags2 &= -5;
                                Y1.business_greeting_message = null;
                                oj7.a0(i6).l2(Y1, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i6).sendRequest(new TL_account.updateBusinessAwayMessage(), null);
                            TLRPC.UserFull Y12 = yg7.s1(i6).Y1(xgc.h(i6).e());
                            if (Y12 != null) {
                                Y12.flags2 &= -9;
                                Y12.business_away_message = null;
                                oj7.a0(i6).l2(Y12, true);
                            }
                        }
                    }
                    f.l();
                    oj7 a0 = oj7.a0(i6);
                    a0.a.c(new o51(a0, arrayList2, (byte) 24));
                    ds7.f(i6).k(ds7.F1, new Object[0]);
                }
                g69Var.e0();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ve8 ve8Var = (ve8) this.b;
        ve8Var.E0 = true;
        ve8Var.D0 = false;
    }

    @Override // kw7
    public final d9d p0(View view, d9d d9dVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                eu5 I0 = ol.I0(d9dVar, false);
                premiumPreviewFragment.p0 = I0;
                premiumPreviewFragment.a.setPadding(0, I0.b, 0, ol.M(48.0f) + premiumPreviewFragment.p0.d);
                lc9 lc9Var = premiumPreviewFragment.a;
                eu5 eu5Var = premiumPreviewFragment.p0;
                ol.w3(lc9Var, eu5Var.a, 0, eu5Var.c, 0);
                xq8 xq8Var = premiumPreviewFragment.V;
                eu5 eu5Var2 = premiumPreviewFragment.p0;
                xq8Var.setPadding(eu5Var2.a, 0, eu5Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.K;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.p0.a;
                    int M = ol.M(14.0f);
                    eu5 eu5Var3 = premiumPreviewFragment.p0;
                    frameLayout.setPadding(i, M, eu5Var3.c, eu5Var3.d);
                }
                break;
            default:
                b19 b19Var = (b19) obj;
                b19Var.I = d9dVar.a.f(647);
                b19Var.h.requestLayout();
                break;
        }
        return d9d.b;
    }

    public /* synthetic */ h48(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // e96
    public final void b() {
    }

    @Override // e96
    public final void h() {
    }

    @Override // e96
    public final void i() {
    }

    @Override // sa4
    public final void G(float f, int i) {
    }
}
