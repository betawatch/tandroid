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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mu implements vd, im3, bk, OnFailureListener, eg3, ny7, ny6, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, ul7, tmc, lj0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mu(LaunchActivity launchActivity, e eVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = launchActivity;
        this.e = eVar;
        this.c = str;
        this.d = str2;
    }

    @Override // im3
    public final boolean G() {
        byte b = this.a;
        return false;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ((gw1) obj3).E8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                break;
            case 4:
            case 5:
            default:
                ((gz2) obj3).l((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                break;
            case 6:
                v82 v82Var = (v82) obj3;
                v82Var.v0.a((TLRPC.TL_messageMediaPoll) obj, v82Var.d0, v82Var.z1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                v82Var.d.W(true);
                break;
            case 7:
                TLRPC.Document document = (TLRPC.Document) obj;
                ((gz2) obj3).v(document != null ? document : (TLRPC.BotInlineResult) obj2, this.e, z, i, i2);
                break;
        }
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
                bm.f3(new q6a((e7b) obj4, list, (xg2) obj3, (TLRPC.TL_inputStorePaymentStarsGiveaway) obj2, qj0Var, (Activity) obj));
                break;
            default:
                bm.f3(new o6b((Object) list, obj4, (TLObject) obj3, (TLObject) obj2, (KeyEvent.Callback) obj, (byte) 1));
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        PeerConnection lambda$createPeerConnectionInternal$0;
        lambda$createPeerConnectionInternal$0 = PeerConnectionFactory.lambda$createPeerConnectionInternal$0((PeerConnection.Observer) this.b, (PeerConnection.RTCConfiguration) this.c, (MediaConstraints) this.d, (SSLCertificateVerifier) this.e, j);
        return lambda$createPeerConnectionInternal$0;
    }

    @Override // tmc
    public final Object f(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        ayb aybVar = (ayb) this.d;
        mtb mtbVar = (mtb) this.e;
        Float f = (Float) obj;
        LinearLayout i = qs9.i(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        i.addView(linearLayout, j3f.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, j3f.o(24, 24));
        if (num.intValue() == 7) {
            for (int i2 = 0; i2 < 2; i2++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, j3f.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(bm.q1("fonts/num.otf"));
        gzb.X(textView, eyb.d5, aybVar);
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
        i.addView(textView, j3f.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new jtb(mtbVar, i, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ny6
    public final void i(String str, ArrayList arrayList) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object[] objArr = 0;
        switch (b) {
            case 15:
                qy6 qy6Var = (qy6) obj4;
                oy6 oy6Var = (oy6) obj3;
                py6 py6Var = (py6) obj2;
                zmc zmcVar = (zmc) obj;
                HashMap hashMap = qy6Var.S1;
                if (hashMap.containsKey(oy6Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        my6 my6Var = (my6) obj5;
                        if (!TextUtils.isEmpty(my6Var.a) && !my6Var.a.startsWith("animated_")) {
                            sb.append(my6Var.a);
                        }
                    }
                    TLRPC.TL_messages_searchStickers tL_messages_searchStickers = new TLRPC.TL_messages_searchStickers();
                    boolean z = oy6Var.a;
                    String str2 = oy6Var.b;
                    tL_messages_searchStickers.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tL_messages_searchStickers.lang_code.add(str2);
                    }
                    tL_messages_searchStickers.emoticon = sb.toString();
                    tL_messages_searchStickers.q = oy6Var.c;
                    tL_messages_searchStickers.limit = 100;
                    tL_messages_searchStickers.offset = py6Var == null ? 0 : py6Var.b.intValue();
                    hashMap.put(oy6Var, Integer.valueOf(qy6Var.getConnectionsManager().sendRequestTyped(tL_messages_searchStickers, new tc(objArr == true ? 1 : 0), new wv0((Object) qy6Var, (Object) oy6Var, (Object) py6Var, (Object) zmcVar, (byte) 11))));
                    break;
                }
                break;
            case 19:
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                TLRPC.messages_AvailableEffects E0 = mj7.s1(((naa) obj4).W).E0();
                HashSet hashSet = new HashSet();
                if (E0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((my6) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = ry3.c(((my6) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < E0.effects.size(); i3++) {
                                    TLRPC.TL_availableEffect tL_availableEffect = E0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(tL_availableEffect.id)) && (tL_availableEffect.emoticon.contains(c) || c.contains(tL_availableEffect.emoticon))) {
                                        (tL_availableEffect.effect_animation_id == 0 ? arrayList2 : arrayList3).add(yd9.e(tL_availableEffect));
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
                    String str3 = ((my6) arrayList.get(i4)).a;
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

    @Override // ny7
    public final void k(py7 py7Var, int i) {
        vf5 vf5Var = (vf5) this.b;
        py7 py7Var2 = (py7) this.c;
        ge5 ge5Var = (ge5) this.d;
        he5 he5Var = (he5) this.e;
        try {
            vf5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        dk.g(vf5Var.I1, vf5Var.H1, 0L, 604800L, 2, py7Var2, ge5Var, he5Var);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((o) obj4).P((String) obj3, (String) obj2, (su) obj);
                break;
            case 4:
                ((gw1) obj4).i9((TLRPC.User) obj3, (AtomicBoolean) obj2, (TLRPC.TL_attachMenuBot) obj);
                break;
            case 13:
                String str = (String) obj2;
                String str2 = LaunchActivity.D1;
                fs7 fs7Var = new fs7((e) obj, (LaunchActivity) obj4);
                fs7Var.C0((String) obj3, false);
                if (str != null) {
                    String[] split = str.split(" ", 2);
                    String str3 = split[0];
                    String str4 = split.length > 1 ? split[1] : null;
                    x28 x28Var = fs7Var.i1;
                    if (x28Var != null) {
                        x28Var.getEditText().setText(str3);
                    } else {
                        fs7Var.z1 = str3;
                    }
                    x28 x28Var2 = fs7Var.j1;
                    if (x28Var2 != null) {
                        x28Var2.getEditText().setText(str4);
                    } else {
                        fs7Var.A1 = str4;
                    }
                }
                fs7Var.show();
                break;
            case 14:
                ((lo6) obj4).x1((String) obj3, (String) obj2, (String) obj);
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
                bac bacVar = (bac) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                bacVar.B0 = hashSet2;
                hashSet2.addAll(hashSet);
                bacVar.a1(true, false);
                m41.b0(bacVar).U(ii6.J0(hashSet.size(), "TopicsDeleted"), false, new ns4(bacVar, (byte) 4), new hub(bacVar, (ArrayList) obj2, (Runnable) obj, (byte) 8)).j();
                bacVar.E0();
                deVar.dismiss();
                break;
            default:
                z3d z3dVar = (z3d) obj4;
                dj2 dj2Var = (dj2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (dj2Var.isEnabled()) {
                    boolean b4 = dj2Var.b();
                    dj2Var.setEnabled(false);
                    u11 h = deVar.h(i, true, true);
                    h.d();
                    if (!b4) {
                        cVar.F(false, true, false, new v3d(z3dVar, h, cVar, b2));
                        break;
                    } else if (cVar.A() >= l.longValue()) {
                        v3d v3dVar = new v3d(z3dVar, h, cVar, b3);
                        c.S("prepare disable backup");
                        cVar.F(true, false, false, new xg2((Object) cVar, (Object) v3dVar, (byte) 17));
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z3dVar.getResourceProvider(), z3dVar.getParentActivity());
                        String M0 = ii6.M0(2131742618, null);
                        de deVar2 = alertDialog$Builder.a;
                        deVar2.S = M0;
                        deVar2.U = ii6.V(null, null, 2131742423, c.r(l.longValue(), false), cVar.q(l.longValue(), true));
                        alertDialog$Builder.g(ii6.M0(2131742616, null), new kja((byte) 3));
                        alertDialog$Builder.j(ii6.M0(2131742461, null), new f3c(z3dVar, (byte) 19));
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
                final k43 k43Var = (k43) obj3;
                final Executor executor = (Executor) obj2;
                final a53 a53Var = (a53) obj;
                exc.getClass();
                rv4 rv4Var = new rv4(k43Var, exc, executor, a53Var) { // from class: h43
                    public final /* synthetic */ Exception a;
                    public final /* synthetic */ Executor b;
                    public final /* synthetic */ a53 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = a53Var;
                    }

                    @Override // rv4
                    public final Object invoke() {
                        Object n33Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof bp) {
                            int statusCode = ((bp) exc2).getStatusCode();
                            if (statusCode == 16) {
                                n33Var = new m33(exc2.getMessage());
                            } else if (statusCode == 17) {
                                n33Var = new n33("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                n33Var = new r33(exc2.getMessage());
                            } else if (k53.b.contains(Integer.valueOf(statusCode))) {
                                n33Var = new q33(exc2.getMessage());
                            } else {
                                n33Var = new n33("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof mkc) {
                            n33Var = new n33("API is unsupported", (byte) 3);
                        } else {
                            n33Var = new n33("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new ty2(this.c, n33Var, (byte) 11));
                        return ojc.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!y53.a((CancellationSignal) obj4)) {
                    rv4Var.invoke();
                    break;
                }
                break;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (a53) obj, exc);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    @Override // eg3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ji9 q(int i, bcc bccVar, int[] iArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Point point;
        int i8;
        int i9;
        bcc bccVar2 = bccVar;
        cg3 cg3Var = (cg3) this.b;
        String str = (String) this.c;
        int[] iArr2 = (int[]) this.d;
        Point point2 = (Point) this.e;
        int i10 = iArr2[i];
        if (point2 != null) {
            i2 = point2.x;
            i3 = point2.y;
        } else {
            i2 = cg3Var.i;
            i3 = cg3Var.j;
        }
        boolean z = cg3Var.l;
        if (i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
            i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        } else {
            int i11 = Integer.MAX_VALUE;
            for (int i12 = 0; i12 < bccVar2.a; i12++) {
                is4 is4Var = bccVar2.d[i12];
                int i13 = is4Var.A;
                int i14 = is4Var.B;
                if (i13 > 0 && i14 > 0) {
                    if (z) {
                        if ((i13 > i14) != (i2 > i3)) {
                            i7 = i3;
                            i6 = i2;
                            int i15 = i13 * i6;
                            int i16 = i14 * i7;
                            point = i15 < i16 ? new Point(i7, pmc.g(i16, i13)) : new Point(pmc.g(i15, i14), i6);
                            i8 = is4Var.A;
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
                    i8 = is4Var.A;
                    i9 = i8 * i14;
                    if (i8 >= ((int) (point.x * 0.98f))) {
                        i11 = i9;
                    }
                }
            }
            i4 = i11;
        }
        wu5 p = zu5.p();
        int i17 = 0;
        while (i17 < bccVar2.a) {
            is4 is4Var2 = bccVar2.d[i17];
            int i18 = is4Var2.A;
            int i19 = (i18 == -1 || (i5 = is4Var2.B) == -1) ? -1 : i18 * i5;
            p.c(new gg3(i, bccVar2, i17, cg3Var, iArr[i17], str, i10, i4 == Integer.MAX_VALUE || (i19 != -1 && i19 <= i4)));
            i17++;
            bccVar2 = bccVar;
        }
        return p.f();
    }

    @Override // im3
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, bac bacVar) {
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
                bb7 bb7Var = (bb7) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((zl7) arrayList.get(0)).a != glc.h(p30Var.a).e() && charSequence == null && arrayList2 != null) {
                        zl7 zl7Var = (zl7) arrayList.get(0);
                        long j3 = zl7Var.a;
                        Bundle j4 = zu2.j("scrollToTopOnResume", true);
                        if (si3.B(j3)) {
                            j4.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (si3.D(j3)) {
                            j4.putLong("user_id", j3);
                        } else {
                            j4.putLong("chat_id", -j3);
                        }
                        gw1 gw1Var = new gw1(j4);
                        if (zl7Var.b != 0) {
                            ps4.a(gw1Var, zl7Var);
                        }
                        if (!p30Var.v2.u0(gw1Var, true, false)) {
                            om3Var.finishFragment();
                            break;
                        } else {
                            gw1Var.bc(arrayList2);
                            if (zl7Var.b != 0) {
                                om3Var.removeSelfFromStack();
                                break;
                            }
                        }
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j5 = ((zl7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j5;
                        rga.B(p30Var.a).q0(pga.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j5;
                    }
                    int i4 = p30Var.a;
                    if (arrayList2 != null) {
                        rga.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        rga.B(i4).q0(pga.e(tL_document, null, bb7Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, p30Var.l2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                om3Var.finishFragment();
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    m41.b0(Q).Q(R.raw.forward, 36, (arrayList.size() == 1 && ((zl7) arrayList.get(0)).a == glc.h(p30Var.a).e()) ? ii6.M0(2131750449, null) : (arrayList.size() != 1 || ((zl7) arrayList.get(0)).a <= j) ? (arrayList.size() != 1 || ((zl7) arrayList.get(0)).a >= j) ? ii6.H(',', "FwdMessageToManyChats", arrayList.size()) : ii6.a0(null, null, 2131750453, si3.s(((zl7) arrayList.get(0)).a)) : ii6.a0(null, null, 2131750448, si3.s(((zl7) arrayList.get(0)).a))).j();
                    break;
                }
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj3;
                String str = (String) obj2;
                z28 z28Var = (z28) obj;
                fy0 fy0Var = ((ay0) obj4).d;
                long j6 = ((zl7) arrayList.get(0)).a;
                Bundle j7 = zu2.j("scrollToTopOnResume", true);
                if (si3.B(j6)) {
                    j7.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (si3.D(j6)) {
                    j7.putLong("user_id", j6);
                } else {
                    j7.putLong("chat_id", -j6);
                }
                j7.putString("start_text", "@" + tlc.p(user) + " " + str);
                Activity activity = fy0Var.m0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                    if (mj7.s1(fy0Var.I).C(j7, lastFragment, null, null)) {
                        z28Var.dismiss();
                        fy0Var.e0 = true;
                        bm.r(fy0Var.v0);
                        fy0Var.E.f();
                        sv7.f(fy0Var.I).n(fy0Var, sv7.B1);
                        sv7.e().n(fy0Var, sv7.s4);
                        sv7.f(fy0Var.I).n(fy0Var, sv7.N3);
                        if (!fy0Var.R0) {
                            super/*android.app.Dialog*/.dismiss();
                            fy0Var.R0 = true;
                        }
                        dr5 dr5Var = new dr5(new gw1(j7));
                        dr5Var.b = true;
                        lastFragment.presentFragment(dr5Var);
                        break;
                    }
                }
                break;
            default:
                TLRPC.User user2 = (TLRPC.User) obj3;
                String str2 = (String) obj2;
                z28 z28Var2 = (z28) obj;
                b32 b32Var = ((a22) obj4).e;
                long j8 = ((zl7) arrayList.get(0)).a;
                Bundle j9 = zu2.j("scrollToTopOnResume", true);
                if (si3.B(j8)) {
                    j9.putInt("enc_id", (int) (j8 & 4294967295L));
                } else if (si3.D(j8)) {
                    j9.putLong("user_id", j8);
                } else {
                    j9.putLong("chat_id", -j8);
                }
                j9.putString("start_text", "@" + tlc.p(user2) + " " + str2);
                e eVar = b32Var.k1;
                if (mj7.s1(b32Var.N2).C(j9, eVar, null, null)) {
                    z28Var2.dismiss();
                    b32Var.W(true);
                    dr5 dr5Var2 = new dr5(new gw1(j9));
                    dr5Var2.b = true;
                    eVar.presentFragment(dr5Var2);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // ul7
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 21:
                bba bbaVar = (bba) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    bbaVar.O1 = mj7.s1(bbaVar.a).M0(Long.valueOf(j));
                    bbaVar.T0(user, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                    break;
                }
                break;
            default:
                rga rgaVar = (rga) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                r76 r76Var = (r76) obj;
                if (j == 0) {
                    r76Var.run(0L);
                    break;
                } else {
                    rgaVar.P(-j, uri, arrayList, r76Var);
                    break;
                }
        }
    }

    @Override // im3
    public final boolean v(om3 om3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ mu(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
        this.e = obj3;
    }

    public /* synthetic */ mu(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
