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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class l11 implements RequestDelegateTimestamp, ikc, td, rl3, eh9, t9, zc0, sd9, ch7, vj, p36, fd9, oa9, xj7, ResultCallback, io5, re8, xr5, i32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l11(vg1 vg1Var, qd2 qd2Var, TLRPC.User user) {
        this.a = (byte) 7;
        this.b = vg1Var;
        this.c = user;
    }

    @Override // vj
    public final void B(int i, int i2, boolean z) {
        k97 threadMessage;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                gw1 gw1Var = (gw1) obj2;
                gw1Var.getSendMessagesHelper().q0(tea.b((String) obj, gw1Var.l6, gw1Var.F5, gw1Var.m4, null, false, null, null, null, z, i, 0, null, false));
                gw1Var.a0.setFieldText("");
                gw1Var.D7(false);
                break;
            case 15:
                gw1 gw1Var2 = (gw1) obj2;
                gw1Var2.G6();
                vea.X(gw1Var2.getAccountInstance(), (Uri) obj, gw1Var2.l6, gw1Var2.F5, gw1Var2.m4, null, gw1Var2.H5, z, i, gw1Var2.X6());
                break;
            case 18:
                qv1 qv1Var = (qv1) obj2;
                k97 k97Var = (k97) obj;
                if (z) {
                    qv1Var.a.getMessagesController().t(k97Var.k.id, i, ai3.n(k97Var.k.peer_id), null, false);
                    break;
                }
                break;
            case 21:
                String str = (String) obj;
                ChatActivityEnterView chatActivityEnterView = ((zy1) obj2).a;
                long j = chatActivityEnterView.F3;
                k97 k97Var2 = chatActivityEnterView.I3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                tea b2 = tea.b(str, j, k97Var2, threadMessage, null, false, null, null, null, z, i, i2, null, false);
                gw1 gw1Var3 = chatActivityEnterView.E3;
                b2.K = gw1Var3 != null ? gw1Var3.X6() : null;
                b2.O = chatActivityEnterView.n7;
                vea.B(chatActivityEnterView.R).q0(b2);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.n0.c();
                iy1 iy1Var = chatActivityEnterView.K0;
                chatActivityEnterView.n7 = 0L;
                iy1Var.setEffect(0L);
                break;
            case 23:
                ((d02) obj2).M((kt4) obj, z, i, i2);
                break;
            default:
                t82 t82Var = (t82) obj2;
                View view = (View) obj;
                if (z) {
                    t82Var.k0 = i;
                    t82Var.j0 = 0;
                    if (!(view instanceof ksb)) {
                        t82Var.K.g(t82Var.U0);
                        break;
                    } else {
                        t82Var.i0((ksb) view, true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // rl3
    public final boolean F() {
        return false;
    }

    @Override // io5
    public final boolean a(MotionEvent motionEvent, z45 z45Var) {
        Location location;
        h62 h62Var = (h62) this.b;
        nvb nvbVar = (nvb) this.c;
        ImageView imageView = h62Var.J;
        Property property = View.TRANSLATION_Y;
        ImageView imageView2 = h62Var.j0;
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            h62Var.r0();
        }
        if (motionEvent.getAction() == 0) {
            AnimatorSet animatorSet = h62Var.s0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            h62Var.s0 = animatorSet2;
            animatorSet2.setDuration(200L);
            h62Var.s0.playTogether(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, h62Var.B0 - ul.M(10.0f)));
            h62Var.s0.start();
        } else if (motionEvent.getAction() == 1) {
            AnimatorSet animatorSet3 = h62Var.s0;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            h62Var.b0 = 0.0f;
            AnimatorSet animatorSet4 = new AnimatorSet();
            h62Var.s0 = animatorSet4;
            animatorSet4.setDuration(200L);
            h62Var.s0.playTogether(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, h62Var.B0));
            h62Var.s0.start();
        }
        if (motionEvent.getAction() == 2) {
            if (!h62Var.D0) {
                int i = svb.jj;
                qwb.s(imageView, i, nvbVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTag(Integer.valueOf(i));
                h62Var.D0 = true;
            }
            w45 w45Var = h62Var.V;
            if (w45Var != null && (location = h62Var.A0) != null) {
                location.setLatitude(((jo5) w45Var.d().b).a);
                h62Var.A0.setLongitude(((jo5) h62Var.V.d().b).b);
            }
            h62Var.f0.L(h62Var.A0);
        }
        return z45Var.a(motionEvent).booleanValue();
    }

    @Override // ch7
    public final boolean b(TLRPC.TL_error tL_error) {
        ((gw1) this.b).P8((Context) this.c, tL_error);
        return false;
    }

    @Override // re8
    public final void c(se8 se8Var) {
        TLRPC.Chat chat;
        m72 m72Var = (m72) this.b;
        se8 se8Var2 = (se8) this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = m72Var.x;
        boolean z = chatAttachAlertPhotoLayout.H0;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (z) {
            byte b = b32Var.Z1;
            e eVar = b32Var.k1;
            if (b != 0 || b32Var.I0) {
                return;
            }
            int intValue = ((Integer) se8Var.getTag()).intValue();
            ct6 photoEntry = se8Var.getPhotoEntry();
            if (chatAttachAlertPhotoLayout.m0(photoEntry)) {
                return;
            }
            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
            if (hashMap.size() + 1 > chatAttachAlertPhotoLayout.y0()) {
                new h41(b32Var.y2, chatAttachAlertPhotoLayout.c).t(ul.U2(fg6.G(eVar.getMessagesController().n4.s0.f(), "BusinessRepliesToastLimit", new Object[0])), null).j();
                return;
            }
            boolean containsKey = hashMap.containsKey(Integer.valueOf(photoEntry.C));
            boolean z2 = !containsKey;
            if (!containsKey && b32Var.W2 >= 0 && hashMap.size() >= b32Var.W2) {
                if (!b32Var.X2 || !(eVar instanceof gw1) || (chat = ((gw1) eVar).e) == null || se2.N(chat) || !chat.slowmode_enabled || chatAttachAlertPhotoLayout.a0 == 2) {
                    return;
                }
                xj.L(chatAttachAlertPhotoLayout.getContext(), fg6.M0(2131744983, null), fg6.M0(2131744976, null), null, null, chatAttachAlertPhotoLayout.c).o();
                if (chatAttachAlertPhotoLayout.a0 == 1) {
                    chatAttachAlertPhotoLayout.a0 = (byte) 2;
                    return;
                }
                return;
            }
            int size = !containsKey ? ChatAttachAlertPhotoLayout.M1.size() : -1;
            if ((eVar instanceof gw1) && b32Var.X2) {
                se8Var.c(size, z2, true);
            } else {
                se8Var.c(-1, z2, true);
            }
            chatAttachAlertPhotoLayout.e0(photoEntry, intValue);
            m72 m72Var2 = chatAttachAlertPhotoLayout.M;
            if (m72Var == m72Var2) {
                m72 m72Var3 = chatAttachAlertPhotoLayout.S;
                if (m72Var3.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                    intValue++;
                }
                if (m72Var3.f && intValue >= chatAttachAlertPhotoLayout.Y0) {
                    intValue++;
                }
                m72Var3.g(intValue);
            } else {
                m72Var2.g(intValue);
            }
            b32Var.m1(containsKey ? 2 : 1);
            se8Var2.setHasSpoiler(photoEntry.M);
            se8Var2.setHighQuality(photoEntry.c());
            se8Var2.g(photoEntry.N, hashMap.size() > 1);
        }
    }

    @Override // eh9
    public final void call() {
        IStartCarApp iStartCarApp = (IStartCarApp) this.b;
        Intent intent = (Intent) this.c;
        int i = CarAppNotificationBroadcastReceiver.a;
        iStartCarApp.startCarApp(intent);
    }

    @Override // sd9
    public final boolean d(int i, View view) {
        return ((uh1) this.b).I0((Context) this.c, view, i);
    }

    @Override // fd9
    public final void e() {
        gw1 gw1Var = (gw1) this.b;
        ((t25) this.c).g();
        gw1Var.P7();
    }

    @Override // i32
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        mkc mkcVar = (mkc) this.b;
        j51 j51Var = (j51) this.c;
        if (!arrayList.isEmpty()) {
            mkcVar.a(new bo8((k97) arrayList.get(0)));
        }
        j51Var.W(true);
    }

    @Override // ikc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        k51 k51Var = (k51) this.b;
        View view = (View) this.c;
        k51Var.x = false;
        ul.r(k51Var.e);
        f51 f51Var = k51Var.n;
        k51Var.y = document;
        f51Var.setSticker(document);
        ((ksb) view).setValueSticker(document);
        k51Var.g0(true);
    }

    @Override // oa9
    public final void h(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        qq1 qq1Var = (qq1) this.b;
        k97 k97Var = (k97) this.c;
        gw1 gw1Var = qq1Var.p;
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("report_reaction_message_id", k97Var.f1());
        bundle.putLong("report_reaction_from_dialog_id", gw1Var.l6);
        gw1Var.presentFragment(new ProfileActivity(bundle, null));
        gw1Var.M5(true);
    }

    @Override // xj7
    public final void i(boolean z) {
        vr1 vr1Var = (vr1) this.b;
        long j = ((TLRPC.User) this.c).id;
        gw1 gw1Var = vr1Var.b;
        long j2 = gw1Var.s4;
        if (j != j2) {
            return;
        }
        gw1Var.Ha(j2, false);
    }

    @Override // t9
    public final void j(Object obj) {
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

    @Override // zc0
    public final void k(hd0 hd0Var) {
        vg1 vg1Var = (vg1) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        int ordinal = hd0Var.ordinal();
        if (ordinal == 0) {
            vg1Var.a(user);
            return;
        }
        if (ordinal == 3) {
            ah1 ah1Var = vg1Var.a;
            if (user != null) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                e eVar = ah1Var.n;
                if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                    eVar.presentFragment(new gw1(bundle));
                }
            }
        }
    }

    @Override // p36
    public final void n(Exception exc) {
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.b;
        AtomicReference atomicReference = (AtomicReference) this.c;
        if4.d("mlkit: failed to detect language in message");
        atomicBoolean.set(false);
        if (atomicReference.get() != null) {
            ((Runnable) atomicReference.get()).run();
            atomicReference.set(null);
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        ew1 ew1Var = (ew1) this.b;
        em7 em7Var = (em7) this.c;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = (Bitmap) pair.second;
            m14 m14Var = ew1Var.f;
            if (m14Var == null || longValue != m14Var.h(ew1Var.q ? 1 : 0) || bitmap == null) {
                return;
            }
            em7Var.I = bitmap;
            em7Var.h();
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ((r51) obj2).f0((TL_account.TL_businessChatLink) obj);
                break;
            case 6:
                q11.q(((dh1) obj2).getParentActivity(), (String) obj, true);
                break;
            case 9:
                ((uh1) obj2).G0((TL_payments.connectedBotStarRef) obj);
                break;
            default:
                ((nj1) obj2).g0((TLRPC.Chat) obj);
                break;
        }
    }

    @Override // org.telegram.tgnet.RequestDelegateTimestamp
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        String str;
        s01 s01Var;
        s01 s01Var2;
        m11 m11Var = (m11) this.b;
        t01 t01Var = (t01) this.c;
        if (tLObject instanceof TLRPC.TL_upload_file) {
            TLRPC.TL_upload_file tL_upload_file = (TLRPC.TL_upload_file) tLObject;
            NativeByteBuffer nativeByteBuffer = tL_upload_file.bytes;
            int limit = nativeByteBuffer != null ? nativeByteBuffer.limit() : 0;
            byte[] bArr = new byte[limit];
            if (limit > 0) {
                tL_upload_file.bytes.position(0);
                tL_upload_file.bytes.readBytes(bArr, false);
            }
            s01Var2 = new s01(j, bArr, 0, limit);
        } else {
            if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                s01Var = new s01(j, null, 1, 0);
            } else {
                if (tL_error == null || (str = tL_error.text) == null) {
                    str = "";
                }
                if (str.startsWith("FLOOD_WAIT") || "TIME_TOO_BIG".equals(str)) {
                    s01Var = new s01(j, null, 1, 0);
                } else if ("GROUPCALL_JOIN_MISSING".equals(str)) {
                    s01Var2 = new s01(0L, null, 3, 0);
                } else {
                    s01Var = new s01(j, null, 2, 0);
                }
            }
            s01Var2 = s01Var;
        }
        m11Var.e.execute(new c40(t01Var, s01Var2, (byte) 27));
    }

    @Override // rl3
    public final boolean s(xl3 xl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l7c l7cVar) {
        byte b;
        h71 h71Var = (h71) this.b;
        xl3 xl3Var2 = (xl3) this.c;
        ArrayList arrayList2 = h71Var.c;
        xl3Var2.finishFragment();
        y61 y61Var = null;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean z3 = true;
            if (i4 >= arrayList.size()) {
                break;
            }
            int i5 = 0;
            while (true) {
                if (i5 >= h71Var.d.size()) {
                    z3 = false;
                    break;
                }
                if (((y61) h71Var.d.get(i5)).a == ((fk7) arrayList.get(i4)).a) {
                    y61Var = (y61) h71Var.d.get(i5);
                    break;
                }
                i5++;
            }
            if (!z3) {
                b = h71Var.getMessagesController().k4.c(h71Var.e) != 2 ? (byte) 2 : (byte) 3;
                ArrayList arrayList3 = h71Var.d;
                y61 y61Var2 = new y61(((fk7) arrayList.get(i4)).a, b);
                arrayList3.add(y61Var2);
                y61Var = y61Var2;
            }
            i4++;
        }
        h71Var.getMessagesController().k4.h(h71Var.e, h71Var.d);
        h71Var.Z();
        if (y61Var != null) {
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((g71) arrayList2.get(i6)).c != null && ((g71) arrayList2.get(i6)).c.a == y61Var.a) {
                        i3 = i6;
                        break;
                    }
                    i6++;
                } else {
                    break;
                }
            }
            h71Var.b.z0(i3);
            ul.f3(new d41(h71Var, y61Var, b), 150L);
        }
        return true;
    }

    @Override // rl3
    public final boolean u(xl3 xl3Var) {
        return false;
    }

    @Override // xr5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        r72 r72Var = (r72) this.b;
        ct6 ct6Var = (ct6) this.c;
        if (z && !z2 && ct6Var.M && r72Var.d.n() == null) {
            if (r72Var.d.n() != null && !r72Var.d.n().isRecycled()) {
                r72Var.d.n().recycle();
                r72Var.d.g0(null);
            }
            r72Var.d.f0(Utilities.D(imageReceiver.n(), false));
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ l11(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }

    @Override // xr5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // xr5
    public final void D(int i, Drawable drawable) {
    }
}
