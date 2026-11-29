// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.s;
import org.telegram.ui.v;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h78(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0193 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        reb rebVar;
        kfb kfbVar;
        ns1 ns1Var;
        do4 do4Var;
        do4 do4Var2;
        byte b = 20;
        float f = 1.0f;
        Object obj = null;
        int i = 0;
        Object[] objArr = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                x88 x88Var = (x88) this.b;
                ei5 ei5Var = (ei5) this.c;
                x88Var.removeView(ei5Var);
                if (x88Var.T1 == ei5Var) {
                    x88Var.T1 = null;
                    return;
                }
                return;
            case 1:
                x88 x88Var2 = (x88) this.b;
                seb D = seb.D((Activity) this.c, x88Var2.s2);
                c40 c40Var = x88Var2.C2;
                long j = (c40Var == null || (kfbVar = (kfb) c40Var.c) == null) ? 0L : kfbVar.currentPosition;
                File f2 = x88Var2.E1.f();
                TL_stories.StoryItem storyItem = x88Var2.E1.a;
                zab zabVar = new zab();
                zabVar.n = true;
                zabVar.t = storyItem.media;
                int i2 = zabVar.a;
                zabVar.q = ye7.t1(i2).z1(storyItem.dialogId);
                zabVar.r = storyItem.id;
                zabVar.s = storyItem.caption;
                zabVar.L = f2;
                zabVar.M = false;
                zabVar.k0 = 720;
                zabVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                    zabVar.K = false;
                    if (f2 != null) {
                        zabVar.h(f2.getAbsolutePath());
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    zabVar.K = true;
                    TLRPC.Document document = messageMedia.document;
                    if (document != null && document.attributes != null) {
                        int i3 = 0;
                        while (true) {
                            if (i3 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i3);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    zabVar.k0 = documentAttribute.w;
                                    zabVar.l0 = documentAttribute.h;
                                    zabVar.i = documentAttribute.duration;
                                } else {
                                    i3++;
                                }
                            }
                        }
                    }
                    TLRPC.Document document2 = storyItem.media.document;
                    if (document2 != null) {
                        String str = storyItem.firstFramePath;
                        if (str != null) {
                            zabVar.N = str;
                        } else if (document2.thumbs != null) {
                            for (int i4 = 0; i4 < storyItem.media.document.thumbs.size(); i4++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i4);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    zabVar.O = dp5.B(null, photoSize.bytes);
                                } else {
                                    ad4.G(i2);
                                    File J = ad4.J(photoSize, null, true, true);
                                    if (J != null && J.exists()) {
                                        zabVar.N = J.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                zabVar.z();
                zabVar.e(storyItem);
                leb d = neb.d(x88Var2.z0);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i5 = D.c;
                if (!D.d) {
                    if (ye7.t1(i5).y2()) {
                        i5.b(i5);
                    } else {
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (rebVar = D.n) != null && rebVar.getParent() == null) {
                            hm.s3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = zabVar;
                        ycb.a(i5, zabVar);
                        zab zabVar2 = D.L1;
                        D.P1 = (zabVar2 == null || !zabVar2.K) ? 0 : 1;
                        D.t0.g = false;
                        if (d != null) {
                            D.G = d;
                            D.K = d.a;
                            rectF.set(d.c);
                            D.H = d.b;
                            D.G.e();
                        } else {
                            D.K = false;
                            float L = hm.L(100.0f);
                            Point point = hm.q;
                            rectF.set(0.0f, L, point.x, hm.L(100.0f) + point.y);
                            D.H = hm.L(8.0f);
                        }
                        D.r.c();
                        feb febVar = D.i0;
                        boolean z = D.K;
                        febVar.setBackgroundColor((z || !z) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        hm.e2(D.b);
                        zab zabVar3 = D.L1;
                        if (zabVar3 != null) {
                            D.d1.setText(zabVar3.C0);
                        }
                        D.K(new bdb(D, b), j);
                        D.c1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.w0 = 0L;
                        D.x0 = "";
                    }
                }
                D.R = new c78(x88Var2, (byte) 12);
                D.S = new c45(x88Var2, D, b2);
                return;
            case 2:
                ((cfb) ((r88) this.b).x.G1).h(new jn8(((lfb) this.c).f, 14, false));
                return;
            case 3:
                ((ec8) this.b).s((Bitmap) this.c);
                return;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                f73 f73Var = (f73) this.c;
                Drawable[] drawableArr = PhotoViewer.e9;
                kh9.Z0(photoViewer.F, photoViewer.l4, false, f73Var, null);
                return;
            case 5:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                de8 de8Var = (de8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (de8Var.getWindow() != null) {
                    de8Var.w0(true);
                    zv1 zv1Var = photoViewer2.k4;
                    if (zv1Var == null || (ns1Var = zv1Var.a0) == null) {
                        return;
                    }
                    ns1Var.N0(false);
                    return;
                }
                return;
            case 6:
                s7c s7cVar = (s7c) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr3 = PhotoViewer.e9;
                s7cVar.a(bitmap);
                return;
            case 7:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                qe8 qe8Var = (qe8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.e9;
                qe8Var.e.h();
                qe8Var.c.postRunnable(new qi6(b2));
                photoViewer3.f0.removeView(photoViewer3.O1);
                return;
            case 8:
                ln lnVar = (ln) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.e9;
                ArrayList arrayList = lnVar.h;
                in inVar = lnVar.n;
                if (inVar != null) {
                    arrayList.add(inVar);
                }
                in inVar2 = lnVar.r;
                if (inVar2 != null) {
                    arrayList.add(inVar2);
                }
                in inVar3 = lnVar.s;
                if (inVar3 != null) {
                    arrayList.add(inVar3);
                }
                lnVar.n = new in(bitmap2);
                lnVar.r = null;
                lnVar.s = null;
                lnVar.t();
                return;
            case 9:
                fe8 fe8Var = (fe8) this.b;
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = fe8Var.c;
                ImageView imageView = photoViewer4.x3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                jf8 jf8Var = photoViewer4.F2;
                if (jf8Var != null) {
                    jf8Var.setOutlineProvider(null);
                    return;
                }
                return;
            case 10:
                me8 me8Var = (me8) this.b;
                mic micVar = (mic) this.c;
                if (micVar.U() <= 0 || micVar.S() < micVar.U() - 590) {
                    return;
                }
                me8Var.a.f0.invalidate();
                return;
            case 11:
                s sVar = (s) this.b;
                qe8 qe8Var2 = (qe8) this.c;
                qe8Var2.e.h();
                qe8Var2.c.postRunnable(new qi6(b2));
                try {
                    sVar.b.f0.removeView(qe8Var2);
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 12:
                v vVar = (v) this.b;
                AnimatorSet animatorSet = (AnimatorSet) this.c;
                vVar.r.r7.d();
                animatorSet.start();
                return;
            case 13:
                v vVar2 = (v) this.b;
                pf8 pf8Var = (pf8) this.c;
                vVar2.r.r4 = false;
                if (pf8Var.s) {
                    return;
                }
                pf8Var.a.v0(false, true);
                return;
            case 14:
                yg8 yg8Var = (yg8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (yg8Var.a == surfaceTexture && yg8Var.getSurfaceTexture() == null) {
                    yg8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
            case 15:
                vk8 vk8Var = (vk8) this.b;
                hm.g((String) this.c);
                vk8Var.b(true);
                return;
            case 16:
                vk8 vk8Var2 = (vk8) this.b;
                hm.g(s67.h0(((TLRPC.PollAnswer) this.c).text, false));
                vk8Var2.b(true);
                return;
            case 17:
                vk8 vk8Var3 = (vk8) this.b;
                byte[] bArr = (byte[]) this.c;
                jaa B = jaa.B(vk8Var3.I.K1);
                s67 s67Var = vk8Var3.I;
                if (s67Var != null && (s67.m1(s67Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long B0 = s67.B0(s67Var.k);
                    int e1 = s67Var.e1();
                    TLRPC.TL_messages_deletePollAnswer tL_messages_deletePollAnswer = new TLRPC.TL_messages_deletePollAnswer();
                    tL_messages_deletePollAnswer.peer = B.getMessagesController().k1(B0);
                    tL_messages_deletePollAnswer.msg_id = e1;
                    tL_messages_deletePollAnswer.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    aq3 aq3Var = Utilities.d;
                    Objects.requireNonNull(aq3Var);
                    connectionsManager.sendRequestTyped(tL_messages_deletePollAnswer, new vf2(aq3Var, objArr == true ? 1 : 0), new tl8(B, b));
                }
                vk8Var3.b(true);
                return;
            case 18:
                tk3 tk3Var = (tk3) this.b;
                mc2 mc2Var = (mc2) this.c;
                tk3Var.getClass();
                mc2Var.run();
                ((HashMap) tk3Var.b).remove(mc2Var);
                return;
            case 19:
                yl8 yl8Var = (yl8) this.b;
                TLObject tLObject = (TLObject) this.c;
                yl8Var.N = false;
                if (tLObject instanceof TLRPC.SearchPostsFlood) {
                    TLRPC.SearchPostsFlood searchPostsFlood = (TLRPC.SearchPostsFlood) tLObject;
                    yl8Var.d = searchPostsFlood;
                    if (searchPostsFlood.query_is_free) {
                        yl8Var.a(false);
                        return;
                    } else {
                        yl8Var.d();
                        yl8Var.c.g3.O(true);
                        return;
                    }
                }
                return;
            case 20:
                ((rfc) this.b).a((Bitmap) this.c);
                return;
            case 21:
                ((ap8) this.b).k((zab) this.c);
                return;
            case 22:
                wn3 wn3Var = (wn3) this.b;
                zab zabVar4 = (zab) this.c;
                ap8 ap8Var = (ap8) wn3Var.d;
                Bitmap bitmap3 = ap8Var.a;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    if (zabVar4.M0 == ap8Var.a) {
                        zabVar4.M0 = null;
                    }
                    ap8Var.a = null;
                    ap8Var.invalidate();
                    return;
                }
                return;
            case 23:
                kp8 kp8Var = (kp8) this.b;
                ip8 ip8Var = (ip8) this.c;
                synchronized (kp8Var.a) {
                    if (kp8Var.f) {
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) kp8Var.d.get(ip8Var);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = arrayList2.get(i6);
                            i6++;
                            if (((jp8) obj2).a != null) {
                                gp8 gp8Var = (gp8) kp8Var.c.get(ip8Var);
                                if (gp8Var != null) {
                                    do4Var2 = gp8Var.a;
                                } else {
                                    byte b3 = 19;
                                    if (kp8Var.a()) {
                                        try {
                                            g46 c = kp8Var.h.a.c(ip8Var.a, ip8Var.b);
                                            c.b();
                                            do4Var = new do4(c, obj, b3);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e2) {
                                            try {
                                                fd4.g(e2, true);
                                            } catch (LinkageError | RuntimeException unused) {
                                            }
                                            do4Var = new do4(obj, e2, b3);
                                        }
                                        synchronized (kp8Var.a) {
                                            if (kp8Var.f) {
                                                return;
                                            }
                                            if (gp8Var == null && ((Throwable) do4Var.c) == null) {
                                                kp8Var.c(ip8Var, do4Var);
                                            }
                                            ArrayList arrayList3 = (ArrayList) kp8Var.d.remove(ip8Var);
                                            if (arrayList3 != null) {
                                                int size2 = arrayList3.size();
                                                while (i < size2) {
                                                    Object obj3 = arrayList3.get(i);
                                                    i++;
                                                    jp8 jp8Var = (jp8) obj3;
                                                    try {
                                                        hp8 hp8Var = jp8Var.a;
                                                        jp8Var.a = null;
                                                        if (hp8Var != null) {
                                                            hp8Var.a(do4Var);
                                                        }
                                                    } catch (LinkageError | RuntimeException e3) {
                                                        try {
                                                            fd4.g(e3, true);
                                                        } catch (LinkageError | RuntimeException unused2) {
                                                        }
                                                    }
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    do4Var2 = new do4(obj, kp8Var.n, b3);
                                }
                                do4Var = do4Var2;
                                synchronized (kp8Var.a) {
                                }
                            }
                        }
                    }
                    kp8Var.d.remove(ip8Var);
                    return;
                }
            case 24:
                ((PrivacyControlActivity) this.b).I0((TLObject) this.c);
                return;
            case 25:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                privacyControlActivity.getClass();
                zArr[0] = true;
                if (zArr[1]) {
                    privacyControlActivity.B0();
                    return;
                }
                return;
            case 26:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.d = (TL_account.Password) this.c;
                privacySettingsActivity.B0();
                return;
            case 27:
                PrivacySettingsActivity privacySettingsActivity2 = (PrivacySettingsActivity) this.b;
                xnb xnbVar = (xnb) this.c;
                boolean z2 = !privacySettingsActivity2.W;
                privacySettingsActivity2.W = z2;
                xnbVar.setChecked(z2);
                return;
            case 28:
                ((iq8) this.b).getMessagesController().u5(null, ((Long) this.c).longValue());
                return;
            default:
                pr8 pr8Var = (pr8) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = pr8Var.a;
                int i7 = pr8Var.s;
                int size3 = arrayList4.size();
                pr8Var.s = size3;
                if (i7 != size3 && pr8Var.Q != null) {
                    pr8Var.g();
                }
                int size4 = arrayList5.size();
                int i8 = 0;
                while (i8 < size4) {
                    mr8 mr8Var = (mr8) arrayList5.get(i8);
                    if (mr8Var.o && !mr8Var.p) {
                        arrayList4.add(mr8Var);
                    } else if (pr8.i(mr8Var.a, arrayList4) == null) {
                        pr8 pr8Var2 = mr8Var.y;
                        float f3 = pr8Var2.L;
                        RectF rectF2 = mr8Var.c;
                        RectF rectF3 = mr8Var.f;
                        uc6 uc6Var = mr8Var.r;
                        if (uc6Var != null) {
                            uc6Var.a();
                            mr8Var.t = false;
                            mr8Var.s = false;
                        }
                        mr8Var.o = true;
                        Object[] objArr2 = rectF2.left - f <= f3;
                        Object[] objArr3 = rectF2.right + f >= ((float) pr8Var2.getMeasuredWidth()) - f3;
                        if (objArr2 != false && objArr3 != false) {
                            objArr3 = false;
                            objArr2 = false;
                        }
                        mr8Var.g.set(rectF2);
                        rectF3.set(rectF2);
                        if (objArr2 == true) {
                            rectF3.right = rectF3.left;
                        } else if (objArr3 == true) {
                            rectF3.left = rectF3.right;
                        } else {
                            byte b4 = mr8Var.a;
                            if ((b4 == 3 || b4 == 2) && pr8Var2.F == 1) {
                                rectF3.left = rectF3.right;
                            } else {
                                float centerX = rectF3.centerX();
                                rectF3.right = centerX;
                                rectF3.left = centerX;
                            }
                        }
                        mr8Var.e.e(true, 0.0f);
                        arrayList4.add(mr8Var);
                    }
                    i8++;
                    f = 1.0f;
                }
                arrayList5.clear();
                arrayList5.addAll(arrayList4);
                pr8Var.invalidate();
                return;
        }
    }
}
