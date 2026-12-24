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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ov implements we, aq3, cl, OnFailureListener, hj3, f68, u57, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, ys7, eyc, xk0, x78 {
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

    @Override // x78
    public final rqd A1(View view, rqd rqdVar) {
        w4c w4cVar = (w4c) this.b;
        LinearLayout linearLayout = (LinearLayout) this.c;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d;
        View view2 = (View) this.e;
        b36 J0 = cn.J0(rqdVar, false);
        int M = cn.M(80.0f);
        int i = J0.d;
        int i2 = M + i;
        ScrollView scrollView = w4cVar.d;
        int M2 = cn.M(24.0f);
        int i3 = J0.a;
        int i4 = J0.b;
        int M3 = cn.M(24.0f);
        int i5 = J0.c;
        scrollView.setPadding(M2 + i3, i4, M3 + i5, i2);
        linearLayout.setPadding(cn.M(16.0f) + i3, cn.M(16.0f), cn.M(16.0f) + i5, cn.M(16.0f) + i);
        layoutParams.bottomMargin = i2;
        view2.setLayoutParams(layoutParams);
        return rqd.b;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ((yx1) obj3).O8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                break;
            case 4:
            case 5:
            default:
                ((n13) obj3).p((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                break;
            case 6:
                va2 va2Var = (va2) obj3;
                va2Var.y0.a((TLRPC.TL_messageMediaPoll) obj, va2Var.g0, va2Var.C1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                va2Var.d.V(true);
                break;
            case 7:
                TLRPC.Document document = (TLRPC.Document) obj;
                ((n13) obj3).z(document != null ? document : (TLRPC.BotInlineResult) obj2, this.e, z, i, i2);
                break;
        }
    }

    @Override // aq3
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
                cn.g3(new nba((ygb) obj4, list, (ej2) obj3, (TLRPC.TL_inputStorePaymentStarsGiveaway) obj2, bl0Var, (Activity) obj, (byte) 9));
                break;
            default:
                cn.g3(new vfb(list, (dyc) obj4, (TLRPC.TL_inputStorePaymentStarsTopup) obj3, (TL_stars.TL_starsTopupOption) obj2, (Activity) obj));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // u57
    public final void c(String str, ArrayList arrayList) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object[] objArr = 0;
        switch (b) {
            case 15:
                x57 x57Var = (x57) obj4;
                v57 v57Var = (v57) obj3;
                w57 w57Var = (w57) obj2;
                kyc kycVar = (kyc) obj;
                HashMap hashMap = x57Var.V1;
                if (hashMap.containsKey(v57Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        t57 t57Var = (t57) obj5;
                        if (!TextUtils.isEmpty(t57Var.a) && !t57Var.a.startsWith("animated_")) {
                            sb.append(t57Var.a);
                        }
                    }
                    TLMethod_messages_searchStickers tLMethod_messages_searchStickers = new TLMethod_messages_searchStickers();
                    boolean z = v57Var.a;
                    String str2 = v57Var.b;
                    tLMethod_messages_searchStickers.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tLMethod_messages_searchStickers.lang_code.add(str2);
                    }
                    tLMethod_messages_searchStickers.emoticon = sb.toString();
                    tLMethod_messages_searchStickers.q = v57Var.c;
                    tLMethod_messages_searchStickers.limit = 100;
                    tLMethod_messages_searchStickers.offset = w57Var == null ? 0 : w57Var.b.intValue();
                    hashMap.put(v57Var, Integer.valueOf(x57Var.getConnectionsManager().sendRequestTyped(tLMethod_messages_searchStickers, new oc(objArr == true ? 1 : 0), new jx0((Object) x57Var, (Object) v57Var, (Object) w57Var, (Object) kycVar, (byte) 11))));
                    break;
                }
                break;
            case 19:
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                TLRPC.messages_AvailableEffects F0 = pq7.v1(((xja) obj4).c0).F0();
                HashSet hashSet = new HashSet();
                if (F0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((t57) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = u24.c(((t57) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < F0.effects.size(); i3++) {
                                    TLRPC.TL_availableEffect tL_availableEffect = F0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(tL_availableEffect.id)) && (tL_availableEffect.emoticon.contains(c) || c.contains(tL_availableEffect.emoticon))) {
                                        (tL_availableEffect.effect_animation_id == 0 ? arrayList2 : arrayList3).add(pm9.e(tL_availableEffect));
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
                    String str3 = ((t57) arrayList.get(i4)).a;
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
    @Override // hj3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zq9 e(int i, rmc rmcVar, int[] iArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Point point;
        int i7;
        int i8;
        rmc rmcVar2 = rmcVar;
        fj3 fj3Var = (fj3) this.b;
        String str = (String) this.c;
        int[] iArr2 = (int[]) this.d;
        Point point2 = (Point) this.e;
        int i9 = iArr2[i];
        if (point2 != null) {
            i2 = point2.x;
            i3 = point2.y;
        } else {
            i2 = fj3Var.i;
            i3 = fj3Var.j;
        }
        boolean z = fj3Var.l;
        if (i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
            i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        } else {
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < rmcVar2.a; i11++) {
                ix4 ix4Var = rmcVar2.d[i11];
                int i12 = ix4Var.A;
                int i13 = ix4Var.B;
                if (i12 > 0 && i13 > 0) {
                    if (z) {
                        if ((i12 > i13) != (i2 > i3)) {
                            i6 = i3;
                            i5 = i2;
                            int i14 = i12 * i5;
                            int i15 = i13 * i6;
                            point = i14 < i15 ? new Point(i6, ayc.g(i15, i12)) : new Point(ayc.g(i14, i13), i5);
                            i7 = ix4Var.A;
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
                    i7 = ix4Var.A;
                    i8 = i7 * i13;
                    if (i7 >= ((int) (point.x * 0.98f))) {
                        i10 = i8;
                    }
                }
            }
            i4 = i10;
        }
        z06 p = b16.p();
        int i16 = 0;
        while (i16 < rmcVar2.a) {
            int b = rmcVar2.d[i16].b();
            p.c(new jj3(i, rmcVar2, i16, fj3Var, iArr[i16], str, i9, i4 == Integer.MAX_VALUE || (b != -1 && b <= i4)));
            i16++;
            rmcVar2 = rmcVar;
        }
        return p.g();
    }

    @Override // f68
    public final void g(h68 h68Var, int i) {
        yl5 yl5Var = (yl5) this.b;
        h68 h68Var2 = (h68) this.c;
        ik5 ik5Var = (ik5) this.d;
        jk5 jk5Var = (jk5) this.e;
        try {
            yl5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        el.g(yl5Var.L1, yl5Var.K1, 0L, 604800L, 2, h68Var2, ik5Var, jk5Var);
    }

    @Override // eyc
    public final Object i(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        h8c h8cVar = (h8c) this.d;
        r3c r3cVar = (r3c) this.e;
        Float f = (Float) obj;
        LinearLayout j = dg9.j(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        j.addView(linearLayout, mgf.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, mgf.o(24, 24));
        if (num.intValue() == 7) {
            for (int i = 0; i < 2; i++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, mgf.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(cn.r1("fonts/num.otf"));
        n9c.X(textView, l8c.d5, h8cVar);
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
        j.addView(textView, mgf.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new o3c(r3cVar, j, false);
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
                final r63 r63Var = (r63) obj3;
                final Executor executor = (Executor) obj2;
                final i73 i73Var = (i73) obj;
                exc.getClass();
                a15 a15Var = new a15(r63Var, exc, executor, i73Var) { // from class: o63
                    public final /* synthetic */ Exception a;
                    public final /* synthetic */ Executor b;
                    public final /* synthetic */ i73 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = i73Var;
                    }

                    @Override // a15
                    public final Object invoke() {
                        Object u53Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof cq) {
                            int statusCode = ((cq) exc2).getStatusCode();
                            if (statusCode == 16) {
                                u53Var = new t53(exc2.getMessage());
                            } else if (statusCode == 17) {
                                u53Var = new u53("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                u53Var = new y53(exc2.getMessage());
                            } else if (s73.b.contains(Integer.valueOf(statusCode))) {
                                u53Var = new x53(exc2.getMessage());
                            } else {
                                u53Var = new u53("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof ovc) {
                            u53Var = new u53("API is unsupported", (byte) 3);
                        } else {
                            u53Var = new u53("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new a03(this.c, u53Var, (byte) 13));
                        return nuc.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!f83.a((CancellationSignal) obj4)) {
                    a15Var.invoke();
                    break;
                }
                break;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (i73) obj, exc);
                break;
        }
    }

    @Override // ys7
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 21:
                nka nkaVar = (nka) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    nkaVar.R1 = pq7.v1(nkaVar.a).N0(Long.valueOf(j));
                    nkaVar.U0(user, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                    break;
                }
                break;
            default:
                eqa eqaVar = (eqa) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                fe6 fe6Var = (fe6) obj;
                if (j == 0) {
                    fe6Var.run(0L);
                    break;
                } else {
                    eqaVar.P(-j, uri, arrayList, fe6Var);
                    break;
                }
        }
    }

    @Override // aq3
    public final boolean t(gq3 gq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, qkc qkcVar) {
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
                fi7 fi7Var = (fi7) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((dt7) arrayList.get(0)).a != hwc.h(a50Var.a).e() && charSequence == null && arrayList2 != null) {
                        dt7 dt7Var = (dt7) arrayList.get(0);
                        long j3 = dt7Var.a;
                        Bundle m = ax2.m("scrollToTopOnResume", true);
                        if (km3.B(j3)) {
                            m.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (km3.D(j3)) {
                            m.putLong("user_id", j3);
                        } else {
                            m.putLong("chat_id", -j3);
                        }
                        yx1 yx1Var = new yx1(m);
                        if (dt7Var.b != 0) {
                            px4.a(yx1Var, dt7Var);
                        }
                        if (!a50Var.y2.v0(yx1Var, true, false)) {
                            gq3Var.finishFragment();
                            break;
                        } else {
                            yx1Var.nc(arrayList2);
                            if (dt7Var.b != 0) {
                                gq3Var.removeSelfFromStack();
                                break;
                            }
                        }
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j4 = ((dt7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j4;
                        eqa.B(a50Var.a).q0(cqa.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = a50Var.a;
                    if (arrayList2 != null) {
                        eqa.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        eqa.B(i4).q0(cqa.e(tL_document, null, fi7Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, a50Var.o2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                gq3Var.finishFragment();
                e R = LaunchActivity.R();
                if (R != null) {
                    d61.b0(R).Q(R.raw.forward, 36, (arrayList.size() == 1 && ((dt7) arrayList.get(0)).a == hwc.h(a50Var.a).e()) ? xo6.M0(2131750379, null) : (arrayList.size() != 1 || ((dt7) arrayList.get(0)).a <= j) ? (arrayList.size() != 1 || ((dt7) arrayList.get(0)).a >= j) ? xo6.H(',', "FwdMessageToManyChats", arrayList.size()) : xo6.a0(null, null, 2131750383, km3.s(((dt7) arrayList.get(0)).a)) : xo6.a0(null, null, 2131750378, km3.s(((dt7) arrayList.get(0)).a))).j();
                    break;
                }
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj3;
                String str = (String) obj2;
                bb8 bb8Var = (bb8) obj;
                sz0 sz0Var = ((nz0) obj4).d;
                long j5 = ((dt7) arrayList.get(0)).a;
                Bundle m2 = ax2.m("scrollToTopOnResume", true);
                if (km3.B(j5)) {
                    m2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (km3.D(j5)) {
                    m2.putLong("user_id", j5);
                } else {
                    m2.putLong("chat_id", -j5);
                }
                m2.putString("start_text", "@" + uwc.p(user) + " " + str);
                Activity activity = sz0Var.p0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).O().getLastFragment();
                    if (pq7.v1(sz0Var.L).C(m2, lastFragment, null, null)) {
                        bb8Var.dismiss();
                        sz0Var.h0 = true;
                        cn.r(sz0Var.y0);
                        sz0Var.H.f();
                        j38.f(sz0Var.L).n(sz0Var, j38.B1);
                        j38.e().n(sz0Var, j38.w4);
                        j38.f(sz0Var.L).n(sz0Var, j38.Q3);
                        if (!sz0Var.U0) {
                            super/*android.app.Dialog*/.dismiss();
                            sz0Var.U0 = true;
                        }
                        ex5 ex5Var = new ex5(new yx1(m2));
                        ex5Var.b = true;
                        lastFragment.presentFragment(ex5Var);
                        break;
                    }
                }
                break;
            default:
                TLRPC.User user2 = (TLRPC.User) obj3;
                String str2 = (String) obj2;
                bb8 bb8Var2 = (bb8) obj;
                a52 a52Var = ((z32) obj4).e;
                long j6 = ((dt7) arrayList.get(0)).a;
                Bundle m3 = ax2.m("scrollToTopOnResume", true);
                if (km3.B(j6)) {
                    m3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (km3.D(j6)) {
                    m3.putLong("user_id", j6);
                } else {
                    m3.putLong("chat_id", -j6);
                }
                m3.putString("start_text", "@" + uwc.p(user2) + " " + str2);
                e eVar = a52Var.n1;
                if (pq7.v1(a52Var.Q2).C(m3, eVar, null, null)) {
                    bb8Var2.dismiss();
                    a52Var.V(true);
                    ex5 ex5Var2 = new ex5(new yx1(m3));
                    ex5Var2.b = true;
                    eVar.presentFragment(ex5Var2);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // aq3
    public final boolean v(gq3 gq3Var) {
        byte b = this.a;
        return false;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 0;
        byte b4 = 1;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((o) obj4).P((String) obj3, (String) obj2, (uv) obj);
                break;
            case 4:
                ((yx1) obj4).s9((TLRPC.User) obj3, (AtomicBoolean) obj2, (TLRPC.TL_attachMenuBot) obj);
                break;
            case 13:
                String str = (String) obj2;
                String str2 = LaunchActivity.J1;
                vz7 vz7Var = new vz7((e) obj, (LaunchActivity) obj4);
                vz7Var.D0((String) obj3, false);
                if (str != null) {
                    String[] split = str.split(" ", 2);
                    String str3 = split[0];
                    String str4 = split.length > 1 ? split[1] : null;
                    za8 za8Var = vz7Var.l1;
                    if (za8Var != null) {
                        za8Var.getEditText().setText(str3);
                    } else {
                        vz7Var.C1 = str3;
                    }
                    za8 za8Var2 = vz7Var.m1;
                    if (za8Var2 != null) {
                        za8Var2.getEditText().setText(str4);
                    } else {
                        vz7Var.D1 = str4;
                    }
                }
                vz7Var.show();
                break;
            case 14:
                ((ev6) obj4).M1((String) obj3, (String) obj2, (String) obj);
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
                qkc qkcVar = (qkc) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                qkcVar.E0 = hashSet2;
                hashSet2.addAll(hashSet);
                qkcVar.h1(true, false);
                d61.b0(qkcVar).U(xo6.J0(hashSet.size(), "TopicsDeleted"), false, new nx4(qkcVar, (byte) 4), new fpb((Object) qkcVar, obj2, obj, (byte) 18)).j();
                qkcVar.L0();
                efVar.dismiss();
                break;
            default:
                wgd wgdVar = (wgd) obj4;
                jl2 jl2Var = (jl2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (jl2Var.isEnabled()) {
                    boolean b5 = jl2Var.b();
                    jl2Var.setEnabled(false);
                    l31 h = efVar.h(i, true, true);
                    h.d();
                    if (!b5) {
                        cVar.H(false, true, false, new rgd(wgdVar, h, cVar, b3));
                        break;
                    } else if (cVar.C() >= l.longValue()) {
                        rgd rgdVar = new rgd(wgdVar, h, cVar, b4);
                        c.V("prepare disable backup");
                        cVar.H(true, false, false, new ej2((Object) cVar, (Object) rgdVar, (byte) 19));
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wgdVar.getResourceProvider(), wgdVar.getParentActivity());
                        String M0 = xo6.M0(2131742505, null);
                        ef efVar2 = alertDialog$Builder.a;
                        efVar2.V = M0;
                        efVar2.X = xo6.V(null, null, 2131742309, c.t(l.longValue(), false), cVar.s(l.longValue(), true));
                        alertDialog$Builder.g(xo6.M0(2131742503, null), new vga((byte) 8));
                        alertDialog$Builder.j(xo6.M0(2131742347, null), new red(wgdVar, b2));
                        alertDialog$Builder.o();
                        break;
                    }
                }
                break;
        }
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
