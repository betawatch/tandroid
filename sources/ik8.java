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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ik8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ik8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ptb ptbVar;
        jub jubVar;
        ot1 ot1Var;
        lu4 lu4Var;
        lu4 lu4Var2;
        Object obj = null;
        int i = 0;
        Object[] objArr = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                xl8 xl8Var = (xl8) this.b;
                pr5 pr5Var = (pr5) this.c;
                xl8Var.removeView(pr5Var);
                if (xl8Var.H1 == pr5Var) {
                    xl8Var.H1 = null;
                    return;
                }
                return;
            case 1:
                xl8 xl8Var2 = (xl8) this.b;
                qtb D = qtb.D((Activity) this.c, xl8Var2.g2);
                u40 u40Var = xl8Var2.q2;
                long j = (u40Var == null || (jubVar = (jub) u40Var.c) == null) ? 0L : jubVar.currentPosition;
                File f = xl8Var2.s1.f();
                TL_stories.StoryItem storyItem = xl8Var2.s1.a;
                aqb aqbVar = new aqb();
                aqbVar.n = true;
                aqbVar.t = storyItem.media;
                int i2 = aqbVar.a;
                aqbVar.q = ep7.s1(i2).y1(storyItem.dialogId);
                aqbVar.r = storyItem.id;
                aqbVar.s = storyItem.caption;
                aqbVar.L = f;
                aqbVar.M = false;
                aqbVar.k0 = 720;
                aqbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                    aqbVar.K = false;
                    if (f != null) {
                        aqbVar.h(f.getAbsolutePath());
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    aqbVar.K = true;
                    TLRPC.Document document = messageMedia.document;
                    if (document != null && document.attributes != null) {
                        int i3 = 0;
                        while (true) {
                            if (i3 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i3);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    aqbVar.k0 = documentAttribute.w;
                                    aqbVar.l0 = documentAttribute.h;
                                    aqbVar.i = documentAttribute.duration;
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
                            aqbVar.N = str;
                        } else if (document2.thumbs != null) {
                            for (int i4 = 0; i4 < storyItem.media.document.thumbs.size(); i4++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i4);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    aqbVar.O = py5.B(null, photoSize.bytes);
                                } else {
                                    kj4.H(i2);
                                    File L = kj4.L(photoSize, null, true, true);
                                    if (L != null && L.exists()) {
                                        aqbVar.N = L.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                aqbVar.z();
                aqbVar.e(storyItem);
                ktb d = mtb.d(xl8Var2.n0);
                RectF rectF = D.L;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i5 = D.c;
                if (!D.d) {
                    if (ep7.s1(i5).x2()) {
                        i5.b(i5);
                    } else {
                        D.y0 = false;
                        D.e = false;
                        D.G2 = false;
                        if (windowManager != null && (ptbVar = D.n) != null && ptbVar.getParent() == null) {
                            cm.v3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.O1 = aqbVar;
                        wrb.a(i5, aqbVar);
                        aqb aqbVar2 = D.O1;
                        D.S1 = (aqbVar2 == null || !aqbVar2.K) ? 0 : 1;
                        D.w0.g = false;
                        if (d != null) {
                            D.J = d;
                            D.N = d.a;
                            rectF.set(d.c);
                            D.K = d.b;
                            D.J.e();
                        } else {
                            D.N = false;
                            float M = cm.M(100.0f);
                            Point point = cm.q;
                            rectF.set(0.0f, M, point.x, cm.M(100.0f) + point.y);
                            D.K = cm.M(8.0f);
                        }
                        D.r.c();
                        etb etbVar = D.l0;
                        boolean z = D.N;
                        etbVar.setBackgroundColor((z || !z) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.O = 0.0f;
                        cm.h2(D.b);
                        aqb aqbVar3 = D.O1;
                        if (aqbVar3 != null) {
                            D.g1.setText(aqbVar3.C0);
                        }
                        D.K(new zrb(D, (byte) 19), j);
                        D.f1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.z0 = 0L;
                        D.A0 = "";
                    }
                }
                D.U = new dk8(xl8Var2, (byte) 12);
                D.V = new yc5(xl8Var2, D, b);
                return;
            case 2:
                ((bub) ((sl8) this.b).x.u1).h(new m09(((kub) this.c).f, 14, false));
                return;
            case 3:
                ((ep8) this.b).s((Bitmap) this.c);
                return;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                y93 y93Var = (y93) this.c;
                Drawable[] drawableArr = PhotoViewer.i9;
                bp5.U0(photoViewer.I, photoViewer.o4, y93Var, null);
                return;
            case 5:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                dr8 dr8Var = (dr8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                if (dr8Var.getWindow() != null) {
                    dr8Var.q0(true);
                    zw1 zw1Var = photoViewer2.n4;
                    if (zw1Var == null || (ot1Var = zw1Var.d0) == null) {
                        return;
                    }
                    ot1Var.P0(false);
                    return;
                }
                return;
            case 6:
                rnc rncVar = (rnc) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr3 = PhotoViewer.i9;
                rncVar.a(bitmap);
                return;
            case 7:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                rr8 rr8Var = (rr8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.i9;
                rr8Var.e.h();
                rr8Var.c.postRunnable(new us6((byte) 1));
                photoViewer3.i0.removeView(photoViewer3.R1);
                return;
            case 8:
                gn gnVar = (gn) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.i9;
                ArrayList arrayList = gnVar.h;
                dn dnVar = gnVar.n;
                if (dnVar != null) {
                    arrayList.add(dnVar);
                }
                dn dnVar2 = gnVar.r;
                if (dnVar2 != null) {
                    arrayList.add(dnVar2);
                }
                dn dnVar3 = gnVar.s;
                if (dnVar3 != null) {
                    arrayList.add(dnVar3);
                }
                gnVar.n = new dn(bitmap2);
                gnVar.r = null;
                gnVar.s = null;
                gnVar.t();
                return;
            case 9:
                fr8 fr8Var = (fr8) this.b;
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = fr8Var.c;
                ImageView imageView = photoViewer4.A3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                ks8 ks8Var = photoViewer4.I2;
                if (ks8Var != null) {
                    ks8Var.setOutlineProvider(null);
                    return;
                }
                return;
            case 10:
                mr8 mr8Var = (mr8) this.b;
                b0d b0dVar = (b0d) this.c;
                if (b0dVar.U() <= 0 || b0dVar.S() < b0dVar.U() - 590) {
                    return;
                }
                mr8Var.a.i0.invalidate();
                return;
            case 11:
                s sVar = (s) this.b;
                rr8 rr8Var2 = (rr8) this.c;
                rr8Var2.e.h();
                rr8Var2.c.postRunnable(new us6((byte) 1));
                try {
                    sVar.b.i0.removeView(rr8Var2);
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 12:
                v vVar = (v) this.b;
                AnimatorSet animatorSet = (AnimatorSet) this.c;
                vVar.r.u7.d();
                animatorSet.start();
                return;
            case 13:
                v vVar2 = (v) this.b;
                qs8 qs8Var = (qs8) this.c;
                vVar2.r.u4 = false;
                if (qs8Var.s) {
                    return;
                }
                qs8Var.a.u0(false, true);
                return;
            case 14:
                gr8 gr8Var = (gr8) this.b;
                Runnable runnable = (Runnable) this.c;
                if (gr8Var.b.r4 == runnable) {
                    runnable.run();
                    return;
                }
                return;
            case 15:
                au8 au8Var = (au8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (au8Var.a == surfaceTexture && au8Var.getSurfaceTexture() == null) {
                    au8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
            case 16:
                ((x0d) this.b).b((b1d) this.c);
                return;
            case 17:
                xx8 xx8Var = (xx8) this.b;
                cm.g((String) this.c);
                xx8Var.b(true);
                return;
            case 18:
                xx8 xx8Var2 = (xx8) this.b;
                cm.g(ug7.h0(((TLRPC.PollAnswer) this.c).text, false));
                xx8Var2.b(true);
                return;
            case 19:
                xx8 xx8Var3 = (xx8) this.b;
                byte[] bArr = (byte[]) this.c;
                noa B = noa.B(xx8Var3.L.K1);
                ug7 ug7Var = xx8Var3.L;
                if (ug7Var != null && (ug7.n1(ug7Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long B0 = ug7.B0(ug7Var.k);
                    int f1 = ug7Var.f1();
                    TLRPC.TL_messages_deletePollAnswer tL_messages_deletePollAnswer = new TLRPC.TL_messages_deletePollAnswer();
                    tL_messages_deletePollAnswer.peer = B.getMessagesController().j1(B0);
                    tL_messages_deletePollAnswer.msg_id = f1;
                    tL_messages_deletePollAnswer.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    iu3 iu3Var = Utilities.d;
                    Objects.requireNonNull(iu3Var);
                    connectionsManager.sendRequestTyped(tL_messages_deletePollAnswer, new zh2(iu3Var, objArr == true ? 1 : 0), new zx8(B, (byte) 22));
                }
                xx8Var3.b(true);
                return;
            case 20:
                kf8 kf8Var = (kf8) this.b;
                le2 le2Var = (le2) this.c;
                kf8Var.getClass();
                le2Var.run();
                ((HashMap) kf8Var.b).remove(le2Var);
                return;
            case 21:
                az8 az8Var = (az8) this.b;
                TLObject tLObject = (TLObject) this.c;
                az8Var.Q = false;
                if (tLObject instanceof TLRPC.SearchPostsFlood) {
                    TLRPC.SearchPostsFlood searchPostsFlood = (TLRPC.SearchPostsFlood) tLObject;
                    az8Var.d = searchPostsFlood;
                    if (searchPostsFlood.query_is_free) {
                        az8Var.a(false);
                        return;
                    } else {
                        az8Var.d();
                        az8Var.c.k3.O(true);
                        return;
                    }
                }
                return;
            case 22:
                ((yvc) this.b).a((Bitmap) this.c);
                return;
            case 23:
                ((f29) this.b).k((aqb) this.c);
                return;
            case 24:
                e29 e29Var = (e29) this.b;
                aqb aqbVar4 = (aqb) this.c;
                f29 f29Var = (f29) e29Var.d;
                Bitmap bitmap3 = f29Var.a;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    if (aqbVar4.M0 == f29Var.a) {
                        aqbVar4.M0 = null;
                    }
                    f29Var.a = null;
                    f29Var.invalidate();
                    return;
                }
                return;
            case 25:
                p29 p29Var = (p29) this.b;
                n29 n29Var = (n29) this.c;
                synchronized (p29Var.a) {
                    if (p29Var.f) {
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) p29Var.d.get(n29Var);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = arrayList2.get(i6);
                            i6++;
                            if (((o29) obj2).a != null) {
                                l29 l29Var = (l29) p29Var.c.get(n29Var);
                                if (l29Var != null) {
                                    lu4Var2 = l29Var.a;
                                } else {
                                    byte b2 = 21;
                                    if (p29Var.a()) {
                                        try {
                                            fe6 c = p29Var.h.a.c(n29Var.a, n29Var.b);
                                            c.b();
                                            lu4Var = new lu4(c, obj, b2);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e2) {
                                            try {
                                                pj4.g(e2, true);
                                            } catch (LinkageError | RuntimeException unused) {
                                            }
                                            lu4Var = new lu4(obj, e2, b2);
                                        }
                                        lu4Var2 = lu4Var;
                                    } else {
                                        lu4Var2 = new lu4(obj, p29Var.n, b2);
                                    }
                                }
                                synchronized (p29Var.a) {
                                    if (p29Var.f) {
                                        return;
                                    }
                                    if (l29Var == null && ((Throwable) lu4Var2.c) == null) {
                                        p29Var.c(n29Var, lu4Var2);
                                    }
                                    ArrayList arrayList3 = (ArrayList) p29Var.d.remove(n29Var);
                                    if (arrayList3 != null) {
                                        int size2 = arrayList3.size();
                                        while (i < size2) {
                                            Object obj3 = arrayList3.get(i);
                                            i++;
                                            o29 o29Var = (o29) obj3;
                                            try {
                                                m29 m29Var = o29Var.a;
                                                o29Var.a = null;
                                                if (m29Var != null) {
                                                    m29Var.g(lu4Var2);
                                                }
                                            } catch (LinkageError | RuntimeException e3) {
                                                try {
                                                    pj4.g(e3, true);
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
                    p29Var.d.remove(n29Var);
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
                privacySettingsActivity.d = (TL_account.Password) this.c;
                privacySettingsActivity.J0();
                return;
            default:
                PrivacySettingsActivity privacySettingsActivity2 = (PrivacySettingsActivity) this.b;
                f3c f3cVar = (f3c) this.c;
                boolean z2 = !privacySettingsActivity2.Z;
                privacySettingsActivity2.Z = z2;
                f3cVar.setChecked(z2);
                return;
        }
    }
}
