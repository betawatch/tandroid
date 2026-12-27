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
import org.telegram.tgnet.tl.TL_iv;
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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hk8 implements NativeLifecycleLock.NativePointerCallable, zrb, ve, eo8, OnFailureListener, bl, f45, sp3, qbb, cge, CameraView.CameraViewDelegate, Continuation, en9, l04, gz9, wv7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hk8(kx8 kx8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, ArrayList arrayList) {
        this.a = (byte) 12;
        this.c = kx8Var;
        this.b = tL_messageMediaPoll;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        kx8 kx8Var = (kx8) this.c;
        switch (b) {
            case 11:
                sx8 sx8Var = kx8Var.a;
                sx8Var.i0.a((TLRPC.TL_messageMediaToDo) obj);
                sx8Var.finishFragment();
                break;
            default:
                sx8 sx8Var2 = kx8Var.a;
                sx8Var2.i0.a((TLRPC.TL_messageMediaPoll) obj);
                sx8Var2.finishFragment();
                break;
        }
    }

    @Override // sp3
    public final boolean I() {
        return false;
    }

    @Override // qbb
    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        la9 la9Var = (la9) this.c;
        la9Var.e.l.remove((TL_stars.SavedStarGift) this.b);
        la9Var.g(true);
        int i = la9Var.b;
        long e = aee.h(i).e();
        vxa vxaVar = la9Var.a;
        if (j == e) {
            w51 b0 = w51.b0(vxaVar.a);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = oo6.M0(2131752830, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            p51 O = b0.O(document, M0, oo6.a0(null, null, 2131752831, cz6.l(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
        } else {
            p51 O2 = w51.b0(vxaVar.a).O(tL_starGiftUnique.getDocument(), oo6.M0(2131752828, null), oo6.a0(null, null, 2131752829, cm3.r(i, j)));
            O2.s = false;
            O2.j();
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.z0.c(true);
        }
    }

    @Override // wv7
    public final void b(Canvas canvas) {
        g1a g1aVar = (g1a) this.c;
        View view = (View) this.b;
        m1a m1aVar = g1aVar.c0;
        AtomicReference atomicReference = m1aVar.H;
        StaticLayout staticLayout = m1aVar.b;
        ArrayList arrayList = m1aVar.x;
        s7b.g(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        ao.drawAnimatedEmojis(canvas, m1aVar.b, m1aVar.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override // zrb
    public final void c(osb osbVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, yob yobVar, ubb ubbVar) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                fm8 fm8Var = (fm8) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                wgd wgdVar = new wgd();
                wgdVar.peer = wp7.w1(fm8Var.g2).n1(storyItem.dialogId);
                wgdVar.id = storyItem.id;
                wgdVar.flags |= 4;
                wgdVar.privacy_rules = osbVar.b;
                ConnectionsManager.getInstance(fm8Var.g2).sendRequest(wgdVar, new rw0((Object) fm8Var, (Object) yobVar, (Object) storyItem, (Object) osbVar, (byte) 15));
                break;
            default:
                am8 am8Var = (am8) obj2;
                qsb qsbVar = (qsb) obj;
                fm8 fm8Var2 = am8Var.x;
                em8 em8Var = fm8Var2.s1;
                TL_stories.StoryItem storyItem2 = em8Var.a;
                if ((storyItem2 != null && storyItem2.pinned) != z3) {
                    wp7.w1(fm8Var2.g2).S1().r0(fm8Var2.f1, fm8Var2.Z0, z3, null);
                }
                TL_stories.StoryItem storyItem3 = em8Var.a;
                if (storyItem3 != null) {
                    TLRPC.MessageMedia messageMedia = storyItem3.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        qfd qfdVar = new qfd();
                        qfdVar.call = inputGroupCall;
                        qfdVar.messages_enabled = Boolean.valueOf(z);
                        qfdVar.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(fm8Var2.g2).sendRequest(qfdVar, new tn7(am8Var, qsbVar, (byte) 9));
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

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        TL_stars.SavedStarGift savedStarGift;
        ut9 ut9Var = (ut9) this.c;
        tt9 tt9Var = (tt9) this.b;
        zae G = ut9Var.g2.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.StarGift) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                boolean z = G.s;
                byte b = 0;
                if (!TextUtils.isEmpty(starGift.gift_address) && ut9Var.f2 && !wp7.w1(ut9Var.a).r4.z.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ut9Var.K0, ut9Var.getContext());
                    alertDialog$Builder.a.V = oo6.M0(2131749658, null);
                    alertDialog$Builder.a.X = oo6.M0(2131749659, null);
                    w50.v(null, 2131747396, alertDialog$Builder, null);
                    return;
                }
                if (!z) {
                    ArrayList arrayList = tt9Var.c.l;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            savedStarGift = null;
                            break;
                        }
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        savedStarGift = (TL_stars.SavedStarGift) obj2;
                        if (savedStarGift.gift == starGift) {
                            break;
                        }
                    }
                    if (savedStarGift != null && savedStarGift.can_craft_at > 0 && savedStarGift.can_craft_at > ConnectionsManager.getInstance(ut9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ut9Var.getContext());
                        alertDialog$Builder2.a.V = oo6.M0(2131749618, null);
                        alertDialog$Builder2.a.X = an.X2(oo6.a0(null, null, 2131749619, oo6.x(savedStarGift.can_craft_at, true)));
                        w50.v(null, 2131747396, alertDialog$Builder2, null);
                        return;
                    }
                } else if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) G.H;
                    if (!w88.p(tL_starGiftUnique)) {
                        df dfVar = new df(3, null, ut9Var.getContext());
                        dfVar.r(400L);
                        long e = aee.h(ut9Var.a).e();
                        il ilVar = tL_starGiftUnique.resale_ton_only ? il.b : il.a;
                        tfb.u(ut9Var.a, ilVar).E(tL_starGiftUnique, e, null, true, new wi8(ut9Var, dfVar, ilVar, tL_starGiftUnique, e));
                        return;
                    }
                    if (ut9Var.Z1) {
                        return;
                    }
                    if (!wp7.w1(ut9Var.a).r4.C0.f) {
                        ut9Var.dismiss();
                        n9b n9bVar = ut9Var.b2;
                        if (n9bVar != null) {
                            n9bVar.run();
                            return;
                        }
                        return;
                    }
                    df dfVar2 = new df(3, null, ut9Var.getContext());
                    ege[] egeVarArr = new ege[1];
                    Context context = ut9Var.getContext();
                    int i3 = ut9Var.a;
                    bqd bqdVar = ut9Var.K0;
                    w88.d(context, i3, tL_starGiftUnique, 0L, null, true, bqdVar, new qt9(ut9Var, dfVar2, b), new w51(ut9Var.c, bqdVar), new rt9(ut9Var, egeVarArr, tL_starGiftUnique), new rt9(ut9Var, tL_starGiftUnique, egeVarArr), new e89(egeVarArr, (byte) 26), ut9Var.a2);
                    return;
                }
                ut9Var.c2.a(starGift);
                ut9Var.dismiss();
            }
        }
    }

    public final File e() {
        byte b = this.a;
        Object obj = this.b;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        switch (b) {
            case 7:
                Drawable[] drawableArr = PhotoViewer.i9;
                gk4.I(photoViewer.X);
                return gk4.M((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                gk4.I(photoViewer.X);
                return gk4.P((TLRPC.Message) obj, false, true);
        }
    }

    @Override // eo8
    public final void g(int i, int i2) {
        do8 do8Var = (do8) this.c;
        eo8 eo8Var = (eo8) this.b;
        mj7 mj7Var = do8Var.e;
        eo8Var.g(i, i2);
        TextView textView = do8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() != null) {
            an.r(mj7Var);
            an.i3(mj7Var, 1000L);
            return;
        }
        AnimatorSet animatorSet = do8Var.d;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        textView.setTag(1);
        AnimatorSet animatorSet2 = new AnimatorSet();
        do8Var.d = animatorSet2;
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(do8Var.a, (Property<TextView, Float>) property, 0.0f));
        do8Var.d.setDuration(250L);
        do8Var.d.setInterpolator(new DecelerateInterpolator());
        do8Var.d.addListener(new v48(do8Var, (byte) 12));
        do8Var.d.start();
    }

    @Override // l04
    public final void h() {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 26:
                ((pv9) obj2).i();
                ((ov9) obj).f2();
                break;
            default:
                d2a d2aVar = (d2a) obj2;
                g2a g2aVar = (g2a) obj;
                TL_iv.pageTableCell pagetablecell = g2aVar.b;
                if (pagetablecell != null) {
                    hld.d(pagetablecell, g2aVar.a.getText());
                }
                cy9 cy9Var = d2aVar.I;
                if (cy9Var != null && d2aVar.a != null) {
                    cy9Var.a.f4();
                    break;
                }
                break;
        }
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        oa9 oa9Var = (oa9) this.c;
        y71 y71Var = (y71) this.b;
        View view = (View) obj2;
        long j = ((TL_stars.SavedStarGift) ((zae) obj).H).gift.id;
        if (oa9Var.k1 == j) {
            oa9Var.k1 = 0L;
            j = 0;
        } else {
            oa9Var.k1 = j;
        }
        y71Var.setEnabled(j != 0);
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof dj8) {
                    dj8 dj8Var = (dj8) childAt;
                    dj8Var.b(oa9Var.k1 == dj8Var.getGiftId(), true);
                }
            }
        }
    }

    @Override // f45
    public final Object k(Object obj) {
        q19 q19Var = (q19) this.c;
        p19 p19Var = (p19) this.b;
        PremiumPreviewFragment premiumPreviewFragment = q19Var.d.n;
        premiumPreviewFragment.r0.d(0, 0.0f, 0, p19Var.getMeasuredWidth(), -p19Var.getTier().h, premiumPreviewFragment.S);
        return premiumPreviewFragment.r0.f;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        ArrayList arrayList;
        TLRPC.EncryptedChat encryptedChat;
        int i2;
        byte b = this.a;
        int i3 = 0;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 4:
                am8 am8Var = (am8) obj2;
                wm6 wm6Var = ((gvb) obj).E0;
                if (wm6Var == null) {
                    am8Var.x.o0();
                    break;
                } else if (!wm6Var.w) {
                    med medVar = new med();
                    medVar.call = wm6Var.f;
                    ConnectionsManager.getInstance(wm6Var.e).sendRequest(medVar, new tm6(wm6Var, (byte) 2));
                    wm6Var.h();
                    break;
                }
                break;
            case 9:
                PhotoViewer photoViewer = ((yq8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.k2((ArrayList) obj);
                break;
            case 10:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((yq8) obj2).b;
                ys8 ys8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.c7;
                ArrayList arrayList3 = photoViewer2.f7;
                ArrayList arrayList4 = photoViewer2.a7;
                ArrayList arrayList5 = photoViewer2.g7;
                ArrayList arrayList6 = photoViewer2.h7;
                if (!ys8Var.N()) {
                    photoViewer2.B(false, false);
                    break;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.R4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        hh7 hh7Var = (hh7) arrayList4.get(photoViewer2.R4);
                        if (hh7Var.B4()) {
                            photoViewer2.B(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(hh7Var.i1()));
                            }
                            if (!cm3.B(hh7.E0(hh7Var.k)) || hh7Var.k.random_id == 0) {
                                arrayList = null;
                                encryptedChat = null;
                            } else {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(hh7Var.k.random_id));
                                arrayList = arrayList8;
                                encryptedChat = wp7.w1(photoViewer2.X).c1(Integer.valueOf((int) (hh7.E0(hh7Var.k) & 4294967295L)));
                            }
                            wp7 w1 = wp7.w1(photoViewer2.X);
                            long E0 = hh7.E0(hh7Var.k);
                            int M1 = hh7.M1(hh7Var.k);
                            boolean z = zArr[0];
                            if (hh7Var.r1) {
                                i2 = 1;
                            } else {
                                if (hh7.p5(hh7Var.k)) {
                                    i3 = 9;
                                } else if (hh7.m4(hh7Var.k)) {
                                    i3 = 5;
                                }
                                i2 = i3;
                            }
                            w1.X(arrayList7, arrayList, encryptedChat, E0, M1, z, i2);
                            break;
                        }
                    }
                } else if (!arrayList6.isEmpty()) {
                    int i6 = photoViewer2.R4;
                    if (i6 >= 0 && i6 < arrayList6.size()) {
                        TLRPC.Message message = (TLRPC.Message) arrayList3.get(photoViewer2.R4);
                        if (message != null) {
                            ArrayList arrayList9 = new ArrayList();
                            arrayList9.add(Integer.valueOf(message.id));
                            wp7.w1(photoViewer2.X).X(arrayList9, null, null, hh7.E0(message), message.quick_reply_shortcut_id, true, 0);
                            q28.f(photoViewer2.X).k(42, new Object[0]);
                        }
                        if (!photoViewer2.M0()) {
                            TLRPC.Photo photo = (TLRPC.Photo) arrayList6.get(photoViewer2.R4);
                            if (photo != null) {
                                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                tL_inputPhoto.id = photo.id;
                                tL_inputPhoto.access_hash = photo.access_hash;
                                byte[] bArr = photo.file_reference;
                                tL_inputPhoto.file_reference = bArr;
                                if (bArr == null) {
                                    tL_inputPhoto.file_reference = new byte[0];
                                }
                                if (photoViewer2.B5 > 0) {
                                    wp7.w1(photoViewer2.X).k0(tL_inputPhoto);
                                }
                                ms7 b0 = ms7.b0(photoViewer2.X);
                                b0.a.b(new pq7(b0, photoViewer2.B5, photo.id, (byte) 0));
                                arrayList2.remove(photoViewer2.R4);
                                photoViewer2.e7.remove(photoViewer2.R4);
                                photoViewer2.d7.remove(photoViewer2.R4);
                                arrayList3.remove(photoViewer2.R4);
                                arrayList6.remove(photoViewer2.R4);
                                if (arrayList2.isEmpty()) {
                                    photoViewer2.B(false, false);
                                } else {
                                    int i7 = photoViewer2.R4;
                                    if (i7 >= arrayList6.size()) {
                                        i7 = arrayList6.size() - 1;
                                    }
                                    photoViewer2.R4 = -1;
                                    photoViewer2.L1(i7);
                                }
                                if (message == null) {
                                    q28.f(photoViewer2.X).k(42, new Object[0]);
                                    break;
                                }
                            }
                        } else {
                            long j = photoViewer2.B5;
                            int i8 = photoViewer2.X;
                            if (j > 0) {
                                wp7.w1(i8).k0(null);
                            } else {
                                wp7.w1(i8).z(-photoViewer2.B5, null, null, null, null, 0.0d, null, null, null, null);
                            }
                            photoViewer2.B(false, false);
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
                        photoViewer2.B(false, false);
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
                pbd pbdVar = new pbd();
                boolean[] zArr2 = privacySettingsActivity.d0;
                pbdVar.credentials = zArr2[1];
                pbdVar.info = zArr2[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(pbdVar, new tn7(privacySettingsActivity, (cnd) obj, (byte) 13));
                break;
            case 17:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj2).T2((zk2[]) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(user);
                ProfileActivity profileActivity = ((j79) obj2).b;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getContactsController().i(arrayList10, true);
                user.contact = false;
                profileActivity.w4(false, false);
                break;
        }
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        yf9 yf9Var = (yf9) this.c;
        ((CameraView) this.b).animate().alpha(1.0f).setDuration(180L).start();
        if (yf9Var.c0 || yf9Var.l0 || yf9Var.p0) {
            return;
        }
        yf9Var.l0 = true;
        yf9Var.k0.postDelayed(yf9Var.C0, 150L);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        np8 np8Var = (np8) this.c;
        Bitmap bitmap = (Bitmap) this.b;
        np8Var.G0 = false;
        lk4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof ot7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && np8Var.isAttachedToWindow()) {
            an.i3(new qk8(np8Var, bitmap, (byte) 3), 2000L);
        } else {
            np8Var.H0 = true;
        }
    }

    @Override // gz9
    public final void run(long j) {
        ry9 ry9Var = (ry9) this.c;
        String str = (String) this.b;
        TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
        tL_inlineButtonTypeUserProfile.user_id = j;
        ry9Var.a(str, tL_inlineButtonTypeUserProfile);
    }

    @Override // sp3
    public final boolean s(yp3 yp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, h2e h2eVar) {
        w19 w19Var = (w19) this.c;
        String str = (String) this.b;
        w19Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((ls7) arrayList.get(i3)).a;
            w19Var.q1.getSendMessagesHelper().q0(voa.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
        }
        yp3Var.finishFragment();
        tp0.h(j);
        return true;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        si4 si4Var = (si4) this.c;
        String str = (String) this.b;
        synchronized (si4Var) {
            ((pu) si4Var.c).remove(str);
        }
        return task;
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    @Override // sp3
    public final boolean w(yp3 yp3Var) {
        return false;
    }

    public /* synthetic */ hk8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }
}
