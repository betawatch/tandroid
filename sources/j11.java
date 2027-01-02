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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class j11 implements RequestDelegateTimestamp, tjf, te, xj3, ya9, u9, rd0, q79, dd7, qk, o06, e79, v49, yf7, ResultCallback, kl5, pa8, zo5, m12 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j11(jg1 jg1Var, nb2 nb2Var, w8d w8dVar) {
        this.a = (byte) 7;
        this.b = jg1Var;
        this.c = w8dVar;
    }

    @Override // u9
    public final void H(Object obj) {
        CarAppPermissionActivity carAppPermissionActivity = (CarAppPermissionActivity) this.b;
        IOnRequestPermissionsListener iOnRequestPermissionsListener = (IOnRequestPermissionsListener) this.c;
        int i = CarAppPermissionActivity.N;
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

    @Override // xj3
    public final boolean I() {
        return false;
    }

    @Override // kl5
    public final boolean a(MotionEvent motionEvent, w35 w35Var) {
        Location location;
        k42 k42Var = (k42) this.b;
        ave aveVar = (ave) this.c;
        ImageView imageView = k42Var.M;
        Property property = View.TRANSLATION_Y;
        ImageView imageView2 = k42Var.m0;
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            k42Var.s0();
        }
        if (motionEvent.getAction() == 0) {
            AnimatorSet animatorSet = k42Var.v0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            k42Var.v0 = animatorSet2;
            animatorSet2.setDuration(200L);
            k42Var.v0.playTogether(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, k42Var.E0 - pm.M(10.0f)));
            k42Var.v0.start();
        } else if (motionEvent.getAction() == 1) {
            AnimatorSet animatorSet3 = k42Var.v0;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            k42Var.e0 = 0.0f;
            AnimatorSet animatorSet4 = new AnimatorSet();
            k42Var.v0 = animatorSet4;
            animatorSet4.setDuration(200L);
            k42Var.v0.playTogether(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, k42Var.E0));
            k42Var.v0.start();
        }
        if (motionEvent.getAction() == 2) {
            if (!k42Var.G0) {
                int i = eve.dj;
                fwe.s(imageView, i, aveVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTag(Integer.valueOf(i));
                k42Var.G0 = true;
            }
            t35 t35Var = k42Var.b0;
            if (t35Var != null && (location = k42Var.D0) != null) {
                location.setLatitude(((ll5) t35Var.d().b).a);
                k42Var.D0.setLongitude(((ll5) k42Var.b0.d().b).b);
            }
            k42Var.i0.L(k42Var.D0);
        }
        return w35Var.a(motionEvent).booleanValue();
    }

    @Override // e79
    public final void b() {
        ku1 ku1Var = (ku1) this.b;
        ((n15) this.c).g();
        ku1Var.Y7();
    }

    @Override // dd7
    public final boolean c(bvb bvbVar) {
        ((ku1) this.b).a9((Context) this.c, bvbVar);
        return false;
    }

    @Override // ya9
    public final void call() {
        IStartCarApp iStartCarApp = (IStartCarApp) this.b;
        Intent intent = (Intent) this.c;
        int i = CarAppNotificationBroadcastReceiver.a;
        iStartCarApp.startCarApp(intent);
    }

    @Override // pa8
    public final void d(qa8 qa8Var) {
        jlb jlbVar;
        p52 p52Var = (p52) this.b;
        qa8 qa8Var2 = (qa8) this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = p52Var.y;
        boolean z = chatAttachAlertPhotoLayout.K0;
        f12 f12Var = chatAttachAlertPhotoLayout.d;
        if (z) {
            byte b = f12Var.c2;
            e eVar = f12Var.n1;
            if (b != 0 || f12Var.L0) {
                return;
            }
            int intValue = ((Integer) qa8Var.getTag()).intValue();
            vp6 photoEntry = qa8Var.getPhotoEntry();
            if (chatAttachAlertPhotoLayout.o0(photoEntry)) {
                return;
            }
            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
            if (hashMap.size() + 1 > chatAttachAlertPhotoLayout.E0()) {
                new d41(f12Var.B2, chatAttachAlertPhotoLayout.c).t(pm.X2(md6.G(eVar.getMessagesController().r4.z0.f(), "BusinessRepliesToastLimit", new Object[0])), null).j();
                return;
            }
            boolean containsKey = hashMap.containsKey(Integer.valueOf(photoEntry.C));
            boolean z2 = !containsKey;
            if (!containsKey && f12Var.Z2 >= 0 && hashMap.size() >= f12Var.Z2) {
                if (!f12Var.a3 || !(eVar instanceof ku1) || (jlbVar = ((ku1) eVar).e) == null || lc2.N(jlbVar) || !jlbVar.slowmode_enabled || chatAttachAlertPhotoLayout.d0 == 2) {
                    return;
                }
                sk.L(chatAttachAlertPhotoLayout.getContext(), md6.M0(2131744802, null), md6.M0(2131744795, null), null, null, chatAttachAlertPhotoLayout.c).o();
                if (chatAttachAlertPhotoLayout.d0 == 1) {
                    chatAttachAlertPhotoLayout.d0 = (byte) 2;
                    return;
                }
                return;
            }
            int size = !containsKey ? ChatAttachAlertPhotoLayout.W1.size() : -1;
            if ((eVar instanceof ku1) && f12Var.a3) {
                qa8Var.e(size, z2, true);
            } else {
                qa8Var.e(-1, z2, true);
            }
            chatAttachAlertPhotoLayout.e0(photoEntry, intValue);
            p52 p52Var2 = chatAttachAlertPhotoLayout.P;
            if (p52Var == p52Var2) {
                p52 p52Var3 = chatAttachAlertPhotoLayout.V;
                if (p52Var3.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                    intValue++;
                }
                if (p52Var3.f && intValue >= chatAttachAlertPhotoLayout.a1) {
                    intValue++;
                }
                p52Var3.g(intValue);
            } else {
                p52Var2.g(intValue);
            }
            f12Var.m1(containsKey ? 2 : 1);
            qa8Var2.setHasSpoiler(photoEntry.M);
            qa8Var2.setHighQuality(photoEntry.c());
            qa8Var2.j(photoEntry.N, hashMap.size() > 1);
        }
    }

    @Override // m12
    public final void e(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        xjf xjfVar = (xjf) this.b;
        f51 f51Var = (f51) this.c;
        if (!arrayList.isEmpty()) {
            xjfVar.a(new wj8((n57) arrayList.get(0)));
        }
        f51Var.V(true);
    }

    @Override // q79
    public final boolean f(int i, View view) {
        return ((gh1) this.b).Q0((Context) this.c, view, i);
    }

    @Override // v49
    public final void g(long j, lfc lfcVar) {
        zp1 zp1Var = (zp1) this.b;
        n57 n57Var = (n57) this.c;
        ku1 ku1Var = zp1Var.p;
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("report_reaction_message_id", n57Var.j1());
        bundle.putLong("report_reaction_from_dialog_id", ku1Var.q6);
        ku1Var.presentFragment(new ProfileActivity(bundle, null));
        ku1Var.T5(true);
    }

    @Override // tjf
    public final void h(Object obj, dsb dsbVar, Boolean bool) {
        g51 g51Var = (g51) this.b;
        View view = (View) this.c;
        g51Var.x = false;
        pm.r(g51Var.e);
        b51 b51Var = g51Var.n;
        g51Var.y = dsbVar;
        b51Var.setSticker(dsbVar);
        ((wre) view).setValueSticker(dsbVar);
        g51Var.m0(true);
    }

    @Override // rd0
    public final void i(yd0 yd0Var) {
        jg1 jg1Var = (jg1) this.b;
        w8d w8dVar = (w8d) this.c;
        int ordinal = yd0Var.ordinal();
        if (ordinal == 0) {
            jg1Var.a(w8dVar);
            return;
        }
        if (ordinal == 3) {
            ng1 ng1Var = jg1Var.a;
            if (w8dVar != null) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", w8dVar.id);
                e eVar = ng1Var.n;
                if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                    eVar.presentFragment(new ku1(bundle));
                }
            }
        }
    }

    @Override // o06
    public final void k(Exception exc) {
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.b;
        AtomicReference atomicReference = (AtomicReference) this.c;
        xc4.d("mlkit: failed to detect language in message");
        atomicBoolean.set(false);
        if (atomicReference.get() != null) {
            ((Runnable) atomicReference.get()).run();
            atomicReference.set(null);
        }
    }

    @Override // yf7
    public final void o(boolean z) {
        wq1 wq1Var = (wq1) this.b;
        long j = ((w8d) this.c).id;
        ku1 ku1Var = (ku1) wq1Var.c;
        long j2 = ku1Var.w4;
        if (j != j2) {
            return;
        }
        ku1Var.Sa(j2, false);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        iu1 iu1Var = (iu1) this.b;
        gi7 gi7Var = (gi7) this.c;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = (Bitmap) pair.second;
            oz3 oz3Var = iu1Var.f;
            if (oz3Var == null || longValue != oz3Var.i(iu1Var.j ? 1 : 0) || bitmap == null) {
                return;
            }
            gi7Var.I = bitmap;
            gi7Var.i();
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ((n51) obj2).m0((cib) obj);
                break;
            case 6:
                i4h.q(((pg1) obj2).getParentActivity(), (String) obj, true);
                break;
            case 8:
                ((gh1) obj2).O0((opb) obj);
                break;
            default:
                ((xi1) obj2).k0((jlb) obj);
                break;
        }
    }

    @Override // org.telegram.tgnet.RequestDelegateTimestamp
    public final void run(TLObject tLObject, bvb bvbVar, long j) {
        String str;
        q01 q01Var;
        q01 q01Var2;
        l11 l11Var = (l11) this.b;
        r01 r01Var = (r01) this.c;
        byte b = 0;
        if (tLObject instanceof jud) {
            jud judVar = (jud) tLObject;
            NativeByteBuffer nativeByteBuffer = judVar.bytes;
            int limit = nativeByteBuffer != null ? nativeByteBuffer.limit() : 0;
            byte[] bArr = new byte[limit];
            if (limit > 0) {
                judVar.bytes.position(0);
                judVar.bytes.readBytes(bArr, false);
            }
            q01Var2 = new q01(j, bArr, 0, limit);
        } else {
            if (tLObject instanceof kud) {
                q01Var = new q01(j, null, 1, 0);
            } else {
                if (bvbVar == null || (str = bvbVar.text) == null) {
                    str = "";
                }
                if (str.startsWith("FLOOD_WAIT") || "TIME_TOO_BIG".equals(str)) {
                    q01Var = new q01(j, null, 1, 0);
                } else if ("GROUPCALL_JOIN_MISSING".equals(str)) {
                    q01Var2 = new q01(0L, null, 3, 0);
                } else {
                    q01Var = new q01(j, null, 2, 0);
                }
            }
            q01Var2 = q01Var;
        }
        l11Var.e.execute(new k11(r01Var, q01Var2, b));
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, n6f n6fVar) {
        e71 e71Var = (e71) this.b;
        dk3 dk3Var2 = (dk3) this.c;
        ArrayList arrayList2 = e71Var.c;
        dk3Var2.finishFragment();
        w61 w61Var = null;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean z3 = true;
            if (i4 >= arrayList.size()) {
                break;
            }
            int i5 = 0;
            while (true) {
                if (i5 >= e71Var.d.size()) {
                    z3 = false;
                    break;
                }
                if (((w61) e71Var.d.get(i5)).a == ((gg7) arrayList.get(i4)).a) {
                    w61Var = (w61) e71Var.d.get(i5);
                    break;
                }
                i5++;
            }
            if (!z3) {
                int i6 = e71Var.getMessagesController().n4.c(e71Var.e) == 2 ? 3 : 2;
                ArrayList arrayList3 = e71Var.d;
                w61 w61Var2 = new w61(((gg7) arrayList.get(i4)).a, i6);
                arrayList3.add(w61Var2);
                w61Var = w61Var2;
            }
            i4++;
        }
        e71Var.getMessagesController().n4.h(e71Var.e, e71Var.d);
        e71Var.e0();
        if (w61Var != null) {
            int i7 = 0;
            while (true) {
                if (i7 < arrayList2.size()) {
                    if (((d71) arrayList2.get(i7)).c != null && ((d71) arrayList2.get(i7)).c.a == w61Var.a) {
                        i3 = i7;
                        break;
                    }
                    i7++;
                } else {
                    break;
                }
            }
            e71Var.b.B0(i3);
            pm.i3(new k11(e71Var, w61Var, (byte) 6), 150L);
        }
        return true;
    }

    @Override // xj3
    public final boolean w(dk3 dk3Var) {
        return false;
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        n57 threadMessage;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                ku1 ku1Var = (ku1) obj2;
                ku1Var.getSendMessagesHelper().q0(s6a.f((String) obj, ku1Var.q6, ku1Var.K5, ku1Var.q4, null, false, null, null, null, z, i, 0, null, false));
                ku1Var.e0.setFieldText("");
                ku1Var.M7(false);
                break;
            case 15:
                ku1 ku1Var2 = (ku1) obj2;
                ku1Var2.O6();
                u6a.X(ku1Var2.getAccountInstance(), (Uri) obj, ku1Var2.q6, ku1Var2.K5, ku1Var2.q4, null, ku1Var2.M5, z, i, ku1Var2.h7());
                break;
            case 18:
                wt1 wt1Var = (wt1) obj2;
                n57 n57Var = (n57) obj;
                if (z) {
                    wt1Var.a.getMessagesController().t(n57Var.k.id, i, pth.n(n57Var.k.peer_id), null, false);
                    break;
                }
                break;
            case 21:
                String str = (String) obj;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ((kf1) obj2).b;
                long j = chatActivityEnterView.I3;
                n57 n57Var2 = chatActivityEnterView.L3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                s6a f = s6a.f(str, j, n57Var2, threadMessage, null, false, null, null, null, z, i, i2, null, false);
                ku1 ku1Var3 = chatActivityEnterView.H3;
                f.K = ku1Var3 != null ? ku1Var3.h7() : null;
                f.Q = chatActivityEnterView.G8;
                u6a.B(chatActivityEnterView.U).q0(f);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.q0.c();
                qw1 qw1Var = chatActivityEnterView.N0;
                chatActivityEnterView.G8 = 0L;
                qw1Var.setEffect(0L);
                break;
            case 23:
                ((hx1) obj2).P((ya3) obj, z, i, i2);
                break;
            default:
                s62 s62Var = (s62) obj2;
                View view = (View) obj;
                if (z) {
                    s62Var.n0 = i;
                    s62Var.m0 = 0;
                    if (!(view instanceof wre)) {
                        s62Var.N.g(s62Var.X0);
                        break;
                    } else {
                        s62Var.j0((wre) view, true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        u52 u52Var = (u52) this.b;
        vp6 vp6Var = (vp6) this.c;
        if (z && !z2 && vp6Var.M && u52Var.d.m() == null) {
            if (u52Var.d.m() != null && !u52Var.d.m().isRecycled()) {
                u52Var.d.m().recycle();
                u52Var.d.e0(null);
            }
            u52Var.d.d0(Utilities.E(imageReceiver.m(), false));
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }

    public /* synthetic */ j11(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(bvb bvbVar) {
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
    }
}
