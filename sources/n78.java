// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.webrtc.AudioSource;
import org.webrtc.AudioTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.VideoSource;
import org.webrtc.VideoTrack;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class n78 implements NativeLifecycleLock.NativePointerCallable, s6b, te, ab8, OnFailureListener, qk, wv4, xj3, pra, vjf, CameraView.CameraViewDelegate, Continuation, p79, mu3, yi9, qj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n78(kn5 kn5Var, bfc bfcVar, ArrayList arrayList) {
        this.a = (byte) 12;
        this.c = kn5Var;
        this.b = bfcVar;
    }

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    @Override // xj3
    public final boolean I() {
        return false;
    }

    @Override // pra
    public final void a(kxc kxcVar, long j, boolean z) {
        uv8 uv8Var = (uv8) this.c;
        uv8Var.e.l.remove((btc) this.b);
        uv8Var.g(true);
        int i = uv8Var.b;
        long e = yhf.h(i).e();
        cfa cfaVar = uv8Var.a;
        if (j == e) {
            d41 b0 = d41.b0(cfaVar.a);
            dsb b = vci.b(kxcVar);
            String M0 = md6.M0(2131752830, null);
            StringBuilder sb = new StringBuilder();
            sb.append(kxcVar.title);
            sb.append(" #");
            w31 M = b0.M(b, M0, md6.a0(null, null, 2131752831, tm6.n(kxcVar.num, ',', sb)));
            M.s = false;
            M.j();
        } else {
            w31 M2 = d41.b0(cfaVar.a).M(vci.b(kxcVar), md6.M0(2131752828, null), md6.a0(null, null, 2131752829, pth.r(i, j)));
            M2.s = false;
            M2.j();
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.z0.c(true);
        }
    }

    @Override // qj7
    public final void b(Canvas canvas) {
        tk9 tk9Var = (tk9) this.c;
        View view = (View) this.b;
        zk9 zk9Var = tk9Var.c0;
        AtomicReference atomicReference = zk9Var.H;
        StaticLayout staticLayout = zk9Var.b;
        ArrayList arrayList = zk9Var.x;
        wna.g(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        pn.drawAnimatedEmojis(canvas, zk9Var.b, zk9Var.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override // s6b
    public final void c(h7b h7bVar, boolean z, boolean z2, boolean z3, boolean z4, r2c r2cVar, int i, l3b l3bVar, kqa kqaVar) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                f98 f98Var = (f98) obj2;
                i0d i0dVar = (i0d) obj;
                kme kmeVar = new kme();
                kmeVar.peer = rd7.w1(f98Var.g2).n1(i0dVar.dialogId);
                kmeVar.id = i0dVar.id;
                kmeVar.flags |= 4;
                kmeVar.privacy_rules = h7bVar.b;
                ConnectionsManager.getInstance(f98Var.g2).sendRequest(kmeVar, new cv0((Object) f98Var, (Object) l3bVar, (Object) i0dVar, (Object) h7bVar, (byte) 14));
                break;
            default:
                a98 a98Var = (a98) obj2;
                j7b j7bVar = (j7b) obj;
                f98 f98Var2 = a98Var.x;
                e98 e98Var = f98Var2.s1;
                i0d i0dVar2 = e98Var.a;
                if ((i0dVar2 != null && i0dVar2.pinned) != z3) {
                    rd7.w1(f98Var2.g2).S1().r0(f98Var2.f1, f98Var2.Z0, z3, null);
                }
                i0d i0dVar3 = e98Var.a;
                if (i0dVar3 != null && (kdi.a(i0dVar3) instanceof hfc)) {
                    j0c j0cVar = ((hfc) kdi.a(e98Var.a)).call;
                    ele eleVar = new ele();
                    eleVar.call = j0cVar;
                    eleVar.messages_enabled = Boolean.valueOf(z);
                    eleVar.send_paid_messages_stars = Long.valueOf(i);
                    ConnectionsManager.getInstance(f98Var2.g2).sendRequest(eleVar, new c87(a98Var, j7bVar, (byte) 10));
                    break;
                }
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        AudioTrack lambda$createAudioTrack$7;
        VideoTrack lambda$createVideoTrack$4;
        switch (this.a) {
            case 0:
                lambda$createAudioTrack$7 = PeerConnectionFactory.lambda$createAudioTrack$7((AudioSource) this.c, (String) this.b, j);
                return lambda$createAudioTrack$7;
            default:
                lambda$createVideoTrack$4 = PeerConnectionFactory.lambda$createVideoTrack$4((VideoSource) this.c, (String) this.b, j);
                return lambda$createVideoTrack$4;
        }
    }

    @Override // ab8
    public final void d(int i, int i2) {
        za8 za8Var = (za8) this.c;
        ab8 ab8Var = (ab8) this.b;
        ci6 ci6Var = za8Var.e;
        ab8Var.d(i, i2);
        TextView textView = za8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() != null) {
            pm.r(ci6Var);
            pm.i3(ci6Var, 1000L);
            return;
        }
        AnimatorSet animatorSet = za8Var.d;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        textView.setTag(1);
        AnimatorSet animatorSet2 = new AnimatorSet();
        za8Var.d = animatorSet2;
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(za8Var.a, (Property<TextView, Float>) property, 0.0f));
        za8Var.d.setDuration(250L);
        za8Var.d.setInterpolator(new DecelerateInterpolator());
        za8Var.d.addListener(new rr7(za8Var, (byte) 13));
        za8Var.d.start();
    }

    public final File e() {
        byte b = this.a;
        Object obj = this.b;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        switch (b) {
            case 7:
                Drawable[] drawableArr = PhotoViewer.m9;
                sc4.I(photoViewer.X);
                return sc4.M((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.m9;
                sc4.I(photoViewer.X);
                return sc4.P((a9c) obj, false, true);
        }
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        btc btcVar;
        yd9 yd9Var = (yd9) this.c;
        xd9 xd9Var = (xd9) this.b;
        zef G = yd9Var.g2.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof cwc) {
                cwc cwcVar = (cwc) obj;
                boolean z = G.s;
                if (!TextUtils.isEmpty(cwcVar.gift_address) && yd9Var.f2 && !rd7.w1(yd9Var.a).r4.z.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yd9Var.K0, yd9Var.getContext());
                    alertDialog$Builder.a.V = md6.M0(2131749658, null);
                    alertDialog$Builder.a.X = md6.M0(2131749659, null);
                    b50.v(null, 2131747363, alertDialog$Builder, null);
                    return;
                }
                if (!z) {
                    ArrayList arrayList = xd9Var.c.l;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            btcVar = null;
                            break;
                        }
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        btcVar = (btc) obj2;
                        if (btcVar.gift == cwcVar) {
                            break;
                        }
                    }
                    if (btcVar != null && btcVar.can_craft_at > 0 && btcVar.can_craft_at > ConnectionsManager.getInstance(yd9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(yd9Var.getContext());
                        alertDialog$Builder2.a.V = md6.M0(2131749618, null);
                        alertDialog$Builder2.a.X = pm.X2(md6.a0(null, null, 2131749619, md6.x(btcVar.can_craft_at, true)));
                        b50.v(null, 2131747363, alertDialog$Builder2, null);
                        return;
                    }
                } else if (cwcVar instanceof kxc) {
                    kxc kxcVar = (kxc) G.H;
                    if (!ww7.p(kxcVar)) {
                        bf bfVar = new bf(3, null, yd9Var.getContext());
                        bfVar.r(400L);
                        long e = yhf.h(yd9Var.a).e();
                        xk xkVar = kxcVar.resale_ton_only ? xk.b : xk.a;
                        nva.u(yd9Var.a, xkVar).E(kxcVar, e, null, true, new g68(yd9Var, bfVar, xkVar, kxcVar, e));
                        return;
                    }
                    if (yd9Var.Z1) {
                        return;
                    }
                    if (!rd7.w1(yd9Var.a).r4.D0.f) {
                        yd9Var.dismiss();
                        opa opaVar = yd9Var.b2;
                        if (opaVar != null) {
                            opaVar.run();
                            return;
                        }
                        return;
                    }
                    bf bfVar2 = new bf(3, null, yd9Var.getContext());
                    xjf[] xjfVarArr = new xjf[1];
                    Context context = yd9Var.getContext();
                    int i3 = yd9Var.a;
                    ave aveVar = yd9Var.K0;
                    ww7.d(context, i3, kxcVar, 0L, null, true, aveVar, new m55((Object) yd9Var, (Object) bfVar2, (byte) 29), new d41(yd9Var.c, aveVar), new vd9(yd9Var, xjfVarArr, kxcVar), new vd9(yd9Var, kxcVar, xjfVarArr), new xs8(xjfVarArr, (byte) 27), yd9Var.a2);
                    return;
                }
                yd9Var.c2.a(cwcVar);
                yd9Var.dismiss();
            }
        }
    }

    @Override // mu3
    public final void i() {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 26:
                ((mi4) obj2).c0();
                ((sf9) obj).t1();
                break;
            default:
                nl9 nl9Var = (nl9) obj2;
                ql9 ql9Var = (ql9) obj;
                dlc dlcVar = ql9Var.b;
                if (dlcVar != null) {
                    lqe.d(dlcVar, ql9Var.a.getText());
                }
                yh9 yh9Var = nl9Var.I;
                if (yh9Var != null && nl9Var.a != null) {
                    yh9Var.a.f4();
                    break;
                }
                break;
        }
    }

    @Override // wv4
    public final Object j(Object obj) {
        st stVar = (st) this.c;
        xn8 xn8Var = (xn8) this.b;
        PremiumPreviewFragment premiumPreviewFragment = ((yn8) stVar.e).n;
        premiumPreviewFragment.r0.d(0, 0.0f, 0, xn8Var.getMeasuredWidth(), -xn8Var.getTier().h, premiumPreviewFragment.S);
        return premiumPreviewFragment.r0.f;
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        wv8 wv8Var = (wv8) this.c;
        e61 e61Var = (e61) this.b;
        View view = (View) obj2;
        long j = ((btc) ((zef) obj).H).gift.id;
        if (wv8Var.k1 == j) {
            wv8Var.k1 = 0L;
            j = 0;
        } else {
            wv8Var.k1 = j;
        }
        e61Var.setEnabled(j != 0);
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof n68) {
                    n68 n68Var = (n68) childAt;
                    n68Var.b(wv8Var.k1 == n68Var.getGiftId(), true);
                }
            }
        }
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        a19 a19Var = (a19) this.c;
        ((CameraView) this.b).animate().alpha(1.0f).setDuration(180L).start();
        if (a19Var.c0 || a19Var.l0 || a19Var.p0) {
            return;
        }
        a19Var.l0 = true;
        a19Var.k0.postDelayed(a19Var.C0, 150L);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ic8 ic8Var = (ic8) this.c;
        Bitmap bitmap = (Bitmap) this.b;
        ic8Var.G0 = false;
        xc4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof jh7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && ic8Var.isAttachedToWindow()) {
            pm.i3(new j58(ic8Var, bitmap, (byte) 8), 2000L);
        } else {
            ic8Var.H0 = true;
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        ArrayList arrayList;
        eub eubVar;
        int i2;
        byte b = this.a;
        int i3 = 1;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 4:
                a98 a98Var = (a98) obj2;
                gb6 gb6Var = ((v9b) obj).E0;
                if (gb6Var == null) {
                    a98Var.x.o0();
                    break;
                } else if (!gb6Var.w) {
                    ake akeVar = new ake();
                    akeVar.call = gb6Var.f;
                    ConnectionsManager.getInstance(gb6Var.e).sendRequest(akeVar, new db6(gb6Var, (byte) 2));
                    gb6Var.h();
                    break;
                }
                break;
            case 9:
                PhotoViewer photoViewer = ((td8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.k2((ArrayList) obj);
                break;
            case 10:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((td8) obj2).b;
                qf8 qf8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.c7;
                ArrayList arrayList3 = photoViewer2.f7;
                ArrayList arrayList4 = photoViewer2.a7;
                ArrayList arrayList5 = photoViewer2.g7;
                ArrayList arrayList6 = photoViewer2.h7;
                if (!qf8Var.N()) {
                    photoViewer2.A(false, false);
                    break;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.R4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        n57 n57Var = (n57) arrayList4.get(photoViewer2.R4);
                        if (n57Var.D4()) {
                            photoViewer2.A(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(n57Var.j1()));
                            }
                            if (!pth.B(n57.E0(n57Var.k)) || n57Var.k.random_id == 0) {
                                arrayList = null;
                                eubVar = null;
                            } else {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(n57Var.k.random_id));
                                arrayList = arrayList8;
                                eubVar = rd7.w1(photoViewer2.X).c1(Integer.valueOf((int) (n57.E0(n57Var.k) & 4294967295L)));
                            }
                            rd7 w1 = rd7.w1(photoViewer2.X);
                            long E0 = n57.E0(n57Var.k);
                            int N1 = n57.N1(n57Var.k);
                            boolean z = zArr[0];
                            if (!n57Var.r1) {
                                if (!n57.r5(n57Var.k)) {
                                    if (!n57.o4(n57Var.k)) {
                                        i2 = 0;
                                        w1.X(arrayList7, arrayList, eubVar, E0, N1, z, i2);
                                        break;
                                    } else {
                                        i3 = 5;
                                    }
                                } else {
                                    i3 = 9;
                                }
                            }
                            i2 = i3;
                            w1.X(arrayList7, arrayList, eubVar, E0, N1, z, i2);
                        }
                    }
                } else if (!arrayList6.isEmpty()) {
                    int i6 = photoViewer2.R4;
                    if (i6 >= 0 && i6 < arrayList6.size()) {
                        a9c a9cVar = (a9c) arrayList3.get(photoViewer2.R4);
                        if (a9cVar != null) {
                            ArrayList arrayList9 = new ArrayList();
                            arrayList9.add(Integer.valueOf(a9cVar.id));
                            rd7.w1(photoViewer2.X).X(arrayList9, null, null, n57.E0(a9cVar), a9cVar.quick_reply_shortcut_id, true, 0);
                            jq7.f(photoViewer2.X).k(42, new Object[0]);
                        }
                        if (!photoViewer2.M0()) {
                            TLRPC.Photo photo = (TLRPC.Photo) arrayList6.get(photoViewer2.R4);
                            if (photo != null) {
                                h3c h3cVar = new h3c((byte) 0);
                                h3cVar.id = photo.id;
                                h3cVar.access_hash = photo.access_hash;
                                byte[] bArr = photo.file_reference;
                                h3cVar.file_reference = bArr;
                                if (bArr == null) {
                                    h3cVar.file_reference = new byte[0];
                                }
                                if (photoViewer2.B5 > 0) {
                                    rd7.w1(photoViewer2.X).k0(h3cVar);
                                }
                                hg7 c0 = hg7.c0(photoViewer2.X);
                                c0.a.b(new ke7(c0, photoViewer2.B5, photo.id, (byte) 0));
                                arrayList2.remove(photoViewer2.R4);
                                photoViewer2.e7.remove(photoViewer2.R4);
                                photoViewer2.d7.remove(photoViewer2.R4);
                                arrayList3.remove(photoViewer2.R4);
                                arrayList6.remove(photoViewer2.R4);
                                if (arrayList2.isEmpty()) {
                                    photoViewer2.A(false, false);
                                } else {
                                    int i7 = photoViewer2.R4;
                                    if (i7 >= arrayList6.size()) {
                                        i7 = arrayList6.size() - 1;
                                    }
                                    photoViewer2.R4 = -1;
                                    photoViewer2.L1(i7);
                                }
                                if (a9cVar == null) {
                                    jq7.f(photoViewer2.X).k(42, new Object[0]);
                                    break;
                                }
                            }
                        } else {
                            long j = photoViewer2.B5;
                            int i8 = photoViewer2.X;
                            if (j > 0) {
                                rd7.w1(i8).k0(null);
                            } else {
                                rd7.w1(i8).z(-photoViewer2.B5, null, null, null, null, 0.0d, null, null, null, null);
                            }
                            photoViewer2.A(false, false);
                            break;
                        }
                    }
                } else if (!arrayList5.isEmpty() && photoViewer2.d != null) {
                    arrayList5.remove(photoViewer2.R4);
                    photoViewer2.d.A(photoViewer2.R4);
                    if (!arrayList5.isEmpty()) {
                        int i9 = photoViewer2.R4;
                        if (i9 >= arrayList5.size()) {
                            i9 = arrayList5.size() - 1;
                        }
                        photoViewer2.R4 = -1;
                        photoViewer2.L1(i9);
                        break;
                    } else {
                        photoViewer2.A(false, false);
                        break;
                    }
                }
                break;
            case 15:
                ((PrivacyControlActivity) obj2).F0();
                ((SharedPreferences) obj).edit().putBoolean("privacyAlertShowed", true).commit();
                break;
            case 16:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                dhe dheVar = new dhe();
                boolean[] zArr2 = privacySettingsActivity.d0;
                dheVar.credentials = zArr2[1];
                dheVar.info = zArr2[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(dheVar, new c87(privacySettingsActivity, (ase) obj, (byte) 14));
                break;
            case 17:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj2).T2((gg2[]) obj);
                break;
            default:
                w8d w8dVar = (w8d) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(w8dVar);
                ProfileActivity profileActivity = ((zs8) obj2).b;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getContactsController().i(arrayList10, true);
                w8dVar.contact = false;
                profileActivity.w4(false, false);
                break;
        }
    }

    @Override // yi9
    public final void run(long j) {
        yq yqVar = (yq) this.c;
        String str = (String) this.b;
        kxb kxbVar = new kxb();
        kxbVar.user_id = j;
        yqVar.e(str, kxbVar);
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, n6f n6fVar) {
        do8 do8Var = (do8) this.c;
        String str = (String) this.b;
        do8Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((gg7) arrayList.get(i3)).a;
            do8Var.q1.getSendMessagesHelper().q0(s6a.f(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
        }
        dk3Var.finishFragment();
        q3h.h(j);
        return true;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        u38 u38Var = (u38) this.c;
        String str = (String) this.b;
        synchronized (u38Var) {
            ((cu) u38Var.c).remove(str);
        }
        return task;
    }

    @Override // xj3
    public final boolean w(dk3 dk3Var) {
        return false;
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        kn5 kn5Var = (kn5) this.c;
        switch (b) {
            case 11:
                gk8 gk8Var = (gk8) kn5Var.b;
                gk8Var.i0.a((efc) obj);
                gk8Var.finishFragment();
                break;
            default:
                gk8 gk8Var2 = (gk8) kn5Var.b;
                gk8Var2.i0.a((bfc) obj);
                gk8Var2.finishFragment();
                break;
        }
    }

    public /* synthetic */ n78(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
    }
}
