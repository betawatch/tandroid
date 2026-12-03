// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import android.util.Pair;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.car.app.CarAppPermissionActivity;
import androidx.car.app.IOnRequestPermissionsListener;
import androidx.car.app.IStartCarApp;
import androidx.car.app.notification.CarAppNotificationBroadcastReceiver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegateTimestamp;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f11 implements RequestDelegateTimestamp, lic, md, ll3, nf9, r9, tc0, bc9, kg7, oj, z26, ob9, w89, fj7, ResultCallback, tn5, bd8, hr5, d32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f11(pg1 pg1Var, ld2 ld2Var, TLRPC.User user) {
        this.a = (byte) 7;
        this.b = pg1Var;
        this.c = user;
    }

    @Override // hr5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        m72 m72Var = (m72) this.b;
        ks6 ks6Var = (ks6) this.c;
        if (z && !z2 && ks6Var.M && m72Var.d.n() == null) {
            if (m72Var.d.n() != null && !m72Var.d.n().isRecycled()) {
                m72Var.d.n().recycle();
                m72Var.d.g0(null);
            }
            m72Var.d.f0(Utilities.D(imageReceiver.n(), false));
        }
    }

    @Override // ll3
    public final boolean F() {
        return false;
    }

    @Override // tn5
    public final boolean a(MotionEvent motionEvent, j45 j45Var) {
        Location location;
        c62 c62Var = (c62) this.b;
        rtb rtbVar = (rtb) this.c;
        ImageView imageView = c62Var.J;
        Property property = View.TRANSLATION_Y;
        ImageView imageView2 = c62Var.j0;
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            c62Var.r0();
        }
        if (motionEvent.getAction() == 0) {
            AnimatorSet animatorSet = c62Var.s0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            c62Var.s0 = animatorSet2;
            animatorSet2.setDuration(200L);
            c62Var.s0.playTogether(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, c62Var.B0 - ol.M(10.0f)));
            c62Var.s0.start();
        } else if (motionEvent.getAction() == 1) {
            AnimatorSet animatorSet3 = c62Var.s0;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            c62Var.b0 = 0.0f;
            AnimatorSet animatorSet4 = new AnimatorSet();
            c62Var.s0 = animatorSet4;
            animatorSet4.setDuration(200L);
            c62Var.s0.playTogether(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, c62Var.B0));
            c62Var.s0.start();
        }
        if (motionEvent.getAction() == 2) {
            if (!c62Var.D0) {
                int i = wtb.lj;
                uub.s(imageView, i, rtbVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTag(Integer.valueOf(i));
                c62Var.D0 = true;
            }
            g45 g45Var = c62Var.V;
            if (g45Var != null && (location = c62Var.A0) != null) {
                location.setLatitude(((un5) g45Var.d().b).a);
                c62Var.A0.setLongitude(((un5) c62Var.V.d().b).b);
            }
            c62Var.f0.L(c62Var.A0);
        }
        return j45Var.a(motionEvent).booleanValue();
    }

    @Override // kg7
    public final boolean b(TLRPC.TL_error tL_error) {
        ((bw1) this.b).P8((Context) this.c, tL_error);
        return false;
    }

    @Override // bc9
    public final boolean c(int i, View view) {
        return ((oh1) this.b).I0((Context) this.c, view, i);
    }

    @Override // nf9
    public final void call() {
        IStartCarApp iStartCarApp = (IStartCarApp) this.b;
        Intent intent = (Intent) this.c;
        int i = CarAppNotificationBroadcastReceiver.a;
        iStartCarApp.startCarApp(intent);
    }

    @Override // bd8
    public final void d(cd8 cd8Var) {
        TLRPC.Chat chat;
        h72 h72Var = (h72) this.b;
        cd8 cd8Var2 = (cd8) this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = h72Var.x;
        boolean z = chatAttachAlertPhotoLayout.H0;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (z) {
            byte b = w22Var.Z1;
            e eVar = w22Var.k1;
            if (b != 0 || w22Var.I0) {
                return;
            }
            int intValue = ((Integer) cd8Var.getTag()).intValue();
            ks6 photoEntry = cd8Var.getPhotoEntry();
            if (chatAttachAlertPhotoLayout.m0(photoEntry)) {
                return;
            }
            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
            if (hashMap.size() + 1 > chatAttachAlertPhotoLayout.y0()) {
                new b41(w22Var.y2, chatAttachAlertPhotoLayout.c).t(ol.T2(of6.G(eVar.getMessagesController().l4.r0.f(), "BusinessRepliesToastLimit", new Object[0])), null).j();
                return;
            }
            boolean containsKey = hashMap.containsKey(Integer.valueOf(photoEntry.C));
            boolean z2 = !containsKey;
            if (!containsKey && w22Var.W2 >= 0 && hashMap.size() >= w22Var.W2) {
                if (!w22Var.X2 || !(eVar instanceof bw1) || (chat = ((bw1) eVar).e) == null || ne2.N(chat) || !chat.slowmode_enabled || chatAttachAlertPhotoLayout.a0 == 2) {
                    return;
                }
                qj.L(chatAttachAlertPhotoLayout.getContext(), of6.M0(2131745025, null), of6.M0(2131745018, null), null, null, chatAttachAlertPhotoLayout.c).o();
                if (chatAttachAlertPhotoLayout.a0 == 1) {
                    chatAttachAlertPhotoLayout.a0 = (byte) 2;
                    return;
                }
                return;
            }
            int size = !containsKey ? ChatAttachAlertPhotoLayout.M1.size() : -1;
            if ((eVar instanceof bw1) && w22Var.X2) {
                cd8Var.c(size, z2, true);
            } else {
                cd8Var.c(-1, z2, true);
            }
            chatAttachAlertPhotoLayout.e0(photoEntry, intValue);
            h72 h72Var2 = chatAttachAlertPhotoLayout.M;
            if (h72Var == h72Var2) {
                h72 h72Var3 = chatAttachAlertPhotoLayout.S;
                if (h72Var3.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                    intValue++;
                }
                if (h72Var3.f && intValue >= chatAttachAlertPhotoLayout.Y0) {
                    intValue++;
                }
                h72Var3.g(intValue);
            } else {
                h72Var2.g(intValue);
            }
            w22Var.m1(containsKey ? 2 : 1);
            cd8Var2.setHasSpoiler(photoEntry.M);
            cd8Var2.setHighQuality(photoEntry.c());
            cd8Var2.g(photoEntry.N, hashMap.size() > 1);
        }
    }

    @Override // ob9
    public final void e() {
        bw1 bw1Var = (bw1) this.b;
        ((d25) this.c).g();
        bw1Var.P7();
    }

    @Override // d32
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        pic picVar = (pic) this.b;
        d51 d51Var = (d51) this.c;
        if (!arrayList.isEmpty()) {
            picVar.a(new mm8((s87) arrayList.get(0)));
        }
        d51Var.W(true);
    }

    @Override // lic
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        e51 e51Var = (e51) this.b;
        View view = (View) this.c;
        e51Var.x = false;
        ol.r(e51Var.e);
        z41 z41Var = e51Var.n;
        e51Var.y = document;
        z41Var.setSticker(document);
        ((pqb) view).setValueSticker(document);
        e51Var.g0(true);
    }

    @Override // r9
    public final void h(Object obj) {
        CarAppPermissionActivity carAppPermissionActivity = (CarAppPermissionActivity) this.b;
        IOnRequestPermissionsListener iOnRequestPermissionsListener = (IOnRequestPermissionsListener) this.c;
        int i = CarAppPermissionActivity.K;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            Boolean bool = (Boolean) entry.getValue();
            if (bool == null || !bool.booleanValue()) {
                arrayList2.add((String) entry.getKey());
            } else {
                arrayList.add((String) entry.getKey());
            }
        }
        try {
            iOnRequestPermissionsListener.onRequestPermissionsResult((String[]) arrayList.toArray(new String[0]), (String[]) arrayList2.toArray(new String[0]));
        } catch (RemoteException e) {
            Log.e("CarApp", "CarAppService dead when accepting/rejecting permissions", e);
        }
        carAppPermissionActivity.finish();
    }

    @Override // fj7
    public final void i(boolean z) {
        pr1 pr1Var = (pr1) this.b;
        long j = ((TLRPC.User) this.c).id;
        bw1 bw1Var = pr1Var.b;
        long j2 = bw1Var.s4;
        if (j != j2) {
            return;
        }
        bw1Var.Ha(j2, false);
    }

    @Override // tc0
    public final void j(bd0 bd0Var) {
        pg1 pg1Var = (pg1) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        int ordinal = bd0Var.ordinal();
        if (ordinal == 0) {
            pg1Var.a(user);
            return;
        }
        if (ordinal == 3) {
            ug1 ug1Var = pg1Var.a;
            if (user != null) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                e eVar = ug1Var.n;
                if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                    eVar.presentFragment(new bw1(bundle));
                }
            }
        }
    }

    @Override // w89
    public final void k(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        kq1 kq1Var = (kq1) this.b;
        s87 s87Var = (s87) this.c;
        bw1 bw1Var = kq1Var.p;
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("report_reaction_message_id", s87Var.e1());
        bundle.putLong("report_reaction_from_dialog_id", bw1Var.l6);
        bw1Var.presentFragment(new ProfileActivity(bundle, null));
        bw1Var.M5(true);
    }

    @Override // z26
    public final void l(Exception exc) {
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.b;
        AtomicReference atomicReference = (AtomicReference) this.c;
        ue4.d("mlkit: failed to detect language in message");
        atomicBoolean.set(false);
        if (atomicReference.get() != null) {
            ((Runnable) atomicReference.get()).run();
            atomicReference.set(null);
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ((l51) obj2).f0((TL_account.TL_businessChatLink) obj);
                break;
            case 6:
                k11.q(((xg1) obj2).getParentActivity(), (String) obj, true);
                break;
            case 9:
                ((oh1) obj2).G0((TL_payments.connectedBotStarRef) obj);
                break;
            default:
                ((hj1) obj2).g0((TLRPC.Chat) obj);
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        zv1 zv1Var = (zv1) this.b;
        ml7 ml7Var = (ml7) this.c;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = (Bitmap) pair.second;
            h14 h14Var = zv1Var.f;
            if (h14Var == null || longValue != h14Var.h(zv1Var.q ? 1 : 0) || bitmap == null) {
                return;
            }
            ml7Var.E = bitmap;
            ml7Var.h();
        }
    }

    @Override // ll3
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, q5c q5cVar) {
        byte b;
        b71 b71Var = (b71) this.b;
        rl3 rl3Var2 = (rl3) this.c;
        ArrayList arrayList2 = b71Var.c;
        rl3Var2.finishFragment();
        s61 s61Var = null;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean z3 = true;
            if (i4 >= arrayList.size()) {
                break;
            }
            int i5 = 0;
            while (true) {
                if (i5 >= b71Var.d.size()) {
                    z3 = false;
                    break;
                }
                if (((s61) b71Var.d.get(i5)).a == ((nj7) arrayList.get(i4)).a) {
                    s61Var = (s61) b71Var.d.get(i5);
                    break;
                }
                i5++;
            }
            if (!z3) {
                b = b71Var.getMessagesController().i4.c(b71Var.e) != 2 ? (byte) 2 : (byte) 3;
                ArrayList arrayList3 = b71Var.d;
                s61 s61Var2 = new s61(((nj7) arrayList.get(i4)).a, b);
                arrayList3.add(s61Var2);
                s61Var = s61Var2;
            }
            i4++;
        }
        b71Var.getMessagesController().i4.h(b71Var.e, b71Var.d);
        b71Var.Z();
        if (s61Var != null) {
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((a71) arrayList2.get(i6)).c != null && ((a71) arrayList2.get(i6)).c.a == s61Var.a) {
                        i3 = i6;
                        break;
                    }
                    i6++;
                } else {
                    break;
                }
            }
            b71Var.b.z0(i3);
            ol.e3(new x31(b71Var, s61Var, b), 150L);
        }
        return true;
    }

    @Override // org.telegram.tgnet.RequestDelegateTimestamp
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        String str;
        m01 m01Var;
        m01 m01Var2;
        g11 g11Var = (g11) this.b;
        n01 n01Var = (n01) this.c;
        if (tLObject instanceof TLRPC.TL_upload_file) {
            TLRPC.TL_upload_file tL_upload_file = (TLRPC.TL_upload_file) tLObject;
            NativeByteBuffer nativeByteBuffer = tL_upload_file.bytes;
            int limit = nativeByteBuffer != null ? nativeByteBuffer.limit() : 0;
            byte[] bArr = new byte[limit];
            if (limit > 0) {
                tL_upload_file.bytes.position(0);
                tL_upload_file.bytes.readBytes(bArr, false);
            }
            m01Var2 = new m01(j, bArr, 0, limit);
        } else {
            if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                m01Var = new m01(j, null, 1, 0);
            } else {
                if (tL_error == null || (str = tL_error.text) == null) {
                    str = "";
                }
                if (str.startsWith("FLOOD_WAIT") || "TIME_TOO_BIG".equals(str)) {
                    m01Var = new m01(j, null, 1, 0);
                } else if ("GROUPCALL_JOIN_MISSING".equals(str)) {
                    m01Var2 = new m01(0L, null, 3, 0);
                } else {
                    m01Var = new m01(j, null, 2, 0);
                }
            }
            m01Var2 = m01Var;
        }
        g11Var.e.execute(new w30(n01Var, m01Var2, (byte) 27));
    }

    @Override // ll3
    public final boolean t(rl3 rl3Var) {
        return false;
    }

    @Override // oj
    public final void y(int i, int i2, boolean z) {
        s87 threadMessage;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                bw1 bw1Var = (bw1) obj2;
                bw1Var.getSendMessagesHelper().q0(ada.b((String) obj, bw1Var.l6, bw1Var.F5, bw1Var.m4, null, false, null, null, null, z, i, 0, null, false));
                bw1Var.a0.setFieldText("");
                bw1Var.D7(false);
                break;
            case 15:
                bw1 bw1Var2 = (bw1) obj2;
                bw1Var2.G6();
                cda.X(bw1Var2.getAccountInstance(), (Uri) obj, bw1Var2.l6, bw1Var2.F5, bw1Var2.m4, null, bw1Var2.H5, z, i, bw1Var2.X6());
                break;
            case 18:
                lv1 lv1Var = (lv1) obj2;
                s87 s87Var = (s87) obj;
                if (z) {
                    lv1Var.a.getMessagesController().t(s87Var.k.id, i, uh3.n(s87Var.k.peer_id), null, false);
                    break;
                }
                break;
            case 21:
                String str = (String) obj;
                ChatActivityEnterView chatActivityEnterView = ((uy1) obj2).a;
                long j = chatActivityEnterView.F3;
                s87 s87Var2 = chatActivityEnterView.I3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                ada b2 = ada.b(str, j, s87Var2, threadMessage, null, false, null, null, null, z, i, i2, null, false);
                bw1 bw1Var3 = chatActivityEnterView.E3;
                b2.K = bw1Var3 != null ? bw1Var3.X6() : null;
                b2.O = chatActivityEnterView.p7;
                cda.B(chatActivityEnterView.R).q0(b2);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.n0.c();
                dy1 dy1Var = chatActivityEnterView.K0;
                chatActivityEnterView.p7 = 0L;
                dy1Var.setEffect(0L);
                break;
            case 23:
                ((yz1) obj2).M((bo4) obj, z, i, i2);
                break;
            default:
                o82 o82Var = (o82) obj2;
                View view = (View) obj;
                if (z) {
                    o82Var.k0 = i;
                    o82Var.j0 = 0;
                    if (!(view instanceof pqb)) {
                        o82Var.K.g(o82Var.U0);
                        break;
                    } else {
                        o82Var.i0((pqb) view, true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ f11(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }

    @Override // hr5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // hr5
    public final void H(int i, Drawable drawable) {
    }
}
