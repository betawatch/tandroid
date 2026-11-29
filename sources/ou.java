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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ou implements fe, vk3, hk, OnFailureListener, re3, ls7, fu6, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, ih7, lfc, cj0 {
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

    @Override // vk3
    public final boolean E() {
        byte b = this.a;
        return false;
    }

    @Override // cj0
    public final void b(gj0 gj0Var, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 24:
                hm.c3(new zua((e0b) obj4, list, (wf2) obj3, (TLRPC.TL_inputStorePaymentStarsGiveaway) obj2, gj0Var, (Activity) obj, (byte) 2));
                break;
            default:
                hm.c3(new pza(list, (kfc) obj4, (TLRPC.TL_inputStorePaymentStarsTopup) obj3, (TL_stars.TL_starsTopupOption) obj2, (Activity) obj, (byte) 0));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fu6
    public final void c(String str, ArrayList arrayList) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object[] objArr = 0;
        switch (b) {
            case 15:
                iu6 iu6Var = (iu6) obj4;
                gu6 gu6Var = (gu6) obj3;
                hu6 hu6Var = (hu6) obj2;
                rfc rfcVar = (rfc) obj;
                HashMap hashMap = iu6Var.S1;
                if (hashMap.containsKey(gu6Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        eu6 eu6Var = (eu6) obj5;
                        if (!TextUtils.isEmpty(eu6Var.a) && !eu6Var.a.startsWith("animated_")) {
                            sb.append(eu6Var.a);
                        }
                    }
                    TLRPC.TL_messages_searchStickers tL_messages_searchStickers = new TLRPC.TL_messages_searchStickers();
                    boolean z = gu6Var.a;
                    String str2 = gu6Var.b;
                    tL_messages_searchStickers.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tL_messages_searchStickers.lang_code.add(str2);
                    }
                    tL_messages_searchStickers.emoticon = sb.toString();
                    tL_messages_searchStickers.q = gu6Var.c;
                    tL_messages_searchStickers.limit = 100;
                    tL_messages_searchStickers.offset = hu6Var == null ? 0 : hu6Var.b.intValue();
                    hashMap.put(gu6Var, Integer.valueOf(iu6Var.getConnectionsManager().sendRequestTyped(tL_messages_searchStickers, new lc(objArr == true ? 1 : 0), new nv0((Object) iu6Var, (Object) gu6Var, (Object) hu6Var, (Object) rfcVar, (byte) 11))));
                    break;
                }
                break;
            case 19:
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                TLRPC.messages_AvailableEffects F0 = ye7.t1(((g4a) obj4).W).F0();
                HashSet hashSet = new HashSet();
                if (F0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((eu6) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = uw3.c(((eu6) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < F0.effects.size(); i3++) {
                                    TLRPC.TL_availableEffect tL_availableEffect = F0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(tL_availableEffect.id)) && (tL_availableEffect.emoticon.contains(c) || c.contains(tL_availableEffect.emoticon))) {
                                        (tL_availableEffect.effect_animation_id == 0 ? arrayList2 : arrayList3).add(l79.e(tL_availableEffect));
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
                    String str3 = ((eu6) arrayList.get(i4)).a;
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

    @Override // ls7
    public final void e(ns7 ns7Var, int i) {
        db5 db5Var = (db5) this.b;
        ns7 ns7Var2 = (ns7) this.c;
        n95 n95Var = (n95) this.d;
        o95 o95Var = (o95) this.e;
        try {
            db5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        jk.g(db5Var.M1, db5Var.L1, 0L, 604800L, 2, ns7Var2, n95Var, o95Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    @Override // re3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bc9 f(int i, u4c u4cVar, int[] iArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Point point;
        int i8;
        int i9;
        u4c u4cVar2 = u4cVar;
        pe3 pe3Var = (pe3) this.b;
        String str = (String) this.c;
        int[] iArr2 = (int[]) this.d;
        Point point2 = (Point) this.e;
        int i10 = iArr2[i];
        if (point2 != null) {
            i2 = point2.x;
            i3 = point2.y;
        } else {
            i2 = pe3Var.i;
            i3 = pe3Var.j;
        }
        boolean z = pe3Var.l;
        if (i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
            i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        } else {
            int i11 = Integer.MAX_VALUE;
            for (int i12 = 0; i12 < u4cVar2.a; i12++) {
                np4 np4Var = u4cVar2.d[i12];
                int i13 = np4Var.A;
                int i14 = np4Var.B;
                if (i13 > 0 && i14 > 0) {
                    if (z) {
                        if ((i13 > i14) != (i2 > i3)) {
                            i7 = i3;
                            i6 = i2;
                            int i15 = i13 * i6;
                            int i16 = i14 * i7;
                            point = i15 < i16 ? new Point(i7, ifc.g(i16, i13)) : new Point(ifc.g(i15, i14), i6);
                            i8 = np4Var.A;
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
                    i8 = np4Var.A;
                    i9 = i8 * i14;
                    if (i8 >= ((int) (point.x * 0.98f))) {
                        i11 = i9;
                    }
                }
            }
            i4 = i11;
        }
        hq5 p = kq5.p();
        int i17 = 0;
        while (i17 < u4cVar2.a) {
            np4 np4Var2 = u4cVar2.d[i17];
            int i18 = np4Var2.A;
            int i19 = (i18 == -1 || (i5 = np4Var2.B) == -1) ? -1 : i18 * i5;
            p.c(new te3(i, u4cVar2, i17, pe3Var, iArr[i17], str, i10, i4 == Integer.MAX_VALUE || (i19 != -1 && i19 <= i4)));
            i17++;
            u4cVar2 = u4cVar;
        }
        return p.f();
    }

    @Override // lfc
    public final Object i(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        wqb wqbVar = (wqb) this.d;
        hmb hmbVar = (hmb) this.e;
        Float f = (Float) obj;
        LinearLayout j = mk9.j(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        j.addView(linearLayout, dve.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, dve.o(24, 24));
        if (num.intValue() == 7) {
            for (int i = 0; i < 2; i++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, dve.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(hm.n1("fonts/num.otf"));
        asb.X(textView, brb.j5, wqbVar);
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
        j.addView(textView, dve.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new emb(hmbVar, j, false);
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
                final x23 x23Var = (x23) obj3;
                final Executor executor = (Executor) obj2;
                final o33 o33Var = (o33) obj;
                exc.getClass();
                us4 us4Var = new us4(x23Var, exc, executor, o33Var) { // from class: u23
                    public final /* synthetic */ Exception a;
                    public final /* synthetic */ Executor b;
                    public final /* synthetic */ o33 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = o33Var;
                    }

                    @Override // us4
                    public final Object invoke() {
                        Object a23Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof bp) {
                            int statusCode = ((bp) exc2).getStatusCode();
                            if (statusCode == 16) {
                                a23Var = new z13(exc2.getMessage());
                            } else if (statusCode == 17) {
                                a23Var = new a23("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                a23Var = new e23(exc2.getMessage());
                            } else if (x33.b.contains(Integer.valueOf(statusCode))) {
                                a23Var = new d23(exc2.getMessage());
                            } else {
                                a23Var = new a23("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof gdc) {
                            a23Var = new a23("API is unsupported", (byte) 3);
                        } else {
                            a23Var = new a23("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new hw2(this.c, a23Var, (byte) 14));
                        return icc.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!k43.a((CancellationSignal) obj4)) {
                    us4Var.invoke();
                    break;
                }
                break;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (o33) obj, exc);
                break;
        }
    }

    @Override // vk3
    public final boolean q(bl3 bl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u2c u2cVar) {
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
                i30 i30Var = (i30) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj3;
                s67 s67Var = (s67) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((mh7) arrayList.get(0)).a != aec.h(i30Var.a).e() && charSequence == null && arrayList2 != null) {
                        mh7 mh7Var = (mh7) arrayList.get(0);
                        long j3 = mh7Var.a;
                        Bundle l = ht2.l("scrollToTopOnResume", true);
                        if (fh3.B(j3)) {
                            l.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (fh3.D(j3)) {
                            l.putLong("user_id", j3);
                        } else {
                            l.putLong("chat_id", -j3);
                        }
                        zv1 zv1Var = new zv1(l);
                        if (mh7Var.b != 0) {
                            up4.a(zv1Var, mh7Var);
                        }
                        if (!i30Var.z2.u0(zv1Var, true, false)) {
                            bl3Var.finishFragment();
                            break;
                        } else {
                            zv1Var.dc(arrayList2);
                            if (mh7Var.b != 0) {
                                bl3Var.removeSelfFromStack();
                                break;
                            }
                        }
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j4 = ((mh7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j4;
                        jaa.B(i30Var.a).q0(haa.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = i30Var.a;
                    if (arrayList2 != null) {
                        jaa.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        jaa.B(i4).q0(haa.e(tL_document, null, s67Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, i30Var.p2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                bl3Var.finishFragment();
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    d41.b0(Q).Q(R.raw.forward, 36, (arrayList.size() == 1 && ((mh7) arrayList.get(0)).a == aec.h(i30Var.a).e()) ? nd6.M0(2131750427, null) : (arrayList.size() != 1 || ((mh7) arrayList.get(0)).a <= j) ? (arrayList.size() != 1 || ((mh7) arrayList.get(0)).a >= j) ? nd6.H(',', "FwdMessageToManyChats", arrayList.size()) : nd6.a0(null, null, 2131750431, fh3.s(((mh7) arrayList.get(0)).a)) : nd6.a0(null, null, 2131750426, fh3.s(((mh7) arrayList.get(0)).a))).j();
                    break;
                }
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj3;
                String str = (String) obj2;
                rw7 rw7Var = (rw7) obj;
                wx0 wx0Var = ((rx0) obj4).d;
                long j5 = ((mh7) arrayList.get(0)).a;
                Bundle l2 = ht2.l("scrollToTopOnResume", true);
                if (fh3.B(j5)) {
                    l2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (fh3.D(j5)) {
                    l2.putLong("user_id", j5);
                } else {
                    l2.putLong("chat_id", -j5);
                }
                l2.putString("start_text", "@" + nec.p(user) + " " + str);
                Activity activity = wx0Var.m0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                    if (ye7.t1(wx0Var.I).C(l2, lastFragment, null, null)) {
                        rw7Var.dismiss();
                        wx0Var.e0 = true;
                        hm.r(wx0Var.v0);
                        wx0Var.E.f();
                        op7.f(wx0Var.I).n(wx0Var, op7.z1);
                        op7.e().n(wx0Var, op7.q4);
                        op7.f(wx0Var.I).n(wx0Var, op7.L3);
                        if (!wx0Var.R0) {
                            super/*android.app.Dialog*/.dismiss();
                            wx0Var.R0 = true;
                        }
                        nm5 nm5Var = new nm5(new zv1(l2));
                        nm5Var.b = true;
                        lastFragment.presentFragment(nm5Var);
                        break;
                    }
                }
                break;
            default:
                TLRPC.User user2 = (TLRPC.User) obj3;
                String str2 = (String) obj2;
                rw7 rw7Var2 = (rw7) obj;
                o22 o22Var = ((t12) obj4).e;
                long j6 = ((mh7) arrayList.get(0)).a;
                Bundle l3 = ht2.l("scrollToTopOnResume", true);
                if (fh3.B(j6)) {
                    l3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (fh3.D(j6)) {
                    l3.putLong("user_id", j6);
                } else {
                    l3.putLong("chat_id", -j6);
                }
                l3.putString("start_text", "@" + nec.p(user2) + " " + str2);
                e eVar = o22Var.Z1;
                if (ye7.t1(o22Var.G3).C(l3, eVar, null, null)) {
                    rw7Var2.dismiss();
                    o22Var.a(true);
                    nm5 nm5Var2 = new nm5(new zv1(l3));
                    nm5Var2.b = true;
                    eVar.presentFragment(nm5Var2);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // ih7
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 21:
                u4a u4aVar = (u4a) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    u4aVar.S1 = ye7.t1(u4aVar.a).N0(Long.valueOf(j));
                    u4aVar.Z0(user, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                    break;
                }
                break;
            default:
                jaa jaaVar = (jaa) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                b36 b36Var = (b36) obj;
                if (j == 0) {
                    b36Var.run(0L);
                    break;
                } else {
                    jaaVar.P(-j, uri, arrayList, b36Var);
                    break;
                }
        }
    }

    @Override // vk3
    public final boolean s(bl3 bl3Var) {
        byte b = this.a;
        return false;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((o) obj4).P((String) obj3, (String) obj2, (vu) obj);
                break;
            case 4:
                ((zv1) obj4).m9((TLRPC.User) obj3, (AtomicBoolean) obj2, (TLRPC.TL_attachMenuBot) obj);
                break;
            case 13:
                String str = (String) obj2;
                String str2 = LaunchActivity.C1;
                xn7 xn7Var = new xn7((e) obj, (LaunchActivity) obj4);
                xn7Var.I0((String) obj3, false);
                if (str != null) {
                    String[] split = str.split(" ", 2);
                    String str3 = split[0];
                    String str4 = split.length > 1 ? split[1] : null;
                    ow7 ow7Var = xn7Var.m1;
                    if (ow7Var != null) {
                        ow7Var.getEditText().setText(str3);
                    } else {
                        xn7Var.D1 = str3;
                    }
                    ow7 ow7Var2 = xn7Var.n1;
                    if (ow7Var2 != null) {
                        ow7Var2.getEditText().setText(str4);
                    } else {
                        xn7Var.E1 = str4;
                    }
                }
                xn7Var.show();
                break;
            case 14:
                ((rj6) obj4).w1((String) obj3, (String) obj2, (String) obj);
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
                u2c u2cVar = (u2c) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                u2cVar.B0 = hashSet2;
                hashSet2.addAll(hashSet);
                u2cVar.Z0(true, false);
                d41.b0(u2cVar).U(nd6.J0(hashSet.size(), "TopicsDeleted"), false, new sp4(u2cVar, (byte) 4), new kza(u2cVar, (ArrayList) obj2, (Runnable) obj, (byte) 27)).j();
                u2cVar.D0();
                ieVar.dismiss();
                break;
            default:
                mwc mwcVar = (mwc) obj4;
                ai2 ai2Var = (ai2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (ai2Var.isEnabled()) {
                    boolean b4 = ai2Var.b();
                    ai2Var.setEnabled(false);
                    l11 g = ieVar.g(i, true, true);
                    g.d();
                    if (!b4) {
                        cVar.E(false, true, false, new iwc(mwcVar, g, cVar, b2));
                        break;
                    } else if (cVar.z() >= l.longValue()) {
                        iwc iwcVar = new iwc(mwcVar, g, cVar, b3);
                        c.P("prepare disable backup");
                        cVar.E(true, false, false, new wf2((Object) cVar, (Object) iwcVar, (byte) 20));
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mwcVar.getResourceProvider(), mwcVar.getParentActivity());
                        String M0 = nd6.M0(2131742684, null);
                        ie ieVar2 = alertDialog$Builder.a;
                        ieVar2.S = M0;
                        ieVar2.U = nd6.V(null, null, 2131742565, c.r(l.longValue(), false), cVar.q(l.longValue(), true));
                        alertDialog$Builder.g(nd6.M0(2131742682, null), new ou9((byte) 22));
                        alertDialog$Builder.j(nd6.M0(2131742589, null), new lrb(mwcVar, (byte) 21));
                        alertDialog$Builder.o();
                        break;
                    }
                }
                break;
        }
    }

    @Override // hk
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ((zv1) obj3).I8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                break;
            case 4:
            case 5:
            default:
                ((vx2) obj3).k((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                break;
            case 6:
                d82 d82Var = (d82) obj3;
                d82Var.k0.a((TLRPC.TL_messageMediaPoll) obj, d82Var.P, d82Var.n1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                d82Var.b.a(true);
                break;
            case 7:
                TLRPC.Document document = (TLRPC.Document) obj;
                ((vx2) obj3).w(document != null ? document : (TLRPC.BotInlineResult) obj2, this.e, z, i, i2);
                break;
        }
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
