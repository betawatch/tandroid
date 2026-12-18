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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class td8 implements wd, h35, wvc, NativeLifecycleLock.NativePointerCallable, fh6, uo8, wn8, OnSuccessListener, xm0, df4, n8, i68, svc, nv6, ya6, qi9, rm9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ td8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                u16 I0 = cm.I0(codVar, false);
                premiumPreviewFragment.s0 = I0;
                premiumPreviewFragment.a.setPadding(0, I0.b, 0, cm.M(48.0f) + premiumPreviewFragment.s0.d);
                bn9 bn9Var = premiumPreviewFragment.a;
                u16 u16Var = premiumPreviewFragment.s0;
                cm.y3(bn9Var, u16Var.a, 0, u16Var.c, 0);
                i19 i19Var = premiumPreviewFragment.Y;
                u16 u16Var2 = premiumPreviewFragment.s0;
                i19Var.setPadding(u16Var2.a, 0, u16Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.N;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.s0.a;
                    int M = cm.M(14.0f);
                    u16 u16Var3 = premiumPreviewFragment.s0;
                    frameLayout.setPadding(i, M, u16Var3.c, u16Var3.d);
                }
                break;
            default:
                sb9 sb9Var = (sb9) obj;
                sb9Var.L = codVar.a.f(647);
                sb9Var.h.requestLayout();
                break;
        }
        return cod.b;
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        lw8 lw8Var = (lw8) this.b;
        t3b t3bVar = lw8Var.f;
        sx4.d(t3bVar, lw8Var.L.e);
        int i2 = j6c.u6;
        zw1 zw1Var = lw8Var.d;
        t3bVar.setTextColor(lq2.f(lw8Var.M.e, j6c.u0(i2, zw1Var.getResourceProvider()), j6c.u0(j6c.j7, zw1Var.getResourceProvider())));
    }

    @Override // n8
    public final void b() {
        ((xx8) this.b).e();
    }

    @Override // nv6
    public final boolean c(ov6 ov6Var, boolean z) {
        l39 l39Var = (l39) this.b;
        if (!z) {
            return true;
        }
        l39Var.d.g0((Long) ov6Var.getTag(), ov6Var);
        return true;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        AudioSource lambda$createAudioSource$5;
        lambda$createAudioSource$5 = PeerConnectionFactory.lambda$createAudioSource$5((MediaConstraints) this.b, j);
        return lambda$createAudioSource$5;
    }

    @Override // rm9
    public final boolean d(int i, View view) {
        oj9 oj9Var;
        pj9 pj9Var = (pj9) this.b;
        ArrayList arrayList = pj9Var.n;
        if (pj9Var.f.d(i) != 0 || (oj9Var = pj9Var.J) == null) {
            return true;
        }
        oj9Var.h(ug7.C1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
        return true;
    }

    @Override // fh6
    public final void e() {
        ((fm8) this.b).x0(true);
    }

    @Override // wn8
    public final void h(int i, int i2) {
        ko8 ko8Var = (ko8) ((w92) this.b).e;
        if (i == ko8Var.b) {
            ko8Var.K = i2;
        } else if (i == ko8Var.r) {
            ko8Var.T = i2;
        } else if (i == ko8Var.d) {
            ko8Var.M = i2;
        } else if (i == ko8Var.c) {
            ko8Var.L = i2;
        } else if (i == ko8Var.f) {
            ko8Var.N = i2;
        } else if (i == ko8Var.e) {
            ko8Var.O = i2;
        } else if (i == ko8Var.w) {
            ko8Var.V = i2;
        } else if (i == ko8Var.s) {
            ko8Var.U = i2;
        } else if (i == ko8Var.x) {
            ko8Var.W = i2;
        } else if (i == ko8Var.y) {
            ko8Var.b0 = i2;
        } else if (i == ko8Var.h) {
            ko8Var.P = i2;
        } else if (i == ko8Var.n) {
            ko8Var.Q = i2;
        }
        gn4 gn4Var = ko8Var.p0;
        if (gn4Var != null) {
            gn4Var.b(true, false, false);
        }
        ko8Var.d();
    }

    @Override // svc
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((d39) this.b).d;
        if (num.intValue() != 0) {
            return on6.E(num2.intValue(), ',');
        }
        if (privacyControlActivity.getUserConfig().p()) {
            return on6.H(',', "Stars", num2.intValue());
        }
        if (privacyControlActivity.E0 == null) {
            SpannableString spannableString = new SpannableString("l");
            mq2 mq2Var = new mq2(R.drawable.msg_mini_lock3, 0);
            float M = cm.M(2.0f);
            float M2 = cm.M(1.0f);
            mq2Var.r = M;
            mq2Var.s = M2;
            spannableString.setSpan(mq2Var, 0, 1, 33);
            privacyControlActivity.E0 = spannableString;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) privacyControlActivity.E0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) on6.H(',', "Stars", num2.intValue()));
        return spannableStringBuilder;
    }

    @Override // ya6
    public final void j(Exception exc) {
        ru ruVar = (ru) this.b;
        RectF rectF = ProfileActivity.v7;
        pj4.e("mlkit: failed to detect language in selection", exc);
        ruVar.run();
    }

    @Override // wvc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 2:
                ((PasskeysActivity) obj3).k0((zqc) obj, (View) obj2);
                break;
            case 15:
                az8 az8Var = (az8) obj3;
                Object obj4 = ((zqc) obj).H;
                if (obj4 instanceof ug7) {
                    ug7 ug7Var = (ug7) obj4;
                    Bundle bundle = new Bundle();
                    long B0 = ug7.B0(ug7Var.k);
                    TLRPC.Message message = ug7Var.k;
                    if (B0 >= 0) {
                        bundle.putLong("user_id", ug7.B0(message));
                    } else {
                        bundle.putLong("chat_id", -ug7.B0(message));
                    }
                    bundle.putInt("message_id", ug7Var.f1());
                    zw1 zw1Var = new zw1(bundle);
                    e eVar = az8Var.a;
                    bp3.J3(zw1Var, ug7Var);
                    eVar.presentFragment(zw1Var);
                    break;
                }
                break;
            default:
                bn9.U0((Canvas) obj, (RectF) obj2, ((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), ((bn9) obj3).r2);
                break;
        }
    }

    @Override // xm0
    public final void l(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((jt8) obj).j(canvas, i);
                break;
            default:
                ih9 ih9Var = (ih9) obj;
                canvas.save();
                RectF rectF = ih9Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + cm.M(30.0f));
                ih9Var.f(canvas, true, i);
                canvas.restore();
                break;
        }
    }

    @Override // h35
    public final Object m(Object obj) {
        return Float.valueOf(((ns4) this.b).a / 100.0f);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ep8 ep8Var = (ep8) this.b;
        ep8Var.H0 = true;
        ep8Var.G0 = false;
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                hwa.r = "";
                hwa.w = false;
                hwa.x();
                passcodeActivity.getMediaDataController().o();
                int childCount = passcodeActivity.c.getChildCount();
                int i4 = 0;
                while (true) {
                    if (i4 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i4);
                        if (childAt instanceof z4c) {
                            m7c.X(((z4c) childAt).getTextView(), j6c.y6, null);
                        } else {
                            i4++;
                        }
                    }
                }
                v18.e().k(53, new Object[0]);
                passcodeActivity.finishFragment();
                break;
            case 8:
                PhotoViewer photoViewer = (PhotoViewer) ((n51) obj).c;
                try {
                    cm.u2(photoViewer.V4, photoViewer.H, photoViewer.z2, true);
                    photoViewer.A(false, false);
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 11:
                ((kx8) obj).finishFragment();
                break;
            case 12:
                ((ex8) obj).a.V.p();
                break;
            case 14:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                int i5 = PopupNotificationActivity.f0;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    popupNotificationActivity.startActivity(intent);
                    break;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 20:
                RectF rectF = ProfileActivity.v7;
                ((t49) obj).a(1);
                break;
            case 24:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((vd8) obj).c;
                ArrayList arrayList = proxyListActivity.I;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    hwa.i((gwa) obj2);
                }
                if (hwa.x1 == null) {
                    proxyListActivity.d = false;
                }
                v18.e().n(proxyListActivity, v18.F4);
                v18.e().k(v18.F4, new Object[0]);
                v18.e().b(proxyListActivity, v18.F4);
                proxyListActivity.o0(true);
                w92 w92Var = proxyListActivity.a;
                if (w92Var != null) {
                    if (hwa.x1 == null) {
                        i2 = proxyListActivity.useProxyRow;
                        w92Var.h(i2, 0);
                    }
                    proxyListActivity.a.F();
                    break;
                }
                break;
            default:
                xg9 xg9Var = (xg9) ((h39) obj).b;
                i3 = ((e) xg9Var).currentAccount;
                bh9 f = bh9.f(i3);
                ArrayList arrayList2 = xg9Var.b;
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
                        ah9 c = f.c(((Integer) arrayList2.get(i9)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        TLRPC.TL_messages_deleteQuickReplyShortcut tL_messages_deleteQuickReplyShortcut = new TLRPC.TL_messages_deleteQuickReplyShortcut();
                        tL_messages_deleteQuickReplyShortcut.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i7).sendRequest(tL_messages_deleteQuickReplyShortcut, new hi2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i7).sendRequest(new TL_account.updateBusinessGreetingMessage(), null);
                            TLRPC.UserFull Y1 = ep7.s1(i7).Y1(ztc.h(i7).e());
                            if (Y1 != null) {
                                Y1.flags2 &= -5;
                                Y1.business_greeting_message = null;
                                sr7.a0(i7).p2(Y1, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i7).sendRequest(new TL_account.updateBusinessAwayMessage(), null);
                            TLRPC.UserFull Y12 = ep7.s1(i7).Y1(ztc.h(i7).e());
                            if (Y12 != null) {
                                Y12.flags2 &= -9;
                                Y12.business_away_message = null;
                                sr7.a0(i7).p2(Y12, true);
                            }
                        }
                    }
                    f.l();
                    sr7 a0 = sr7.a0(i7);
                    a0.a.b(new q61(a0, arrayList2, (byte) 24));
                    v18.f(i7).k(v18.H1, new Object[0]);
                }
                xg9Var.l0();
                break;
        }
    }

    @Override // fh6
    public final void a() {
    }

    @Override // fh6
    public final void f() {
    }

    @Override // fh6
    public final void g() {
    }

    @Override // df4
    public final void z0(float f, int i) {
    }
}
