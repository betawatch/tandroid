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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u78 implements omc, NativeLifecycleLock.NativePointerCallable, wb6, yh8, ah8, OnSuccessListener, vd, hm0, nb4, n8, sz7, kmc, bq6, o56, ob9, qf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u78(sh3 sh3Var, bi9 bi9Var) {
        this.a = (byte) 28;
        this.b = sh3Var;
    }

    @Override // n8
    public final void b() {
        ((ar8) this.b).e();
    }

    @Override // qf9
    public final boolean c(int i, View view) {
        mc9 mc9Var;
        nc9 nc9Var = (nc9) this.b;
        ArrayList arrayList = nc9Var.n;
        if (nc9Var.f.d(i) != 0 || (mc9Var = nc9Var.G) == null) {
            return true;
        }
        mc9Var.j(xa7.C1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
        return true;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        AudioSource lambda$createAudioSource$5;
        lambda$createAudioSource$5 = PeerConnectionFactory.lambda$createAudioSource$5((MediaConstraints) this.b, j);
        return lambda$createAudioSource$5;
    }

    @Override // bq6
    public final boolean d(cq6 cq6Var, boolean z) {
        mw8 mw8Var = (mw8) this.b;
        if (!z) {
            return true;
        }
        mw8Var.d.a0((Long) cq6Var.getTag(), cq6Var);
        return true;
    }

    @Override // wb6
    public final void e() {
        ((jf8) this.b).y0(true);
    }

    @Override // kmc
    public final Object f(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((fw8) this.b).d;
        if (num.intValue() != 0) {
            return fi6.E(num2.intValue(), ',');
        }
        if (privacyControlActivity.getUserConfig().p()) {
            return fi6.H(',', "Stars", num2.intValue());
        }
        if (privacyControlActivity.B0 == null) {
            SpannableString spannableString = new SpannableString("l");
            ip2 ip2Var = new ip2(R.drawable.msg_mini_lock3, 0);
            float M = bm.M(2.0f);
            float M2 = bm.M(1.0f);
            ip2Var.r = M;
            ip2Var.s = M2;
            spannableString.setSpan(ip2Var, 0, 1, 33);
            privacyControlActivity.B0 = spannableString;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) privacyControlActivity.B0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) fi6.H(',', "Stars", num2.intValue()));
        return spannableStringBuilder;
    }

    @Override // ah8
    public final void i(int i, int i2) {
        oh8 oh8Var = (oh8) ((t82) this.b).e;
        if (i == oh8Var.b) {
            oh8Var.H = i2;
        } else if (i == oh8Var.r) {
            oh8Var.Q = i2;
        } else if (i == oh8Var.d) {
            oh8Var.J = i2;
        } else if (i == oh8Var.c) {
            oh8Var.I = i2;
        } else if (i == oh8Var.f) {
            oh8Var.K = i2;
        } else if (i == oh8Var.e) {
            oh8Var.L = i2;
        } else if (i == oh8Var.w) {
            oh8Var.S = i2;
        } else if (i == oh8Var.s) {
            oh8Var.R = i2;
        } else if (i == oh8Var.x) {
            oh8Var.T = i2;
        } else if (i == oh8Var.y) {
            oh8Var.V = i2;
        } else if (i == oh8Var.h) {
            oh8Var.M = i2;
        } else if (i == oh8Var.n) {
            oh8Var.N = i2;
        }
        pj4 pj4Var = oh8Var.m0;
        if (pj4Var != null) {
            pj4Var.b(true, false, false);
        }
        oh8Var.d();
    }

    @Override // omc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((PasskeysActivity) obj3).e0((zhc) obj, (View) obj2);
                break;
            case 13:
                ds8 ds8Var = (ds8) obj3;
                Object obj4 = ((zhc) obj).H;
                if (obj4 instanceof xa7) {
                    xa7 xa7Var = (xa7) obj4;
                    Bundle bundle = new Bundle();
                    long B0 = xa7.B0(xa7Var.k);
                    TLRPC.Message message = xa7Var.k;
                    if (B0 >= 0) {
                        bundle.putLong("user_id", xa7.B0(message));
                    } else {
                        bundle.putLong("chat_id", -xa7.B0(message));
                    }
                    bundle.putInt("message_id", xa7Var.f1());
                    gw1 gw1Var = new gw1(bundle);
                    e eVar = ds8Var.a;
                    nm3.C3(gw1Var, xa7Var);
                    eVar.presentFragment(gw1Var);
                    break;
                }
                break;
            case 27:
                ag9.U0((Canvas) obj, (RectF) obj2, ((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), ((ag9) obj3).o2);
                break;
            default:
                kk9 kk9Var = (kk9) obj3;
                zhc zhcVar = (zhc) obj;
                lk9 lk9Var = kk9Var.w;
                if (zhcVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = kk9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption == null) {
                        TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = kk9Var.c;
                        if (tL_reportResultChooseOption == null) {
                            TLRPC.TL_reportResultAddComment tL_reportResultAddComment = kk9Var.d;
                            if (tL_reportResultAddComment == null) {
                                CharSequence charSequence = zhcVar.m;
                                int i = lk9.r1;
                                lk9Var.F0(charSequence, null, null);
                                break;
                            } else {
                                byte[] bArr = tL_reportResultAddComment.option;
                                if (bArr != null) {
                                    int i2 = lk9.r1;
                                    lk9Var.F0(null, bArr, null);
                                    break;
                                }
                            }
                        } else {
                            TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(zhcVar.d);
                            if (tL_messageReportOption != null) {
                                String str = tL_messageReportOption.text;
                                byte[] bArr2 = tL_messageReportOption.option;
                                int i3 = lk9.r1;
                                lk9Var.F0(str, bArr2, null);
                                break;
                            }
                        }
                    } else {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(zhcVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str2 = tL_sponsoredMessageReportOption.text;
                            byte[] bArr3 = tL_sponsoredMessageReportOption.option;
                            int i4 = lk9.r1;
                            lk9Var.F0(str2, bArr3, null);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // o56
    public final void k(Exception exc) {
        pu puVar = (pu) this.b;
        RectF rectF = ProfileActivity.s7;
        zf4.e("mlkit: failed to detect language in selection", exc);
        puVar.run();
    }

    @Override // hm0
    public final void n(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                ((nm8) obj).j(canvas, i);
                break;
            default:
                ha9 ha9Var = (ha9) obj;
                canvas.save();
                RectF rectF = ha9Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + bm.M(30.0f));
                ha9Var.f(canvas, true, i);
                canvas.restore();
                break;
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                PhotoViewer photoViewer = (PhotoViewer) ((w41) obj).c;
                try {
                    bm.u2(photoViewer.S4, photoViewer.E, photoViewer.w2, true);
                    photoViewer.A(false, false);
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 9:
                ((nq8) obj).finishFragment();
                break;
            case 10:
                ((hq8) obj).a.S.p();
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
                    zf4.g(e2, true);
                    return;
                }
            case 18:
                RectF rectF = ProfileActivity.s7;
                ((ux8) obj).a(1);
                break;
            case 22:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((a78) obj).c;
                ArrayList arrayList = proxyListActivity.F;
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    doa.i((coa) obj2);
                }
                if (doa.x1 == null) {
                    proxyListActivity.d = false;
                }
                ov7.e().n(proxyListActivity, ov7.F4);
                ov7.e().k(ov7.F4, new Object[0]);
                ov7.e().b(proxyListActivity, ov7.F4);
                proxyListActivity.i0(true);
                t82 t82Var = proxyListActivity.a;
                if (t82Var != null) {
                    if (doa.x1 == null) {
                        i2 = proxyListActivity.useProxyRow;
                        t82Var.h(i2, 0);
                    }
                    proxyListActivity.a.F();
                    break;
                }
                break;
            default:
                w99 w99Var = (w99) ((lw8) obj).b;
                i3 = ((e) w99Var).currentAccount;
                aa9 f = aa9.f(i3);
                ArrayList arrayList2 = w99Var.b;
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
                        z99 c = f.c(((Integer) arrayList2.get(i8)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        TLRPC.TL_messages_deleteQuickReplyShortcut tL_messages_deleteQuickReplyShortcut = new TLRPC.TL_messages_deleteQuickReplyShortcut();
                        tL_messages_deleteQuickReplyShortcut.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i6).sendRequest(tL_messages_deleteQuickReplyShortcut, new eh2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i6).sendRequest(new TL_account.updateBusinessGreetingMessage(), null);
                            TLRPC.UserFull Y1 = ij7.s1(i6).Y1(wkc.h(i6).e());
                            if (Y1 != null) {
                                Y1.flags2 &= -5;
                                Y1.business_greeting_message = null;
                                wl7.a0(i6).o2(Y1, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i6).sendRequest(new TL_account.updateBusinessAwayMessage(), null);
                            TLRPC.UserFull Y12 = ij7.s1(i6).Y1(wkc.h(i6).e());
                            if (Y12 != null) {
                                Y12.flags2 &= -9;
                                Y12.business_away_message = null;
                                wl7.a0(i6).o2(Y12, true);
                            }
                        }
                    }
                    f.l();
                    wl7 a0 = wl7.a0(i6);
                    a0.a.b(new z51(a0, arrayList2, (byte) 24));
                    ov7.f(i6).k(ov7.H1, new Object[0]);
                }
                w99Var.f0();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ii8 ii8Var = (ii8) this.b;
        ii8Var.E0 = true;
        ii8Var.D0 = false;
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                sw5 I0 = bm.I0(eddVar, false);
                premiumPreviewFragment.p0 = I0;
                premiumPreviewFragment.a.setPadding(0, I0.b, 0, bm.M(48.0f) + premiumPreviewFragment.p0.d);
                ag9 ag9Var = premiumPreviewFragment.a;
                sw5 sw5Var = premiumPreviewFragment.p0;
                bm.y3(ag9Var, sw5Var.a, 0, sw5Var.c, 0);
                ju8 ju8Var = premiumPreviewFragment.V;
                sw5 sw5Var2 = premiumPreviewFragment.p0;
                ju8Var.setPadding(sw5Var2.a, 0, sw5Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.K;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.p0.a;
                    int M = bm.M(14.0f);
                    sw5 sw5Var3 = premiumPreviewFragment.p0;
                    frameLayout.setPadding(i, M, sw5Var3.c, sw5Var3.d);
                }
                break;
            default:
                u49 u49Var = (u49) obj;
                u49Var.I = eddVar.a.f(647);
                u49Var.h.requestLayout();
                break;
        }
        return edd.b;
    }

    @Override // nb4
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        op8 op8Var = (op8) this.b;
        sva svaVar = op8Var.f;
        tt4.d(svaVar, op8Var.I.e);
        int i2 = vxb.u6;
        gw1 gw1Var = op8Var.d;
        svaVar.setTextColor(hp2.f(op8Var.J.e, vxb.u0(i2, gw1Var.getResourceProvider()), vxb.u0(vxb.j7, gw1Var.getResourceProvider())));
    }

    public /* synthetic */ u78(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // wb6
    public final void a() {
    }

    @Override // wb6
    public final void g() {
    }

    @Override // wb6
    public final void h() {
    }

    @Override // nb4
    public final void F(float f, int i) {
    }
}
