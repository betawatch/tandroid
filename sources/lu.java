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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lu implements ud, ul3, ak, OnFailureListener, rf3, mx7, ox6, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, tk7, rkc, lj0 {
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

    @Override // ul3
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override // lj0
    public final void b(qj0 qj0Var, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 24:
                am.f3(new i5a((o5b) obj4, list, (og2) obj3, (TLRPC.TL_inputStorePaymentStarsGiveaway) obj2, qj0Var, (Activity) obj));
                break;
            default:
                am.f3(new y4b((Object) list, obj4, (TLObject) obj3, (TLObject) obj2, (KeyEvent.Callback) obj, (byte) 1));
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
    @Override // rf3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dh9 f(int i, z9c z9cVar, int[] iArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Point point;
        int i8;
        int i9;
        z9c z9cVar2 = z9cVar;
        pf3 pf3Var = (pf3) this.b;
        String str = (String) this.c;
        int[] iArr2 = (int[]) this.d;
        Point point2 = (Point) this.e;
        int i10 = iArr2[i];
        if (point2 != null) {
            i2 = point2.x;
            i3 = point2.y;
        } else {
            i2 = pf3Var.i;
            i3 = pf3Var.j;
        }
        boolean z = pf3Var.l;
        if (i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
            i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        } else {
            int i11 = Integer.MAX_VALUE;
            for (int i12 = 0; i12 < z9cVar2.a; i12++) {
                sr4 sr4Var = z9cVar2.d[i12];
                int i13 = sr4Var.A;
                int i14 = sr4Var.B;
                if (i13 > 0 && i14 > 0) {
                    if (z) {
                        if ((i13 > i14) != (i2 > i3)) {
                            i7 = i3;
                            i6 = i2;
                            int i15 = i13 * i6;
                            int i16 = i14 * i7;
                            point = i15 < i16 ? new Point(i7, nkc.g(i16, i13)) : new Point(nkc.g(i15, i14), i6);
                            i8 = sr4Var.A;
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
                    i8 = sr4Var.A;
                    i9 = i8 * i14;
                    if (i8 >= ((int) (point.x * 0.98f))) {
                        i11 = i9;
                    }
                }
            }
            i4 = i11;
        }
        yt5 p = bu5.p();
        int i17 = 0;
        while (i17 < z9cVar2.a) {
            sr4 sr4Var2 = z9cVar2.d[i17];
            int i18 = sr4Var2.A;
            int i19 = (i18 == -1 || (i5 = sr4Var2.B) == -1) ? -1 : i18 * i5;
            p.c(new tf3(i, z9cVar2, i17, pf3Var, iArr[i17], str, i10, i4 == Integer.MAX_VALUE || (i19 != -1 && i19 <= i4)));
            i17++;
            z9cVar2 = z9cVar;
        }
        return p.f();
    }

    @Override // rkc
    public final Object g(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        ewb ewbVar = (ewb) this.d;
        qrb qrbVar = (qrb) this.e;
        Float f = (Float) obj;
        LinearLayout j = gp9.j(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        j.addView(linearLayout, b1f.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, b1f.o(24, 24));
        if (num.intValue() == 7) {
            for (int i = 0; i < 2; i++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, b1f.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(am.q1("fonts/num.otf"));
        hxb.X(textView, jwb.j5, ewbVar);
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
        j.addView(textView, b1f.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new nrb(qrbVar, j, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ox6
    public final void h(String str, ArrayList arrayList) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object[] objArr = 0;
        switch (b) {
            case 15:
                rx6 rx6Var = (rx6) obj4;
                px6 px6Var = (px6) obj3;
                qx6 qx6Var = (qx6) obj2;
                xkc xkcVar = (xkc) obj;
                HashMap hashMap = rx6Var.S1;
                if (hashMap.containsKey(px6Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        nx6 nx6Var = (nx6) obj5;
                        if (!TextUtils.isEmpty(nx6Var.a) && !nx6Var.a.startsWith("animated_")) {
                            sb.append(nx6Var.a);
                        }
                    }
                    TLRPC.TL_messages_searchStickers tL_messages_searchStickers = new TLRPC.TL_messages_searchStickers();
                    boolean z = px6Var.a;
                    String str2 = px6Var.b;
                    tL_messages_searchStickers.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tL_messages_searchStickers.lang_code.add(str2);
                    }
                    tL_messages_searchStickers.emoticon = sb.toString();
                    tL_messages_searchStickers.q = px6Var.c;
                    tL_messages_searchStickers.limit = 100;
                    tL_messages_searchStickers.offset = qx6Var == null ? 0 : qx6Var.b.intValue();
                    hashMap.put(px6Var, Integer.valueOf(rx6Var.getConnectionsManager().sendRequestTyped(tL_messages_searchStickers, new sc(objArr == true ? 1 : 0), new wv0((Object) rx6Var, (Object) px6Var, (Object) qx6Var, (Object) xkcVar, (byte) 11))));
                    break;
                }
                break;
            case 19:
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                TLRPC.messages_AvailableEffects E0 = li7.s1(((e9a) obj4).W).E0();
                HashSet hashSet = new HashSet();
                if (E0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((nx6) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = ay3.c(((nx6) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < E0.effects.size(); i3++) {
                                    TLRPC.TL_availableEffect tL_availableEffect = E0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(tL_availableEffect.id)) && (tL_availableEffect.emoticon.contains(c) || c.contains(tL_availableEffect.emoticon))) {
                                        (tL_availableEffect.effect_animation_id == 0 ? arrayList2 : arrayList3).add(sc9.e(tL_availableEffect));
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
                    String str3 = ((nx6) arrayList.get(i4)).a;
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

    @Override // mx7
    public final void i(ox7 ox7Var, int i) {
        xe5 xe5Var = (xe5) this.b;
        ox7 ox7Var2 = (ox7) this.c;
        id5 id5Var = (id5) this.d;
        jd5 jd5Var = (jd5) this.e;
        try {
            xe5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ck.g(xe5Var.I1, xe5Var.H1, 0L, 604800L, 2, ox7Var2, id5Var, jd5Var);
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
                final x33 x33Var = (x33) obj3;
                final Executor executor = (Executor) obj2;
                final n43 n43Var = (n43) obj;
                exc.getClass();
                bv4 bv4Var = new bv4(x33Var, exc, executor, n43Var) { // from class: u33
                    public final /* synthetic */ Exception a;
                    public final /* synthetic */ Executor b;
                    public final /* synthetic */ n43 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = n43Var;
                    }

                    @Override // bv4
                    public final Object invoke() {
                        Object a33Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof ap) {
                            int statusCode = ((ap) exc2).getStatusCode();
                            if (statusCode == 16) {
                                a33Var = new z23(exc2.getMessage());
                            } else if (statusCode == 17) {
                                a33Var = new a33("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                a33Var = new e33(exc2.getMessage());
                            } else if (w43.b.contains(Integer.valueOf(statusCode))) {
                                a33Var = new d33(exc2.getMessage());
                            } else {
                                a33Var = new a33("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof kic) {
                            a33Var = new a33("API is unsupported", (byte) 3);
                        } else {
                            a33Var = new a33("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new gx2(this.c, a33Var, (byte) 13));
                        return mhc.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!k53.a((CancellationSignal) obj4)) {
                    bv4Var.invoke();
                    break;
                }
                break;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (n43) obj, exc);
                break;
        }
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((o) obj4).P((String) obj3, (String) obj2, (ru) obj);
                break;
            case 4:
                ((hw1) obj4).m9((TLRPC.User) obj3, (AtomicBoolean) obj2, (TLRPC.TL_attachMenuBot) obj);
                break;
            case 13:
                String str = (String) obj2;
                String str2 = LaunchActivity.D1;
                fr7 fr7Var = new fr7((e) obj, (LaunchActivity) obj4);
                fr7Var.C0((String) obj3, false);
                if (str != null) {
                    String[] split = str.split(" ", 2);
                    String str3 = split[0];
                    String str4 = split.length > 1 ? split[1] : null;
                    q18 q18Var = fr7Var.i1;
                    if (q18Var != null) {
                        q18Var.getEditText().setText(str3);
                    } else {
                        fr7Var.z1 = str3;
                    }
                    q18 q18Var2 = fr7Var.j1;
                    if (q18Var2 != null) {
                        q18Var2.getEditText().setText(str4);
                    } else {
                        fr7Var.A1 = str4;
                    }
                }
                fr7Var.show();
                break;
            case 14:
                ((nn6) obj4).x1((String) obj3, (String) obj2, (String) obj);
                break;
            case 16:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj4;
                notificationsCustomSettingsActivity.getClass();
                SharedPreferences.Editor edit = ((SharedPreferences) obj2).edit();
                edit.putBoolean((String) obj3, ((boolean[]) obj)[0]);
                edit.apply();
                notificationsCustomSettingsActivity.r0(true);
                notificationsCustomSettingsActivity.getNotificationsController().b0(notificationsCustomSettingsActivity.s);
                break;
            case 26:
                z7c z7cVar = (z7c) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                z7cVar.B0 = hashSet2;
                hashSet2.addAll(hashSet);
                z7cVar.a1(true, false);
                m41.b0(z7cVar).U(jh6.J0(hashSet.size(), "TopicsDeleted"), false, new xr4(z7cVar, (byte) 4), new ezb(z7cVar, (ArrayList) obj2, (Runnable) obj, (byte) 6)).j();
                z7cVar.E0();
                ceVar.dismiss();
                break;
            default:
                t1d t1dVar = (t1d) obj4;
                ri2 ri2Var = (ri2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (ri2Var.isEnabled()) {
                    boolean b4 = ri2Var.b();
                    ri2Var.setEnabled(false);
                    u11 h = ceVar.h(i, true, true);
                    h.d();
                    if (!b4) {
                        cVar.F(false, true, false, new p1d(t1dVar, h, cVar, b2));
                        break;
                    } else if (cVar.A() >= l.longValue()) {
                        p1d p1dVar = new p1d(t1dVar, h, cVar, b3);
                        c.S("prepare disable backup");
                        cVar.F(true, false, false, new og2((Object) cVar, (Object) p1dVar, (byte) 18));
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, t1dVar.getResourceProvider(), t1dVar.getParentActivity());
                        String M0 = jh6.M0(2131742635, null);
                        ce ceVar2 = alertDialog$Builder.a;
                        ceVar2.S = M0;
                        ceVar2.U = jh6.V(null, null, 2131742443, c.r(l.longValue(), false), cVar.q(l.longValue(), true));
                        alertDialog$Builder.g(jh6.M0(2131742633, null), new sma(b3));
                        alertDialog$Builder.j(jh6.M0(2131742481, null), new cyb(t1dVar, (byte) 20));
                        alertDialog$Builder.o();
                        break;
                    }
                }
                break;
        }
    }

    @Override // tk7
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 21:
                s9a s9aVar = (s9a) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    s9aVar.O1 = li7.s1(s9aVar.a).M0(Long.valueOf(j));
                    s9aVar.T0(user, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                    break;
                }
                break;
            default:
                ifa ifaVar = (ifa) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                s66 s66Var = (s66) obj;
                if (j == 0) {
                    s66Var.run(0L);
                    break;
                } else {
                    ifaVar.P(-j, uri, arrayList, s66Var);
                    break;
                }
        }
    }

    @Override // ak
    public final void s(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ((hw1) obj3).I8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                break;
            case 4:
            case 5:
            default:
                ((ty2) obj3).k((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                break;
            case 6:
                v82 v82Var = (v82) obj3;
                v82Var.v0.c((TLRPC.TL_messageMediaPoll) obj, v82Var.d0, v82Var.z1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                v82Var.d.W(true);
                break;
            case 7:
                TLRPC.Document document = (TLRPC.Document) obj;
                ((ty2) obj3).u(document != null ? document : (TLRPC.BotInlineResult) obj2, this.e, z, i, i2);
                break;
        }
    }

    @Override // ul3
    public final boolean t(am3 am3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z7c z7cVar) {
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
                p30 p30Var = (p30) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj3;
                ca7 ca7Var = (ca7) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((yk7) arrayList.get(0)).a != djc.h(p30Var.a).e() && charSequence == null && arrayList2 != null) {
                        yk7 yk7Var = (yk7) arrayList.get(0);
                        long j3 = yk7Var.a;
                        Bundle k = ku2.k("scrollToTopOnResume", true);
                        if (fi3.B(j3)) {
                            k.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (fi3.D(j3)) {
                            k.putLong("user_id", j3);
                        } else {
                            k.putLong("chat_id", -j3);
                        }
                        hw1 hw1Var = new hw1(k);
                        if (yk7Var.b != 0) {
                            zr4.a(hw1Var, yk7Var);
                        }
                        if (!p30Var.v2.u0(hw1Var, true, false)) {
                            am3Var.finishFragment();
                            break;
                        } else {
                            hw1Var.ec(arrayList2);
                            if (yk7Var.b != 0) {
                                am3Var.removeSelfFromStack();
                                break;
                            }
                        }
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j4 = ((yk7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j4;
                        ifa.B(p30Var.a).q0(gfa.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = p30Var.a;
                    if (arrayList2 != null) {
                        ifa.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        ifa.B(i4).q0(gfa.e(tL_document, null, ca7Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, p30Var.l2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                am3Var.finishFragment();
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    m41.b0(Q).Q(R.raw.forward, 36, (arrayList.size() == 1 && ((yk7) arrayList.get(0)).a == djc.h(p30Var.a).e()) ? jh6.M0(2131750453, null) : (arrayList.size() != 1 || ((yk7) arrayList.get(0)).a <= j) ? (arrayList.size() != 1 || ((yk7) arrayList.get(0)).a >= j) ? jh6.H(',', "FwdMessageToManyChats", arrayList.size()) : jh6.a0(null, null, 2131750457, fi3.s(((yk7) arrayList.get(0)).a)) : jh6.a0(null, null, 2131750452, fi3.s(((yk7) arrayList.get(0)).a))).j();
                    break;
                }
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj3;
                String str = (String) obj2;
                s18 s18Var = (s18) obj;
                fy0 fy0Var = ((ay0) obj4).d;
                long j5 = ((yk7) arrayList.get(0)).a;
                Bundle k2 = ku2.k("scrollToTopOnResume", true);
                if (fi3.B(j5)) {
                    k2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (fi3.D(j5)) {
                    k2.putLong("user_id", j5);
                } else {
                    k2.putLong("chat_id", -j5);
                }
                k2.putString("start_text", "@" + rjc.p(user) + " " + str);
                Activity activity = fy0Var.m0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                    if (li7.s1(fy0Var.I).C(k2, lastFragment, null, null)) {
                        s18Var.dismiss();
                        fy0Var.e0 = true;
                        am.r(fy0Var.v0);
                        fy0Var.E.f();
                        ru7.f(fy0Var.I).n(fy0Var, ru7.B1);
                        ru7.e().n(fy0Var, ru7.s4);
                        ru7.f(fy0Var.I).n(fy0Var, ru7.N3);
                        if (!fy0Var.R0) {
                            super/*android.app.Dialog*/.dismiss();
                            fy0Var.R0 = true;
                        }
                        fq5 fq5Var = new fq5(new hw1(k2));
                        fq5Var.b = true;
                        lastFragment.presentFragment(fq5Var);
                        break;
                    }
                }
                break;
            default:
                TLRPC.User user2 = (TLRPC.User) obj3;
                String str2 = (String) obj2;
                s18 s18Var2 = (s18) obj;
                b32 b32Var = ((a22) obj4).e;
                long j6 = ((yk7) arrayList.get(0)).a;
                Bundle k3 = ku2.k("scrollToTopOnResume", true);
                if (fi3.B(j6)) {
                    k3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (fi3.D(j6)) {
                    k3.putLong("user_id", j6);
                } else {
                    k3.putLong("chat_id", -j6);
                }
                k3.putString("start_text", "@" + rjc.p(user2) + " " + str2);
                e eVar = b32Var.k1;
                if (li7.s1(b32Var.N2).C(k3, eVar, null, null)) {
                    s18Var2.dismiss();
                    b32Var.W(true);
                    fq5 fq5Var2 = new fq5(new hw1(k3));
                    fq5Var2.b = true;
                    eVar.presentFragment(fq5Var2);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // ul3
    public final boolean u(am3 am3Var) {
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
