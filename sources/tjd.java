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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.VideoTrack;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tjd implements Vector.TLDeserializer, j2b, ve, cge, n8, fn9, zk6, ey2, xb6, e5b, en9, ozb, fr9, aa5, oca, Continuation, gqb, rz5, NativeLifecycleLock.NativeDisposer, v68, OnCompleteListener, mwe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tjd(qr8 qr8Var, se4 se4Var) {
        this.a = (byte) 10;
        this.b = qr8Var;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        View fragmentView;
        jw6 jw6Var = (jw6) ((dne) this.b);
        r26 J0 = an.J0(h8fVar, false);
        int i = J0.a;
        jw6Var.T = i;
        int i2 = J0.c;
        jw6Var.U = i2;
        jw6Var.S = J0.d;
        boolean a = jw6Var.K.a();
        int M = a ? an.M(44.0f) : 0;
        jw6Var.K.setPadding(0, 0, 0, jw6Var.S);
        int M2 = an.M(72.0f) + jw6Var.S + M;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) jw6Var.O.getLayoutParams();
        if (marginLayoutParams.height != M2) {
            marginLayoutParams.height = M2;
            jw6Var.O.setLayoutParams(marginLayoutParams);
        }
        int i3 = a ? jw6Var.S + M : 0;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) jw6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i3 || marginLayoutParams2.leftMargin != i || marginLayoutParams2.rightMargin != i2) {
            marginLayoutParams2.leftMargin = i;
            marginLayoutParams2.rightMargin = i2;
            marginLayoutParams2.bottomMargin = i3;
            jw6Var.c.setLayoutParams(marginLayoutParams2);
        }
        jw6Var.L.setPadding(i, 0, i2, jw6Var.S);
        if (a) {
            h8fVar = h8fVar.a.m(0, 0, 0, jw6Var.S);
        }
        jw6Var.t0();
        jw6Var.r0();
        SparseArray sparseArray = jw6Var.a;
        int size = sparseArray.size();
        for (int i4 = 0; i4 < size; i4++) {
            bne bneVar = (bne) sparseArray.valueAt(i4);
            if (bneVar != null && (fragmentView = bneVar.a.getFragmentView()) != null) {
                dme.b(fragmentView, h8fVar);
            }
        }
        return h8f.b;
    }

    @Override // oca
    public final dv6 F() {
        return null;
    }

    @Override // oca
    public final dv6 H() {
        return null;
    }

    @Override // oca
    public final boolean J(int i) {
        return true;
    }

    @Override // xb6
    public final void a(String str) {
        z6e z6eVar = (z6e) this.b;
        z6eVar.Y1 = str;
        z6eVar.d2.O(true);
    }

    @Override // ey2
    public final void accept(Object obj) {
        ((t5e) this.b).a((pe4) obj);
    }

    @Override // n8
    public final void b() {
        ((bwd) this.b).e();
    }

    @Override // mwe
    public final void c(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 28:
                ((nwe) obj).M.setShadowLayer(f * 2.0f, f2, -0.0f, fr2.p(i, Math.round(Color.alpha(i) * 0.5f)));
                break;
            default:
                ((hp) obj).s(f, f2, i);
                break;
        }
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        wce wceVar = (wce) this.b;
        zae G = wceVar.V1.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                TL_stars.StarGift starGift = savedStarGift.gift;
                if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    hdb hdbVar = new hdb(wceVar.getContext(), wceVar.a, wceVar.R1, wceVar.K0, null);
                    hdbVar.P2 = wceVar.T1.b.contains(savedStarGift);
                    hdbVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                    hdbVar.show();
                }
            }
        }
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLRPC.PhotoSize lambda$readParams$0;
        TLRPC.PhotoSize lambda$readParams$02;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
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

    @Override // fn9
    public final boolean e(int i, View view) {
        ((rzd) this.b).N.e(i, view);
        return true;
    }

    @Override // ozb
    public final Object f() {
        x8a x8aVar = (x8a) ((tc0) this.b).i;
        SQLiteDatabase a = x8aVar.a();
        a.beginTransaction();
        try {
            a.compileStatement("DELETE FROM log_event_dropped").execute();
            a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + x8aVar.b.t()).execute();
            a.setTransactionSuccessful();
            a.endTransaction();
            return null;
        } catch (Throwable th) {
            a.endTransaction();
            throw th;
        }
    }

    @Override // j2b
    public final float g(RecyclerView recyclerView) {
        return l2b.j(recyclerView);
    }

    @Override // gqb, gf1
    public final long get() {
        cke ckeVar = ((mq8) this.b).a.J2;
        if (ckeVar != null) {
            return ckeVar.S();
        }
        return 0L;
    }

    @Override // aa5
    public final int h() {
        return fqd.u0(fqd.U6, ((ffe) this.b).K0);
    }

    @Override // j2b
    public final RecyclerView i(View view) {
        ((whb) this.b).getClass();
        return ((uhb) view).a;
    }

    @Override // zk6
    public final void invoke(Object obj) {
        g4a g4aVar = (g4a) obj;
        ((q5e) ((qr8) this.b).b).p.getClass();
        g4aVar.a[0] = true;
        g4aVar.b.countDown();
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ((nvd) this.b).i0((zae) obj, (View) obj2);
    }

    @Override // oca
    public final void k(int i) {
        pfe pfeVar = (pfe) this.b;
        if (pfeVar.h == null && !pfeVar.f.e()) {
            pfeVar.w.f.e(false, true);
        }
        pfeVar.f();
    }

    @Override // e5b
    public final void m(int i) {
        ege egeVar = ((zae) this.b).D;
        if (egeVar != null) {
            egeVar.a(Integer.valueOf(i));
        }
    }

    @Override // j2b
    public final /* synthetic */ void n(RecyclerView recyclerView) {
        dd9.a(recyclerView);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ThemeActivity themeActivity = ((pqd) obj).a;
                boolean M0 = themeActivity.M0(an.S1() ? 18 : 16);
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
                    eqd Q0 = fqd.Q0("Blue");
                    eqd B0 = fqd.B0();
                    SparseArray sparseArray = Q0.e0;
                    byte b2 = fqd.n;
                    dqd dqdVar = (dqd) sparseArray.get(b2);
                    if (dqdVar != null) {
                        aqd aqdVar = new aqd();
                        aqdVar.c = "d";
                        aqdVar.a = "Blue_99_wp.jpg";
                        aqdVar.b = "Blue_99_wp.jpg";
                        dqdVar.y = aqdVar;
                        Q0.v(aqdVar);
                    }
                    if (Q0 == B0) {
                        if (Q0.c0 == b2) {
                            fqd.t1(true);
                            break;
                        } else {
                            fqd.K1(B0, themeActivity.f == 1, b2, null);
                            themeActivity.a.g(themeActivity.y0);
                            break;
                        }
                    } else {
                        Q0.u(b2);
                        fqd.y1(Q0, true, false, true, false, false);
                        themeActivity.c.K1(Q0, null);
                        themeActivity.c.E0(0);
                        break;
                    }
                }
                break;
            case 4:
                atd atdVar = ((esd) obj).a;
                eqd eqdVar = atdVar.j0;
                fqd.i0(eqdVar, atdVar.w, true);
                fqd.o();
                fqd.s1(false, false);
                q28.e().k(q28.C4, eqdVar, Boolean.valueOf(atdVar.k0), null, -1);
                atdVar.finishFragment();
                break;
            default:
                ((kae) obj).a.M0(true);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        cof.b((Intent) this.b);
    }

    @Override // fr9
    public final void r(long j, td8 td8Var) {
        y1g.b(j, td8Var, ((rga) this.b).c);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    @Override // rz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        wke wkeVar;
        int i;
        int i2;
        int i3;
        int i4;
        xke xkeVar = (xke) this.b;
        ImageReceiver imageReceiver2 = xkeVar.U;
        if (z) {
            if (xkeVar.R == null && xkeVar.h0 == null) {
                return;
            }
            int M = an.M(150.0f);
            hs8 hs8Var = xkeVar.R;
            if (hs8Var != null) {
                int i5 = (int) xkeVar.S;
                ArrayList arrayList = hs8Var.w;
                int indexOf = arrayList.indexOf(hs8Var.b(i5));
                if (indexOf == -1) {
                    z4 = true;
                    i4 = 0;
                } else if (indexOf == arrayList.size() - 1) {
                    int videoDuration = hs8Var.getVideoDuration() / 1000;
                    z4 = true;
                    i4 = Math.min(25, (((int) (videoDuration <= 100 ? Math.ceil(videoDuration) : videoDuration <= 250 ? Math.ceil(videoDuration / 2.0f) : videoDuration <= 500 ? Math.ceil(videoDuration / 4.0f) : videoDuration <= 1000 ? Math.ceil(videoDuration / 5.0f) : Math.ceil(videoDuration / 10.0f))) - ((arrayList.size() - 1) * 25)) + 1);
                } else {
                    z4 = true;
                    i4 = 25;
                }
                float p = imageReceiver2.p() / Math.min(i4, 5);
                float n = imageReceiver2.n() / ((int) Math.ceil(i4 / 5.0f));
                hs8 hs8Var2 = xkeVar.R;
                int i6 = (int) xkeVar.S;
                int videoDuration2 = hs8Var2.getVideoDuration() / 1000;
                int min = Math.min(videoDuration2 <= 100 ? ((int) Math.ceil(i6)) % 25 : videoDuration2 <= 250 ? ((int) Math.ceil(i6 / 2.0f)) % 25 : videoDuration2 <= 500 ? ((int) Math.ceil(i6 / 4.0f)) % 25 : videoDuration2 <= 1000 ? ((int) Math.ceil(i6 / 5.0f)) % 25 : ((int) Math.ceil(i6 / 10.0f)) % 25, i4 - 1);
                xkeVar.V = (int) ((min % 5) * p);
                xkeVar.W = (int) ((min / 5) * n);
                i = (int) p;
                xkeVar.a0 = i;
                i2 = (int) n;
                xkeVar.b0 = i2;
            } else {
                z4 = true;
                int i7 = 0;
                while (true) {
                    if (i7 >= xkeVar.h0.size()) {
                        wkeVar = null;
                        break;
                    }
                    wkeVar = (wke) xkeVar.h0.get(i7);
                    double d = i7 == 0 ? 0.0d : wkeVar.a;
                    double d2 = i7 == xkeVar.h0.size() + (-1) ? 9.9999999E7d : ((wke) xkeVar.h0.get(i7 + 1)).a;
                    double d3 = xkeVar.S;
                    if (d3 >= d && d3 <= d2) {
                        break;
                    } else {
                        i7++;
                    }
                }
                if (wkeVar == null) {
                    return;
                }
                xkeVar.V = wkeVar.b;
                xkeVar.W = wkeVar.c;
                i = xkeVar.f0;
                xkeVar.a0 = i;
                i2 = xkeVar.g0;
                xkeVar.b0 = i2;
            }
            xkeVar.T = z4;
            float f = i / i2;
            if (f > 1.0f) {
                i3 = (int) (M / f);
            } else {
                M = (int) (M * f);
                i3 = M;
            }
            ViewGroup.LayoutParams layoutParams = xkeVar.getLayoutParams();
            if (xkeVar.getVisibility() == 0 && layoutParams.width == M && layoutParams.height == i3) {
                return;
            }
            layoutParams.width = M;
            layoutParams.height = i3;
            xkeVar.setVisibility(0);
            xkeVar.requestLayout();
        }
    }

    public /* synthetic */ tjd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // e5b
    public final void p() {
    }

    @Override // oca
    public final void L(ArrayList arrayList) {
    }

    @Override // rz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // rz5
    public final void N(int i, Drawable drawable) {
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }
}
