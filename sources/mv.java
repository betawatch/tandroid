// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.o;
import org.webrtc.MediaConstraints;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.SSLCertificateVerifier;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mv implements ve, sp3, bl, OnFailureListener, xi3, m58, z47, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, gs7, yfe, uk0, v68 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mv(LaunchActivity launchActivity, e eVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = launchActivity;
        this.e = eVar;
        this.c = str;
        this.d = str2;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        smd smdVar = (smd) this.b;
        LinearLayout linearLayout = (LinearLayout) this.c;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d;
        View view2 = (View) this.e;
        r26 J0 = an.J0(h8fVar, false);
        int M = an.M(80.0f);
        int i = J0.d;
        int i2 = M + i;
        ScrollView scrollView = smdVar.d;
        int M2 = an.M(24.0f);
        int i3 = J0.a;
        int i4 = J0.b;
        int M3 = an.M(24.0f);
        int i5 = J0.c;
        scrollView.setPadding(M2 + i3, i4, M3 + i5, i2);
        linearLayout.setPadding(an.M(16.0f) + i3, an.M(16.0f), an.M(16.0f) + i5, an.M(16.0f) + i);
        layoutParams.bottomMargin = i2;
        view2.setLayoutParams(layoutParams);
        return h8f.b;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ((qx1) obj3).S8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                break;
            case 4:
            case 5:
            default:
                ((e13) obj3).o((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                break;
            case 6:
                na2 na2Var = (na2) obj3;
                na2Var.y0.c((TLRPC.TL_messageMediaPoll) obj, na2Var.g0, na2Var.C1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                na2Var.d.V(true);
                break;
            case 7:
                TLRPC.Document document = (TLRPC.Document) obj;
                ((e13) obj3).A(document != null ? document : (TLRPC.BotInlineResult) obj2, this.e, z, i, i2);
                break;
        }
    }

    @Override // sp3
    public final boolean I() {
        byte b = this.a;
        return false;
    }

    @Override // uk0
    public final void b(yk0 yk0Var, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 24:
                an.h3(new gaa((tfb) obj4, list, (ui2) obj3, (TLRPC.TL_inputStorePaymentStarsGiveaway) obj2, yk0Var, (Activity) obj, (byte) 9));
                break;
            default:
                an.h3(new qeb(list, (xfe) obj4, (TLRPC.TL_inputStorePaymentStarsTopup) obj3, (TL_stars.TL_starsTopupOption) obj2, (Activity) obj));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // z47
    public final void c(String str, ArrayList arrayList) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object[] objArr = 0;
        switch (b) {
            case 15:
                c57 c57Var = (c57) obj4;
                a57 a57Var = (a57) obj3;
                b57 b57Var = (b57) obj2;
                ege egeVar = (ege) obj;
                HashMap hashMap = c57Var.V1;
                if (hashMap.containsKey(a57Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        y47 y47Var = (y47) obj5;
                        if (!TextUtils.isEmpty(y47Var.a) && !y47Var.a.startsWith("animated_")) {
                            sb.append(y47Var.a);
                        }
                    }
                    k9d k9dVar = new k9d();
                    k9dVar.lang_code = new ArrayList<>();
                    boolean z = a57Var.a;
                    String str2 = a57Var.b;
                    k9dVar.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        k9dVar.lang_code.add(str2);
                    }
                    k9dVar.emoticon = sb.toString();
                    k9dVar.q = a57Var.c;
                    k9dVar.limit = 100;
                    k9dVar.offset = b57Var == null ? 0 : b57Var.b.intValue();
                    hashMap.put(a57Var, Integer.valueOf(c57Var.getConnectionsManager().sendRequestTyped(k9dVar, new oc(objArr == true ? 1 : 0), new ex0((Object) c57Var, (Object) a57Var, (Object) b57Var, (Object) egeVar, (byte) 11))));
                    break;
                }
                break;
            case 19:
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                TLRPC.messages_AvailableEffects G0 = wp7.w1(((pia) obj4).c0).G0();
                HashSet hashSet = new HashSet();
                if (G0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((y47) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = o24.c(((y47) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < G0.effects.size(); i3++) {
                                    TLRPC.TL_availableEffect tL_availableEffect = G0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(tL_availableEffect.id)) && (tL_availableEffect.emoticon.contains(c) || c.contains(tL_availableEffect.emoticon))) {
                                        (tL_availableEffect.effect_animation_id == 0 ? arrayList2 : arrayList3).add(kl9.e(tL_availableEffect));
                                        hashSet.add(Long.valueOf(tL_availableEffect.id));
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                runnable.run();
                break;
            default:
                HashMap hashMap2 = (HashMap) obj4;
                HashMap hashMap3 = (HashMap) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                Runnable runnable2 = (Runnable) obj;
                int size2 = arrayList.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    String str3 = ((y47) arrayList.get(i4)).a;
                    ArrayList arrayList5 = (ArrayList) hashMap2.get(str3);
                    if (arrayList5 != null && !arrayList5.isEmpty() && !hashMap3.containsKey(arrayList5)) {
                        hashMap3.put(arrayList5, str3);
                        arrayList4.add(arrayList5);
                    }
                }
                runnable2.run();
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        PeerConnection lambda$createPeerConnectionInternal$0;
        lambda$createPeerConnectionInternal$0 = PeerConnectionFactory.lambda$createPeerConnectionInternal$0((PeerConnection.Observer) this.b, (PeerConnection.RTCConfiguration) this.c, (MediaConstraints) this.d, (SSLCertificateVerifier) this.e, j);
        return lambda$createPeerConnectionInternal$0;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    @Override // xi3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final up9 e(int i, i4e i4eVar, int[] iArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Point point;
        int i7;
        int i8;
        i4e i4eVar2 = i4eVar;
        vi3 vi3Var = (vi3) this.b;
        String str = (String) this.c;
        int[] iArr2 = (int[]) this.d;
        Point point2 = (Point) this.e;
        int i9 = iArr2[i];
        if (point2 != null) {
            i2 = point2.x;
            i3 = point2.y;
        } else {
            i2 = vi3Var.i;
            i3 = vi3Var.j;
        }
        boolean z = vi3Var.l;
        if (i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
            i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        } else {
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < i4eVar2.a; i11++) {
                bx4 bx4Var = i4eVar2.d[i11];
                int i12 = bx4Var.A;
                int i13 = bx4Var.B;
                if (i12 > 0 && i13 > 0) {
                    if (z) {
                        if ((i12 > i13) != (i2 > i3)) {
                            i6 = i3;
                            i5 = i2;
                            int i14 = i12 * i5;
                            int i15 = i13 * i6;
                            point = i14 < i15 ? new Point(i6, ufe.g(i15, i12)) : new Point(ufe.g(i14, i13), i5);
                            i7 = bx4Var.A;
                            i8 = i7 * i13;
                            if (i7 >= ((int) (point.x * 0.98f)) && i13 >= ((int) (point.y * 0.98f)) && i8 < i10) {
                                i10 = i8;
                            }
                        }
                    }
                    i5 = i3;
                    i6 = i2;
                    int i142 = i12 * i5;
                    int i152 = i13 * i6;
                    if (i142 < i152) {
                    }
                    i7 = bx4Var.A;
                    i8 = i7 * i13;
                    if (i7 >= ((int) (point.x * 0.98f))) {
                        i10 = i8;
                    }
                }
            }
            i4 = i10;
        }
        p06 p = r06.p();
        int i16 = 0;
        while (i16 < i4eVar2.a) {
            int b = i4eVar2.d[i16].b();
            p.c(new zi3(i, i4eVar2, i16, vi3Var, iArr[i16], str, i9, i4 == Integer.MAX_VALUE || (b != -1 && b <= i4)));
            i16++;
            i4eVar2 = i4eVar;
        }
        return p.g();
    }

    @Override // m58
    public final void f(o58 o58Var, int i) {
        nl5 nl5Var = (nl5) this.b;
        o58 o58Var2 = (o58) this.c;
        xj5 xj5Var = (xj5) this.d;
        yj5 yj5Var = (yj5) this.e;
        try {
            nl5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        dl.g(nl5Var.L1, nl5Var.K1, 0L, 604800L, 2, o58Var2, xj5Var, yj5Var);
    }

    @Override // yfe
    public final Object h(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        bqd bqdVar = (bqd) this.d;
        nld nldVar = (nld) this.e;
        Float f = (Float) obj;
        LinearLayout j = dd9.j(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        j.addView(linearLayout, hyg.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, hyg.o(24, 24));
        if (num.intValue() == 7) {
            for (int i = 0; i < 2; i++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, hyg.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(an.r1("fonts/num.otf"));
        hrd.X(textView, fqd.d5, bqdVar);
        StringBuilder sb = new StringBuilder("x");
        float floatValue = f.floatValue();
        Object obj2 = f;
        if (floatValue <= 0.0f) {
            obj2 = "0";
        }
        sb.append(obj2);
        textView.setText(sb.toString());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        j.addView(textView, hyg.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new kld(nldVar, j, false);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((o) obj4).P((String) obj3, (String) obj2, (sv) obj);
                break;
            case 4:
                ((qx1) obj4).w9((TLRPC.User) obj3, (AtomicBoolean) obj2, (TLRPC.TL_attachMenuBot) obj);
                break;
            case 13:
                String str = (String) obj2;
                String str2 = LaunchActivity.I1;
                dz7 dz7Var = new dz7((e) obj, (LaunchActivity) obj4);
                dz7Var.D0((String) obj3, false);
                if (str != null) {
                    String[] split = str.split(" ", 2);
                    String str3 = split[0];
                    String str4 = split.length > 1 ? split[1] : null;
                    x98 x98Var = dz7Var.l1;
                    if (x98Var != null) {
                        x98Var.getEditText().setText(str3);
                    } else {
                        dz7Var.C1 = str3;
                    }
                    x98 x98Var2 = dz7Var.m1;
                    if (x98Var2 != null) {
                        x98Var2.getEditText().setText(str4);
                    } else {
                        dz7Var.D1 = str4;
                    }
                }
                dz7Var.show();
                break;
            case 14:
                ((vu6) obj4).M1((String) obj3, (String) obj2, (String) obj);
                break;
            case 16:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj4;
                notificationsCustomSettingsActivity.getClass();
                SharedPreferences.Editor edit = ((SharedPreferences) obj2).edit();
                edit.putBoolean((String) obj3, ((boolean[]) obj)[0]);
                edit.apply();
                notificationsCustomSettingsActivity.y0(true);
                notificationsCustomSettingsActivity.getNotificationsController().b0(notificationsCustomSettingsActivity.s);
                break;
            case 27:
                h2e h2eVar = (h2e) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                h2eVar.E0 = hashSet2;
                hashSet2.addAll(hashSet);
                h2eVar.h1(true, false);
                w51.b0(h2eVar).U(oo6.J0(hashSet.size(), "TopicsDeleted"), false, new gx4(h2eVar, (byte) 4), new znb(h2eVar, (ArrayList) obj2, (Runnable) obj, (byte) 17)).j();
                h2eVar.L0();
                dfVar.dismiss();
                break;
            default:
                rye ryeVar = (rye) obj4;
                zk2 zk2Var = (zk2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (zk2Var.isEnabled()) {
                    boolean b4 = zk2Var.b();
                    zk2Var.setEnabled(false);
                    e31 h = dfVar.h(i, true, true);
                    h.d();
                    if (!b4) {
                        cVar.H(false, true, false, new mye(ryeVar, h, cVar, b2));
                        break;
                    } else if (cVar.C() >= l.longValue()) {
                        mye myeVar = new mye(ryeVar, h, cVar, b3);
                        c.V("prepare disable backup");
                        cVar.H(true, false, false, new ui2((Object) cVar, (Object) myeVar, (byte) 19));
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ryeVar.getResourceProvider(), ryeVar.getParentActivity());
                        String M0 = oo6.M0(2131742508, null);
                        df dfVar2 = alertDialog$Builder.a;
                        dfVar2.V = M0;
                        dfVar2.X = oo6.V(null, null, 2131742312, c.t(l.longValue(), false), cVar.s(l.longValue(), true));
                        alertDialog$Builder.g(oo6.M0(2131742506, null), new pfa((byte) 8));
                        alertDialog$Builder.j(oo6.M0(2131742350, null), new eye(ryeVar, b3));
                        alertDialog$Builder.o();
                        break;
                    }
                }
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(final Exception exc) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 9:
                final i63 i63Var = (i63) obj3;
                final Executor executor = (Executor) obj2;
                final z63 z63Var = (z63) obj;
                exc.getClass();
                t05 t05Var = new t05(i63Var, exc, executor, z63Var) { // from class: f63
                    public final /* synthetic */ Exception a;
                    public final /* synthetic */ Executor b;
                    public final /* synthetic */ z63 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = z63Var;
                    }

                    @Override // t05
                    public final Object invoke() {
                        Object l53Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof aq) {
                            int statusCode = ((aq) exc2).getStatusCode();
                            if (statusCode == 16) {
                                l53Var = new k53(exc2.getMessage());
                            } else if (statusCode == 17) {
                                l53Var = new l53("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                l53Var = new p53(exc2.getMessage());
                            } else if (i73.b.contains(Integer.valueOf(statusCode))) {
                                l53Var = new o53(exc2.getMessage());
                            } else {
                                l53Var = new l53("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof gde) {
                            l53Var = new l53("API is unsupported", (byte) 3);
                        } else {
                            l53Var = new l53("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new rz2(this.c, l53Var, (byte) 13));
                        return fce.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!v73.a((CancellationSignal) obj4)) {
                    t05Var.invoke();
                    break;
                }
                break;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (z63) obj, exc);
                break;
        }
    }

    @Override // gs7
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 21:
                fja fjaVar = (fja) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                w2c w2cVar = (w2c) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    fjaVar.R1 = wp7.w1(fjaVar.a).O0(Long.valueOf(j));
                    fjaVar.U0(user, w2cVar, twoStepVerificationActivity);
                    break;
                }
                break;
            default:
                xoa xoaVar = (xoa) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                yd6 yd6Var = (yd6) obj;
                if (j == 0) {
                    yd6Var.run(0L);
                    break;
                } else {
                    xoaVar.P(-j, uri, arrayList, yd6Var);
                    break;
                }
        }
    }

    @Override // sp3
    public final boolean s(yp3 yp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, h2e h2eVar) {
        long j;
        long j2;
        TLRPC.TL_document tL_document;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.c;
        Object obj3 = this.d;
        Object obj4 = this.b;
        switch (b) {
            case 1:
                y40 y40Var = (y40) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj3;
                hh7 hh7Var = (hh7) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((ls7) arrayList.get(0)).a != aee.h(y40Var.a).e() && charSequence == null && arrayList2 != null) {
                        ls7 ls7Var = (ls7) arrayList.get(0);
                        long j3 = ls7Var.a;
                        Bundle m = rw2.m("scrollToTopOnResume", true);
                        if (cm3.B(j3)) {
                            m.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (cm3.D(j3)) {
                            m.putLong("user_id", j3);
                        } else {
                            m.putLong("chat_id", -j3);
                        }
                        qx1 qx1Var = new qx1(m);
                        if (ls7Var.b != 0) {
                            ix4.a(qx1Var, ls7Var);
                        }
                        if (!y40Var.y2.v0(qx1Var, true, false)) {
                            yp3Var.finishFragment();
                            break;
                        } else {
                            qx1Var.rc(arrayList2);
                            if (ls7Var.b != 0) {
                                yp3Var.removeSelfFromStack();
                                break;
                            }
                        }
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j4 = ((ls7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j4;
                        xoa.B(y40Var.a).q0(voa.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = y40Var.a;
                    if (arrayList2 != null) {
                        xoa.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        xoa.B(i4).q0(voa.e(tL_document, null, hh7Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, y40Var.o2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                yp3Var.finishFragment();
                e R = LaunchActivity.R();
                if (R != null) {
                    w51.b0(R).Q(R.raw.forward, 36, (arrayList.size() == 1 && ((ls7) arrayList.get(0)).a == aee.h(y40Var.a).e()) ? oo6.M0(2131750378, null) : (arrayList.size() != 1 || ((ls7) arrayList.get(0)).a <= j) ? (arrayList.size() != 1 || ((ls7) arrayList.get(0)).a >= j) ? oo6.H(',', "FwdMessageToManyChats", arrayList.size()) : oo6.a0(null, null, 2131750382, cm3.s(((ls7) arrayList.get(0)).a)) : oo6.a0(null, null, 2131750377, cm3.s(((ls7) arrayList.get(0)).a))).j();
                    break;
                }
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj3;
                String str = (String) obj2;
                z98 z98Var = (z98) obj;
                nz0 nz0Var = ((iz0) obj4).d;
                long j5 = ((ls7) arrayList.get(0)).a;
                Bundle m2 = rw2.m("scrollToTopOnResume", true);
                if (cm3.B(j5)) {
                    m2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (cm3.D(j5)) {
                    m2.putLong("user_id", j5);
                } else {
                    m2.putLong("chat_id", -j5);
                }
                m2.putString("start_text", "@" + nee.p(user) + " " + str);
                Activity activity = nz0Var.p0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).O().getLastFragment();
                    if (wp7.w1(nz0Var.L).C(m2, lastFragment, null, null)) {
                        z98Var.dismiss();
                        nz0Var.h0 = true;
                        an.r(nz0Var.y0);
                        nz0Var.H.f();
                        q28.f(nz0Var.L).n(nz0Var, q28.B1);
                        q28.e().n(nz0Var, q28.w4);
                        q28.f(nz0Var.L).n(nz0Var, q28.Q3);
                        if (!nz0Var.U0) {
                            super/*android.app.Dialog*/.dismiss();
                            nz0Var.U0 = true;
                        }
                        tw5 tw5Var = new tw5(new qx1(m2));
                        tw5Var.b = true;
                        lastFragment.presentFragment(tw5Var);
                        break;
                    }
                }
                break;
            default:
                TLRPC.User user2 = (TLRPC.User) obj3;
                String str2 = (String) obj2;
                z98 z98Var2 = (z98) obj;
                s42 s42Var = ((r32) obj4).e;
                long j6 = ((ls7) arrayList.get(0)).a;
                Bundle m3 = rw2.m("scrollToTopOnResume", true);
                if (cm3.B(j6)) {
                    m3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (cm3.D(j6)) {
                    m3.putLong("user_id", j6);
                } else {
                    m3.putLong("chat_id", -j6);
                }
                m3.putString("start_text", "@" + nee.p(user2) + " " + str2);
                e eVar = s42Var.n1;
                if (wp7.w1(s42Var.Q2).C(m3, eVar, null, null)) {
                    z98Var2.dismiss();
                    s42Var.V(true);
                    tw5 tw5Var2 = new tw5(new qx1(m3));
                    tw5Var2.b = true;
                    eVar.presentFragment(tw5Var2);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // sp3
    public final boolean w(yp3 yp3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ mv(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
        this.e = obj3;
    }

    public /* synthetic */ mv(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        Boolean lambda$setBitrate$38;
        lambda$setBitrate$38 = ((PeerConnection) this.b).lambda$setBitrate$38((Integer) this.c, (Integer) this.d, (Integer) this.e);
        return lambda$setBitrate$38;
    }
}
