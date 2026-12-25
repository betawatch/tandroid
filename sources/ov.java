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
import org.telegram.tlgen.TLMethod_messages_searchStickers;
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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ov implements we, yp3, cl, OnFailureListener, fj3, r58, f57, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, ks7, wwc, xk0, a78 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ov(LaunchActivity launchActivity, e eVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = launchActivity;
        this.e = eVar;
        this.c = str;
        this.d = str2;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ((wx1) obj3).P8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                break;
            case 4:
            case 5:
            default:
                ((l13) obj3).p((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                break;
            case 6:
                ta2 ta2Var = (ta2) obj3;
                ta2Var.y0.a((TLRPC.TL_messageMediaPoll) obj, ta2Var.g0, ta2Var.C1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                ta2Var.d.V(true);
                break;
            case 7:
                TLRPC.Document document = (TLRPC.Document) obj;
                ((l13) obj3).z(document != null ? document : (TLRPC.BotInlineResult) obj2, this.e, z, i, i2);
                break;
        }
    }

    @Override // yp3
    public final boolean J() {
        byte b = this.a;
        return false;
    }

    @Override // xk0
    public final void b(bl0 bl0Var, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 24:
                cn.g3(new naa((zfb) obj4, list, (cj2) obj3, (TLRPC.TL_inputStorePaymentStarsGiveaway) obj2, bl0Var, (Activity) obj, (byte) 9));
                break;
            default:
                cn.g3(new web(list, (vwc) obj4, (TLRPC.TL_inputStorePaymentStarsTopup) obj3, (TL_stars.TL_starsTopupOption) obj2, (Activity) obj));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f57
    public final void c(String str, ArrayList arrayList) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object[] objArr = 0;
        switch (b) {
            case 15:
                i57 i57Var = (i57) obj4;
                g57 g57Var = (g57) obj3;
                h57 h57Var = (h57) obj2;
                cxc cxcVar = (cxc) obj;
                HashMap hashMap = i57Var.V1;
                if (hashMap.containsKey(g57Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        e57 e57Var = (e57) obj5;
                        if (!TextUtils.isEmpty(e57Var.a) && !e57Var.a.startsWith("animated_")) {
                            sb.append(e57Var.a);
                        }
                    }
                    TLMethod_messages_searchStickers tLMethod_messages_searchStickers = new TLMethod_messages_searchStickers();
                    boolean z = g57Var.a;
                    String str2 = g57Var.b;
                    tLMethod_messages_searchStickers.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tLMethod_messages_searchStickers.lang_code.add(str2);
                    }
                    tLMethod_messages_searchStickers.emoticon = sb.toString();
                    tLMethod_messages_searchStickers.q = g57Var.c;
                    tLMethod_messages_searchStickers.limit = 100;
                    tLMethod_messages_searchStickers.offset = h57Var == null ? 0 : h57Var.b.intValue();
                    hashMap.put(g57Var, Integer.valueOf(i57Var.getConnectionsManager().sendRequestTyped(tLMethod_messages_searchStickers, new oc(objArr == true ? 1 : 0), new ix0((Object) i57Var, (Object) g57Var, (Object) h57Var, (Object) cxcVar, (byte) 11))));
                    break;
                }
                break;
            case 19:
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                TLRPC.messages_AvailableEffects G0 = cq7.w1(((xia) obj4).c0).G0();
                HashSet hashSet = new HashSet();
                if (G0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((e57) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = s24.c(((e57) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < G0.effects.size(); i3++) {
                                    TLRPC.TL_availableEffect tL_availableEffect = G0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(tL_availableEffect.id)) && (tL_availableEffect.emoticon.contains(c) || c.contains(tL_availableEffect.emoticon))) {
                                        (tL_availableEffect.effect_animation_id == 0 ? arrayList2 : arrayList3).add(pl9.e(tL_availableEffect));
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
                    String str3 = ((e57) arrayList.get(i4)).a;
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
    @Override // fj3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zp9 e(int i, hlc hlcVar, int[] iArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Point point;
        int i7;
        int i8;
        hlc hlcVar2 = hlcVar;
        dj3 dj3Var = (dj3) this.b;
        String str = (String) this.c;
        int[] iArr2 = (int[]) this.d;
        Point point2 = (Point) this.e;
        int i9 = iArr2[i];
        if (point2 != null) {
            i2 = point2.x;
            i3 = point2.y;
        } else {
            i2 = dj3Var.i;
            i3 = dj3Var.j;
        }
        boolean z = dj3Var.l;
        if (i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
            i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        } else {
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < hlcVar2.a; i11++) {
                gx4 gx4Var = hlcVar2.d[i11];
                int i12 = gx4Var.A;
                int i13 = gx4Var.B;
                if (i12 > 0 && i13 > 0) {
                    if (z) {
                        if ((i12 > i13) != (i2 > i3)) {
                            i6 = i3;
                            i5 = i2;
                            int i14 = i12 * i5;
                            int i15 = i13 * i6;
                            point = i14 < i15 ? new Point(i6, swc.g(i15, i12)) : new Point(swc.g(i14, i13), i5);
                            i7 = gx4Var.A;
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
                    i7 = gx4Var.A;
                    i8 = i7 * i13;
                    if (i7 >= ((int) (point.x * 0.98f))) {
                        i10 = i8;
                    }
                }
            }
            i4 = i10;
        }
        v06 p = x06.p();
        int i16 = 0;
        while (i16 < hlcVar2.a) {
            int b = hlcVar2.d[i16].b();
            p.c(new hj3(i, hlcVar2, i16, dj3Var, iArr[i16], str, i9, i4 == Integer.MAX_VALUE || (b != -1 && b <= i4)));
            i16++;
            hlcVar2 = hlcVar;
        }
        return p.g();
    }

    @Override // r58
    public final void g(t58 t58Var, int i) {
        ul5 ul5Var = (ul5) this.b;
        t58 t58Var2 = (t58) this.c;
        ek5 ek5Var = (ek5) this.d;
        fk5 fk5Var = (fk5) this.e;
        try {
            ul5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        el.g(ul5Var.L1, ul5Var.K1, 0L, 604800L, 2, t58Var2, ek5Var, fk5Var);
    }

    @Override // wwc
    public final Object i(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        z6c z6cVar = (z6c) this.d;
        l2c l2cVar = (l2c) this.e;
        Float f = (Float) obj;
        LinearLayout j = hd9.j(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        j.addView(linearLayout, eff.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, eff.o(24, 24));
        if (num.intValue() == 7) {
            for (int i = 0; i < 2; i++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, eff.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(cn.r1("fonts/num.otf"));
        f8c.X(textView, d7c.d5, z6cVar);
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
        j.addView(textView, eff.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new i2c(l2cVar, j, false);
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
                final p63 p63Var = (p63) obj3;
                final Executor executor = (Executor) obj2;
                final g73 g73Var = (g73) obj;
                exc.getClass();
                y05 y05Var = new y05(p63Var, exc, executor, g73Var) { // from class: m63
                    public final /* synthetic */ Exception a;
                    public final /* synthetic */ Executor b;
                    public final /* synthetic */ g73 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = g73Var;
                    }

                    @Override // y05
                    public final Object invoke() {
                        Object s53Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof cq) {
                            int statusCode = ((cq) exc2).getStatusCode();
                            if (statusCode == 16) {
                                s53Var = new r53(exc2.getMessage());
                            } else if (statusCode == 17) {
                                s53Var = new s53("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                s53Var = new w53(exc2.getMessage());
                            } else if (q73.b.contains(Integer.valueOf(statusCode))) {
                                s53Var = new v53(exc2.getMessage());
                            } else {
                                s53Var = new s53("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof fuc) {
                            s53Var = new s53("API is unsupported", (byte) 3);
                        } else {
                            s53Var = new s53("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new yz2(this.c, s53Var, (byte) 13));
                        return etc.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!d83.a((CancellationSignal) obj4)) {
                    y05Var.invoke();
                    break;
                }
                break;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (g73) obj, exc);
                break;
        }
    }

    @Override // ks7
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 21:
                mja mjaVar = (mja) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    mjaVar.R1 = cq7.w1(mjaVar.a).O0(Long.valueOf(j));
                    mjaVar.U0(user, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                    break;
                }
                break;
            default:
                epa epaVar = (epa) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                fe6 fe6Var = (fe6) obj;
                if (j == 0) {
                    fe6Var.run(0L);
                    break;
                } else {
                    epaVar.P(-j, uri, arrayList, fe6Var);
                    break;
                }
        }
    }

    @Override // yp3
    public final boolean t(eq3 eq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, gjc gjcVar) {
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
                a50 a50Var = (a50) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj3;
                qh7 qh7Var = (qh7) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((ps7) arrayList.get(0)).a != yuc.h(a50Var.a).e() && charSequence == null && arrayList2 != null) {
                        ps7 ps7Var = (ps7) arrayList.get(0);
                        long j3 = ps7Var.a;
                        Bundle m = yw2.m("scrollToTopOnResume", true);
                        if (im3.B(j3)) {
                            m.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (im3.D(j3)) {
                            m.putLong("user_id", j3);
                        } else {
                            m.putLong("chat_id", -j3);
                        }
                        wx1 wx1Var = new wx1(m);
                        if (ps7Var.b != 0) {
                            nx4.a(wx1Var, ps7Var);
                        }
                        if (!a50Var.y2.v0(wx1Var, true, false)) {
                            eq3Var.finishFragment();
                            break;
                        } else {
                            wx1Var.oc(arrayList2);
                            if (ps7Var.b != 0) {
                                eq3Var.removeSelfFromStack();
                                break;
                            }
                        }
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j4 = ((ps7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j4;
                        epa.B(a50Var.a).q0(cpa.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = a50Var.a;
                    if (arrayList2 != null) {
                        epa.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        epa.B(i4).q0(cpa.e(tL_document, null, qh7Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, a50Var.o2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                eq3Var.finishFragment();
                e R = LaunchActivity.R();
                if (R != null) {
                    b61.b0(R).Q(R.raw.forward, 36, (arrayList.size() == 1 && ((ps7) arrayList.get(0)).a == yuc.h(a50Var.a).e()) ? uo6.M0(2131750378, null) : (arrayList.size() != 1 || ((ps7) arrayList.get(0)).a <= j) ? (arrayList.size() != 1 || ((ps7) arrayList.get(0)).a >= j) ? uo6.H(',', "FwdMessageToManyChats", arrayList.size()) : uo6.a0(null, null, 2131750382, im3.s(((ps7) arrayList.get(0)).a)) : uo6.a0(null, null, 2131750377, im3.s(((ps7) arrayList.get(0)).a))).j();
                    break;
                }
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj3;
                String str = (String) obj2;
                ea8 ea8Var = (ea8) obj;
                rz0 rz0Var = ((mz0) obj4).d;
                long j5 = ((ps7) arrayList.get(0)).a;
                Bundle m2 = yw2.m("scrollToTopOnResume", true);
                if (im3.B(j5)) {
                    m2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (im3.D(j5)) {
                    m2.putLong("user_id", j5);
                } else {
                    m2.putLong("chat_id", -j5);
                }
                m2.putString("start_text", "@" + lvc.p(user) + " " + str);
                Activity activity = rz0Var.p0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).O().getLastFragment();
                    if (cq7.w1(rz0Var.L).C(m2, lastFragment, null, null)) {
                        ea8Var.dismiss();
                        rz0Var.h0 = true;
                        cn.r(rz0Var.y0);
                        rz0Var.H.f();
                        v28.f(rz0Var.L).n(rz0Var, v28.B1);
                        v28.e().n(rz0Var, v28.w4);
                        v28.f(rz0Var.L).n(rz0Var, v28.Q3);
                        if (!rz0Var.U0) {
                            super/*android.app.Dialog*/.dismiss();
                            rz0Var.U0 = true;
                        }
                        ax5 ax5Var = new ax5(new wx1(m2));
                        ax5Var.b = true;
                        lastFragment.presentFragment(ax5Var);
                        break;
                    }
                }
                break;
            default:
                TLRPC.User user2 = (TLRPC.User) obj3;
                String str2 = (String) obj2;
                ea8 ea8Var2 = (ea8) obj;
                y42 y42Var = ((x32) obj4).e;
                long j6 = ((ps7) arrayList.get(0)).a;
                Bundle m3 = yw2.m("scrollToTopOnResume", true);
                if (im3.B(j6)) {
                    m3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (im3.D(j6)) {
                    m3.putLong("user_id", j6);
                } else {
                    m3.putLong("chat_id", -j6);
                }
                m3.putString("start_text", "@" + lvc.p(user2) + " " + str2);
                e eVar = y42Var.n1;
                if (cq7.w1(y42Var.Q2).C(m3, eVar, null, null)) {
                    ea8Var2.dismiss();
                    y42Var.V(true);
                    ax5 ax5Var2 = new ax5(new wx1(m3));
                    ax5Var2.b = true;
                    eVar.presentFragment(ax5Var2);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // yp3
    public final boolean v(eq3 eq3Var) {
        byte b = this.a;
        return false;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((o) obj4).P((String) obj3, (String) obj2, (uv) obj);
                break;
            case 4:
                ((wx1) obj4).t9((TLRPC.User) obj3, (AtomicBoolean) obj2, (TLRPC.TL_attachMenuBot) obj);
                break;
            case 13:
                String str = (String) obj2;
                String str2 = LaunchActivity.I1;
                hz7 hz7Var = new hz7((e) obj, (LaunchActivity) obj4);
                hz7Var.D0((String) obj3, false);
                if (str != null) {
                    String[] split = str.split(" ", 2);
                    String str3 = split[0];
                    String str4 = split.length > 1 ? split[1] : null;
                    ca8 ca8Var = hz7Var.l1;
                    if (ca8Var != null) {
                        ca8Var.getEditText().setText(str3);
                    } else {
                        hz7Var.C1 = str3;
                    }
                    ca8 ca8Var2 = hz7Var.m1;
                    if (ca8Var2 != null) {
                        ca8Var2.getEditText().setText(str4);
                    } else {
                        hz7Var.D1 = str4;
                    }
                }
                hz7Var.show();
                break;
            case 14:
                ((bv6) obj4).M1((String) obj3, (String) obj2, (String) obj);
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
                gjc gjcVar = (gjc) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                gjcVar.E0 = hashSet2;
                hashSet2.addAll(hashSet);
                gjcVar.h1(true, false);
                b61.b0(gjcVar).U(uo6.J0(hashSet.size(), "TopicsDeleted"), false, new lx4(gjcVar, (byte) 4), new gob(gjcVar, (ArrayList) obj2, (Runnable) obj, (byte) 17)).j();
                gjcVar.L0();
                efVar.dismiss();
                break;
            default:
                pfd pfdVar = (pfd) obj4;
                hl2 hl2Var = (hl2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (hl2Var.isEnabled()) {
                    boolean b4 = hl2Var.b();
                    hl2Var.setEnabled(false);
                    j31 h = efVar.h(i, true, true);
                    h.d();
                    if (!b4) {
                        cVar.H(false, true, false, new kfd(pfdVar, h, cVar, b2));
                        break;
                    } else if (cVar.C() >= l.longValue()) {
                        kfd kfdVar = new kfd(pfdVar, h, cVar, b3);
                        c.V("prepare disable backup");
                        cVar.H(true, false, false, new cj2((Object) cVar, (Object) kfdVar, (byte) 19));
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pfdVar.getResourceProvider(), pfdVar.getParentActivity());
                        String M0 = uo6.M0(2131742508, null);
                        ef efVar2 = alertDialog$Builder.a;
                        efVar2.V = M0;
                        efVar2.X = uo6.V(null, null, 2131742312, c.t(l.longValue(), false), cVar.s(l.longValue(), true));
                        alertDialog$Builder.g(uo6.M0(2131742506, null), new wfa((byte) 8));
                        alertDialog$Builder.j(uo6.M0(2131742350, null), new bfd(pfdVar, b3));
                        alertDialog$Builder.o();
                        break;
                    }
                }
                break;
        }
    }

    @Override // a78
    public final ipd z1(View view, ipd ipdVar) {
        q3c q3cVar = (q3c) this.b;
        LinearLayout linearLayout = (LinearLayout) this.c;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d;
        View view2 = (View) this.e;
        x26 J0 = cn.J0(ipdVar, false);
        int M = cn.M(80.0f);
        int i = J0.d;
        int i2 = M + i;
        ScrollView scrollView = q3cVar.d;
        int M2 = cn.M(24.0f);
        int i3 = J0.a;
        int i4 = J0.b;
        int M3 = cn.M(24.0f);
        int i5 = J0.c;
        scrollView.setPadding(M2 + i3, i4, M3 + i5, i2);
        linearLayout.setPadding(cn.M(16.0f) + i3, cn.M(16.0f), cn.M(16.0f) + i5, cn.M(16.0f) + i);
        layoutParams.bottomMargin = i2;
        view2.setLayoutParams(layoutParams);
        return ipd.b;
    }

    public /* synthetic */ ov(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
        this.e = obj3;
    }

    public /* synthetic */ ov(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
