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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q11 implements RequestDelegateTimestamp, clc, vd, vl3, hi9, t9, ed0, xe9, ji7, bk, v46, ke9, ub9, dl7, ResultCallback, mp5, wf8, bt5, m32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ q11(zg1 zg1Var, vd2 vd2Var, TLRPC.User user) {
        this.a = (byte) 7;
        this.b = zg1Var;
        this.c = user;
    }

    @Override // bk
    public final void A(int i, int i2, boolean z) {
        pa7 threadMessage;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                kw1 kw1Var = (kw1) obj2;
                kw1Var.getSendMessagesHelper().q0(ofa.b((String) obj, kw1Var.l6, kw1Var.F5, kw1Var.m4, null, false, null, null, null, z, i, 0, null, false));
                kw1Var.a0.setFieldText("");
                kw1Var.D7(false);
                break;
            case 15:
                kw1 kw1Var2 = (kw1) obj2;
                kw1Var2.G6();
                qfa.X(kw1Var2.getAccountInstance(), (Uri) obj, kw1Var2.l6, kw1Var2.F5, kw1Var2.m4, null, kw1Var2.H5, z, i, kw1Var2.X6());
                break;
            case 18:
                uv1 uv1Var = (uv1) obj2;
                pa7 pa7Var = (pa7) obj;
                if (z) {
                    uv1Var.a.getMessagesController().t(pa7Var.k.id, i, gi3.n(pa7Var.k.peer_id), null, false);
                    break;
                }
                break;
            case 21:
                String str = (String) obj;
                ChatActivityEnterView chatActivityEnterView = ((dz1) obj2).a;
                long j = chatActivityEnterView.F3;
                pa7 pa7Var2 = chatActivityEnterView.I3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                ofa b2 = ofa.b(str, j, pa7Var2, threadMessage, null, false, null, null, null, z, i, i2, null, false);
                kw1 kw1Var3 = chatActivityEnterView.E3;
                b2.K = kw1Var3 != null ? kw1Var3.X6() : null;
                b2.O = chatActivityEnterView.n7;
                qfa.B(chatActivityEnterView.R).q0(b2);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.n0.c();
                ny1 ny1Var = chatActivityEnterView.K0;
                chatActivityEnterView.n7 = 0L;
                ny1Var.setEffect(0L);
                break;
            case 23:
                ((h02) obj2).M((wr3) obj, z, i, i2);
                break;
            default:
                x82 x82Var = (x82) obj2;
                View view = (View) obj;
                if (z) {
                    x82Var.k0 = i;
                    x82Var.j0 = 0;
                    if (!(view instanceof gtb)) {
                        x82Var.K.g(x82Var.U0);
                        break;
                    } else {
                        x82Var.i0((gtb) view, true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // vl3
    public final boolean G() {
        return false;
    }

    @Override // mp5
    public final boolean a(MotionEvent motionEvent, d65 d65Var) {
        Location location;
        l62 l62Var = (l62) this.b;
        iwb iwbVar = (iwb) this.c;
        ImageView imageView = l62Var.J;
        Property property = View.TRANSLATION_Y;
        ImageView imageView2 = l62Var.j0;
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            l62Var.r0();
        }
        if (motionEvent.getAction() == 0) {
            AnimatorSet animatorSet = l62Var.s0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            l62Var.s0 = animatorSet2;
            animatorSet2.setDuration(200L);
            l62Var.s0.playTogether(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, l62Var.B0 - bm.M(10.0f)));
            l62Var.s0.start();
        } else if (motionEvent.getAction() == 1) {
            AnimatorSet animatorSet3 = l62Var.s0;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            l62Var.b0 = 0.0f;
            AnimatorSet animatorSet4 = new AnimatorSet();
            l62Var.s0 = animatorSet4;
            animatorSet4.setDuration(200L);
            l62Var.s0.playTogether(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, l62Var.B0));
            l62Var.s0.start();
        }
        if (motionEvent.getAction() == 2) {
            if (!l62Var.D0) {
                int i = nwb.jj;
                lxb.s(imageView, i, iwbVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTag(Integer.valueOf(i));
                l62Var.D0 = true;
            }
            a65 a65Var = l62Var.V;
            if (a65Var != null && (location = l62Var.A0) != null) {
                location.setLatitude(((np5) a65Var.d().b).a);
                l62Var.A0.setLongitude(((np5) l62Var.V.d().b).b);
            }
            l62Var.f0.L(l62Var.A0);
        }
        return d65Var.a(motionEvent).booleanValue();
    }

    @Override // bt5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        v72 v72Var = (v72) this.b;
        hu6 hu6Var = (hu6) this.c;
        if (z && !z2 && hu6Var.M && v72Var.d.n() == null) {
            if (v72Var.d.n() != null && !v72Var.d.n().isRecycled()) {
                v72Var.d.n().recycle();
                v72Var.d.g0(null);
            }
            v72Var.d.f0(Utilities.D(imageReceiver.n(), false));
        }
    }

    @Override // ji7
    public final boolean b(TLRPC.TL_error tL_error) {
        ((kw1) this.b).P8((Context) this.c, tL_error);
        return false;
    }

    @Override // wf8
    public final void c(xf8 xf8Var) {
        TLRPC.Chat chat;
        q72 q72Var = (q72) this.b;
        xf8 xf8Var2 = (xf8) this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = q72Var.x;
        boolean z = chatAttachAlertPhotoLayout.H0;
        f32 f32Var = chatAttachAlertPhotoLayout.d;
        if (z) {
            byte b = f32Var.Z1;
            e eVar = f32Var.k1;
            if (b != 0 || f32Var.I0) {
                return;
            }
            int intValue = ((Integer) xf8Var.getTag()).intValue();
            hu6 photoEntry = xf8Var.getPhotoEntry();
            if (chatAttachAlertPhotoLayout.m0(photoEntry)) {
                return;
            }
            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
            if (hashMap.size() + 1 > chatAttachAlertPhotoLayout.y0()) {
                new m41(f32Var.y2, chatAttachAlertPhotoLayout.c).t(bm.V2(kh6.G(eVar.getMessagesController().n4.s0.f(), "BusinessRepliesToastLimit", new Object[0])), null).j();
                return;
            }
            boolean containsKey = hashMap.containsKey(Integer.valueOf(photoEntry.C));
            boolean z2 = !containsKey;
            if (!containsKey && f32Var.W2 >= 0 && hashMap.size() >= f32Var.W2) {
                if (!f32Var.X2 || !(eVar instanceof kw1) || (chat = ((kw1) eVar).e) == null || we2.N(chat) || !chat.slowmode_enabled || chatAttachAlertPhotoLayout.a0 == 2) {
                    return;
                }
                dk.L(chatAttachAlertPhotoLayout.getContext(), kh6.M0(2131744974, null), kh6.M0(2131744967, null), null, null, chatAttachAlertPhotoLayout.c).o();
                if (chatAttachAlertPhotoLayout.a0 == 1) {
                    chatAttachAlertPhotoLayout.a0 = (byte) 2;
                    return;
                }
                return;
            }
            int size = !containsKey ? ChatAttachAlertPhotoLayout.M1.size() : -1;
            if ((eVar instanceof kw1) && f32Var.X2) {
                xf8Var.c(size, z2, true);
            } else {
                xf8Var.c(-1, z2, true);
            }
            chatAttachAlertPhotoLayout.e0(photoEntry, intValue);
            q72 q72Var2 = chatAttachAlertPhotoLayout.M;
            if (q72Var == q72Var2) {
                q72 q72Var3 = chatAttachAlertPhotoLayout.S;
                if (q72Var3.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                    intValue++;
                }
                if (q72Var3.f && intValue >= chatAttachAlertPhotoLayout.Y0) {
                    intValue++;
                }
                q72Var3.g(intValue);
            } else {
                q72Var2.g(intValue);
            }
            f32Var.m1(containsKey ? 2 : 1);
            xf8Var2.setHasSpoiler(photoEntry.M);
            xf8Var2.setHighQuality(photoEntry.c());
            xf8Var2.g(photoEntry.N, hashMap.size() > 1);
        }
    }

    @Override // hi9
    public final void call() {
        IStartCarApp iStartCarApp = (IStartCarApp) this.b;
        Intent intent = (Intent) this.c;
        int i = CarAppNotificationBroadcastReceiver.a;
        iStartCarApp.startCarApp(intent);
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        return ((yh1) this.b).I0((Context) this.c, view, i);
    }

    @Override // ke9
    public final void e() {
        kw1 kw1Var = (kw1) this.b;
        ((y35) this.c).g();
        kw1Var.P7();
    }

    @Override // m32
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        glc glcVar = (glc) this.b;
        o51 o51Var = (o51) this.c;
        if (!arrayList.isEmpty()) {
            glcVar.a(new ip8((pa7) arrayList.get(0)));
        }
        o51Var.W(true);
    }

    @Override // dl7
    public final void g(boolean z) {
        as1 as1Var = (as1) this.b;
        long j = ((TLRPC.User) this.c).id;
        kw1 kw1Var = as1Var.b;
        long j2 = kw1Var.s4;
        if (j != j2) {
            return;
        }
        kw1Var.Ha(j2, false);
    }

    @Override // ed0
    public final void h(md0 md0Var) {
        zg1 zg1Var = (zg1) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        int ordinal = md0Var.ordinal();
        if (ordinal == 0) {
            zg1Var.a(user);
            return;
        }
        if (ordinal == 3) {
            eh1 eh1Var = zg1Var.a;
            if (user != null) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                e eVar = eh1Var.n;
                if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                    eVar.presentFragment(new kw1(bundle));
                }
            }
        }
    }

    @Override // ub9
    public final void i(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        vq1 vq1Var = (vq1) this.b;
        pa7 pa7Var = (pa7) this.c;
        kw1 kw1Var = vq1Var.p;
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("report_reaction_message_id", pa7Var.f1());
        bundle.putLong("report_reaction_from_dialog_id", kw1Var.l6);
        kw1Var.presentFragment(new ProfileActivity(bundle, null));
        kw1Var.M5(true);
    }

    @Override // clc
    public final void j(Object obj, TLRPC.Document document, Boolean bool) {
        p51 p51Var = (p51) this.b;
        View view = (View) this.c;
        p51Var.x = false;
        bm.r(p51Var.e);
        k51 k51Var = p51Var.n;
        p51Var.y = document;
        k51Var.setSticker(document);
        ((gtb) view).setValueSticker(document);
        p51Var.g0(true);
    }

    @Override // v46
    public final void l(Exception exc) {
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.b;
        AtomicReference atomicReference = (AtomicReference) this.c;
        mf4.d("mlkit: failed to detect language in message");
        atomicBoolean.set(false);
        if (atomicReference.get() != null) {
            ((Runnable) atomicReference.get()).run();
            atomicReference.set(null);
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ((w51) obj2).f0((TL_account.TL_businessChatLink) obj);
                break;
            case 6:
                v11.q(((hh1) obj2).getParentActivity(), (String) obj, true);
                break;
            case 9:
                ((yh1) obj2).G0((TL_payments.connectedBotStarRef) obj);
                break;
            default:
                ((rj1) obj2).g0((TLRPC.Chat) obj);
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        iw1 iw1Var = (iw1) this.b;
        kn7 kn7Var = (kn7) this.c;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = (Bitmap) pair.second;
            r14 r14Var = iw1Var.f;
            if (r14Var == null || longValue != r14Var.h(iw1Var.q ? 1 : 0) || bitmap == null) {
                return;
            }
            kn7Var.I = bitmap;
            kn7Var.h();
        }
    }

    @Override // t9
    public final void q(Object obj) {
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

    @Override // vl3
    public final boolean r(bm3 bm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f8c f8cVar) {
        m71 m71Var = (m71) this.b;
        bm3 bm3Var2 = (bm3) this.c;
        ArrayList arrayList2 = m71Var.c;
        bm3Var2.finishFragment();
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
                if (((d71) m71Var.d.get(i5)).a == ((ll7) arrayList.get(i4)).a) {
                    d71Var = (d71) m71Var.d.get(i5);
                    break;
                }
                i5++;
            }
            if (!z3) {
                int i6 = m71Var.getMessagesController().k4.c(m71Var.e) == 2 ? 3 : 2;
                ArrayList arrayList3 = m71Var.d;
                d71 d71Var2 = new d71(((ll7) arrayList.get(i4)).a, i6);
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
            m71Var.b.z0(i3);
            bm.g3(new i41(m71Var, d71Var, (byte) 4), 150L);
        }
        return true;
    }

    @Override // org.telegram.tgnet.RequestDelegateTimestamp
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        String str;
        x01 x01Var;
        x01 x01Var2;
        r11 r11Var = (r11) this.b;
        y01 y01Var = (y01) this.c;
        if (tLObject instanceof TLRPC.TL_upload_file) {
            TLRPC.TL_upload_file tL_upload_file = (TLRPC.TL_upload_file) tLObject;
            NativeByteBuffer nativeByteBuffer = tL_upload_file.bytes;
            int limit = nativeByteBuffer != null ? nativeByteBuffer.limit() : 0;
            byte[] bArr = new byte[limit];
            if (limit > 0) {
                tL_upload_file.bytes.position(0);
                tL_upload_file.bytes.readBytes(bArr, false);
            }
            x01Var2 = new x01(j, bArr, 0, limit);
        } else {
            if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                x01Var = new x01(j, null, 1, 0);
            } else {
                if (tL_error == null || (str = tL_error.text) == null) {
                    str = "";
                }
                if (str.startsWith("FLOOD_WAIT") || "TIME_TOO_BIG".equals(str)) {
                    x01Var = new x01(j, null, 1, 0);
                } else if ("GROUPCALL_JOIN_MISSING".equals(str)) {
                    x01Var2 = new x01(0L, null, 3, 0);
                } else {
                    x01Var = new x01(j, null, 2, 0);
                }
            }
            x01Var2 = x01Var;
        }
        r11Var.e.execute(new f40(y01Var, x01Var2, (byte) 28));
    }

    @Override // vl3
    public final boolean u(bm3 bm3Var) {
        return false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ q11(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // bt5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }

    @Override // bt5
    public final void z0(int i, Drawable drawable) {
    }
}
