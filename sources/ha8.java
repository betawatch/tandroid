// default package

import android.app.Activity;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ha8 implements ohe, kde, hf1, ve, g45, NativeLifecycleLock.NativePointerCallable, ii6, dq8, ep8, OnSuccessListener, un0, ag4, n8, s78, khe, rw6, yb6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ha8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 20:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                t26 J0 = an.J0(w9fVar, false);
                premiumPreviewFragment.s0 = J0;
                premiumPreviewFragment.a.setPadding(0, J0.b, 0, an.M(48.0f) + premiumPreviewFragment.s0.d);
                oo9 oo9Var = premiumPreviewFragment.a;
                t26 t26Var = premiumPreviewFragment.s0;
                an.A3(oo9Var, t26Var.a, 0, t26Var.c, 0);
                r29 r29Var = premiumPreviewFragment.Y;
                t26 t26Var2 = premiumPreviewFragment.s0;
                r29Var.setPadding(t26Var2.a, 0, t26Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.N;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.s0.a;
                    int M = an.M(14.0f);
                    t26 t26Var3 = premiumPreviewFragment.s0;
                    frameLayout.setPadding(i, M, t26Var3.c, t26Var3.d);
                }
                break;
            default:
                gd9 gd9Var = (gd9) obj;
                gd9Var.L = w9fVar.a.f(647);
                gd9Var.h.requestLayout();
                break;
        }
        return w9f.b;
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        tx8 tx8Var = (tx8) this.b;
        i5b i5bVar = tx8Var.f;
        qy4.d(i5bVar, tx8Var.L.e);
        int i2 = ord.u6;
        rx1 rx1Var = tx8Var.d;
        i5bVar.setTextColor(gr2.f(tx8Var.M.e, ord.u0(i2, rx1Var.getResourceProvider()), ord.u0(ord.j7, rx1Var.getResourceProvider())));
    }

    @Override // n8
    public final void b() {
        ((fz8) this.b).e();
    }

    @Override // rw6
    public final boolean c(sw6 sw6Var, boolean z) {
        t49 t49Var = (t49) this.b;
        if (!z) {
            return true;
        }
        t49Var.d.h0((Long) sw6Var.getTag(), sw6Var);
        return true;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        AudioSource lambda$createAudioSource$5;
        lambda$createAudioSource$5 = PeerConnectionFactory.lambda$createAudioSource$5((MediaConstraints) this.b, j);
        return lambda$createAudioSource$5;
    }

    @Override // ii6
    public final void d() {
        ((nn8) this.b).z0(true);
    }

    @Override // kde
    public final void g() {
        qub qubVar = (qub) this.b;
        TextView textView = qubVar.U0;
        boolean a = qubVar.h0.a();
        ImageView imageView = qubVar.R0;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // hf1
    public final long get() {
        return ((bl3) this.b).R();
    }

    @Override // khe
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((m49) this.b).d;
        if (num.intValue() != 0) {
            return qo6.E(num2.intValue(), ',');
        }
        if (privacyControlActivity.getUserConfig().p()) {
            return qo6.H(',', "Stars", num2.intValue());
        }
        if (privacyControlActivity.E0 == null) {
            SpannableString spannableString = new SpannableString("l");
            hr2 hr2Var = new hr2(R.drawable.msg_mini_lock3, 0);
            float M = an.M(2.0f);
            float M2 = an.M(1.0f);
            hr2Var.r = M;
            hr2Var.s = M2;
            spannableString.setSpan(hr2Var, 0, 1, 33);
            privacyControlActivity.E0 = spannableString;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) privacyControlActivity.E0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) qo6.H(',', "Stars", num2.intValue()));
        return spannableStringBuilder;
    }

    @Override // ep8
    public final void i(int i, int i2) {
        sp8 sp8Var = (sp8) ((ma2) this.b).e;
        if (i == sp8Var.b) {
            sp8Var.K = i2;
        } else if (i == sp8Var.r) {
            sp8Var.T = i2;
        } else if (i == sp8Var.d) {
            sp8Var.M = i2;
        } else if (i == sp8Var.c) {
            sp8Var.L = i2;
        } else if (i == sp8Var.f) {
            sp8Var.N = i2;
        } else if (i == sp8Var.e) {
            sp8Var.O = i2;
        } else if (i == sp8Var.w) {
            sp8Var.V = i2;
        } else if (i == sp8Var.s) {
            sp8Var.U = i2;
        } else if (i == sp8Var.x) {
            sp8Var.W = i2;
        } else if (i == sp8Var.y) {
            sp8Var.b0 = i2;
        } else if (i == sp8Var.h) {
            sp8Var.P = i2;
        } else if (i == sp8Var.n) {
            sp8Var.Q = i2;
        }
        do4 do4Var = sp8Var.p0;
        if (do4Var != null) {
            do4Var.b(true, false, false);
        }
        sp8Var.d();
    }

    @Override // ohe
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                final ja8 ja8Var = (ja8) obj3;
                lce lceVar = (lce) obj;
                final View view = (View) obj2;
                int i2 = ja8Var.c;
                int i3 = ja8Var.d;
                ArrayList arrayList = ja8Var.b;
                int i4 = lceVar.d;
                final byte b2 = 1;
                final byte b3 = 0;
                if (i4 != -1) {
                    if (i4 != -2) {
                        if (lceVar.a == 3 && (i = i4 / 3) >= 0 && i < arrayList.size()) {
                            int i5 = i - 1;
                            fa8 fa8Var = i5 >= 0 ? (fa8) arrayList.get(i5) : null;
                            final fa8 fa8Var2 = (fa8) arrayList.get(i);
                            int i6 = i + 1;
                            fa8 fa8Var3 = i6 < arrayList.size() ? (fa8) arrayList.get(i6) : null;
                            int i7 = lceVar.d % 3;
                            if (i7 != 0) {
                                if (i7 != 1) {
                                    if (i7 == 2) {
                                        arrayList.remove(i);
                                        if (arrayList.isEmpty()) {
                                            arrayList.add(new fa8(0, 1439));
                                        }
                                        ja8Var.n.j3.O(true);
                                        s28 s28Var = ja8Var.f;
                                        if (s28Var != null) {
                                            s28Var.run();
                                            break;
                                        }
                                    }
                                } else {
                                    Activity parentActivity = ja8Var.getParentActivity();
                                    String M0 = qo6.M0(2131752699, null);
                                    int i8 = fa8Var2.b;
                                    int i9 = fa8Var2.a + 1;
                                    if (fa8Var3 != null) {
                                        i3 = fa8Var3.a - 1;
                                    }
                                    dl.U(parentActivity, M0, i8, i9, i3, new qhe() { // from class: ia8
                                        @Override // qhe
                                        public final void a(Object obj4) {
                                            byte b4 = b2;
                                            fa8 fa8Var4 = fa8Var2;
                                            View view2 = view;
                                            ja8 ja8Var2 = ja8Var;
                                            Integer num = (Integer) obj4;
                                            switch (b4) {
                                                case 0:
                                                    boolean i0 = ja8Var2.i0();
                                                    int intValue = num.intValue();
                                                    fa8Var4.a = intValue;
                                                    ((hod) view2).w(fa8.a(intValue), true);
                                                    if (i0 != ja8Var2.i0()) {
                                                        ja8Var2.n.j3.O(true);
                                                    }
                                                    s28 s28Var2 = ja8Var2.f;
                                                    if (s28Var2 != null) {
                                                        s28Var2.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    boolean i02 = ja8Var2.i0();
                                                    int intValue2 = num.intValue();
                                                    fa8Var4.b = intValue2;
                                                    ((hod) view2).w(fa8.a(intValue2), true);
                                                    if (i02 != ja8Var2.i0()) {
                                                        ja8Var2.n.j3.O(true);
                                                    }
                                                    s28 s28Var3 = ja8Var2.f;
                                                    if (s28Var3 != null) {
                                                        s28Var3.run();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                Activity parentActivity2 = ja8Var.getParentActivity();
                                String M02 = qo6.M0(2131752693, null);
                                int i10 = fa8Var2.a;
                                if (fa8Var != null) {
                                    i2 = fa8Var.b + 1;
                                }
                                dl.U(parentActivity2, M02, i10, i2, fa8Var2.b - 1, new qhe() { // from class: ia8
                                    @Override // qhe
                                    public final void a(Object obj4) {
                                        byte b4 = b3;
                                        fa8 fa8Var4 = fa8Var2;
                                        View view2 = view;
                                        ja8 ja8Var2 = ja8Var;
                                        Integer num = (Integer) obj4;
                                        switch (b4) {
                                            case 0:
                                                boolean i0 = ja8Var2.i0();
                                                int intValue = num.intValue();
                                                fa8Var4.a = intValue;
                                                ((hod) view2).w(fa8.a(intValue), true);
                                                if (i0 != ja8Var2.i0()) {
                                                    ja8Var2.n.j3.O(true);
                                                }
                                                s28 s28Var2 = ja8Var2.f;
                                                if (s28Var2 != null) {
                                                    s28Var2.run();
                                                    break;
                                                }
                                                break;
                                            default:
                                                boolean i02 = ja8Var2.i0();
                                                int intValue2 = num.intValue();
                                                fa8Var4.b = intValue2;
                                                ((hod) view2).w(fa8.a(intValue2), true);
                                                if (i02 != ja8Var2.i0()) {
                                                    ja8Var2.n.j3.O(true);
                                                }
                                                s28 s28Var3 = ja8Var2.f;
                                                if (s28Var3 != null) {
                                                    s28Var3.run();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        }
                    } else {
                        if (arrayList.isEmpty() || ja8Var.h0()) {
                            if (ja8Var.h0()) {
                                arrayList.clear();
                            }
                            int j = Utilities.j(480, i3 - 1, i2);
                            arrayList.add(new fa8(j, Utilities.j(1200, i3, j + 1)));
                        } else {
                            int i11 = ((fa8) w50.g(1, arrayList)).b;
                            int j2 = Utilities.j(i11 + 30, i3 - 1, i2);
                            arrayList.add(new fa8(j2, Utilities.j((i11 + 1560) / 2, i3, j2 + 1)));
                        }
                        s28 s28Var2 = ja8Var.f;
                        if (s28Var2 != null) {
                            s28Var2.run();
                        }
                        ja8Var.n.j3.O(true);
                        break;
                    }
                } else {
                    ja8Var.r = !ja8Var.r;
                    arrayList.clear();
                    if (ja8Var.r) {
                        arrayList.add(new fa8(0, 1439));
                    }
                    lod lodVar = (lod) view;
                    boolean z = ja8Var.r;
                    lceVar.e = z;
                    lodVar.setChecked(z);
                    boolean z2 = ja8Var.r;
                    lodVar.b(ord.v0(null, z2 ? ord.Z5 : ord.Y5, false), z2);
                    ja8Var.n.j3.O(true);
                    s28 s28Var3 = ja8Var.f;
                    if (s28Var3 != null) {
                        s28Var3.run();
                        break;
                    }
                }
                break;
            case 6:
                ((PasskeysActivity) obj3).l0((lce) obj, (View) obj2);
                break;
            default:
                k09 k09Var = (k09) obj3;
                Object obj4 = ((lce) obj).H;
                if (obj4 instanceof vh7) {
                    vh7 vh7Var = (vh7) obj4;
                    Bundle bundle = new Bundle();
                    long E0 = vh7.E0(vh7Var.k);
                    TLRPC.Message message = vh7Var.k;
                    if (E0 >= 0) {
                        bundle.putLong("user_id", vh7.E0(message));
                    } else {
                        bundle.putLong("chat_id", -vh7.E0(message));
                    }
                    bundle.putInt("message_id", vh7Var.i1());
                    rx1 rx1Var = new rx1(bundle);
                    e eVar = k09Var.a;
                    zp3.J3(rx1Var, vh7Var);
                    eVar.presentFragment(rx1Var);
                    break;
                }
                break;
        }
    }

    @Override // g45
    public final Object k(Object obj) {
        return Float.valueOf(((mt4) this.b).a / 100.0f);
    }

    @Override // un0
    public final void l(Canvas canvas, int i) {
        ((ru8) this.b).j(canvas, i);
    }

    @Override // yb6
    public final void n(Exception exc) {
        pv pvVar = (pv) this.b;
        RectF rectF = ProfileActivity.o7;
        mk4.e("mlkit: failed to detect language in selection", exc);
        pvVar.run();
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((md8) obj).a.Z1.p();
                break;
            case 4:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                pxa.q = "";
                pxa.v = false;
                pxa.z();
                passcodeActivity.getMediaDataController().p();
                int childCount = passcodeActivity.c.getChildCount();
                int i4 = 0;
                while (true) {
                    if (i4 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i4);
                        if (childAt instanceof fqd) {
                            qsd.X(((fqd) childAt).getTextView(), ord.y6, null);
                        } else {
                            i4++;
                        }
                    }
                }
                e38.e().k(53, new Object[0]);
                passcodeActivity.finishFragment();
                break;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) ((h61) obj).c;
                try {
                    an.v2(photoViewer.V4, photoViewer.H, photoViewer.z2, true);
                    photoViewer.B(false, false);
                    break;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 15:
                ((sy8) obj).finishFragment();
                break;
            case 16:
                ((my8) obj).a.V.p();
                break;
            case 18:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                int i5 = PopupNotificationActivity.f0;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    popupNotificationActivity.startActivity(intent);
                    break;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            case 24:
                RectF rectF = ProfileActivity.o7;
                ((z69) obj).a(1);
                break;
            case 28:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((ef8) obj).c;
                ArrayList arrayList = proxyListActivity.I;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    pxa.i((oxa) obj2);
                }
                if (pxa.x1 == null) {
                    proxyListActivity.d = false;
                }
                e38.e().n(proxyListActivity, e38.J4);
                e38.e().k(e38.J4, new Object[0]);
                e38.e().b(proxyListActivity, e38.J4);
                proxyListActivity.p0(true);
                ma2 ma2Var = proxyListActivity.a;
                if (ma2Var != null) {
                    if (pxa.x1 == null) {
                        i2 = proxyListActivity.useProxyRow;
                        ma2Var.h(i2, 0);
                    }
                    proxyListActivity.a.F();
                    break;
                }
                break;
            default:
                li9 li9Var = (li9) ((q49) obj).b;
                i3 = ((e) li9Var).currentAccount;
                pi9 f = pi9.f(i3);
                ArrayList arrayList2 = li9Var.b;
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
                        oi9 c = f.c(((Integer) arrayList2.get(i9)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        l4d l4dVar = new l4d();
                        l4dVar.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i7).sendRequest(l4dVar, new cj2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i7).sendRequest(new vuc(), null);
                            TLRPC.UserFull c2 = kq7.w1(i7).c2(mfe.h(i7).e());
                            if (c2 != null) {
                                c2.flags2 &= -5;
                                c2.business_greeting_message = null;
                                at7.b0(i7).q2(c2, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i7).sendRequest(new uuc(), null);
                            TLRPC.UserFull c22 = kq7.w1(i7).c2(mfe.h(i7).e());
                            if (c22 != null) {
                                c22.flags2 &= -9;
                                c22.business_away_message = null;
                                at7.b0(i7).q2(c22, true);
                            }
                        }
                    }
                    f.l();
                    at7 b0 = at7.b0(i7);
                    b0.a.b(new k71(b0, arrayList2, (byte) 24));
                    e38.f(i7).k(e38.H1, new Object[0]);
                }
                li9Var.m0();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        nq8 nq8Var = (nq8) this.b;
        nq8Var.H0 = true;
        nq8Var.G0 = false;
    }

    @Override // ii6
    public final void a() {
    }

    @Override // ii6
    public final void e() {
    }

    @Override // ii6
    public final void f() {
    }

    @Override // ag4
    public final void e0(float f, int i) {
    }
}
