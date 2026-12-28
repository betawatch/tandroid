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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.p;
import org.telegram.ui.s;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nd8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nd8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        wjb wjbVar;
        pkb pkbVar;
        rs1 rs1Var;
        dy3 dy3Var;
        dy3 dy3Var2;
        Object obj = null;
        int i = 0;
        Object[] objArr = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                bf8 bf8Var = (bf8) this.b;
                ym5 ym5Var = (ym5) this.c;
                bf8Var.removeView(ym5Var);
                if (bf8Var.H1 == ym5Var) {
                    bf8Var.H1 = null;
                    return;
                }
                return;
            case 1:
                bf8 bf8Var2 = (bf8) this.b;
                xjb D = xjb.D((Activity) this.c, bf8Var2.g2);
                d50 d50Var = bf8Var2.q2;
                long j = (d50Var == null || (pkbVar = (pkb) d50Var.c) == null) ? 0L : pkbVar.currentPosition;
                File f = bf8Var2.s1.f();
                TL_stories.StoryItem storyItem = bf8Var2.s1.a;
                kgb kgbVar = new kgb();
                kgbVar.n = true;
                kgbVar.t = storyItem.media;
                int i2 = kgbVar.a;
                kgbVar.q = gj7.w1(i2).C1(storyItem.dialogId);
                kgbVar.r = storyItem.id;
                kgbVar.s = storyItem.caption;
                kgbVar.L = f;
                kgbVar.M = false;
                kgbVar.k0 = 720;
                kgbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                    kgbVar.K = false;
                    if (f != null) {
                        kgbVar.h(f.getAbsolutePath());
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    kgbVar.K = true;
                    TLRPC.Document document = messageMedia.document;
                    if (document != null && document.attributes != null) {
                        int i3 = 0;
                        while (true) {
                            if (i3 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i3);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    kgbVar.k0 = documentAttribute.w;
                                    kgbVar.l0 = documentAttribute.h;
                                    kgbVar.i = documentAttribute.duration;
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
                            kgbVar.N = str;
                        } else if (document2.thumbs != null) {
                            for (int i4 = 0; i4 < storyItem.media.document.thumbs.size(); i4++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i4);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    kgbVar.O = xt5.B(null, photoSize.bytes);
                                } else {
                                    og4.I(i2);
                                    File M = og4.M(photoSize, null, true, true);
                                    if (M != null && M.exists()) {
                                        kgbVar.N = M.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                kgbVar.z();
                kgbVar.e(storyItem);
                qjb d = sjb.d(bf8Var2.n0);
                RectF rectF = D.L;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i5 = D.c;
                if (!D.d) {
                    if (gj7.w1(i5).B2()) {
                        jog.b(i5);
                    } else {
                        D.y0 = false;
                        D.e = false;
                        D.G2 = false;
                        if (windowManager != null && (wjbVar = D.n) != null && wjbVar.getParent() == null) {
                            nm.x3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.O1 = kgbVar;
                        fb1.a(i5, kgbVar);
                        kgb kgbVar2 = D.O1;
                        D.S1 = (kgbVar2 == null || !kgbVar2.K) ? 0 : 1;
                        D.w0.g = false;
                        if (d != null) {
                            D.J = d;
                            D.N = d.a;
                            rectF.set(d.c);
                            D.K = d.b;
                            D.J.e();
                        } else {
                            D.N = false;
                            float M2 = nm.M(100.0f);
                            Point point = nm.q;
                            rectF.set(0.0f, M2, point.x, nm.M(100.0f) + point.y);
                            D.K = nm.M(8.0f);
                        }
                        D.r.c();
                        kjb kjbVar = D.l0;
                        boolean z = D.N;
                        kjbVar.setBackgroundColor((z || !z) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.O = 0.0f;
                        nm.i2(D.b);
                        kgb kgbVar3 = D.O1;
                        if (kgbVar3 != null) {
                            D.g1.setText(kgbVar3.C0);
                        }
                        D.K(new gib(D, (byte) 20), j);
                        D.f1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.z0 = 0L;
                        D.A0 = "";
                    }
                }
                D.U = new id8(bf8Var2, (byte) 12);
                D.V = new w95(bf8Var2, D, b);
                return;
            case 2:
                ((hkb) ((we8) this.b).x.u1).h(new lt8(((qkb) this.c).f, 14, false));
                return;
            case 3:
                ((ei8) this.b).s((Bitmap) this.c);
                return;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                x73 x73Var = (x73) this.c;
                Drawable[] drawableArr = PhotoViewer.i9;
                lk5.V0(photoViewer.I, photoViewer.o4, x73Var, null);
                return;
            case 5:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                dk8 dk8Var = (dk8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                if (dk8Var.getWindow() != null) {
                    dk8Var.s0(true);
                    yv1 yv1Var = photoViewer2.n4;
                    if (yv1Var == null || (rs1Var = yv1Var.e0) == null) {
                        return;
                    }
                    rs1Var.Q0(false);
                    return;
                }
                return;
            case 6:
                yze yzeVar = (yze) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr3 = PhotoViewer.i9;
                yzeVar.a(bitmap);
                return;
            case 7:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                qk8 qk8Var = (qk8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.i9;
                qk8Var.e.h();
                qk8Var.c.postRunnable(new wq3((byte) 29));
                photoViewer3.i0.removeView(photoViewer3.R1);
                return;
            case 8:
                rn rnVar = (rn) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.i9;
                ArrayList arrayList = rnVar.h;
                on onVar = rnVar.n;
                if (onVar != null) {
                    arrayList.add(onVar);
                }
                on onVar2 = rnVar.r;
                if (onVar2 != null) {
                    arrayList.add(onVar2);
                }
                on onVar3 = rnVar.s;
                if (onVar3 != null) {
                    arrayList.add(onVar3);
                }
                rnVar.n = new on(bitmap2);
                rnVar.r = null;
                rnVar.s = null;
                rnVar.t();
                return;
            case 9:
                fk8 fk8Var = (fk8) this.b;
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = fk8Var.c;
                ImageView imageView = photoViewer4.A3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                il8 il8Var = photoViewer4.I2;
                if (il8Var != null) {
                    il8Var.setOutlineProvider(null);
                    return;
                }
                return;
            case 10:
                mk8 mk8Var = (mk8) this.b;
                ccf ccfVar = (ccf) this.c;
                if (ccfVar.U() <= 0 || ccfVar.S() < ccfVar.U() - 590) {
                    return;
                }
                mk8Var.a.i0.invalidate();
                return;
            case 11:
                p pVar = (p) this.b;
                qk8 qk8Var2 = (qk8) this.c;
                qk8Var2.e.h();
                qk8Var2.c.postRunnable(new wq3((byte) 29));
                try {
                    pVar.b.i0.removeView(qk8Var2);
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 12:
                s sVar = (s) this.b;
                AnimatorSet animatorSet = (AnimatorSet) this.c;
                sVar.r.u7.d();
                animatorSet.start();
                return;
            case 13:
                s sVar2 = (s) this.b;
                ol8 ol8Var = (ol8) this.c;
                sVar2.r.u4 = false;
                if (ol8Var.s) {
                    return;
                }
                ol8Var.a.t0(false, true);
                return;
            case 14:
                gk8 gk8Var = (gk8) this.b;
                Runnable runnable = (Runnable) this.c;
                if (gk8Var.b.r4 == runnable) {
                    runnable.run();
                    return;
                }
                return;
            case 15:
                ym8 ym8Var = (ym8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (ym8Var.a == surfaceTexture && ym8Var.getSurfaceTexture() == null) {
                    ym8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
            case 16:
                ((adf) this.b).e((edf) this.c);
                return;
            case 17:
                vq8 vq8Var = (vq8) this.b;
                nm.g((String) this.c);
                vq8Var.b(true);
                return;
            case 18:
                vq8 vq8Var2 = (vq8) this.b;
                nm.g(xa7.i0(((TLRPC.PollAnswer) this.c).text, false));
                vq8Var2.b(true);
                return;
            case 19:
                vq8 vq8Var3 = (vq8) this.b;
                byte[] bArr = (byte[]) this.c;
                vfa B = vfa.B(vq8Var3.L.K1);
                xa7 xa7Var = vq8Var3.L;
                if (xa7Var != null && (xa7.r1(xa7Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long E0 = xa7.E0(xa7Var.k);
                    int j1 = xa7Var.j1();
                    lwd lwdVar = new lwd();
                    lwdVar.peer = B.getMessagesController().n1(E0);
                    lwdVar.msg_id = j1;
                    lwdVar.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    is3 is3Var = Utilities.d;
                    Objects.requireNonNull(is3Var);
                    connectionsManager.sendRequestTyped(lwdVar, new ig2(is3Var, objArr == true ? 1 : 0), new xq8(B, (byte) 22));
                }
                vq8Var3.b(true);
                return;
            case 20:
                mk4 mk4Var = (mk4) this.b;
                wc2 wc2Var = (wc2) this.c;
                mk4Var.getClass();
                wc2Var.run();
                ((HashMap) mk4Var.a).remove(wc2Var);
                return;
            case 21:
                zr8 zr8Var = (zr8) this.b;
                TLObject tLObject = (TLObject) this.c;
                zr8Var.Q = false;
                if (tLObject instanceof lmc) {
                    lmc lmcVar = (lmc) tLObject;
                    zr8Var.d = lmcVar;
                    if (lmcVar.query_is_free) {
                        zr8Var.a(false);
                        return;
                    } else {
                        zr8Var.d();
                        zr8Var.c.j3.O(true);
                        return;
                    }
                }
                return;
            case 22:
                ((d8f) this.b).a((Bitmap) this.c);
                return;
            case 23:
                ((av8) this.b).k((kgb) this.c);
                return;
            case 24:
                wa7 wa7Var = (wa7) this.b;
                kgb kgbVar4 = (kgb) this.c;
                av8 av8Var = (av8) wa7Var.d;
                Bitmap bitmap3 = av8Var.a;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    if (kgbVar4.M0 == av8Var.a) {
                        kgbVar4.M0 = null;
                    }
                    av8Var.a = null;
                    av8Var.invalidate();
                    return;
                }
                return;
            case 25:
                kv8 kv8Var = (kv8) this.b;
                iv8 iv8Var = (iv8) this.c;
                synchronized (kv8Var.a) {
                    if (kv8Var.f) {
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) kv8Var.d.get(iv8Var);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = arrayList2.get(i6);
                            i6++;
                            if (((jv8) obj2).a != null) {
                                gv8 gv8Var = (gv8) kv8Var.c.get(iv8Var);
                                if (gv8Var != null) {
                                    dy3Var2 = gv8Var.a;
                                } else {
                                    byte b2 = 26;
                                    if (kv8Var.a()) {
                                        try {
                                            e96 d2 = kv8Var.h.a.d(iv8Var.a, iv8Var.b);
                                            d2.b();
                                            dy3Var = new dy3(d2, obj, b2);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e2) {
                                            try {
                                                tg4.g(e2, true);
                                            } catch (LinkageError | RuntimeException unused) {
                                            }
                                            dy3Var = new dy3(obj, e2, b2);
                                        }
                                        dy3Var2 = dy3Var;
                                    } else {
                                        dy3Var2 = new dy3(obj, kv8Var.n, b2);
                                    }
                                }
                                synchronized (kv8Var.a) {
                                    if (kv8Var.f) {
                                        return;
                                    }
                                    if (gv8Var == null && ((Throwable) dy3Var2.c) == null) {
                                        kv8Var.d(iv8Var, dy3Var2);
                                    }
                                    ArrayList arrayList3 = (ArrayList) kv8Var.d.remove(iv8Var);
                                    if (arrayList3 != null) {
                                        int size2 = arrayList3.size();
                                        while (i < size2) {
                                            Object obj3 = arrayList3.get(i);
                                            i++;
                                            jv8 jv8Var = (jv8) obj3;
                                            try {
                                                hv8 hv8Var = jv8Var.a;
                                                jv8Var.a = null;
                                                if (hv8Var != null) {
                                                    hv8Var.c(dy3Var2);
                                                }
                                            } catch (LinkageError | RuntimeException e3) {
                                                try {
                                                    tg4.g(e3, true);
                                                } catch (LinkageError | RuntimeException unused2) {
                                                }
                                            }
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                    }
                    kv8Var.d.remove(iv8Var);
                    return;
                }
            case 26:
                ((PrivacyControlActivity) this.b).Q0((TLObject) this.c);
                return;
            case 27:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                privacyControlActivity.getClass();
                zArr[0] = true;
                if (zArr[1]) {
                    privacyControlActivity.J0();
                    return;
                }
                return;
            case 28:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.d = (p3d) this.c;
                privacySettingsActivity.J0();
                return;
            default:
                PrivacySettingsActivity privacySettingsActivity2 = (PrivacySettingsActivity) this.b;
                xfe xfeVar = (xfe) this.c;
                boolean z2 = !privacySettingsActivity2.Z;
                privacySettingsActivity2.Z = z2;
                xfeVar.setChecked(z2);
                return;
        }
    }
}
