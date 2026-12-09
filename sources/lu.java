// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lu implements vd, vl3, bk, OnFailureListener, sf3, zx7, ay6, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, gl7, alc, kj0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ lu(LaunchActivity launchActivity, e eVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = launchActivity;
        this.e = eVar;
        this.c = str;
        this.d = str2;
    }

    @Override // bk
    public final void A(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ((kw1) obj3).H8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                break;
            case 4:
            case 5:
            default:
                ((wy2) obj3).k((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                break;
            case 6:
                x82 x82Var = (x82) obj3;
                x82Var.v0.c((TLRPC.TL_messageMediaPoll) obj, x82Var.d0, x82Var.z1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                x82Var.d.W(true);
                break;
            case 7:
                TLRPC.Document document = (TLRPC.Document) obj;
                ((wy2) obj3).u(document != null ? document : (TLRPC.BotInlineResult) obj2, this.e, z, i, i2);
                break;
        }
    }

    @Override // vl3
    public final boolean G() {
        byte b = this.a;
        return false;
    }

    @Override // kj0
    public final void b(pj0 pj0Var, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 24:
                bm.f3(new q5a((s5b) obj4, list, (pg2) obj3, (TLRPC.TL_inputStorePaymentStarsGiveaway) obj2, pj0Var, (Activity) obj));
                break;
            default:
                bm.f3(new q4b(list, (zkc) obj4, (TLRPC.TL_inputStorePaymentStarsTopup) obj3, (TL_stars.TL_starsTopupOption) obj2, (Activity) obj));
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        PeerConnection lambda$createPeerConnectionInternal$0;
        lambda$createPeerConnectionInternal$0 = PeerConnectionFactory.lambda$createPeerConnectionInternal$0((PeerConnection.Observer) this.b, (PeerConnection.RTCConfiguration) this.c, (MediaConstraints) this.d, (SSLCertificateVerifier) this.e, j);
        return lambda$createPeerConnectionInternal$0;
    }

    @Override // alc
    public final Object g(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        iwb iwbVar = (iwb) this.d;
        urb urbVar = (urb) this.e;
        Float f = (Float) obj;
        LinearLayout j = op9.j(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        j.addView(linearLayout, k1f.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, k1f.o(24, 24));
        if (num.intValue() == 7) {
            for (int i = 0; i < 2; i++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, k1f.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(bm.q1("fonts/num.otf"));
        lxb.X(textView, nwb.j5, iwbVar);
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
        j.addView(textView, k1f.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new rrb(urbVar, j, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ay6
    public final void h(String str, ArrayList arrayList) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object[] objArr = 0;
        switch (b) {
            case 15:
                dy6 dy6Var = (dy6) obj4;
                by6 by6Var = (by6) obj3;
                cy6 cy6Var = (cy6) obj2;
                glc glcVar = (glc) obj;
                HashMap hashMap = dy6Var.S1;
                if (hashMap.containsKey(by6Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        zx6 zx6Var = (zx6) obj5;
                        if (!TextUtils.isEmpty(zx6Var.a) && !zx6Var.a.startsWith("animated_")) {
                            sb.append(zx6Var.a);
                        }
                    }
                    TLRPC.TL_messages_searchStickers tL_messages_searchStickers = new TLRPC.TL_messages_searchStickers();
                    boolean z = by6Var.a;
                    String str2 = by6Var.b;
                    tL_messages_searchStickers.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tL_messages_searchStickers.lang_code.add(str2);
                    }
                    tL_messages_searchStickers.emoticon = sb.toString();
                    tL_messages_searchStickers.q = by6Var.c;
                    tL_messages_searchStickers.limit = 100;
                    tL_messages_searchStickers.offset = cy6Var == null ? 0 : cy6Var.b.intValue();
                    hashMap.put(by6Var, Integer.valueOf(dy6Var.getConnectionsManager().sendRequestTyped(tL_messages_searchStickers, new tc(objArr == true ? 1 : 0), new wv0((Object) dy6Var, (Object) by6Var, (Object) cy6Var, (Object) glcVar, (byte) 11))));
                    break;
                }
                break;
            case 19:
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                TLRPC.messages_AvailableEffects E0 = xi7.s1(((m9a) obj4).W).E0();
                HashSet hashSet = new HashSet();
                if (E0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((zx6) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = dy3.c(((zx6) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < E0.effects.size(); i3++) {
                                    TLRPC.TL_availableEffect tL_availableEffect = E0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(tL_availableEffect.id)) && (tL_availableEffect.emoticon.contains(c) || c.contains(tL_availableEffect.emoticon))) {
                                        (tL_availableEffect.effect_animation_id == 0 ? arrayList2 : arrayList3).add(bd9.e(tL_availableEffect));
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
                    String str3 = ((zx6) arrayList.get(i4)).a;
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

    @Override // zx7
    public final void i(by7 by7Var, int i) {
        xe5 xe5Var = (xe5) this.b;
        by7 by7Var2 = (by7) this.c;
        id5 id5Var = (id5) this.d;
        jd5 jd5Var = (jd5) this.e;
        try {
            xe5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        dk.g(xe5Var.I1, xe5Var.H1, 0L, 604800L, 2, by7Var2, id5Var, jd5Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    @Override // sf3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final mh9 j(int i, fac facVar, int[] iArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Point point;
        int i8;
        int i9;
        fac facVar2 = facVar;
        qf3 qf3Var = (qf3) this.b;
        String str = (String) this.c;
        int[] iArr2 = (int[]) this.d;
        Point point2 = (Point) this.e;
        int i10 = iArr2[i];
        if (point2 != null) {
            i2 = point2.x;
            i3 = point2.y;
        } else {
            i2 = qf3Var.i;
            i3 = qf3Var.j;
        }
        boolean z = qf3Var.l;
        if (i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
            i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        } else {
            int i11 = Integer.MAX_VALUE;
            for (int i12 = 0; i12 < facVar2.a; i12++) {
                ur4 ur4Var = facVar2.d[i12];
                int i13 = ur4Var.A;
                int i14 = ur4Var.B;
                if (i13 > 0 && i14 > 0) {
                    if (z) {
                        if ((i13 > i14) != (i2 > i3)) {
                            i7 = i3;
                            i6 = i2;
                            int i15 = i13 * i6;
                            int i16 = i14 * i7;
                            point = i15 < i16 ? new Point(i7, wkc.g(i16, i13)) : new Point(wkc.g(i15, i14), i6);
                            i8 = ur4Var.A;
                            i9 = i8 * i14;
                            if (i8 >= ((int) (point.x * 0.98f)) && i14 >= ((int) (point.y * 0.98f)) && i9 < i11) {
                                i11 = i9;
                            }
                        }
                    }
                    i6 = i3;
                    i7 = i2;
                    int i152 = i13 * i6;
                    int i162 = i14 * i7;
                    if (i152 < i162) {
                    }
                    i8 = ur4Var.A;
                    i9 = i8 * i14;
                    if (i8 >= ((int) (point.x * 0.98f))) {
                        i11 = i9;
                    }
                }
            }
            i4 = i11;
        }
        zt5 p = cu5.p();
        int i17 = 0;
        while (i17 < facVar2.a) {
            ur4 ur4Var2 = facVar2.d[i17];
            int i18 = ur4Var2.A;
            int i19 = (i18 == -1 || (i5 = ur4Var2.B) == -1) ? -1 : i18 * i5;
            p.c(new uf3(i, facVar2, i17, qf3Var, iArr[i17], str, i10, i4 == Integer.MAX_VALUE || (i19 != -1 && i19 <= i4)));
            i17++;
            facVar2 = facVar;
        }
        return p.f();
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((o) obj4).P((String) obj3, (String) obj2, (su) obj);
                break;
            case 4:
                ((kw1) obj4).l9((TLRPC.User) obj3, (AtomicBoolean) obj2, (TLRPC.TL_attachMenuBot) obj);
                break;
            case 13:
                String str = (String) obj2;
                String str2 = LaunchActivity.C1;
                sr7 sr7Var = new sr7((e) obj, (LaunchActivity) obj4);
                sr7Var.C0((String) obj3, false);
                if (str != null) {
                    String[] split = str.split(" ", 2);
                    String str3 = split[0];
                    String str4 = split.length > 1 ? split[1] : null;
                    b28 b28Var = sr7Var.i1;
                    if (b28Var != null) {
                        b28Var.getEditText().setText(str3);
                    } else {
                        sr7Var.z1 = str3;
                    }
                    b28 b28Var2 = sr7Var.j1;
                    if (b28Var2 != null) {
                        b28Var2.getEditText().setText(str4);
                    } else {
                        sr7Var.A1 = str4;
                    }
                }
                sr7Var.show();
                break;
            case 14:
                ((nn6) obj4).w1((String) obj3, (String) obj2, (String) obj);
                break;
            case 16:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj4;
                notificationsCustomSettingsActivity.getClass();
                SharedPreferences.Editor edit = ((SharedPreferences) obj2).edit();
                edit.putBoolean((String) obj3, ((boolean[]) obj)[0]);
                edit.apply();
                notificationsCustomSettingsActivity.q0(true);
                notificationsCustomSettingsActivity.getNotificationsController().b0(notificationsCustomSettingsActivity.s);
                break;
            case 26:
                f8c f8cVar = (f8c) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                f8cVar.B0 = hashSet2;
                hashSet2.addAll(hashSet);
                f8cVar.Z0(true, false);
                m41.b0(f8cVar).U(kh6.J0(hashSet.size(), "TopicsDeleted"), false, new zr4(f8cVar, (byte) 4), new izb((Object) f8cVar, obj2, obj, (byte) 5)).j();
                f8cVar.D0();
                deVar.dismiss();
                break;
            default:
                c2d c2dVar = (c2d) obj4;
                ri2 ri2Var = (ri2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (ri2Var.isEnabled()) {
                    boolean b4 = ri2Var.b();
                    ri2Var.setEnabled(false);
                    u11 h = deVar.h(i, true, true);
                    h.d();
                    if (!b4) {
                        cVar.F(false, true, false, new y1d(c2dVar, h, cVar, b3));
                        break;
                    } else if (cVar.A() >= l.longValue()) {
                        y1d y1dVar = new y1d(c2dVar, h, cVar, b2);
                        c.S("prepare disable backup");
                        cVar.F(true, false, false, new pg2((Object) cVar, (Object) y1dVar, (byte) 18));
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, c2dVar.getResourceProvider(), c2dVar.getParentActivity());
                        String M0 = kh6.M0(2131742649, null);
                        de deVar2 = alertDialog$Builder.a;
                        deVar2.S = M0;
                        deVar2.U = kh6.V(null, null, 2131742457, c.r(l.longValue(), false), cVar.q(l.longValue(), true));
                        alertDialog$Builder.g(kh6.M0(2131742647, null), new zma(b3));
                        alertDialog$Builder.j(kh6.M0(2131742495, null), new j1c(c2dVar, (byte) 19));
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
                final z33 z33Var = (z33) obj3;
                final Executor executor = (Executor) obj2;
                final p43 p43Var = (p43) obj;
                exc.getClass();
                dv4 dv4Var = new dv4(z33Var, exc, executor, p43Var) { // from class: w33
                    public final /* synthetic */ Exception a;
                    public final /* synthetic */ Executor b;
                    public final /* synthetic */ p43 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = p43Var;
                    }

                    @Override // dv4
                    public final Object invoke() {
                        Object c33Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof ap) {
                            int statusCode = ((ap) exc2).getStatusCode();
                            if (statusCode == 16) {
                                c33Var = new b33(exc2.getMessage());
                            } else if (statusCode == 17) {
                                c33Var = new c33("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                c33Var = new g33(exc2.getMessage());
                            } else if (y43.b.contains(Integer.valueOf(statusCode))) {
                                c33Var = new f33(exc2.getMessage());
                            } else {
                                c33Var = new c33("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof uic) {
                            c33Var = new c33("API is unsupported", (byte) 3);
                        } else {
                            c33Var = new c33("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new ix2(this.c, c33Var, (byte) 13));
                        return whc.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!m53.a((CancellationSignal) obj4)) {
                    dv4Var.invoke();
                    break;
                }
                break;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (p43) obj, exc);
                break;
        }
    }

    @Override // vl3
    public final boolean r(bm3 bm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f8c f8cVar) {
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
                q30 q30Var = (q30) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj3;
                pa7 pa7Var = (pa7) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((ll7) arrayList.get(0)).a != njc.h(q30Var.a).e() && charSequence == null && arrayList2 != null) {
                        ll7 ll7Var = (ll7) arrayList.get(0);
                        long j3 = ll7Var.a;
                        Bundle k = lu2.k("scrollToTopOnResume", true);
                        if (gi3.B(j3)) {
                            k.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (gi3.D(j3)) {
                            k.putLong("user_id", j3);
                        } else {
                            k.putLong("chat_id", -j3);
                        }
                        kw1 kw1Var = new kw1(k);
                        if (ll7Var.b != 0) {
                            bs4.a(kw1Var, ll7Var);
                        }
                        if (!q30Var.v2.u0(kw1Var, true, false)) {
                            bm3Var.finishFragment();
                            break;
                        } else {
                            kw1Var.dc(arrayList2);
                            if (ll7Var.b != 0) {
                                bm3Var.removeSelfFromStack();
                                break;
                            }
                        }
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j4 = ((ll7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j4;
                        qfa.B(q30Var.a).q0(ofa.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = q30Var.a;
                    if (arrayList2 != null) {
                        qfa.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        qfa.B(i4).q0(ofa.e(tL_document, null, pa7Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, q30Var.l2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                bm3Var.finishFragment();
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    m41.b0(Q).Q(R.raw.forward, 36, (arrayList.size() == 1 && ((ll7) arrayList.get(0)).a == njc.h(q30Var.a).e()) ? kh6.M0(2131750452, null) : (arrayList.size() != 1 || ((ll7) arrayList.get(0)).a <= j) ? (arrayList.size() != 1 || ((ll7) arrayList.get(0)).a >= j) ? kh6.H(',', "FwdMessageToManyChats", arrayList.size()) : kh6.a0(null, null, 2131750456, gi3.s(((ll7) arrayList.get(0)).a)) : kh6.a0(null, null, 2131750451, gi3.s(((ll7) arrayList.get(0)).a))).j();
                    break;
                }
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj3;
                String str = (String) obj2;
                d28 d28Var = (d28) obj;
                fy0 fy0Var = ((ay0) obj4).d;
                long j5 = ((ll7) arrayList.get(0)).a;
                Bundle k2 = lu2.k("scrollToTopOnResume", true);
                if (gi3.B(j5)) {
                    k2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (gi3.D(j5)) {
                    k2.putLong("user_id", j5);
                } else {
                    k2.putLong("chat_id", -j5);
                }
                k2.putString("start_text", "@" + bkc.p(user) + " " + str);
                Activity activity = fy0Var.m0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                    if (xi7.s1(fy0Var.I).C(k2, lastFragment, null, null)) {
                        d28Var.dismiss();
                        fy0Var.e0 = true;
                        bm.r(fy0Var.v0);
                        fy0Var.E.f();
                        dv7.f(fy0Var.I).n(fy0Var, dv7.B1);
                        dv7.e().n(fy0Var, dv7.s4);
                        dv7.f(fy0Var.I).n(fy0Var, dv7.N3);
                        if (!fy0Var.R0) {
                            super/*android.app.Dialog*/.dismiss();
                            fy0Var.R0 = true;
                        }
                        gq5 gq5Var = new gq5(new kw1(k2));
                        gq5Var.b = true;
                        lastFragment.presentFragment(gq5Var);
                        break;
                    }
                }
                break;
            default:
                TLRPC.User user2 = (TLRPC.User) obj3;
                String str2 = (String) obj2;
                d28 d28Var2 = (d28) obj;
                f32 f32Var = ((e22) obj4).e;
                long j6 = ((ll7) arrayList.get(0)).a;
                Bundle k3 = lu2.k("scrollToTopOnResume", true);
                if (gi3.B(j6)) {
                    k3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (gi3.D(j6)) {
                    k3.putLong("user_id", j6);
                } else {
                    k3.putLong("chat_id", -j6);
                }
                k3.putString("start_text", "@" + bkc.p(user2) + " " + str2);
                e eVar = f32Var.k1;
                if (xi7.s1(f32Var.N2).C(k3, eVar, null, null)) {
                    d28Var2.dismiss();
                    f32Var.W(true);
                    gq5 gq5Var2 = new gq5(new kw1(k3));
                    gq5Var2.b = true;
                    eVar.presentFragment(gq5Var2);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // gl7
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 21:
                aaa aaaVar = (aaa) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    aaaVar.O1 = xi7.s1(aaaVar.a).M0(Long.valueOf(j));
                    aaaVar.T0(user, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                    break;
                }
                break;
            default:
                qfa qfaVar = (qfa) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                x66 x66Var = (x66) obj;
                if (j == 0) {
                    x66Var.run(0L);
                    break;
                } else {
                    qfaVar.P(-j, uri, arrayList, x66Var);
                    break;
                }
        }
    }

    @Override // vl3
    public final boolean u(bm3 bm3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ lu(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
        this.e = obj3;
    }

    public /* synthetic */ lu(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
