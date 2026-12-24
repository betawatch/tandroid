// default package

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.VideoTrack;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jzb implements iyc, Vector.TLDeserializer, q3b, we, n8, ko9, hl6, ny2, hc6, k6b, jo9, c1c, ks9, ha5, vda, Continuation, mrb, b06, NativeLifecycleLock.NativeDisposer, x78, OnCompleteListener, ued {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jzb(r39 r39Var, af4 af4Var) {
        this.a = (byte) 11;
        this.b = r39Var;
    }

    @Override // x78
    public final rqd A1(View view, rqd rqdVar) {
        View fragmentView;
        sw6 sw6Var = (sw6) ((m5d) this.b);
        b36 J0 = cn.J0(rqdVar, false);
        int i = J0.a;
        sw6Var.T = i;
        int i2 = J0.c;
        sw6Var.U = i2;
        sw6Var.S = J0.d;
        boolean a = sw6Var.K.a();
        int M = a ? cn.M(44.0f) : 0;
        sw6Var.K.setPadding(0, 0, 0, sw6Var.S);
        int M2 = cn.M(72.0f) + sw6Var.S + M;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) sw6Var.O.getLayoutParams();
        if (marginLayoutParams.height != M2) {
            marginLayoutParams.height = M2;
            sw6Var.O.setLayoutParams(marginLayoutParams);
        }
        int i3 = a ? sw6Var.S + M : 0;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) sw6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i3 || marginLayoutParams2.leftMargin != i || marginLayoutParams2.rightMargin != i2) {
            marginLayoutParams2.leftMargin = i;
            marginLayoutParams2.rightMargin = i2;
            marginLayoutParams2.bottomMargin = i3;
            sw6Var.c.setLayoutParams(marginLayoutParams2);
        }
        sw6Var.L.setPadding(i, 0, i2, sw6Var.S);
        if (a) {
            rqdVar = rqdVar.a.m(0, 0, 0, sw6Var.S);
        }
        sw6Var.s0();
        sw6Var.q0();
        SparseArray sparseArray = sw6Var.a;
        int size = sparseArray.size();
        for (int i4 = 0; i4 < size; i4++) {
            k5d k5dVar = (k5d) sparseArray.valueAt(i4);
            if (k5dVar != null && (fragmentView = k5dVar.a.getFragmentView()) != null) {
                m4d.b(fragmentView, rqdVar);
            }
        }
        return rqd.b;
    }

    @Override // jo9
    public final boolean G(View view) {
        return false;
    }

    @Override // vda
    public final mv6 H0() {
        return null;
    }

    @Override // hc6
    public final void a(String str) {
        gpc gpcVar = (gpc) this.b;
        gpcVar.Y1 = str;
        gpcVar.d2.O(true);
    }

    @Override // ny2
    public final void accept(Object obj) {
        ((boc) this.b).a((xe4) obj);
    }

    @Override // n8
    public final void b() {
        ((kec) this.b).e();
    }

    @Override // ued
    public final void c(float f, float f2, int i) {
        ((ved) this.b).M.setShadowLayer(f * 2.0f, f2, -0.0f, or2.p(i, Math.round(Color.alpha(i) * 0.5f)));
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        ((aic) this.b).N.d(i, view);
        return true;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLRPC.PhotoSize lambda$readParams$0;
        TLRPC.PhotoSize lambda$readParams$02;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                lambda$readParams$0 = ((TLRPC.TL_stickerSet) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$0;
            default:
                lambda$readParams$02 = ((TLRPC.TL_stickerSet_layer143) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$02;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override // jo9
    public final void f(float f, float f2, int i, View view) {
        evc evcVar = (evc) this.b;
        htc G = evcVar.V1.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                TL_stars.StarGift starGift = savedStarGift.gift;
                if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    meb mebVar = new meb(evcVar.getContext(), evcVar.a, evcVar.R1, evcVar.K0, null);
                    mebVar.P2 = evcVar.T1.b.contains(savedStarGift);
                    mebVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                    mebVar.show();
                }
            }
        }
    }

    @Override // q3b
    public final float g(RecyclerView recyclerView) {
        return s3b.j(recyclerView);
    }

    @Override // mrb, nf1
    public final long get() {
        m2d m2dVar = ((rr8) this.b).a.J2;
        if (m2dVar != null) {
            return m2dVar.S();
        }
        return 0L;
    }

    @Override // q3b
    public final RecyclerView h(View view) {
        ((cjb) this.b).getClass();
        return ((ajb) view).a;
    }

    @Override // ha5
    public final int i() {
        return l8c.u0(l8c.U6, ((mxc) this.b).K0);
    }

    @Override // vda
    public final boolean i1(int i) {
        return true;
    }

    @Override // hl6
    public final void invoke(Object obj) {
        n5a n5aVar = (n5a) obj;
        ((ync) ((r39) this.b).b).p.getClass();
        n5aVar.a[0] = true;
        n5aVar.b.countDown();
    }

    @Override // k6b
    public final void j(int i) {
        kyc kycVar = ((htc) this.b).D;
        if (kycVar != null) {
            kycVar.a(Integer.valueOf(i));
        }
    }

    @Override // ks9
    public final void k(long j, ye8 ye8Var) {
        ake.b(j, ye8Var, ((yha) this.b).c);
    }

    @Override // vda
    public final void l(int i) {
        vxc vxcVar = (vxc) this.b;
        if (vxcVar.h == null && !vxcVar.f.e()) {
            vxcVar.w.f.e(false, true);
        }
        vxcVar.f();
    }

    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((kzb) obj3).h0((htc) obj);
                break;
            default:
                ((vdc) obj3).h0((htc) obj, (View) obj2);
                break;
        }
    }

    @Override // c1c
    public final Object n() {
        daa daaVar = (daa) ((vc0) this.b).i;
        SQLiteDatabase a = daaVar.a();
        a.beginTransaction();
        try {
            a.compileStatement("DELETE FROM log_event_dropped").execute();
            a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + daaVar.b.u()).execute();
            a.setTransactionSuccessful();
            a.endTransaction();
            return null;
        } catch (Throwable th) {
            a.endTransaction();
            throw th;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        h6e.b((Intent) this.b);
    }

    @Override // q3b
    public final /* synthetic */ void p(RecyclerView recyclerView) {
        dg9.a(recyclerView);
    }

    @Override // b06
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        f3d f3dVar;
        int i;
        int i2;
        int i3;
        int i4;
        g3d g3dVar = (g3d) this.b;
        ImageReceiver imageReceiver2 = g3dVar.U;
        if (z) {
            if (g3dVar.R == null && g3dVar.h0 == null) {
                return;
            }
            int M = cn.M(150.0f);
            lt8 lt8Var = g3dVar.R;
            if (lt8Var != null) {
                int i5 = (int) g3dVar.S;
                ArrayList arrayList = lt8Var.w;
                int indexOf = arrayList.indexOf(lt8Var.b(i5));
                if (indexOf == -1) {
                    z4 = true;
                    i4 = 0;
                } else if (indexOf == arrayList.size() - 1) {
                    int videoDuration = lt8Var.getVideoDuration() / 1000;
                    z4 = true;
                    i4 = Math.min(25, (((int) (videoDuration <= 100 ? Math.ceil(videoDuration) : videoDuration <= 250 ? Math.ceil(videoDuration / 2.0f) : videoDuration <= 500 ? Math.ceil(videoDuration / 4.0f) : videoDuration <= 1000 ? Math.ceil(videoDuration / 5.0f) : Math.ceil(videoDuration / 10.0f))) - ((arrayList.size() - 1) * 25)) + 1);
                } else {
                    z4 = true;
                    i4 = 25;
                }
                float p = imageReceiver2.p() / Math.min(i4, 5);
                float n = imageReceiver2.n() / ((int) Math.ceil(i4 / 5.0f));
                lt8 lt8Var2 = g3dVar.R;
                int i6 = (int) g3dVar.S;
                int videoDuration2 = lt8Var2.getVideoDuration() / 1000;
                int min = Math.min(videoDuration2 <= 100 ? ((int) Math.ceil(i6)) % 25 : videoDuration2 <= 250 ? ((int) Math.ceil(i6 / 2.0f)) % 25 : videoDuration2 <= 500 ? ((int) Math.ceil(i6 / 4.0f)) % 25 : videoDuration2 <= 1000 ? ((int) Math.ceil(i6 / 5.0f)) % 25 : ((int) Math.ceil(i6 / 10.0f)) % 25, i4 - 1);
                g3dVar.V = (int) ((min % 5) * p);
                g3dVar.W = (int) ((min / 5) * n);
                i = (int) p;
                g3dVar.a0 = i;
                i2 = (int) n;
                g3dVar.b0 = i2;
            } else {
                z4 = true;
                int i7 = 0;
                while (true) {
                    if (i7 >= g3dVar.h0.size()) {
                        f3dVar = null;
                        break;
                    }
                    f3dVar = (f3d) g3dVar.h0.get(i7);
                    double d = i7 == 0 ? 0.0d : f3dVar.a;
                    double d2 = i7 == g3dVar.h0.size() + (-1) ? 9.9999999E7d : ((f3d) g3dVar.h0.get(i7 + 1)).a;
                    double d3 = g3dVar.S;
                    if (d3 >= d && d3 <= d2) {
                        break;
                    } else {
                        i7++;
                    }
                }
                if (f3dVar == null) {
                    return;
                }
                g3dVar.V = f3dVar.b;
                g3dVar.W = f3dVar.c;
                i = g3dVar.f0;
                g3dVar.a0 = i;
                i2 = g3dVar.g0;
                g3dVar.b0 = i2;
            }
            g3dVar.T = z4;
            float f = i / i2;
            if (f > 1.0f) {
                i3 = (int) (M / f);
            } else {
                M = (int) (M * f);
                i3 = M;
            }
            ViewGroup.LayoutParams layoutParams = g3dVar.getLayoutParams();
            if (g3dVar.getVisibility() == 0 && layoutParams.width == M && layoutParams.height == i3) {
                return;
            }
            layoutParams.width = M;
            layoutParams.height = i3;
            g3dVar.setVisibility(0);
            g3dVar.requestLayout();
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override // vda
    public final mv6 u0() {
        return null;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ThemeActivity themeActivity = ((v8c) obj).a;
                boolean M0 = themeActivity.M0(cn.S1() ? 18 : 16);
                if (themeActivity.L0(17, true)) {
                    M0 = true;
                }
                if (M0) {
                    f0 f0Var = themeActivity.a;
                    i2 = themeActivity.textSizeRow;
                    f0Var.h(i2, new Object());
                    f0 f0Var2 = themeActivity.a;
                    i3 = themeActivity.bubbleRadiusRow;
                    f0Var2.h(i3, new Object());
                }
                if (themeActivity.c != null) {
                    k8c Q0 = l8c.Q0("Blue");
                    k8c B0 = l8c.B0();
                    SparseArray sparseArray = Q0.e0;
                    byte b2 = l8c.n;
                    j8c j8cVar = (j8c) sparseArray.get(b2);
                    if (j8cVar != null) {
                        g8c g8cVar = new g8c();
                        g8cVar.c = "d";
                        g8cVar.a = "Blue_99_wp.jpg";
                        g8cVar.b = "Blue_99_wp.jpg";
                        j8cVar.y = g8cVar;
                        Q0.v(g8cVar);
                    }
                    if (Q0 == B0) {
                        if (Q0.c0 == b2) {
                            l8c.t1(true);
                            break;
                        } else {
                            l8c.K1(B0, themeActivity.f == 1, b2, null);
                            themeActivity.a.g(themeActivity.y0);
                            break;
                        }
                    } else {
                        Q0.u(b2);
                        l8c.y1(Q0, true, false, true, false, false);
                        themeActivity.c.J1(Q0, null);
                        themeActivity.c.E0(0);
                        break;
                    }
                }
                break;
            case 5:
                hbc hbcVar = ((lac) obj).a;
                k8c k8cVar = hbcVar.j0;
                l8c.i0(k8cVar, hbcVar.w, true);
                l8c.o();
                l8c.s1(false, false);
                j38.e().k(j38.C4, k8cVar, Boolean.valueOf(hbcVar.k0), null, -1);
                hbcVar.finishFragment();
                break;
            default:
                ((ssc) obj).a.M0(true);
                break;
        }
    }

    public /* synthetic */ jzb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // k6b
    public final void o() {
    }

    @Override // vda
    public final void l1(ArrayList arrayList) {
    }

    @Override // b06
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // b06
    public final void A(int i, Drawable drawable) {
    }

    @Override // jo9
    public final void x(View view, float f, float f2) {
    }
}
