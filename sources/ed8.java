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
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ed8 implements NativeLifecycleLock.NativePointerCallable, lhb, re, vg8, OnFailureListener, ok, f05, tm3, n1b, b8f, CameraView.CameraViewDelegate, Continuation, ze9, lx3, yq9, gp7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ed8(aq8 aq8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, ArrayList arrayList) {
        this.a = (byte) 12;
        this.c = aq8Var;
        this.b = tL_messageMediaPoll;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        aq8 aq8Var = (aq8) this.c;
        switch (b) {
            case 11:
                iq8 iq8Var = aq8Var.a;
                iq8Var.i0.a((TLRPC.TL_messageMediaToDo) obj);
                iq8Var.finishFragment();
                break;
            default:
                iq8 iq8Var2 = aq8Var.a;
                iq8Var2.i0.a((TLRPC.TL_messageMediaPoll) obj);
                iq8Var2.finishFragment();
                break;
        }
    }

    @Override // tm3
    public final boolean K() {
        return false;
    }

    @Override // n1b
    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        q29 q29Var = (q29) this.c;
        q29Var.e.l.remove((dmc) this.b);
        q29Var.g(true);
        int i = q29Var.b;
        long e = b6f.h(i).e();
        loa loaVar = q29Var.a;
        if (j == e) {
            u41 b0 = u41.b0(loaVar.a);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = ki6.M0(2131752830, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            n41 O = b0.O(document, M0, ki6.a0(null, null, 2131752831, ss6.m(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
        } else {
            n41 O2 = u41.b0(loaVar.a).O(tL_starGiftUnique.getDocument(), ki6.M0(2131752828, null), ki6.a0(null, null, 2131752829, fj3.r(i, j)));
            O2.s = false;
            O2.j();
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.z0.c(true);
        }
    }

    @Override // gp7
    public final void b(Canvas canvas) {
        ys9 ys9Var = (ys9) this.c;
        View view = (View) this.b;
        et9 et9Var = ys9Var.c0;
        AtomicReference atomicReference = et9Var.H;
        StaticLayout staticLayout = et9Var.b;
        ArrayList arrayList = et9Var.x;
        pxa.g(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        nn.drawAnimatedEmojis(canvas, et9Var.b, et9Var.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override // lhb
    public final void c(aib aibVar, boolean z, boolean z2, boolean z3, boolean z4, p5c p5cVar, int i, oeb oebVar, ghb ghbVar) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                bf8 bf8Var = (bf8) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                eae eaeVar = new eae();
                eaeVar.peer = gj7.w1(bf8Var.g2).n1(storyItem.dialogId);
                eaeVar.id = storyItem.id;
                eaeVar.flags |= 4;
                eaeVar.privacy_rules = aibVar.b;
                ConnectionsManager.getInstance(bf8Var.g2).sendRequest(eaeVar, new rv0((Object) bf8Var, (Object) oebVar, (Object) storyItem, (Object) aibVar, (byte) 15));
                break;
            default:
                we8 we8Var = (we8) obj2;
                cib cibVar = (cib) obj;
                bf8 bf8Var2 = we8Var.x;
                af8 af8Var = bf8Var2.s1;
                TL_stories.StoryItem storyItem2 = af8Var.a;
                if ((storyItem2 != null && storyItem2.pinned) != z3) {
                    gj7.w1(bf8Var2.g2).S1().r0(bf8Var2.f1, bf8Var2.Z0, z3, null);
                }
                TL_stories.StoryItem storyItem3 = af8Var.a;
                if (storyItem3 != null) {
                    TLRPC.MessageMedia messageMedia = storyItem3.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        h4c h4cVar = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        y8e y8eVar = new y8e();
                        y8eVar.call = h4cVar;
                        y8eVar.messages_enabled = Boolean.valueOf(z);
                        y8eVar.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(bf8Var2.g2).sendRequest(y8eVar, new eh7(we8Var, cibVar, (byte) 9));
                        break;
                    }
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

    public final File d() {
        byte b = this.a;
        Object obj = this.b;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        switch (b) {
            case 7:
                Drawable[] drawableArr = PhotoViewer.i9;
                og4.I(photoViewer.X);
                return og4.M((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                og4.I(photoViewer.X);
                return og4.P((TLRPC.Message) obj, false, true);
        }
    }

    @Override // ze9
    public final void e(float f, float f2, int i, View view) {
        dmc dmcVar;
        nl9 nl9Var = (nl9) this.c;
        ml9 ml9Var = (ml9) this.b;
        d3f G = nl9Var.g2.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.StarGift) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                boolean z = G.s;
                byte b = 0;
                if (!TextUtils.isEmpty(starGift.gift_address) && nl9Var.f2 && !gj7.w1(nl9Var.a).r4.z.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nl9Var.K0, nl9Var.getContext());
                    alertDialog$Builder.a.V = ki6.M0(2131749658, null);
                    alertDialog$Builder.a.X = ki6.M0(2131749659, null);
                    h50.v(null, 2131747396, alertDialog$Builder, null);
                    return;
                }
                if (!z) {
                    ArrayList arrayList = ml9Var.c.l;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            dmcVar = null;
                            break;
                        }
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        dmcVar = (dmc) obj2;
                        if (dmcVar.gift == starGift) {
                            break;
                        }
                    }
                    if (dmcVar != null && dmcVar.can_craft_at > 0 && dmcVar.can_craft_at > ConnectionsManager.getInstance(nl9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nl9Var.getContext());
                        alertDialog$Builder2.a.V = ki6.M0(2131749618, null);
                        alertDialog$Builder2.a.X = nm.X2(ki6.a0(null, null, 2131749619, ki6.x(dmcVar.can_craft_at, true)));
                        h50.v(null, 2131747396, alertDialog$Builder2, null);
                        return;
                    }
                } else if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) G.H;
                    if (!d28.p(tL_starGiftUnique)) {
                        ze zeVar = new ze(3, null, nl9Var.getContext());
                        zeVar.r(400L);
                        long e = b6f.h(nl9Var.a).e();
                        vk vkVar = tL_starGiftUnique.resale_ton_only ? vk.b : vk.a;
                        o5b.u(nl9Var.a, vkVar).E(tL_starGiftUnique, e, null, true, new sb8(nl9Var, zeVar, vkVar, tL_starGiftUnique, e));
                        return;
                    }
                    if (nl9Var.Z1) {
                        return;
                    }
                    if (!gj7.w1(nl9Var.a).r4.C0.f) {
                        nl9Var.dismiss();
                        lza lzaVar = nl9Var.b2;
                        if (lzaVar != null) {
                            lzaVar.run();
                            return;
                        }
                        return;
                    }
                    ze zeVar2 = new ze(3, null, nl9Var.getContext());
                    d8f[] d8fVarArr = new d8f[1];
                    Context context = nl9Var.getContext();
                    int i3 = nl9Var.a;
                    wie wieVar = nl9Var.K0;
                    d28.d(context, i3, tL_starGiftUnique, 0L, null, true, wieVar, new jl9(nl9Var, zeVar2, b), new u41(nl9Var.c, wieVar), new kl9(nl9Var, d8fVarArr, tL_starGiftUnique), new kl9(nl9Var, tL_starGiftUnique, d8fVarArr), new qy8(d8fVarArr, (byte) 29), nl9Var.a2);
                    return;
                }
                nl9Var.c2.a(starGift);
                nl9Var.dismiss();
            }
        }
    }

    @Override // vg8
    public final void f(int i, int i2) {
        ug8 ug8Var = (ug8) this.c;
        vg8 vg8Var = (vg8) this.b;
        bv6 bv6Var = ug8Var.e;
        vg8Var.f(i, i2);
        TextView textView = ug8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() != null) {
            nm.r(bv6Var);
            nm.i3(bv6Var, 1000L);
            return;
        }
        AnimatorSet animatorSet = ug8Var.d;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        textView.setTag(1);
        AnimatorSet animatorSet2 = new AnimatorSet();
        ug8Var.d = animatorSet2;
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(ug8Var.a, (Property<TextView, Float>) property, 0.0f));
        ug8Var.d.setDuration(250L);
        ug8Var.d.setInterpolator(new DecelerateInterpolator());
        ug8Var.d.addListener(new gx7(ug8Var, (byte) 13));
        ug8Var.d.start();
    }

    @Override // b8f
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        s29 s29Var = (s29) this.c;
        v61 v61Var = (v61) this.b;
        View view = (View) obj2;
        long j = ((dmc) ((d3f) obj).H).gift.id;
        if (s29Var.k1 == j) {
            s29Var.k1 = 0L;
            j = 0;
        } else {
            s29Var.k1 = j;
        }
        v61Var.setEnabled(j != 0);
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof zb8) {
                    zb8 zb8Var = (zb8) childAt;
                    zb8Var.b(s29Var.k1 == zb8Var.getGiftId(), true);
                }
            }
        }
    }

    @Override // f05
    public final Object k(Object obj) {
        m82 m82Var = (m82) this.c;
        eu8 eu8Var = (eu8) this.b;
        PremiumPreviewFragment premiumPreviewFragment = ((fu8) m82Var.e).n;
        premiumPreviewFragment.r0.d(0, 0.0f, 0, eu8Var.getMeasuredWidth(), -eu8Var.getTier().h, premiumPreviewFragment.S);
        return premiumPreviewFragment.r0.f;
    }

    @Override // lx3
    public final void l() {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 26:
                ((jn9) obj2).i();
                ((in9) obj).T1();
                break;
            default:
                ut9 ut9Var = (ut9) obj2;
                xt9 xt9Var = (xt9) obj;
                qhc qhcVar = xt9Var.b;
                if (qhcVar != null) {
                    hee.d(qhcVar, xt9Var.a.getText());
                }
                up9 up9Var = ut9Var.I;
                if (up9Var != null && ut9Var.a != null) {
                    up9Var.a.f4();
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        y79 y79Var = (y79) this.c;
        ((CameraView) this.b).animate().alpha(1.0f).setDuration(180L).start();
        if (y79Var.c0 || y79Var.l0 || y79Var.p0) {
            return;
        }
        y79Var.l0 = true;
        y79Var.k0.postDelayed(y79Var.C0, 150L);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ei8 ei8Var = (ei8) this.c;
        Bitmap bitmap = (Bitmap) this.b;
        ei8Var.G0 = false;
        tg4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof zm7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && ei8Var.isAttachedToWindow()) {
            nm.i3(new nd8(ei8Var, bitmap, (byte) 3), 2000L);
        } else {
            ei8Var.H0 = true;
        }
    }

    @Override // yq9
    public final void run(long j) {
        jq9 jq9Var = (jq9) this.c;
        String str = (String) this.b;
        TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
        tL_inlineButtonTypeUserProfile.user_id = j;
        jq9Var.a(str, tL_inlineButtonTypeUserProfile);
    }

    @Override // tm3
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
        ku8 ku8Var = (ku8) this.c;
        String str = (String) this.b;
        ku8Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((wl7) arrayList.get(i3)).a;
            ku8Var.q1.getSendMessagesHelper().q0(tfa.c(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
        }
        zm3Var.finishFragment();
        xo0.h(j);
        return true;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ck9 ck9Var = (ck9) this.c;
        String str = (String) this.b;
        synchronized (ck9Var) {
            ((bu) ck9Var.c).remove(str);
        }
        return task;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        ArrayList arrayList;
        TLRPC.EncryptedChat encryptedChat;
        int i2;
        byte b = this.a;
        int i3 = 1;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 4:
                we8 we8Var = (we8) obj2;
                sg6 sg6Var = ((qkb) obj).E0;
                if (sg6Var == null) {
                    we8Var.x.o0();
                    break;
                } else if (!sg6Var.w) {
                    u7e u7eVar = new u7e();
                    u7eVar.call = sg6Var.f;
                    ConnectionsManager.getInstance(sg6Var.e).sendRequest(u7eVar, new pg6(sg6Var, (byte) 2));
                    sg6Var.h();
                    break;
                }
                break;
            case 9:
                PhotoViewer photoViewer = ((pj8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.k2((ArrayList) obj);
                break;
            case 10:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((pj8) obj2).b;
                nl8 nl8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.c7;
                ArrayList arrayList3 = photoViewer2.f7;
                ArrayList arrayList4 = photoViewer2.a7;
                ArrayList arrayList5 = photoViewer2.g7;
                ArrayList arrayList6 = photoViewer2.h7;
                if (!nl8Var.N()) {
                    photoViewer2.A(false, false);
                    break;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.R4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        xa7 xa7Var = (xa7) arrayList4.get(photoViewer2.R4);
                        if (xa7Var.C4()) {
                            photoViewer2.A(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(xa7Var.j1()));
                            }
                            if (!fj3.B(xa7.E0(xa7Var.k)) || xa7Var.k.random_id == 0) {
                                arrayList = null;
                                encryptedChat = null;
                            } else {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(xa7Var.k.random_id));
                                arrayList = arrayList8;
                                encryptedChat = gj7.w1(photoViewer2.X).c1(Integer.valueOf((int) (xa7.E0(xa7Var.k) & 4294967295L)));
                            }
                            gj7 w1 = gj7.w1(photoViewer2.X);
                            long E0 = xa7.E0(xa7Var.k);
                            int N1 = xa7.N1(xa7Var.k);
                            boolean z = zArr[0];
                            if (!xa7Var.r1) {
                                if (!xa7.q5(xa7Var.k)) {
                                    if (!xa7.n4(xa7Var.k)) {
                                        i2 = 0;
                                        w1.X(arrayList7, arrayList, encryptedChat, E0, N1, z, i2);
                                        break;
                                    } else {
                                        i3 = 5;
                                    }
                                } else {
                                    i3 = 9;
                                }
                            }
                            i2 = i3;
                            w1.X(arrayList7, arrayList, encryptedChat, E0, N1, z, i2);
                        }
                    }
                } else if (!arrayList6.isEmpty()) {
                    int i6 = photoViewer2.R4;
                    if (i6 >= 0 && i6 < arrayList6.size()) {
                        TLRPC.Message message = (TLRPC.Message) arrayList3.get(photoViewer2.R4);
                        if (message != null) {
                            ArrayList arrayList9 = new ArrayList();
                            arrayList9.add(Integer.valueOf(message.id));
                            gj7.w1(photoViewer2.X).X(arrayList9, null, null, xa7.E0(message), message.quick_reply_shortcut_id, true, 0);
                            yv7.f(photoViewer2.X).k(42, new Object[0]);
                        }
                        if (!photoViewer2.M0()) {
                            TLRPC.Photo photo = (TLRPC.Photo) arrayList6.get(photoViewer2.R4);
                            if (photo != null) {
                                f6c f6cVar = new f6c((byte) 0);
                                f6cVar.id = photo.id;
                                f6cVar.access_hash = photo.access_hash;
                                byte[] bArr = photo.file_reference;
                                f6cVar.file_reference = bArr;
                                if (bArr == null) {
                                    f6cVar.file_reference = new byte[0];
                                }
                                if (photoViewer2.B5 > 0) {
                                    gj7.w1(photoViewer2.X).k0(f6cVar);
                                }
                                xl7 b0 = xl7.b0(photoViewer2.X);
                                b0.a.b(new xj7(b0, photoViewer2.B5, photo.id, (byte) 0));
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
                                if (message == null) {
                                    yv7.f(photoViewer2.X).k(42, new Object[0]);
                                    break;
                                }
                            }
                        } else {
                            long j = photoViewer2.B5;
                            int i8 = photoViewer2.X;
                            if (j > 0) {
                                gj7.w1(i8).k0(null);
                            } else {
                                gj7.w1(i8).z(-photoViewer2.B5, null, null, null, null, 0.0d, null, null, null, null);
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
                x4e x4eVar = new x4e();
                boolean[] zArr2 = privacySettingsActivity.d0;
                x4eVar.credentials = zArr2[1];
                x4eVar.info = zArr2[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(x4eVar, new eh7(privacySettingsActivity, (xfe) obj, (byte) 13));
                break;
            case 17:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj2).T2((ni2[]) obj);
                break;
            default:
                qzc qzcVar = (qzc) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(qzcVar);
                ProfileActivity profileActivity = ((qz8) obj2).b;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getContactsController().i(arrayList10, true);
                qzcVar.contact = false;
                profileActivity.w4(false, false);
                break;
        }
    }

    @Override // tm3
    public final boolean w(zm3 zm3Var) {
        return false;
    }

    @Override // ze9
    public final boolean z(View view) {
        return false;
    }

    public /* synthetic */ ed8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // ze9
    public final void r(View view, float f, float f2) {
    }
}
