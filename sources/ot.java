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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ot implements ed, xj3, gj, OnFailureListener, rd3, as7, lt6, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, mg7, afc, ci0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ot(LaunchActivity launchActivity, e eVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = launchActivity;
        this.e = eVar;
        this.c = str;
        this.d = str2;
    }

    @Override // xj3
    public final boolean E() {
        byte b = this.a;
        return false;
    }

    @Override // ci0
    public final void b(gi0 gi0Var, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 24:
                gl.d3(new r8a((wza) obj4, list, (ze2) obj3, (TLRPC.TL_inputStorePaymentStarsGiveaway) obj2, gi0Var, (Activity) obj, (byte) 4));
                break;
            default:
                gl.d3(new hza(list, (zec) obj4, (TLRPC.TL_inputStorePaymentStarsTopup) obj3, (TL_stars.TL_starsTopupOption) obj2, (Activity) obj, (byte) 0));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lt6
    public final void c(String str, ArrayList arrayList) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object[] objArr = 0;
        switch (b) {
            case 15:
                ot6 ot6Var = (ot6) obj4;
                mt6 mt6Var = (mt6) obj3;
                nt6 nt6Var = (nt6) obj2;
                gfc gfcVar = (gfc) obj;
                HashMap hashMap = ot6Var.S1;
                if (hashMap.containsKey(mt6Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        kt6 kt6Var = (kt6) obj5;
                        if (!TextUtils.isEmpty(kt6Var.a) && !kt6Var.a.startsWith("animated_")) {
                            sb.append(kt6Var.a);
                        }
                    }
                    TLRPC.TL_messages_searchStickers tL_messages_searchStickers = new TLRPC.TL_messages_searchStickers();
                    boolean z = mt6Var.a;
                    String str2 = mt6Var.b;
                    tL_messages_searchStickers.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tL_messages_searchStickers.lang_code.add(str2);
                    }
                    tL_messages_searchStickers.emoticon = sb.toString();
                    tL_messages_searchStickers.q = mt6Var.c;
                    tL_messages_searchStickers.limit = 100;
                    tL_messages_searchStickers.offset = nt6Var == null ? 0 : nt6Var.b.intValue();
                    hashMap.put(mt6Var, Integer.valueOf(ot6Var.getConnectionsManager().sendRequestTyped(tL_messages_searchStickers, new hc(objArr == true ? 1 : 0), new nu0((Object) ot6Var, (Object) mt6Var, (Object) nt6Var, (Object) gfcVar, (byte) 11))));
                    break;
                }
                break;
            case 19:
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                TLRPC.messages_AvailableEffects E0 = ce7.s1(((y3a) obj4).W).E0();
                HashSet hashSet = new HashSet();
                if (E0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((kt6) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = yv3.c(((kt6) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < E0.effects.size(); i3++) {
                                    TLRPC.TL_availableEffect tL_availableEffect = E0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(tL_availableEffect.id)) && (tL_availableEffect.emoticon.contains(c) || c.contains(tL_availableEffect.emoticon))) {
                                        (tL_availableEffect.effect_animation_id == 0 ? arrayList2 : arrayList3).add(e79.e(tL_availableEffect));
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
                    String str3 = ((kt6) arrayList.get(i4)).a;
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
    @Override // rd3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rb9 f(int i, k4c k4cVar, int[] iArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Point point;
        int i8;
        int i9;
        k4c k4cVar2 = k4cVar;
        pd3 pd3Var = (pd3) this.b;
        String str = (String) this.c;
        int[] iArr2 = (int[]) this.d;
        Point point2 = (Point) this.e;
        int i10 = iArr2[i];
        if (point2 != null) {
            i2 = point2.x;
            i3 = point2.y;
        } else {
            i2 = pd3Var.i;
            i3 = pd3Var.j;
        }
        boolean z = pd3Var.l;
        if (i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
            i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        } else {
            int i11 = Integer.MAX_VALUE;
            for (int i12 = 0; i12 < k4cVar2.a; i12++) {
                ip4 ip4Var = k4cVar2.d[i12];
                int i13 = ip4Var.A;
                int i14 = ip4Var.B;
                if (i13 > 0 && i14 > 0) {
                    if (z) {
                        if ((i13 > i14) != (i2 > i3)) {
                            i7 = i3;
                            i6 = i2;
                            int i15 = i13 * i6;
                            int i16 = i14 * i7;
                            point = i15 < i16 ? new Point(i7, xec.g(i16, i13)) : new Point(xec.g(i15, i14), i6);
                            i8 = ip4Var.A;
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
                    i8 = ip4Var.A;
                    i9 = i8 * i14;
                    if (i8 >= ((int) (point.x * 0.98f))) {
                        i11 = i9;
                    }
                }
            }
            i4 = i11;
        }
        lp5 p = op5.p();
        int i17 = 0;
        while (i17 < k4cVar2.a) {
            ip4 ip4Var2 = k4cVar2.d[i17];
            int i18 = ip4Var2.A;
            int i19 = (i18 == -1 || (i5 = ip4Var2.B) == -1) ? -1 : i18 * i5;
            p.c(new td3(i, k4cVar2, i17, pd3Var, iArr[i17], str, i10, i4 == Integer.MAX_VALUE || (i19 != -1 && i19 <= i4)));
            i17++;
            k4cVar2 = k4cVar;
        }
        return p.f();
    }

    @Override // afc
    public final Object h(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        kqb kqbVar = (kqb) this.d;
        xlb xlbVar = (xlb) this.e;
        Float f = (Float) obj;
        LinearLayout j = ck9.j(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        j.addView(linearLayout, que.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, que.o(24, 24));
        if (num.intValue() == 7) {
            for (int i = 0; i < 2; i++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, que.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o1("fonts/num.otf"));
        nrb.X(textView, pqb.j5, kqbVar);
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
        j.addView(textView, que.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new ulb(xlbVar, j, false);
    }

    @Override // as7
    public final void i(cs7 cs7Var, int i) {
        ha5 ha5Var = (ha5) this.b;
        cs7 cs7Var2 = (cs7) this.c;
        s85 s85Var = (s85) this.d;
        t85 t85Var = (t85) this.e;
        try {
            ha5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ij.g(ha5Var.M1, ha5Var.L1, 0L, 604800L, 2, cs7Var2, s85Var, t85Var);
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
                final a23 a23Var = (a23) obj3;
                final Executor executor = (Executor) obj2;
                final q23 q23Var = (q23) obj;
                exc.getClass();
                ps4 ps4Var = new ps4(a23Var, exc, executor, q23Var) { // from class: x13
                    public final /* synthetic */ Exception a;
                    public final /* synthetic */ Executor b;
                    public final /* synthetic */ q23 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = q23Var;
                    }

                    @Override // ps4
                    public final Object invoke() {
                        Object e13Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof zn) {
                            int statusCode = ((zn) exc2).getStatusCode();
                            if (statusCode == 16) {
                                e13Var = new d13(exc2.getMessage());
                            } else if (statusCode == 17) {
                                e13Var = new e13("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                e13Var = new i13(exc2.getMessage());
                            } else if (z23.b.contains(Integer.valueOf(statusCode))) {
                                e13Var = new h13(exc2.getMessage());
                            } else {
                                e13Var = new e13("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof vcc) {
                            e13Var = new e13("API is unsupported", (byte) 3);
                        } else {
                            e13Var = new e13("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new kv2(this.c, e13Var, (byte) 13));
                        return xbc.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!m33.a((CancellationSignal) obj4)) {
                    ps4Var.invoke();
                    break;
                }
                break;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (q23) obj, exc);
                break;
        }
    }

    @Override // xj3
    public final boolean q(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, k2c k2cVar) {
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
                i20 i20Var = (i20) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj3;
                y57 y57Var = (y57) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((qg7) arrayList.get(0)).a != pdc.h(i20Var.a).e() && charSequence == null && arrayList2 != null) {
                        qg7 qg7Var = (qg7) arrayList.get(0);
                        long j3 = qg7Var.a;
                        Bundle l = ks2.l("scrollToTopOnResume", true);
                        if (fg3.B(j3)) {
                            l.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (fg3.D(j3)) {
                            l.putLong("user_id", j3);
                        } else {
                            l.putLong("chat_id", -j3);
                        }
                        cv1 cv1Var = new cv1(l);
                        if (qg7Var.b != 0) {
                            pp4.a(cv1Var, qg7Var);
                        }
                        if (!i20Var.z2.u0(cv1Var, true, false)) {
                            dk3Var.finishFragment();
                            break;
                        } else {
                            cv1Var.bc(arrayList2);
                            if (qg7Var.b != 0) {
                                dk3Var.removeSelfFromStack();
                                break;
                            }
                        }
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j4 = ((qg7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j4;
                        eaa.B(i20Var.a).q0(caa.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = i20Var.a;
                    if (arrayList2 != null) {
                        eaa.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        eaa.B(i4).q0(caa.e(tL_document, null, y57Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, i20Var.p2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                dk3Var.finishFragment();
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    e31.b0(Q).Q(R.raw.forward, 36, (arrayList.size() == 1 && ((qg7) arrayList.get(0)).a == pdc.h(i20Var.a).e()) ? sc6.M0(2131750451, null) : (arrayList.size() != 1 || ((qg7) arrayList.get(0)).a <= j) ? (arrayList.size() != 1 || ((qg7) arrayList.get(0)).a >= j) ? sc6.H(',', "FwdMessageToManyChats", arrayList.size()) : sc6.a0(null, null, 2131750455, fg3.s(((qg7) arrayList.get(0)).a)) : sc6.a0(null, null, 2131750450, fg3.s(((qg7) arrayList.get(0)).a))).j();
                    break;
                }
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj3;
                String str = (String) obj2;
                iw7 iw7Var = (iw7) obj;
                xw0 xw0Var = ((sw0) obj4).d;
                long j5 = ((qg7) arrayList.get(0)).a;
                Bundle l2 = ks2.l("scrollToTopOnResume", true);
                if (fg3.B(j5)) {
                    l2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (fg3.D(j5)) {
                    l2.putLong("user_id", j5);
                } else {
                    l2.putLong("chat_id", -j5);
                }
                l2.putString("start_text", "@" + cec.p(user) + " " + str);
                Activity activity = xw0Var.m0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                    if (ce7.s1(xw0Var.I).C(l2, lastFragment, null, null)) {
                        iw7Var.dismiss();
                        xw0Var.e0 = true;
                        gl.r(xw0Var.v0);
                        xw0Var.E.f();
                        ep7.f(xw0Var.I).n(xw0Var, ep7.z1);
                        ep7.e().n(xw0Var, ep7.q4);
                        ep7.f(xw0Var.I).n(xw0Var, ep7.M3);
                        if (!xw0Var.R0) {
                            super/*android.app.Dialog*/.dismiss();
                            xw0Var.R0 = true;
                        }
                        sl5 sl5Var = new sl5(new cv1(l2));
                        sl5Var.b = true;
                        lastFragment.presentFragment(sl5Var);
                        break;
                    }
                }
                break;
            default:
                TLRPC.User user2 = (TLRPC.User) obj3;
                String str2 = (String) obj2;
                iw7 iw7Var2 = (iw7) obj;
                s12 s12Var = ((x02) obj4).e;
                long j6 = ((qg7) arrayList.get(0)).a;
                Bundle l3 = ks2.l("scrollToTopOnResume", true);
                if (fg3.B(j6)) {
                    l3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (fg3.D(j6)) {
                    l3.putLong("user_id", j6);
                } else {
                    l3.putLong("chat_id", -j6);
                }
                l3.putString("start_text", "@" + cec.p(user2) + " " + str2);
                e eVar = s12Var.Z1;
                if (ce7.s1(s12Var.G3).C(l3, eVar, null, null)) {
                    iw7Var2.dismiss();
                    s12Var.a(true);
                    sl5 sl5Var2 = new sl5(new cv1(l3));
                    sl5Var2.b = true;
                    eVar.presentFragment(sl5Var2);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // mg7
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 21:
                m4a m4aVar = (m4a) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    m4aVar.S1 = ce7.s1(m4aVar.a).M0(Long.valueOf(j));
                    m4aVar.Z0(user, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                    break;
                }
                break;
            default:
                eaa eaaVar = (eaa) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                g26 g26Var = (g26) obj;
                if (j == 0) {
                    g26Var.run(0L);
                    break;
                } else {
                    eaaVar.P(-j, uri, arrayList, g26Var);
                    break;
                }
        }
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var) {
        byte b = this.a;
        return false;
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((o) obj4).P((String) obj3, (String) obj2, (vt) obj);
                break;
            case 4:
                ((cv1) obj4).l9((TLRPC.User) obj3, (AtomicBoolean) obj2, (TLRPC.TL_attachMenuBot) obj);
                break;
            case 13:
                String str = (String) obj2;
                String str2 = LaunchActivity.C1;
                cn7 cn7Var = new cn7((e) obj, (LaunchActivity) obj4);
                cn7Var.I0((String) obj3, false);
                if (str != null) {
                    String[] split = str.split(" ", 2);
                    String str3 = split[0];
                    String str4 = split.length > 1 ? split[1] : null;
                    fw7 fw7Var = cn7Var.m1;
                    if (fw7Var != null) {
                        fw7Var.getEditText().setText(str3);
                    } else {
                        cn7Var.D1 = str3;
                    }
                    fw7 fw7Var2 = cn7Var.n1;
                    if (fw7Var2 != null) {
                        fw7Var2.getEditText().setText(str4);
                    } else {
                        cn7Var.E1 = str4;
                    }
                }
                cn7Var.show();
                break;
            case 14:
                ((vi6) obj4).v1((String) obj3, (String) obj2, (String) obj);
                break;
            case 16:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj4;
                notificationsCustomSettingsActivity.getClass();
                SharedPreferences.Editor edit = ((SharedPreferences) obj2).edit();
                edit.putBoolean((String) obj3, ((boolean[]) obj)[0]);
                edit.apply();
                notificationsCustomSettingsActivity.o0(true);
                notificationsCustomSettingsActivity.getNotificationsController().b0(notificationsCustomSettingsActivity.s);
                break;
            case 26:
                k2c k2cVar = (k2c) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                k2cVar.B0 = hashSet2;
                hashSet2.addAll(hashSet);
                k2cVar.Y0(true, false);
                e31.b0(k2cVar).U(sc6.J0(hashSet.size(), "TopicsDeleted"), false, new np4(k2cVar, (byte) 4), new nvb((Object) k2cVar, obj2, obj, (byte) 3)).j();
                k2cVar.C0();
                hdVar.dismiss();
                break;
            default:
                cwc cwcVar = (cwc) obj4;
                bh2 bh2Var = (bh2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (bh2Var.isEnabled()) {
                    boolean b4 = bh2Var.b();
                    bh2Var.setEnabled(false);
                    m01 g = hdVar.g(i, true, true);
                    g.d();
                    if (!b4) {
                        cVar.E(false, true, false, new yvc(cwcVar, g, cVar, b2));
                        break;
                    } else if (cVar.z() >= l.longValue()) {
                        yvc yvcVar = new yvc(cwcVar, g, cVar, b3);
                        c.P("prepare disable backup");
                        cVar.E(true, false, false, new ze2((Object) cVar, (Object) yvcVar, (byte) 18));
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cwcVar.getResourceProvider(), cwcVar.getParentActivity());
                        String M0 = sc6.M0(2131742708, null);
                        hd hdVar2 = alertDialog$Builder.a;
                        hdVar2.S = M0;
                        hdVar2.U = sc6.V(null, null, 2131742589, c.r(l.longValue(), false), cVar.q(l.longValue(), true));
                        alertDialog$Builder.g(sc6.M0(2131742706, null), new eu9((byte) 16));
                        alertDialog$Builder.j(sc6.M0(2131742613, null), new lvb(cwcVar, (byte) 19));
                        alertDialog$Builder.o();
                        break;
                    }
                }
                break;
        }
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ((cv1) obj3).H8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                break;
            case 4:
            case 5:
            default:
                ((yw2) obj3).k((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                break;
            case 6:
                g72 g72Var = (g72) obj3;
                g72Var.k0.a((TLRPC.TL_messageMediaPoll) obj, g72Var.P, g72Var.n1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                g72Var.b.a(true);
                break;
            case 7:
                TLRPC.Document document = (TLRPC.Document) obj;
                ((yw2) obj3).v(document != null ? document : (TLRPC.BotInlineResult) obj2, this.e, z, i, i2);
                break;
        }
    }

    public /* synthetic */ ot(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
        this.e = obj3;
    }

    public /* synthetic */ ot(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
