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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nt implements ed, sk3, gj, OnFailureListener, pe3, mu7, lv6, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, qi7, mhc, mi0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ nt(LaunchActivity launchActivity, e eVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = launchActivity;
        this.e = eVar;
        this.c = str;
        this.d = str2;
    }

    @Override // sk3
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override // mi0
    public final void b(ri0 ri0Var, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 24:
                gl.d3(new m6a(obj4, (Object) list, obj3, obj2, (Object) ri0Var, obj, (byte) 6));
                break;
            default:
                gl.d3(new s1b(list, (lhc) obj4, (TLRPC.TL_inputStorePaymentStarsTopup) obj3, (TL_stars.TL_starsTopupOption) obj2, (Activity) obj, (byte) 0));
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        PeerConnection lambda$createPeerConnectionInternal$0;
        lambda$createPeerConnectionInternal$0 = PeerConnectionFactory.lambda$createPeerConnectionInternal$0((PeerConnection.Observer) this.b, (PeerConnection.RTCConfiguration) this.c, (MediaConstraints) this.d, (SSLCertificateVerifier) this.e, j);
        return lambda$createPeerConnectionInternal$0;
    }

    @Override // mu7
    public final void e(ou7 ou7Var, int i) {
        jc5 jc5Var = (jc5) this.b;
        ou7 ou7Var2 = (ou7) this.c;
        ua5 ua5Var = (ua5) this.d;
        va5 va5Var = (va5) this.e;
        try {
            jc5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ij.g(jc5Var.I1, jc5Var.H1, 0L, 604800L, 2, ou7Var2, ua5Var, va5Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lv6
    public final void f(String str, ArrayList arrayList) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object[] objArr = 0;
        switch (b) {
            case 15:
                ov6 ov6Var = (ov6) obj4;
                mv6 mv6Var = (mv6) obj3;
                nv6 nv6Var = (nv6) obj2;
                shc shcVar = (shc) obj;
                HashMap hashMap = ov6Var.S1;
                if (hashMap.containsKey(mv6Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        kv6 kv6Var = (kv6) obj5;
                        if (!TextUtils.isEmpty(kv6Var.a) && !kv6Var.a.startsWith("animated_")) {
                            sb.append(kv6Var.a);
                        }
                    }
                    TLRPC.TL_messages_searchStickers tL_messages_searchStickers = new TLRPC.TL_messages_searchStickers();
                    boolean z = mv6Var.a;
                    String str2 = mv6Var.b;
                    tL_messages_searchStickers.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tL_messages_searchStickers.lang_code.add(str2);
                    }
                    tL_messages_searchStickers.emoticon = sb.toString();
                    tL_messages_searchStickers.q = mv6Var.c;
                    tL_messages_searchStickers.limit = 100;
                    tL_messages_searchStickers.offset = nv6Var == null ? 0 : nv6Var.b.intValue();
                    hashMap.put(mv6Var, Integer.valueOf(ov6Var.getConnectionsManager().sendRequestTyped(tL_messages_searchStickers, new hc(objArr == true ? 1 : 0), new zu0((Object) ov6Var, (Object) mv6Var, (Object) nv6Var, (Object) shcVar, (byte) 11))));
                    break;
                }
                break;
            case 19:
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                TLRPC.messages_AvailableEffects E0 = fg7.s1(((h6a) obj4).W).E0();
                HashSet hashSet = new HashSet();
                if (E0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((kv6) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = zw3.c(((kv6) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < E0.effects.size(); i3++) {
                                    TLRPC.TL_availableEffect tL_availableEffect = E0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(tL_availableEffect.id)) && (tL_availableEffect.emoticon.contains(c) || c.contains(tL_availableEffect.emoticon))) {
                                        (tL_availableEffect.effect_animation_id == 0 ? arrayList2 : arrayList3).add(m99.e(tL_availableEffect));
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
                    String str3 = ((kv6) arrayList.get(i4)).a;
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

    @Override // mhc
    public final Object g(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        ysb ysbVar = (ysb) this.d;
        kob kobVar = (kob) this.e;
        Float f = (Float) obj;
        LinearLayout i = mm9.i(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        i.addView(linearLayout, uxe.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, uxe.o(24, 24));
        if (num.intValue() == 7) {
            for (int i2 = 0; i2 < 2; i2++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, uxe.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o1("fonts/num.otf"));
        aub.X(textView, ctb.j5, ysbVar);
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
        i.addView(textView, uxe.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new hob(kobVar, i, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    @Override // pe3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ce9 i(int i, w6c w6cVar, int[] iArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Point point;
        int i8;
        int i9;
        w6c w6cVar2 = w6cVar;
        ne3 ne3Var = (ne3) this.b;
        String str = (String) this.c;
        int[] iArr2 = (int[]) this.d;
        Point point2 = (Point) this.e;
        int i10 = iArr2[i];
        if (point2 != null) {
            i2 = point2.x;
            i3 = point2.y;
        } else {
            i2 = ne3Var.i;
            i3 = ne3Var.j;
        }
        boolean z = ne3Var.l;
        if (i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
            i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        } else {
            int i11 = Integer.MAX_VALUE;
            for (int i12 = 0; i12 < w6cVar2.a; i12++) {
                kq4 kq4Var = w6cVar2.d[i12];
                int i13 = kq4Var.A;
                int i14 = kq4Var.B;
                if (i13 > 0 && i14 > 0) {
                    if (z) {
                        if ((i13 > i14) != (i2 > i3)) {
                            i7 = i3;
                            i6 = i2;
                            int i15 = i13 * i6;
                            int i16 = i14 * i7;
                            point = i15 < i16 ? new Point(i7, jhc.g(i16, i13)) : new Point(jhc.g(i15, i14), i6);
                            i8 = kq4Var.A;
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
                    i8 = kq4Var.A;
                    i9 = i8 * i14;
                    if (i8 >= ((int) (point.x * 0.98f))) {
                        i11 = i9;
                    }
                }
            }
            i4 = i11;
        }
        mr5 p = pr5.p();
        int i17 = 0;
        while (i17 < w6cVar2.a) {
            kq4 kq4Var2 = w6cVar2.d[i17];
            int i18 = kq4Var2.A;
            int i19 = (i18 == -1 || (i5 = kq4Var2.B) == -1) ? -1 : i18 * i5;
            p.c(new re3(i, w6cVar2, i17, ne3Var, iArr[i17], str, i10, i4 == Integer.MAX_VALUE || (i19 != -1 && i19 <= i4)));
            i17++;
            w6cVar2 = w6cVar;
        }
        return p.f();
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
                final v23 v23Var = (v23) obj3;
                final Executor executor = (Executor) obj2;
                final l33 l33Var = (l33) obj;
                exc.getClass();
                rt4 rt4Var = new rt4(v23Var, exc, executor, l33Var) { // from class: s23
                    public final /* synthetic */ Exception a;
                    public final /* synthetic */ Executor b;
                    public final /* synthetic */ l33 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = l33Var;
                    }

                    @Override // rt4
                    public final Object invoke() {
                        Object y13Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof zn) {
                            int statusCode = ((zn) exc2).getStatusCode();
                            if (statusCode == 16) {
                                y13Var = new x13(exc2.getMessage());
                            } else if (statusCode == 17) {
                                y13Var = new y13("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                y13Var = new c23(exc2.getMessage());
                            } else if (v33.b.contains(Integer.valueOf(statusCode))) {
                                y13Var = new b23(exc2.getMessage());
                            } else {
                                y13Var = new y13("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof hfc) {
                            y13Var = new y13("API is unsupported", (byte) 3);
                        } else {
                            y13Var = new y13("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new fw2(this.c, y13Var, (byte) 12));
                        return jec.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!j43.a((CancellationSignal) obj4)) {
                    rt4Var.invoke();
                    break;
                }
                break;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (l33) obj, exc);
                break;
        }
    }

    @Override // sk3
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, w4c w4cVar) {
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
                s20 s20Var = (s20) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj3;
                a87 a87Var = (a87) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((ui7) arrayList.get(0)).a != bgc.h(s20Var.a).e() && charSequence == null && arrayList2 != null) {
                        ui7 ui7Var = (ui7) arrayList.get(0);
                        long j3 = ui7Var.a;
                        Bundle l = et2.l("scrollToTopOnResume", true);
                        if (bh3.B(j3)) {
                            l.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (bh3.D(j3)) {
                            l.putLong("user_id", j3);
                        } else {
                            l.putLong("chat_id", -j3);
                        }
                        ov1 ov1Var = new ov1(l);
                        if (ui7Var.b != 0) {
                            rq4.a(ov1Var, ui7Var);
                        }
                        if (!s20Var.v2.u0(ov1Var, true, false)) {
                            yk3Var.finishFragment();
                            break;
                        } else {
                            ov1Var.ac(arrayList2);
                            if (ui7Var.b != 0) {
                                yk3Var.removeSelfFromStack();
                                break;
                            }
                        }
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j4 = ((ui7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j4;
                        nca.B(s20Var.a).q0(lca.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = s20Var.a;
                    if (arrayList2 != null) {
                        nca.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        nca.B(i4).q0(lca.e(tL_document, null, a87Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, s20Var.l2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                yk3Var.finishFragment();
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    p31.b0(Q).Q(R.raw.forward, 36, (arrayList.size() == 1 && ((ui7) arrayList.get(0)).a == bgc.h(s20Var.a).e()) ? ve6.M0(2131750451, null) : (arrayList.size() != 1 || ((ui7) arrayList.get(0)).a <= j) ? (arrayList.size() != 1 || ((ui7) arrayList.get(0)).a >= j) ? ve6.H(',', "FwdMessageToManyChats", arrayList.size()) : ve6.a0(null, null, 2131750455, bh3.s(((ui7) arrayList.get(0)).a)) : ve6.a0(null, null, 2131750450, bh3.s(((ui7) arrayList.get(0)).a))).j();
                    break;
                }
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj3;
                String str = (String) obj2;
                sy7 sy7Var = (sy7) obj;
                ix0 ix0Var = ((dx0) obj4).d;
                long j5 = ((ui7) arrayList.get(0)).a;
                Bundle l2 = et2.l("scrollToTopOnResume", true);
                if (bh3.B(j5)) {
                    l2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (bh3.D(j5)) {
                    l2.putLong("user_id", j5);
                } else {
                    l2.putLong("chat_id", -j5);
                }
                l2.putString("start_text", "@" + ogc.p(user) + " " + str);
                Activity activity = ix0Var.m0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                    if (fg7.s1(ix0Var.I).C(l2, lastFragment, null, null)) {
                        sy7Var.dismiss();
                        ix0Var.e0 = true;
                        gl.r(ix0Var.v0);
                        ix0Var.E.f();
                        nr7.f(ix0Var.I).n(ix0Var, nr7.z1);
                        nr7.e().n(ix0Var, nr7.q4);
                        nr7.f(ix0Var.I).n(ix0Var, nr7.L3);
                        if (!ix0Var.R0) {
                            super/*android.app.Dialog*/.dismiss();
                            ix0Var.R0 = true;
                        }
                        un5 un5Var = new un5(new ov1(l2));
                        un5Var.b = true;
                        lastFragment.presentFragment(un5Var);
                        break;
                    }
                }
                break;
            default:
                TLRPC.User user2 = (TLRPC.User) obj3;
                String str2 = (String) obj2;
                sy7 sy7Var2 = (sy7) obj;
                j22 j22Var = ((i12) obj4).e;
                long j6 = ((ui7) arrayList.get(0)).a;
                Bundle l3 = et2.l("scrollToTopOnResume", true);
                if (bh3.B(j6)) {
                    l3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (bh3.D(j6)) {
                    l3.putLong("user_id", j6);
                } else {
                    l3.putLong("chat_id", -j6);
                }
                l3.putString("start_text", "@" + ogc.p(user2) + " " + str2);
                e eVar = j22Var.k1;
                if (fg7.s1(j22Var.N2).C(l3, eVar, null, null)) {
                    sy7Var2.dismiss();
                    j22Var.W(true);
                    un5 un5Var2 = new un5(new ov1(l3));
                    un5Var2.b = true;
                    eVar.presentFragment(un5Var2);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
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
                ((o) obj4).P((String) obj3, (String) obj2, (ut) obj);
                break;
            case 4:
                ((ov1) obj4).k9((TLRPC.User) obj3, (AtomicBoolean) obj2, (TLRPC.TL_attachMenuBot) obj);
                break;
            case 13:
                String str = (String) obj2;
                String str2 = LaunchActivity.C1;
                ep7 ep7Var = new ep7((e) obj, (LaunchActivity) obj4);
                ep7Var.C0((String) obj3, false);
                if (str != null) {
                    String[] split = str.split(" ", 2);
                    String str3 = split[0];
                    String str4 = split.length > 1 ? split[1] : null;
                    qy7 qy7Var = ep7Var.i1;
                    if (qy7Var != null) {
                        qy7Var.getEditText().setText(str3);
                    } else {
                        ep7Var.z1 = str3;
                    }
                    qy7 qy7Var2 = ep7Var.j1;
                    if (qy7Var2 != null) {
                        qy7Var2.getEditText().setText(str4);
                    } else {
                        ep7Var.A1 = str4;
                    }
                }
                ep7Var.show();
                break;
            case 14:
                ((yk6) obj4).v1((String) obj3, (String) obj2, (String) obj);
                break;
            case 16:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj4;
                notificationsCustomSettingsActivity.getClass();
                SharedPreferences.Editor edit = ((SharedPreferences) obj2).edit();
                edit.putBoolean((String) obj3, ((boolean[]) obj)[0]);
                edit.apply();
                notificationsCustomSettingsActivity.p0(true);
                notificationsCustomSettingsActivity.getNotificationsController().b0(notificationsCustomSettingsActivity.s);
                break;
            case 26:
                w4c w4cVar = (w4c) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                w4cVar.B0 = hashSet2;
                hashSet2.addAll(hashSet);
                w4cVar.Y0(true, false);
                p31.b0(w4cVar).U(ve6.J0(hashSet.size(), "TopicsDeleted"), false, new pq4(w4cVar, (byte) 4), new jyb(w4cVar, (ArrayList) obj2, (Runnable) obj, b2)).j();
                w4cVar.C0();
                hdVar.dismiss();
                break;
            default:
                ryc rycVar = (ryc) obj4;
                vh2 vh2Var = (vh2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (vh2Var.isEnabled()) {
                    boolean b5 = vh2Var.b();
                    vh2Var.setEnabled(false);
                    x01 g = hdVar.g(i, true, true);
                    g.d();
                    if (!b5) {
                        cVar.F(false, true, false, new nyc(rycVar, g, cVar, b3));
                        break;
                    } else if (cVar.A() >= l.longValue()) {
                        nyc nycVar = new nyc(rycVar, g, cVar, b4);
                        c.S("prepare disable backup");
                        cVar.F(true, false, false, new tf2((Object) cVar, (Object) nycVar, (byte) 18));
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rycVar.getResourceProvider(), rycVar.getParentActivity());
                        String M0 = ve6.M0(2131742708, null);
                        hd hdVar2 = alertDialog$Builder.a;
                        hdVar2.S = M0;
                        hdVar2.U = ve6.V(null, null, 2131742516, c.r(l.longValue(), false), cVar.q(l.longValue(), true));
                        alertDialog$Builder.g(ve6.M0(2131742706, null), new dw9((byte) 27));
                        alertDialog$Builder.j(ve6.M0(2131742554, null), new yxb(rycVar, (byte) 19));
                        alertDialog$Builder.o();
                        break;
                    }
                }
                break;
        }
    }

    @Override // qi7
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 21:
                w6a w6aVar = (w6a) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    w6aVar.O1 = fg7.s1(w6aVar.a).M0(Long.valueOf(j));
                    w6aVar.T0(user, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                    break;
                }
                break;
            default:
                nca ncaVar = (nca) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                h46 h46Var = (h46) obj;
                if (j == 0) {
                    h46Var.run(0L);
                    break;
                } else {
                    ncaVar.P(-j, uri, arrayList, h46Var);
                    break;
                }
        }
    }

    @Override // sk3
    public final boolean s(yk3 yk3Var) {
        byte b = this.a;
        return false;
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ((ov1) obj3).G8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                break;
            case 4:
            case 5:
            default:
                ((tx2) obj3).k((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                break;
            case 6:
                b82 b82Var = (b82) obj3;
                b82Var.v0.a((TLRPC.TL_messageMediaPoll) obj, b82Var.d0, b82Var.z1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                b82Var.d.W(true);
                break;
            case 7:
                TLRPC.Document document = (TLRPC.Document) obj;
                ((tx2) obj3).u(document != null ? document : (TLRPC.BotInlineResult) obj2, this.e, z, i, i2);
                break;
        }
    }

    public /* synthetic */ nt(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
        this.e = obj3;
    }

    public /* synthetic */ nt(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
