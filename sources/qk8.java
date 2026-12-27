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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qk8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qk8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        mub mubVar;
        fvb fvbVar;
        du1 du1Var;
        ts4 ts4Var;
        ts4 ts4Var2;
        Object obj = null;
        int i = 0;
        Object[] objArr = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                fm8 fm8Var = (fm8) this.b;
                ls5 ls5Var = (ls5) this.c;
                fm8Var.removeView(ls5Var);
                if (fm8Var.H1 == ls5Var) {
                    fm8Var.H1 = null;
                    return;
                }
                return;
            case 1:
                fm8 fm8Var2 = (fm8) this.b;
                nub D = nub.D((Activity) this.c, fm8Var2.g2);
                s50 s50Var = fm8Var2.q2;
                long j = (s50Var == null || (fvbVar = (fvb) s50Var.c) == null) ? 0L : fvbVar.currentPosition;
                File f = fm8Var2.s1.f();
                TL_stories.StoryItem storyItem = fm8Var2.s1.a;
                vqb vqbVar = new vqb();
                vqbVar.n = true;
                vqbVar.t = storyItem.media;
                int i2 = vqbVar.a;
                vqbVar.q = wp7.w1(i2).C1(storyItem.dialogId);
                vqbVar.r = storyItem.id;
                vqbVar.s = storyItem.caption;
                vqbVar.L = f;
                vqbVar.M = false;
                vqbVar.k0 = 720;
                vqbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                    vqbVar.K = false;
                    if (f != null) {
                        vqbVar.h(f.getAbsolutePath());
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    vqbVar.K = true;
                    TLRPC.Document document = messageMedia.document;
                    if (document != null && document.attributes != null) {
                        int i3 = 0;
                        while (true) {
                            if (i3 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i3);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    vqbVar.k0 = documentAttribute.w;
                                    vqbVar.l0 = documentAttribute.h;
                                    vqbVar.i = documentAttribute.duration;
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
                            vqbVar.N = str;
                        } else if (document2.thumbs != null) {
                            for (int i4 = 0; i4 < storyItem.media.document.thumbs.size(); i4++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i4);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    vqbVar.O = lz5.B(null, photoSize.bytes);
                                } else {
                                    gk4.I(i2);
                                    File M = gk4.M(photoSize, null, true, true);
                                    if (M != null && M.exists()) {
                                        vqbVar.N = M.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                vqbVar.z();
                vqbVar.e(storyItem);
                gub d = iub.d(fm8Var2.n0);
                RectF rectF = D.L;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i5 = D.c;
                if (!D.d) {
                    if (wp7.w1(i5).B2()) {
                        i5.b(i5);
                    } else {
                        D.y0 = false;
                        D.e = false;
                        D.G2 = false;
                        if (windowManager != null && (mubVar = D.n) != null && mubVar.getParent() == null) {
                            an.x3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.O1 = vqbVar;
                        ssb.a(i5, vqbVar);
                        vqb vqbVar2 = D.O1;
                        D.S1 = (vqbVar2 == null || !vqbVar2.K) ? 0 : 1;
                        D.w0.g = false;
                        if (d != null) {
                            D.J = d;
                            D.N = d.a;
                            rectF.set(d.c);
                            D.K = d.b;
                            D.J.e();
                        } else {
                            D.N = false;
                            float M2 = an.M(100.0f);
                            Point point = an.q;
                            rectF.set(0.0f, M2, point.x, an.M(100.0f) + point.y);
                            D.K = an.M(8.0f);
                        }
                        D.r.c();
                        aub aubVar = D.l0;
                        boolean z = D.N;
                        aubVar.setBackgroundColor((z || !z) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.O = 0.0f;
                        an.i2(D.b);
                        vqb vqbVar3 = D.O1;
                        if (vqbVar3 != null) {
                            D.g1.setText(vqbVar3.C0);
                        }
                        D.K(new vsb(D, (byte) 19), j);
                        D.f1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.z0 = 0L;
                        D.A0 = "";
                    }
                }
                D.U = new lk8(fm8Var2, (byte) 12);
                D.V = new yd5(fm8Var2, D, b);
                return;
            case 2:
                ((xub) ((am8) this.b).x.u1).h(new w09(((gvb) this.c).f, 14, false));
                return;
            case 3:
                ((np8) this.b).s((Bitmap) this.c);
                return;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                ta3 ta3Var = (ta3) this.c;
                Drawable[] drawableArr = PhotoViewer.i9;
                xp5.V0(photoViewer.I, photoViewer.o4, ta3Var, null);
                return;
            case 5:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                mr8 mr8Var = (mr8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                if (mr8Var.getWindow() != null) {
                    mr8Var.s0(true);
                    qx1 qx1Var = photoViewer2.n4;
                    if (qx1Var == null || (du1Var = qx1Var.e0) == null) {
                        return;
                    }
                    du1Var.Q0(false);
                    return;
                }
                return;
            case 6:
                p7e p7eVar = (p7e) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr3 = PhotoViewer.i9;
                p7eVar.a(bitmap);
                return;
            case 7:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                as8 as8Var = (as8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.i9;
                as8Var.e.h();
                as8Var.c.postRunnable(new wt3((byte) 29));
                photoViewer3.i0.removeView(photoViewer3.R1);
                return;
            case 8:
                fo foVar = (fo) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.i9;
                ArrayList arrayList = foVar.h;
                bo boVar = foVar.n;
                if (boVar != null) {
                    arrayList.add(boVar);
                }
                bo boVar2 = foVar.r;
                if (boVar2 != null) {
                    arrayList.add(boVar2);
                }
                bo boVar3 = foVar.s;
                if (boVar3 != null) {
                    arrayList.add(boVar3);
                }
                foVar.n = new bo(bitmap2);
                foVar.r = null;
                foVar.s = null;
                foVar.t();
                return;
            case 9:
                or8 or8Var = (or8) this.b;
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = or8Var.c;
                ImageView imageView = photoViewer4.A3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                ts8 ts8Var = photoViewer4.I2;
                if (ts8Var != null) {
                    ts8Var.setOutlineProvider(null);
                    return;
                }
                return;
            case 10:
                wr8 wr8Var = (wr8) this.b;
                cke ckeVar = (cke) this.c;
                if (ckeVar.U() <= 0 || ckeVar.S() < ckeVar.U() - 590) {
                    return;
                }
                wr8Var.a.i0.invalidate();
                return;
            case 11:
                s sVar = (s) this.b;
                as8 as8Var2 = (as8) this.c;
                as8Var2.e.h();
                as8Var2.c.postRunnable(new wt3((byte) 29));
                try {
                    sVar.b.i0.removeView(as8Var2);
                    return;
                } catch (Exception e) {
                    lk4.g(e, true);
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
                zs8 zs8Var = (zs8) this.c;
                vVar2.r.u4 = false;
                if (zs8Var.s) {
                    return;
                }
                zs8Var.a.u0(false, true);
                return;
            case 14:
                pr8 pr8Var = (pr8) this.b;
                Runnable runnable = (Runnable) this.c;
                if (pr8Var.b.r4 == runnable) {
                    runnable.run();
                    return;
                }
                return;
            case 15:
                iu8 iu8Var = (iu8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (iu8Var.a == surfaceTexture && iu8Var.getSurfaceTexture() == null) {
                    iu8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
            case 16:
                ((yke) this.b).b((cle) this.c);
                return;
            case 17:
                fy8 fy8Var = (fy8) this.b;
                an.g((String) this.c);
                fy8Var.b(true);
                return;
            case 18:
                fy8 fy8Var2 = (fy8) this.b;
                an.g(hh7.i0(((TLRPC.PollAnswer) this.c).text, false));
                fy8Var2.b(true);
                return;
            case 19:
                fy8 fy8Var3 = (fy8) this.b;
                byte[] bArr = (byte[]) this.c;
                xoa B = xoa.B(fy8Var3.L.K1);
                hh7 hh7Var = fy8Var3.L;
                if (hh7Var != null && (hh7.q1(hh7Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long E0 = hh7.E0(hh7Var.k);
                    int i1 = hh7Var.i1();
                    b3d b3dVar = new b3d();
                    b3dVar.peer = B.getMessagesController().n1(E0);
                    b3dVar.msg_id = i1;
                    b3dVar.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    iv3 iv3Var = Utilities.d;
                    Objects.requireNonNull(iv3Var);
                    connectionsManager.sendRequestTyped(b3dVar, new ti2(iv3Var, objArr == true ? 1 : 0), new hy8(B, (byte) 22));
                }
                fy8Var3.b(true);
                return;
            case 20:
                ez8 ez8Var = (ez8) this.b;
                df2 df2Var = (df2) this.c;
                ez8Var.getClass();
                df2Var.run();
                ez8Var.a.remove(df2Var);
                return;
            case 21:
                kz8 kz8Var = (kz8) this.b;
                TLObject tLObject = (TLObject) this.c;
                kz8Var.Q = false;
                if (tLObject instanceof TLRPC.SearchPostsFlood) {
                    TLRPC.SearchPostsFlood searchPostsFlood = (TLRPC.SearchPostsFlood) tLObject;
                    kz8Var.d = searchPostsFlood;
                    if (searchPostsFlood.query_is_free) {
                        kz8Var.a(false);
                        return;
                    } else {
                        kz8Var.d();
                        kz8Var.c.j3.O(true);
                        return;
                    }
                }
                return;
            case 22:
                ((ege) this.b).a((Bitmap) this.c);
                return;
            case 23:
                ((n29) this.b).k((vqb) this.c);
                return;
            case 24:
                sg8 sg8Var = (sg8) this.b;
                vqb vqbVar4 = (vqb) this.c;
                n29 n29Var = (n29) sg8Var.d;
                Bitmap bitmap3 = n29Var.a;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    if (vqbVar4.M0 == n29Var.a) {
                        vqbVar4.M0 = null;
                    }
                    n29Var.a = null;
                    n29Var.invalidate();
                    return;
                }
                return;
            case 25:
                x29 x29Var = (x29) this.b;
                v29 v29Var = (v29) this.c;
                synchronized (x29Var.a) {
                    if (x29Var.f) {
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) x29Var.d.get(v29Var);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = arrayList2.get(i6);
                            i6++;
                            if (((w29) obj2).a != null) {
                                t29 t29Var = (t29) x29Var.c.get(v29Var);
                                if (t29Var != null) {
                                    ts4Var2 = t29Var.a;
                                } else {
                                    byte b2 = 21;
                                    if (x29Var.a()) {
                                        try {
                                            ef6 d2 = x29Var.h.a.d(v29Var.a, v29Var.b);
                                            d2.b();
                                            ts4Var = new ts4(d2, obj, b2);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e2) {
                                            try {
                                                lk4.g(e2, true);
                                            } catch (LinkageError | RuntimeException unused) {
                                            }
                                            ts4Var = new ts4(obj, e2, b2);
                                        }
                                        ts4Var2 = ts4Var;
                                    } else {
                                        ts4Var2 = new ts4(obj, x29Var.n, b2);
                                    }
                                }
                                synchronized (x29Var.a) {
                                    if (x29Var.f) {
                                        return;
                                    }
                                    if (t29Var == null && ((Throwable) ts4Var2.c) == null) {
                                        x29Var.d(v29Var, ts4Var2);
                                    }
                                    ArrayList arrayList3 = (ArrayList) x29Var.d.remove(v29Var);
                                    if (arrayList3 != null) {
                                        int size2 = arrayList3.size();
                                        while (i < size2) {
                                            Object obj3 = arrayList3.get(i);
                                            i++;
                                            w29 w29Var = (w29) obj3;
                                            try {
                                                u29 u29Var = w29Var.a;
                                                w29Var.a = null;
                                                if (u29Var != null) {
                                                    u29Var.i(ts4Var2);
                                                }
                                            } catch (LinkageError | RuntimeException e3) {
                                                try {
                                                    lk4.g(e3, true);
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
                    x29Var.d.remove(v29Var);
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
                cnd cndVar = (cnd) this.c;
                boolean z2 = !privacySettingsActivity2.Z;
                privacySettingsActivity2.Z = z2;
                cndVar.setChecked(z2);
                return;
        }
    }
}
