// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.view.KeyEvent;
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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ou implements wd, vo3, ck, OnFailureListener, ci3, q48, i47, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, mr7, svc, xj0, i68 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ou(LaunchActivity launchActivity, e eVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = launchActivity;
        this.e = eVar;
        this.c = str;
        this.d = str2;
    }

    @Override // ck
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ((zw1) obj3).L8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                break;
            case 4:
            case 5:
            default:
                ((l03) obj3).p((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                break;
            case 6:
                y92 y92Var = (y92) obj3;
                y92Var.y0.a((TLRPC.TL_messageMediaPoll) obj, y92Var.g0, y92Var.C1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                y92Var.d.V(true);
                break;
            case 7:
                TLRPC.Document document = (TLRPC.Document) obj;
                ((l03) obj3).z(document != null ? document : (TLRPC.BotInlineResult) obj2, this.e, z, i, i2);
                break;
        }
    }

    @Override // vo3
    public final boolean I() {
        byte b = this.a;
        return false;
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        v2c v2cVar = (v2c) this.b;
        LinearLayout linearLayout = (LinearLayout) this.c;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d;
        View view2 = (View) this.e;
        u16 I0 = cm.I0(codVar, false);
        int M = cm.M(80.0f);
        int i = I0.d;
        int i2 = M + i;
        ScrollView scrollView = v2cVar.d;
        int M2 = cm.M(24.0f);
        int i3 = I0.a;
        int i4 = I0.b;
        int M3 = cm.M(24.0f);
        int i5 = I0.c;
        scrollView.setPadding(M2 + i3, i4, M3 + i5, i2);
        linearLayout.setPadding(cm.M(16.0f) + i3, cm.M(16.0f), cm.M(16.0f) + i5, cm.M(16.0f) + i);
        layoutParams.bottomMargin = i2;
        view2.setLayoutParams(layoutParams);
        return cod.b;
    }

    @Override // xj0
    public final void b(bk0 bk0Var, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 24:
                cm.f3(new aaa((afb) obj4, list, (ai2) obj3, (TLRPC.TL_inputStorePaymentStarsGiveaway) obj2, bk0Var, (Activity) obj, (byte) 8));
                break;
            default:
                cm.f3(new keb((Object) list, obj4, (TLObject) obj3, (TLObject) obj2, (KeyEvent.Callback) obj, (byte) 1));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i47
    public final void c(String str, ArrayList arrayList) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object[] objArr = 0;
        switch (b) {
            case 15:
                l47 l47Var = (l47) obj4;
                j47 j47Var = (j47) obj3;
                k47 k47Var = (k47) obj2;
                yvc yvcVar = (yvc) obj;
                HashMap hashMap = l47Var.V1;
                if (hashMap.containsKey(j47Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        h47 h47Var = (h47) obj5;
                        if (!TextUtils.isEmpty(h47Var.a) && !h47Var.a.startsWith("animated_")) {
                            sb.append(h47Var.a);
                        }
                    }
                    TLRPC.TL_messages_searchStickers tL_messages_searchStickers = new TLRPC.TL_messages_searchStickers();
                    boolean z = j47Var.a;
                    String str2 = j47Var.b;
                    tL_messages_searchStickers.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tL_messages_searchStickers.lang_code.add(str2);
                    }
                    tL_messages_searchStickers.emoticon = sb.toString();
                    tL_messages_searchStickers.q = j47Var.c;
                    tL_messages_searchStickers.limit = 100;
                    tL_messages_searchStickers.offset = k47Var == null ? 0 : k47Var.b.intValue();
                    hashMap.put(j47Var, Integer.valueOf(l47Var.getConnectionsManager().sendRequestTyped(tL_messages_searchStickers, new tc(objArr == true ? 1 : 0), new kw0((Object) l47Var, (Object) j47Var, (Object) k47Var, (Object) yvcVar, (byte) 11))));
                    break;
                }
                break;
            case 19:
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                TLRPC.messages_AvailableEffects E0 = ep7.s1(((iia) obj4).c0).E0();
                HashSet hashSet = new HashSet();
                if (E0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((h47) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = m14.c(((h47) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < E0.effects.size(); i3++) {
                                    TLRPC.TL_availableEffect tL_availableEffect = E0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(tL_availableEffect.id)) && (tL_availableEffect.emoticon.contains(c) || c.contains(tL_availableEffect.emoticon))) {
                                        (tL_availableEffect.effect_animation_id == 0 ? arrayList2 : arrayList3).add(vk9.e(tL_availableEffect));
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
                    String str3 = ((h47) arrayList.get(i4)).a;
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
    @Override // ci3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hp9 e(int i, nkc nkcVar, int[] iArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Point point;
        int i7;
        int i8;
        nkc nkcVar2 = nkcVar;
        ai3 ai3Var = (ai3) this.b;
        String str = (String) this.c;
        int[] iArr2 = (int[]) this.d;
        Point point2 = (Point) this.e;
        int i9 = iArr2[i];
        if (point2 != null) {
            i2 = point2.x;
            i3 = point2.y;
        } else {
            i2 = ai3Var.i;
            i3 = ai3Var.j;
        }
        boolean z = ai3Var.l;
        if (i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
            i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        } else {
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < nkcVar2.a; i11++) {
                ew4 ew4Var = nkcVar2.d[i11];
                int i12 = ew4Var.A;
                int i13 = ew4Var.B;
                if (i12 > 0 && i13 > 0) {
                    if (z) {
                        if ((i12 > i13) != (i2 > i3)) {
                            i6 = i3;
                            i5 = i2;
                            int i14 = i12 * i5;
                            int i15 = i13 * i6;
                            point = i14 < i15 ? new Point(i6, ovc.g(i15, i12)) : new Point(ovc.g(i14, i13), i5);
                            i7 = ew4Var.A;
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
                    i7 = ew4Var.A;
                    i8 = i7 * i13;
                    if (i7 >= ((int) (point.x * 0.98f))) {
                        i10 = i8;
                    }
                }
            }
            i4 = i10;
        }
        sz5 p = uz5.p();
        int i16 = 0;
        while (i16 < nkcVar2.a) {
            int b = nkcVar2.d[i16].b();
            p.c(new ei3(i, nkcVar2, i16, ai3Var, iArr[i16], str, i9, i4 == Integer.MAX_VALUE || (b != -1 && b <= i4)));
            i16++;
            nkcVar2 = nkcVar;
        }
        return p.g();
    }

    @Override // q48
    public final void h(s48 s48Var, int i) {
        rk5 rk5Var = (rk5) this.b;
        s48 s48Var2 = (s48) this.c;
        bj5 bj5Var = (bj5) this.d;
        cj5 cj5Var = (cj5) this.e;
        try {
            rk5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ek.g(rk5Var.L1, rk5Var.K1, 0L, 604800L, 2, s48Var2, bj5Var, cj5Var);
    }

    @Override // svc
    public final Object i(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        f6c f6cVar = (f6c) this.d;
        q1c q1cVar = (q1c) this.e;
        Float f = (Float) obj;
        LinearLayout k = le9.k(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        k.addView(linearLayout, zdf.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, zdf.o(24, 24));
        if (num.intValue() == 7) {
            for (int i = 0; i < 2; i++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, zdf.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(cm.q1("fonts/num.otf"));
        m7c.X(textView, j6c.d5, f6cVar);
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
        k.addView(textView, zdf.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new n1c(q1cVar, k, false);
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
                final o53 o53Var = (o53) obj3;
                final Executor executor = (Executor) obj2;
                final e63 e63Var = (e63) obj;
                exc.getClass();
                vz4 vz4Var = new vz4(o53Var, exc, executor, e63Var) { // from class: l53
                    public final /* synthetic */ Exception a;
                    public final /* synthetic */ Executor b;
                    public final /* synthetic */ e63 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = e63Var;
                    }

                    @Override // vz4
                    public final Object invoke() {
                        Object s43Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof cp) {
                            int statusCode = ((cp) exc2).getStatusCode();
                            if (statusCode == 16) {
                                s43Var = new r43(exc2.getMessage());
                            } else if (statusCode == 17) {
                                s43Var = new s43("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                s43Var = new w43(exc2.getMessage());
                            } else if (o63.b.contains(Integer.valueOf(statusCode))) {
                                s43Var = new v43(exc2.getMessage());
                            } else {
                                s43Var = new s43("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof gtc) {
                            s43Var = new s43("API is unsupported", (byte) 3);
                        } else {
                            s43Var = new s43("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new xy2(this.c, s43Var, (byte) 12));
                        return fsc.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!b73.a((CancellationSignal) obj4)) {
                    vz4Var.invoke();
                    break;
                }
                break;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (e63) obj, exc);
                break;
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((o) obj4).P((String) obj3, (String) obj2, (uu) obj);
                break;
            case 4:
                ((zw1) obj4).p9((TLRPC.User) obj3, (AtomicBoolean) obj2, (TLRPC.TL_attachMenuBot) obj);
                break;
            case 13:
                String str = (String) obj2;
                String str2 = LaunchActivity.G1;
                jy7 jy7Var = new jy7((e) obj, (LaunchActivity) obj4);
                jy7Var.C0((String) obj3, false);
                if (str != null) {
                    String[] split = str.split(" ", 2);
                    String str3 = split[0];
                    String str4 = split.length > 1 ? split[1] : null;
                    k98 k98Var = jy7Var.l1;
                    if (k98Var != null) {
                        k98Var.getEditText().setText(str3);
                    } else {
                        jy7Var.C1 = str3;
                    }
                    k98 k98Var2 = jy7Var.m1;
                    if (k98Var2 != null) {
                        k98Var2.getEditText().setText(str4);
                    } else {
                        jy7Var.D1 = str4;
                    }
                }
                jy7Var.show();
                break;
            case 14:
                ((ut6) obj4).E1((String) obj3, (String) obj2, (String) obj);
                break;
            case 16:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj4;
                notificationsCustomSettingsActivity.getClass();
                SharedPreferences.Editor edit = ((SharedPreferences) obj2).edit();
                edit.putBoolean((String) obj3, ((boolean[]) obj)[0]);
                edit.apply();
                notificationsCustomSettingsActivity.x0(true);
                notificationsCustomSettingsActivity.getNotificationsController().b0(notificationsCustomSettingsActivity.s);
                break;
            case 27:
                lic licVar = (lic) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                licVar.E0 = hashSet2;
                hashSet2.addAll(hashSet);
                licVar.h1(true, false);
                d51.b0(licVar).U(on6.J0(hashSet.size(), "TopicsDeleted"), false, new jw4(licVar, (byte) 4), new hsb(licVar, (ArrayList) obj2, (Runnable) obj, (byte) 11)).j();
                licVar.L0();
                eeVar.dismiss();
                break;
            default:
                jed jedVar = (jed) obj4;
                gk2 gk2Var = (gk2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (gk2Var.isEnabled()) {
                    boolean b4 = gk2Var.b();
                    gk2Var.setEnabled(false);
                    k21 h = eeVar.h(i, true, true);
                    h.d();
                    if (!b4) {
                        cVar.F(false, true, false, new eed(jedVar, h, cVar, b2));
                        break;
                    } else if (cVar.A() >= l.longValue()) {
                        eed eedVar = new eed(jedVar, h, cVar, b3);
                        c.S("prepare disable backup");
                        cVar.F(true, false, false, new ai2((Object) cVar, (Object) eedVar, (byte) 17));
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jedVar.getResourceProvider(), jedVar.getParentActivity());
                        String M0 = on6.M0(2131742581, null);
                        ee eeVar2 = alertDialog$Builder.a;
                        eeVar2.V = M0;
                        eeVar2.X = on6.V(null, null, 2131742385, c.r(l.longValue(), false), cVar.q(l.longValue(), true));
                        alertDialog$Builder.g(on6.M0(2131742579, null), new ffa((byte) 8));
                        alertDialog$Builder.j(on6.M0(2131742423, null), new t6c((Object) jedVar, (byte) 25));
                        alertDialog$Builder.o();
                        break;
                    }
                }
                break;
        }
    }

    @Override // mr7
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 21:
                wia wiaVar = (wia) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    wiaVar.R1 = ep7.s1(wiaVar.a).M0(Long.valueOf(j));
                    wiaVar.T0(user, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                    break;
                }
                break;
            default:
                noa noaVar = (noa) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                zc6 zc6Var = (zc6) obj;
                if (j == 0) {
                    zc6Var.run(0L);
                    break;
                } else {
                    noaVar.P(-j, uri, arrayList, zc6Var);
                    break;
                }
        }
    }

    @Override // vo3
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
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
                z30 z30Var = (z30) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj3;
                ug7 ug7Var = (ug7) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((rr7) arrayList.get(0)).a != ztc.h(z30Var.a).e() && charSequence == null && arrayList2 != null) {
                        rr7 rr7Var = (rr7) arrayList.get(0);
                        long j3 = rr7Var.a;
                        Bundle m = xv2.m("scrollToTopOnResume", true);
                        if (gl3.B(j3)) {
                            m.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (gl3.D(j3)) {
                            m.putLong("user_id", j3);
                        } else {
                            m.putLong("chat_id", -j3);
                        }
                        zw1 zw1Var = new zw1(m);
                        if (rr7Var.b != 0) {
                            lw4.a(zw1Var, rr7Var);
                        }
                        if (!z30Var.y2.u0(zw1Var, true, false)) {
                            bp3Var.finishFragment();
                            break;
                        } else {
                            zw1Var.ic(arrayList2);
                            if (rr7Var.b != 0) {
                                bp3Var.removeSelfFromStack();
                                break;
                            }
                        }
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j4 = ((rr7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j4;
                        noa.B(z30Var.a).q0(loa.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = z30Var.a;
                    if (arrayList2 != null) {
                        noa.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        noa.B(i4).q0(loa.e(tL_document, null, ug7Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, z30Var.o2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                bp3Var.finishFragment();
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    d51.b0(Q).Q(R.raw.forward, 36, (arrayList.size() == 1 && ((rr7) arrayList.get(0)).a == ztc.h(z30Var.a).e()) ? on6.M0(2131750425, null) : (arrayList.size() != 1 || ((rr7) arrayList.get(0)).a <= j) ? (arrayList.size() != 1 || ((rr7) arrayList.get(0)).a >= j) ? on6.H(',', "FwdMessageToManyChats", arrayList.size()) : on6.a0(null, null, 2131750429, gl3.s(((rr7) arrayList.get(0)).a)) : on6.a0(null, null, 2131750424, gl3.s(((rr7) arrayList.get(0)).a))).j();
                    break;
                }
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj3;
                String str = (String) obj2;
                m98 m98Var = (m98) obj;
                ty0 ty0Var = ((oy0) obj4).d;
                long j5 = ((rr7) arrayList.get(0)).a;
                Bundle m2 = xv2.m("scrollToTopOnResume", true);
                if (gl3.B(j5)) {
                    m2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (gl3.D(j5)) {
                    m2.putLong("user_id", j5);
                } else {
                    m2.putLong("chat_id", -j5);
                }
                m2.putString("start_text", "@" + muc.p(user) + " " + str);
                Activity activity = ty0Var.p0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                    if (ep7.s1(ty0Var.L).C(m2, lastFragment, null, null)) {
                        m98Var.dismiss();
                        ty0Var.h0 = true;
                        cm.r(ty0Var.y0);
                        ty0Var.H.f();
                        v18.f(ty0Var.L).n(ty0Var, v18.B1);
                        v18.e().n(ty0Var, v18.s4);
                        v18.f(ty0Var.L).n(ty0Var, v18.N3);
                        if (!ty0Var.U0) {
                            super/*android.app.Dialog*/.dismiss();
                            ty0Var.U0 = true;
                        }
                        xv5 xv5Var = new xv5(new zw1(m2));
                        xv5Var.b = true;
                        lastFragment.presentFragment(xv5Var);
                        break;
                    }
                }
                break;
            default:
                TLRPC.User user2 = (TLRPC.User) obj3;
                String str2 = (String) obj2;
                m98 m98Var2 = (m98) obj;
                d42 d42Var = ((c32) obj4).e;
                long j6 = ((rr7) arrayList.get(0)).a;
                Bundle m3 = xv2.m("scrollToTopOnResume", true);
                if (gl3.B(j6)) {
                    m3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (gl3.D(j6)) {
                    m3.putLong("user_id", j6);
                } else {
                    m3.putLong("chat_id", -j6);
                }
                m3.putString("start_text", "@" + muc.p(user2) + " " + str2);
                e eVar = d42Var.n1;
                if (ep7.s1(d42Var.Q2).C(m3, eVar, null, null)) {
                    m98Var2.dismiss();
                    d42Var.V(true);
                    xv5 xv5Var2 = new xv5(new zw1(m3));
                    xv5Var2.b = true;
                    eVar.presentFragment(xv5Var2);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // vo3
    public final boolean v(bp3 bp3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ ou(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
        this.e = obj3;
    }

    public /* synthetic */ ou(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
