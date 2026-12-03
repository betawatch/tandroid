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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class au implements md, ll3, oj, OnFailureListener, if3, cv7, dw6, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, ij7, jic, zi0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ au(LaunchActivity launchActivity, e eVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = launchActivity;
        this.e = eVar;
        this.c = str;
        this.d = str2;
    }

    @Override // ll3
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dw6
    public final void b(String str, ArrayList arrayList) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object[] objArr = 0;
        switch (b) {
            case 15:
                gw6 gw6Var = (gw6) obj4;
                ew6 ew6Var = (ew6) obj3;
                fw6 fw6Var = (fw6) obj2;
                pic picVar = (pic) obj;
                HashMap hashMap = gw6Var.S1;
                if (hashMap.containsKey(ew6Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        cw6 cw6Var = (cw6) obj5;
                        if (!TextUtils.isEmpty(cw6Var.a) && !cw6Var.a.startsWith("animated_")) {
                            sb.append(cw6Var.a);
                        }
                    }
                    TLRPC.TL_messages_searchStickers tL_messages_searchStickers = new TLRPC.TL_messages_searchStickers();
                    boolean z = ew6Var.a;
                    String str2 = ew6Var.b;
                    tL_messages_searchStickers.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tL_messages_searchStickers.lang_code.add(str2);
                    }
                    tL_messages_searchStickers.emoticon = sb.toString();
                    tL_messages_searchStickers.q = ew6Var.c;
                    tL_messages_searchStickers.limit = 100;
                    tL_messages_searchStickers.offset = fw6Var == null ? 0 : fw6Var.b.intValue();
                    hashMap.put(ew6Var, Integer.valueOf(gw6Var.getConnectionsManager().sendRequestTyped(tL_messages_searchStickers, new pc(objArr == true ? 1 : 0), new lv0((Object) gw6Var, (Object) ew6Var, (Object) fw6Var, (Object) picVar, (byte) 11))));
                    break;
                }
                break;
            case 19:
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                TLRPC.messages_AvailableEffects E0 = yg7.s1(((x6a) obj4).W).E0();
                HashSet hashSet = new HashSet();
                if (E0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((cw6) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = sx3.c(((cw6) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < E0.effects.size(); i3++) {
                                    TLRPC.TL_availableEffect tL_availableEffect = E0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(tL_availableEffect.id)) && (tL_availableEffect.emoticon.contains(c) || c.contains(tL_availableEffect.emoticon))) {
                                        (tL_availableEffect.effect_animation_id == 0 ? arrayList2 : arrayList3).add(ea9.e(tL_availableEffect));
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
                    String str3 = ((cw6) arrayList.get(i4)).a;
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

    @Override // cv7
    public final void e(ev7 ev7Var, int i) {
        dd5 dd5Var = (dd5) this.b;
        ev7 ev7Var2 = (ev7) this.c;
        nb5 nb5Var = (nb5) this.d;
        ob5 ob5Var = (ob5) this.e;
        try {
            dd5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        qj.g(dd5Var.I1, dd5Var.H1, 0L, 604800L, 2, ev7Var2, nb5Var, ob5Var);
    }

    @Override // zi0
    public final void f(ej0 ej0Var, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 24:
                ol.d3(new c7a(obj4, (Object) list, obj3, obj2, (Object) ej0Var, obj, (byte) 6));
                break;
            default:
                ol.d3(new l2b(list, (iic) obj4, (TLRPC.TL_inputStorePaymentStarsTopup) obj3, (TL_stars.TL_starsTopupOption) obj2, (Activity) obj, (byte) 0));
                break;
        }
    }

    @Override // jic
    public final Object g(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        rtb rtbVar = (rtb) this.d;
        dpb dpbVar = (dpb) this.e;
        Float f = (Float) obj;
        LinearLayout j = cn9.j(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        j.addView(linearLayout, sye.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, sye.o(24, 24));
        if (num.intValue() == 7) {
            for (int i = 0; i < 2; i++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, sye.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(ol.o1("fonts/num.otf"));
        uub.X(textView, wtb.j5, rtbVar);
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
        j.addView(textView, sye.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new apb(dpbVar, j, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    @Override // if3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final se9 l(int i, q7c q7cVar, int[] iArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Point point;
        int i8;
        int i9;
        q7c q7cVar2 = q7cVar;
        gf3 gf3Var = (gf3) this.b;
        String str = (String) this.c;
        int[] iArr2 = (int[]) this.d;
        Point point2 = (Point) this.e;
        int i10 = iArr2[i];
        if (point2 != null) {
            i2 = point2.x;
            i3 = point2.y;
        } else {
            i2 = gf3Var.i;
            i3 = gf3Var.j;
        }
        boolean z = gf3Var.l;
        if (i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
            i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        } else {
            int i11 = Integer.MAX_VALUE;
            for (int i12 = 0; i12 < q7cVar2.a; i12++) {
                cr4 cr4Var = q7cVar2.d[i12];
                int i13 = cr4Var.A;
                int i14 = cr4Var.B;
                if (i13 > 0 && i14 > 0) {
                    if (z) {
                        if ((i13 > i14) != (i2 > i3)) {
                            i7 = i3;
                            i6 = i2;
                            int i15 = i13 * i6;
                            int i16 = i14 * i7;
                            point = i15 < i16 ? new Point(i7, gic.g(i16, i13)) : new Point(gic.g(i15, i14), i6);
                            i8 = cr4Var.A;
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
                    i8 = cr4Var.A;
                    i9 = i8 * i14;
                    if (i8 >= ((int) (point.x * 0.98f))) {
                        i11 = i9;
                    }
                }
            }
            i4 = i11;
        }
        fs5 p = is5.p();
        int i17 = 0;
        while (i17 < q7cVar2.a) {
            cr4 cr4Var2 = q7cVar2.d[i17];
            int i18 = cr4Var2.A;
            int i19 = (i18 == -1 || (i5 = cr4Var2.B) == -1) ? -1 : i18 * i5;
            p.c(new kf3(i, q7cVar2, i17, gf3Var, iArr[i17], str, i10, i4 == Integer.MAX_VALUE || (i19 != -1 && i19 <= i4)));
            i17++;
            q7cVar2 = q7cVar;
        }
        return p.f();
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((o) obj4).P((String) obj3, (String) obj2, (hu) obj);
                break;
            case 4:
                ((bw1) obj4).l9((TLRPC.User) obj3, (AtomicBoolean) obj2, (TLRPC.TL_attachMenuBot) obj);
                break;
            case 13:
                String str = (String) obj2;
                String str2 = LaunchActivity.C1;
                tp7 tp7Var = new tp7((e) obj, (LaunchActivity) obj4);
                tp7Var.C0((String) obj3, false);
                if (str != null) {
                    String[] split = str.split(" ", 2);
                    String str3 = split[0];
                    String str4 = split.length > 1 ? split[1] : null;
                    gz7 gz7Var = tp7Var.i1;
                    if (gz7Var != null) {
                        gz7Var.getEditText().setText(str3);
                    } else {
                        tp7Var.z1 = str3;
                    }
                    gz7 gz7Var2 = tp7Var.j1;
                    if (gz7Var2 != null) {
                        gz7Var2.getEditText().setText(str4);
                    } else {
                        tp7Var.A1 = str4;
                    }
                }
                tp7Var.show();
                break;
            case 14:
                ((rl6) obj4).w1((String) obj3, (String) obj2, (String) obj);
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
                q5c q5cVar = (q5c) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                q5cVar.B0 = hashSet2;
                hashSet2.addAll(hashSet);
                q5cVar.Z0(true, false);
                b41.b0(q5cVar).U(of6.J0(hashSet.size(), "TopicsDeleted"), false, new hr4(q5cVar, (byte) 4), new tyb((Object) q5cVar, obj2, obj, (byte) 3)).j();
                q5cVar.D0();
                pdVar.dismiss();
                break;
            default:
                mzc mzcVar = (mzc) obj4;
                ii2 ii2Var = (ii2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (ii2Var.isEnabled()) {
                    boolean b4 = ii2Var.b();
                    ii2Var.setEnabled(false);
                    j11 g = pdVar.g(i, true, true);
                    g.d();
                    if (!b4) {
                        cVar.F(false, true, false, new izc(mzcVar, g, cVar, b2));
                        break;
                    } else {
                        byte b5 = 18;
                        if (cVar.A() >= l.longValue()) {
                            izc izcVar = new izc(mzcVar, g, cVar, b3);
                            c.S("prepare disable backup");
                            cVar.F(true, false, false, new gg2(cVar, izcVar, b5));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mzcVar.getResourceProvider(), mzcVar.getParentActivity());
                            String M0 = of6.M0(2131742702, null);
                            pd pdVar2 = alertDialog$Builder.a;
                            pdVar2.S = M0;
                            pdVar2.U = of6.V(null, null, 2131742510, c.r(l.longValue(), false), cVar.q(l.longValue(), true));
                            alertDialog$Builder.g(of6.M0(2131742700, null), new cx9((byte) 26));
                            alertDialog$Builder.j(of6.M0(2131742548, null), new dzb(mzcVar, b5));
                            alertDialog$Builder.o();
                            break;
                        }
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
                final o33 o33Var = (o33) obj3;
                final Executor executor = (Executor) obj2;
                final e43 e43Var = (e43) obj;
                exc.getClass();
                ju4 ju4Var = new ju4(o33Var, exc, executor, e43Var) { // from class: l33
                    public final /* synthetic */ Exception a;
                    public final /* synthetic */ Executor b;
                    public final /* synthetic */ e43 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = e43Var;
                    }

                    @Override // ju4
                    public final Object invoke() {
                        Object r23Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof no) {
                            int statusCode = ((no) exc2).getStatusCode();
                            if (statusCode == 16) {
                                r23Var = new q23(exc2.getMessage());
                            } else if (statusCode == 17) {
                                r23Var = new r23("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                r23Var = new v23(exc2.getMessage());
                            } else if (o43.b.contains(Integer.valueOf(statusCode))) {
                                r23Var = new u23(exc2.getMessage());
                            } else {
                                r23Var = new r23("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof dgc) {
                            r23Var = new r23("API is unsupported", (byte) 3);
                        } else {
                            r23Var = new r23("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new yw2(this.c, r23Var, (byte) 12));
                        return ffc.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!c53.a((CancellationSignal) obj4)) {
                    ju4Var.invoke();
                    break;
                }
                break;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (e43) obj, exc);
                break;
        }
    }

    @Override // ll3
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, q5c q5cVar) {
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
                f30 f30Var = (f30) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj3;
                s87 s87Var = (s87) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((nj7) arrayList.get(0)).a != xgc.h(f30Var.a).e() && charSequence == null && arrayList2 != null) {
                        nj7 nj7Var = (nj7) arrayList.get(0);
                        long j3 = nj7Var.a;
                        Bundle l = wt2.l("scrollToTopOnResume", true);
                        if (uh3.B(j3)) {
                            l.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (uh3.D(j3)) {
                            l.putLong("user_id", j3);
                        } else {
                            l.putLong("chat_id", -j3);
                        }
                        bw1 bw1Var = new bw1(l);
                        if (nj7Var.b != 0) {
                            jr4.a(bw1Var, nj7Var);
                        }
                        if (!f30Var.v2.u0(bw1Var, true, false)) {
                            rl3Var.finishFragment();
                            break;
                        } else {
                            bw1Var.cc(arrayList2);
                            if (nj7Var.b != 0) {
                                rl3Var.removeSelfFromStack();
                                break;
                            }
                        }
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j4 = ((nj7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j4;
                        cda.B(f30Var.a).q0(ada.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = f30Var.a;
                    if (arrayList2 != null) {
                        cda.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        cda.B(i4).q0(ada.e(tL_document, null, s87Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, f30Var.l2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                rl3Var.finishFragment();
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    b41.b0(Q).Q(R.raw.forward, 36, (arrayList.size() == 1 && ((nj7) arrayList.get(0)).a == xgc.h(f30Var.a).e()) ? of6.M0(2131750451, null) : (arrayList.size() != 1 || ((nj7) arrayList.get(0)).a <= j) ? (arrayList.size() != 1 || ((nj7) arrayList.get(0)).a >= j) ? of6.H(',', "FwdMessageToManyChats", arrayList.size()) : of6.a0(null, null, 2131750455, uh3.s(((nj7) arrayList.get(0)).a)) : of6.a0(null, null, 2131750450, uh3.s(((nj7) arrayList.get(0)).a))).j();
                    break;
                }
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj3;
                String str = (String) obj2;
                iz7 iz7Var = (iz7) obj;
                ux0 ux0Var = ((px0) obj4).d;
                long j5 = ((nj7) arrayList.get(0)).a;
                Bundle l2 = wt2.l("scrollToTopOnResume", true);
                if (uh3.B(j5)) {
                    l2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (uh3.D(j5)) {
                    l2.putLong("user_id", j5);
                } else {
                    l2.putLong("chat_id", -j5);
                }
                l2.putString("start_text", "@" + lhc.p(user) + " " + str);
                Activity activity = ux0Var.m0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                    if (yg7.s1(ux0Var.I).C(l2, lastFragment, null, null)) {
                        iz7Var.dismiss();
                        ux0Var.e0 = true;
                        ol.r(ux0Var.v0);
                        ux0Var.E.f();
                        ds7.f(ux0Var.I).n(ux0Var, ds7.z1);
                        ds7.e().n(ux0Var, ds7.q4);
                        ds7.f(ux0Var.I).n(ux0Var, ds7.L3);
                        if (!ux0Var.R0) {
                            super/*android.app.Dialog*/.dismiss();
                            ux0Var.R0 = true;
                        }
                        no5 no5Var = new no5(new bw1(l2));
                        no5Var.b = true;
                        lastFragment.presentFragment(no5Var);
                        break;
                    }
                }
                break;
            default:
                TLRPC.User user2 = (TLRPC.User) obj3;
                String str2 = (String) obj2;
                iz7 iz7Var2 = (iz7) obj;
                w22 w22Var = ((v12) obj4).e;
                long j6 = ((nj7) arrayList.get(0)).a;
                Bundle l3 = wt2.l("scrollToTopOnResume", true);
                if (uh3.B(j6)) {
                    l3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (uh3.D(j6)) {
                    l3.putLong("user_id", j6);
                } else {
                    l3.putLong("chat_id", -j6);
                }
                l3.putString("start_text", "@" + lhc.p(user2) + " " + str2);
                e eVar = w22Var.k1;
                if (yg7.s1(w22Var.N2).C(l3, eVar, null, null)) {
                    iz7Var2.dismiss();
                    w22Var.W(true);
                    no5 no5Var2 = new no5(new bw1(l3));
                    no5Var2.b = true;
                    eVar.presentFragment(no5Var2);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // ij7
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 21:
                m7a m7aVar = (m7a) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    m7aVar.O1 = yg7.s1(m7aVar.a).M0(Long.valueOf(j));
                    m7aVar.T0(user, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                    break;
                }
                break;
            default:
                cda cdaVar = (cda) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                a56 a56Var = (a56) obj;
                if (j == 0) {
                    a56Var.run(0L);
                    break;
                } else {
                    cdaVar.P(-j, uri, arrayList, a56Var);
                    break;
                }
        }
    }

    @Override // ll3
    public final boolean t(rl3 rl3Var) {
        byte b = this.a;
        return false;
    }

    @Override // oj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ((bw1) obj3).H8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                break;
            case 4:
            case 5:
            default:
                ((my2) obj3).k((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                break;
            case 6:
                o82 o82Var = (o82) obj3;
                o82Var.v0.a((TLRPC.TL_messageMediaPoll) obj, o82Var.d0, o82Var.z1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                o82Var.d.W(true);
                break;
            case 7:
                TLRPC.Document document = (TLRPC.Document) obj;
                ((my2) obj3).u(document != null ? document : (TLRPC.BotInlineResult) obj2, this.e, z, i, i2);
                break;
        }
    }

    public /* synthetic */ au(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
        this.e = obj3;
    }

    public /* synthetic */ au(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
