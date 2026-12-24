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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n11 implements RequestDelegateTimestamp, ypc, vd, im3, bl9, u9, fd0, rh9, bk7, bk, f66, eh9, oe9, vm7, ResultCallback, wq5, ki8, ku5, b32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n11(yg1 yg1Var, yd2 yd2Var, TLRPC.User user) {
        this.a = (byte) 7;
        this.b = yg1Var;
        this.c = user;
    }

    @Override // bk
    public final void F(int i, int i2, boolean z) {
        fc7 threadMessage;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                zv1 zv1Var = (zv1) obj2;
                zv1Var.getSendMessagesHelper().q0(nia.b((String) obj, zv1Var.m6, zv1Var.G5, zv1Var.n4, null, false, null, null, null, z, i, 0, null, false));
                zv1Var.b0.setFieldText("");
                zv1Var.B7(false);
                break;
            case 15:
                zv1 zv1Var2 = (zv1) obj2;
                zv1Var2.F6();
                pia.X(zv1Var2.getAccountInstance(), (Uri) obj, zv1Var2.m6, zv1Var2.G5, zv1Var2.n4, null, zv1Var2.I5, z, i, zv1Var2.W6());
                break;
            case 18:
                jv1 jv1Var = (jv1) obj2;
                fc7 fc7Var = (fc7) obj;
                if (z) {
                    jv1Var.a.getMessagesController().t(fc7Var.k.id, i, qi3.n(fc7Var.k.peer_id), null, false);
                    break;
                }
                break;
            case 21:
                String str = (String) obj;
                ChatActivityEnterView chatActivityEnterView = ((sy1) obj2).a;
                long j = chatActivityEnterView.F3;
                fc7 fc7Var2 = chatActivityEnterView.I3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                nia b2 = nia.b(str, j, fc7Var2, threadMessage, null, false, null, null, null, z, i, i2, null, false);
                zv1 zv1Var3 = chatActivityEnterView.E3;
                b2.K = zv1Var3 != null ? zv1Var3.W6() : null;
                b2.Q = chatActivityEnterView.l7;
                pia.B(chatActivityEnterView.R).q0(b2);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.n0.c();
                cy1 cy1Var = chatActivityEnterView.K0;
                chatActivityEnterView.l7 = 0L;
                cy1Var.setEffect(0L);
                break;
            case 23:
                ((wz1) obj2).M((pr4) obj, z, i, i2);
                break;
            default:
                q82 q82Var = (q82) obj2;
                View view = (View) obj;
                if (z) {
                    q82Var.k0 = i;
                    q82Var.j0 = 0;
                    if (!(view instanceof gxb)) {
                        q82Var.K.g(q82Var.U0);
                        break;
                    } else {
                        q82Var.i0((gxb) view, true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // im3
    public final boolean H() {
        return false;
    }

    @Override // wq5
    public final boolean a(MotionEvent motionEvent, g75 g75Var) {
        Location location;
        c62 c62Var = (c62) this.b;
        k0c k0cVar = (k0c) this.c;
        ImageView imageView = c62Var.J;
        Property property = View.TRANSLATION_Y;
        ImageView imageView2 = c62Var.j0;
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            c62Var.s0();
        }
        if (motionEvent.getAction() == 0) {
            AnimatorSet animatorSet = c62Var.s0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            c62Var.s0 = animatorSet2;
            animatorSet2.setDuration(200L);
            c62Var.s0.playTogether(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, c62Var.B0 - bm.M(10.0f)));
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
                int i = p0c.dj;
                r1c.s(imageView, i, k0cVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTag(Integer.valueOf(i));
                c62Var.D0 = true;
            }
            d75 d75Var = c62Var.V;
            if (d75Var != null && (location = c62Var.A0) != null) {
                location.setLatitude(((xq5) d75Var.d().b).a);
                c62Var.A0.setLongitude(((xq5) c62Var.V.d().b).b);
            }
            c62Var.f0.L(c62Var.A0);
        }
        return g75Var.a(motionEvent).booleanValue();
    }

    @Override // bk7
    public final boolean b(TLRPC.TL_error tL_error) {
        ((zv1) this.b).O8((Context) this.c, tL_error);
        return false;
    }

    @Override // ki8
    public final void c(li8 li8Var) {
        TLRPC.Chat chat;
        i72 i72Var = (i72) this.b;
        li8 li8Var2 = (li8) this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = i72Var.y;
        boolean z = chatAttachAlertPhotoLayout.H0;
        u22 u22Var = chatAttachAlertPhotoLayout.d;
        if (z) {
            byte b = u22Var.Z1;
            e eVar = u22Var.k1;
            if (b != 0 || u22Var.I0) {
                return;
            }
            int intValue = ((Integer) li8Var.getTag()).intValue();
            xv6 photoEntry = li8Var.getPhotoEntry();
            if (chatAttachAlertPhotoLayout.n0(photoEntry)) {
                return;
            }
            HashMap hashMap = ChatAttachAlertPhotoLayout.S1;
            if (hashMap.size() + 1 > chatAttachAlertPhotoLayout.E0()) {
                new j41(u22Var.y2, chatAttachAlertPhotoLayout.c).t(bm.W2(wi6.G(eVar.getMessagesController().n4.x0.f(), "BusinessRepliesToastLimit", new Object[0])), null).j();
                return;
            }
            boolean containsKey = hashMap.containsKey(Integer.valueOf(photoEntry.C));
            boolean z2 = !containsKey;
            if (!containsKey && u22Var.W2 >= 0 && hashMap.size() >= u22Var.W2) {
                if (!u22Var.X2 || !(eVar instanceof zv1) || (chat = ((zv1) eVar).e) == null || bf2.N(chat) || !chat.slowmode_enabled || chatAttachAlertPhotoLayout.a0 == 2) {
                    return;
                }
                dk.L(chatAttachAlertPhotoLayout.getContext(), wi6.M0(2131744865, null), wi6.M0(2131744858, null), null, null, chatAttachAlertPhotoLayout.c).o();
                if (chatAttachAlertPhotoLayout.a0 == 1) {
                    chatAttachAlertPhotoLayout.a0 = (byte) 2;
                    return;
                }
                return;
            }
            int size = !containsKey ? ChatAttachAlertPhotoLayout.T1.size() : -1;
            if ((eVar instanceof zv1) && u22Var.X2) {
                li8Var.e(size, z2, true);
            } else {
                li8Var.e(-1, z2, true);
            }
            chatAttachAlertPhotoLayout.e0(photoEntry, intValue);
            i72 i72Var2 = chatAttachAlertPhotoLayout.M;
            if (i72Var == i72Var2) {
                i72 i72Var3 = chatAttachAlertPhotoLayout.S;
                if (i72Var3.d && chatAttachAlertPhotoLayout.l1 == chatAttachAlertPhotoLayout.m1) {
                    intValue++;
                }
                if (i72Var3.f && intValue >= chatAttachAlertPhotoLayout.X0) {
                    intValue++;
                }
                i72Var3.g(intValue);
            } else {
                i72Var2.g(intValue);
            }
            u22Var.m1(containsKey ? 2 : 1);
            li8Var2.setHasSpoiler(photoEntry.M);
            li8Var2.setHighQuality(photoEntry.c());
            li8Var2.j(photoEntry.N, hashMap.size() > 1);
        }
    }

    @Override // bl9
    public final void call() {
        IStartCarApp iStartCarApp = (IStartCarApp) this.b;
        Intent intent = (Intent) this.c;
        int i = CarAppNotificationBroadcastReceiver.a;
        iStartCarApp.startCarApp(intent);
    }

    @Override // eh9
    public final void d() {
        zv1 zv1Var = (zv1) this.b;
        ((x45) this.c).g();
        zv1Var.N7();
    }

    @Override // rh9
    public final boolean e(int i, View view) {
        return ((wh1) this.b).J0((Context) this.c, view, i);
    }

    @Override // b32
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        cqc cqcVar = (cqc) this.b;
        l51 l51Var = (l51) this.c;
        if (!arrayList.isEmpty()) {
            cqcVar.a(new ur8((fc7) arrayList.get(0)));
        }
        l51Var.V(true);
    }

    @Override // ypc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        m51 m51Var = (m51) this.b;
        View view = (View) this.c;
        m51Var.x = false;
        bm.r(m51Var.e);
        h51 h51Var = m51Var.n;
        m51Var.y = document;
        h51Var.setSticker(document);
        ((gxb) view).setValueSticker(document);
        m51Var.g0(true);
    }

    @Override // fd0
    public final void h(nd0 nd0Var) {
        yg1 yg1Var = (yg1) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        int ordinal = nd0Var.ordinal();
        if (ordinal == 0) {
            yg1Var.a(user);
            return;
        }
        if (ordinal == 3) {
            ch1 ch1Var = yg1Var.a;
            if (user != null) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                e eVar = ch1Var.n;
                if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                    eVar.presentFragment(new zv1(bundle));
                }
            }
        }
    }

    @Override // u9
    public final void i(Object obj) {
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

    @Override // oe9
    public final void j(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        qq1 qq1Var = (qq1) this.b;
        fc7 fc7Var = (fc7) this.c;
        zv1 zv1Var = qq1Var.p;
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("report_reaction_message_id", fc7Var.i1());
        bundle.putLong("report_reaction_from_dialog_id", zv1Var.m6);
        zv1Var.presentFragment(new ProfileActivity(bundle, null));
        zv1Var.L5(true);
    }

    @Override // f66
    public final void l(Exception exc) {
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.b;
        AtomicReference atomicReference = (AtomicReference) this.c;
        zf4.d("mlkit: failed to detect language in message");
        atomicBoolean.set(false);
        if (atomicReference.get() != null) {
            ((Runnable) atomicReference.get()).run();
            atomicReference.set(null);
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        xv1 xv1Var = (xv1) this.b;
        cp7 cp7Var = (cp7) this.c;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = (Bitmap) pair.second;
            e24 e24Var = xv1Var.f;
            if (e24Var == null || longValue != e24Var.h(xv1Var.j ? 1 : 0) || bitmap == null) {
                return;
            }
            cp7Var.I = bitmap;
            cp7Var.i();
        }
    }

    @Override // vm7
    public final void p(boolean z) {
        qr1 qr1Var = (qr1) this.b;
        long j = ((TLRPC.User) this.c).id;
        zv1 zv1Var = qr1Var.b;
        long j2 = zv1Var.t4;
        if (j != j2) {
            return;
        }
        zv1Var.Ga(j2, false);
    }

    @Override // im3
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, scc sccVar) {
        m71 m71Var = (m71) this.b;
        om3 om3Var2 = (om3) this.c;
        ArrayList arrayList2 = m71Var.c;
        om3Var2.finishFragment();
        d71 d71Var = null;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean z3 = true;
            if (i4 >= arrayList.size()) {
                break;
            }
            int i5 = 0;
            while (true) {
                if (i5 >= m71Var.d.size()) {
                    z3 = false;
                    break;
                }
                if (((d71) m71Var.d.get(i5)).a == ((dn7) arrayList.get(i4)).a) {
                    d71Var = (d71) m71Var.d.get(i5);
                    break;
                }
                i5++;
            }
            if (!z3) {
                int i6 = m71Var.getMessagesController().k4.c(m71Var.e) == 2 ? 3 : 2;
                ArrayList arrayList3 = m71Var.d;
                d71 d71Var2 = new d71(((dn7) arrayList.get(i4)).a, i6);
                arrayList3.add(d71Var2);
                d71Var = d71Var2;
            }
            i4++;
        }
        m71Var.getMessagesController().k4.h(m71Var.e, m71Var.d);
        m71Var.Z();
        if (d71Var != null) {
            int i7 = 0;
            while (true) {
                if (i7 < arrayList2.size()) {
                    if (((l71) arrayList2.get(i7)).c != null && ((l71) arrayList2.get(i7)).c.a == d71Var.a) {
                        i3 = i7;
                        break;
                    }
                    i7++;
                } else {
                    break;
                }
            }
            m71Var.b.B0(i3);
            bm.h3(new f41(m71Var, d71Var, (byte) 4), 150L);
        }
        return true;
    }

    @Override // org.telegram.tgnet.RequestDelegateTimestamp
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        String str;
        u01 u01Var;
        u01 u01Var2;
        o11 o11Var = (o11) this.b;
        v01 v01Var = (v01) this.c;
        if (tLObject instanceof TLRPC.TL_upload_file) {
            TLRPC.TL_upload_file tL_upload_file = (TLRPC.TL_upload_file) tLObject;
            NativeByteBuffer nativeByteBuffer = tL_upload_file.bytes;
            int limit = nativeByteBuffer != null ? nativeByteBuffer.limit() : 0;
            byte[] bArr = new byte[limit];
            if (limit > 0) {
                tL_upload_file.bytes.position(0);
                tL_upload_file.bytes.readBytes(bArr, false);
            }
            u01Var2 = new u01(j, bArr, 0, limit);
        } else {
            if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                u01Var = new u01(j, null, 1, 0);
            } else {
                if (tL_error == null || (str = tL_error.text) == null) {
                    str = "";
                }
                if (str.startsWith("FLOOD_WAIT") || "TIME_TOO_BIG".equals(str)) {
                    u01Var = new u01(j, null, 1, 0);
                } else if ("GROUPCALL_JOIN_MISSING".equals(str)) {
                    u01Var2 = new u01(0L, null, 3, 0);
                } else {
                    u01Var = new u01(j, null, 2, 0);
                }
            }
            u01Var2 = u01Var;
        }
        o11Var.e.execute(new d40(v01Var, u01Var2, (byte) 28));
    }

    @Override // im3
    public final boolean t(om3 om3Var) {
        return false;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ((t51) obj2).f0((TL_account.TL_businessChatLink) obj);
                break;
            case 6:
                s11.q(((fh1) obj2).getParentActivity(), (String) obj, true);
                break;
            case 9:
                ((wh1) obj2).H0((TL_payments.connectedBotStarRef) obj);
                break;
            default:
                ((pj1) obj2).e0((TLRPC.Chat) obj);
                break;
        }
    }

    @Override // ku5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        n72 n72Var = (n72) this.b;
        xv6 xv6Var = (xv6) this.c;
        if (z && !z2 && xv6Var.M && n72Var.d.m() == null) {
            if (n72Var.d.m() != null && !n72Var.d.m().isRecycled()) {
                n72Var.d.m().recycle();
                n72Var.d.e0(null);
            }
            n72Var.d.d0(Utilities.D(imageReceiver.m(), false));
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ n11(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ku5
    public final void o(ImageReceiver imageReceiver) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }

    @Override // ku5
    public final void G(int i, Drawable drawable) {
    }
}
