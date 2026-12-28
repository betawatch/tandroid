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
import org.telegram.ui.c0;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.VideoTrack;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class uce implements Vector.TLDeserializer, ksa, re, b8f, l8, af9, we6, nv2, b66, bva, ze9, xob, zi9, z55, u3a, Continuation, vfb, du5, NativeLifecycleLock.NativeDisposer, c08, OnCompleteListener, nof {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uce(ph8 ph8Var, eb4 eb4Var) {
        this.a = (byte) 10;
        this.b = ph8Var;
    }

    @Override // du5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        xcf xcfVar;
        int i;
        int i2;
        int i3;
        int i4;
        ycf ycfVar = (ycf) this.b;
        ImageReceiver imageReceiver2 = ycfVar.U;
        if (z) {
            if (ycfVar.R == null && ycfVar.h0 == null) {
                return;
            }
            int M = nm.M(150.0f);
            xk8 xk8Var = ycfVar.R;
            if (xk8Var != null) {
                int i5 = (int) ycfVar.S;
                ArrayList arrayList = xk8Var.w;
                int indexOf = arrayList.indexOf(xk8Var.b(i5));
                if (indexOf == -1) {
                    z4 = true;
                    i4 = 0;
                } else if (indexOf == arrayList.size() - 1) {
                    int videoDuration = xk8Var.getVideoDuration() / 1000;
                    z4 = true;
                    i4 = Math.min(25, (((int) (videoDuration <= 100 ? Math.ceil(videoDuration) : videoDuration <= 250 ? Math.ceil(videoDuration / 2.0f) : videoDuration <= 500 ? Math.ceil(videoDuration / 4.0f) : videoDuration <= 1000 ? Math.ceil(videoDuration / 5.0f) : Math.ceil(videoDuration / 10.0f))) - ((arrayList.size() - 1) * 25)) + 1);
                } else {
                    z4 = true;
                    i4 = 25;
                }
                float p = imageReceiver2.p() / Math.min(i4, 5);
                float n = imageReceiver2.n() / ((int) Math.ceil(i4 / 5.0f));
                xk8 xk8Var2 = ycfVar.R;
                int i6 = (int) ycfVar.S;
                int videoDuration2 = xk8Var2.getVideoDuration() / 1000;
                int min = Math.min(videoDuration2 <= 100 ? ((int) Math.ceil(i6)) % 25 : videoDuration2 <= 250 ? ((int) Math.ceil(i6 / 2.0f)) % 25 : videoDuration2 <= 500 ? ((int) Math.ceil(i6 / 4.0f)) % 25 : videoDuration2 <= 1000 ? ((int) Math.ceil(i6 / 5.0f)) % 25 : ((int) Math.ceil(i6 / 10.0f)) % 25, i4 - 1);
                ycfVar.V = (int) ((min % 5) * p);
                ycfVar.W = (int) ((min / 5) * n);
                i = (int) p;
                ycfVar.a0 = i;
                i2 = (int) n;
                ycfVar.b0 = i2;
            } else {
                z4 = true;
                int i7 = 0;
                while (true) {
                    if (i7 >= ycfVar.h0.size()) {
                        xcfVar = null;
                        break;
                    }
                    xcfVar = (xcf) ycfVar.h0.get(i7);
                    double d = i7 == 0 ? 0.0d : xcfVar.a;
                    double d2 = i7 == ycfVar.h0.size() + (-1) ? 9.9999999E7d : ((xcf) ycfVar.h0.get(i7 + 1)).a;
                    double d3 = ycfVar.S;
                    if (d3 >= d && d3 <= d2) {
                        break;
                    } else {
                        i7++;
                    }
                }
                if (xcfVar == null) {
                    return;
                }
                ycfVar.V = xcfVar.b;
                ycfVar.W = xcfVar.c;
                i = ycfVar.f0;
                ycfVar.a0 = i;
                i2 = ycfVar.g0;
                ycfVar.b0 = i2;
            }
            ycfVar.T = z4;
            float f = i / i2;
            if (f > 1.0f) {
                i3 = (int) (M / f);
            } else {
                M = (int) (M * f);
                i3 = M;
            }
            ViewGroup.LayoutParams layoutParams = ycfVar.getLayoutParams();
            if (ycfVar.getVisibility() == 0 && layoutParams.width == M && layoutParams.height == i3) {
                return;
            }
            layoutParams.width = M;
            layoutParams.height = i3;
            ycfVar.setVisibility(0);
            ycfVar.requestLayout();
        }
    }

    @Override // u3a
    public final xo6 L0() {
        return null;
    }

    @Override // b66
    public final void a(String str) {
        ize izeVar = (ize) this.b;
        izeVar.Y1 = str;
        izeVar.d2.O(true);
    }

    @Override // nv2
    public final void accept(Object obj) {
        ((hye) this.b).a((bb4) obj);
    }

    @Override // nof
    public final void b(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 28:
                ((oof) obj).M.setShadowLayer(f * 2.0f, f2, -0.0f, ro2.p(i, Math.round(Color.alpha(i) * 0.5f)));
                break;
            default:
                ((uo) obj).s(f, f2, i);
                break;
        }
    }

    @Override // l8
    public final void d() {
        ((ooe) this.b).e();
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

    @Override // ze9
    public final void e(float f, float f2, int i, View view) {
        a5f a5fVar = (a5f) this.b;
        d3f G = a5fVar.V1.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof dmc) {
                dmc dmcVar = (dmc) obj;
                TL_stars.StarGift starGift = dmcVar.gift;
                if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    c3b c3bVar = new c3b(a5fVar.getContext(), a5fVar.a, a5fVar.R1, a5fVar.K0, null);
                    c3bVar.P2 = a5fVar.T1.b.contains(dmcVar);
                    c3bVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                    c3bVar.show();
                }
            }
        }
    }

    @Override // af9
    public final boolean f(int i, View view) {
        ((dse) this.b).N.f(i, view);
        return true;
    }

    @Override // ksa
    public final float g(RecyclerView recyclerView) {
        return msa.j(recyclerView);
    }

    @Override // vfb, yd1
    public final long get() {
        ccf ccfVar = ((dj8) this.b).a.J2;
        if (ccfVar != null) {
            return ccfVar.S();
        }
        return 0L;
    }

    @Override // xob
    public final Object h() {
        h0a h0aVar = (h0a) ((dc0) this.b).i;
        SQLiteDatabase a = h0aVar.a();
        a.beginTransaction();
        try {
            a.compileStatement("DELETE FROM log_event_dropped").execute();
            a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + h0aVar.b.f()).execute();
            a.setTransactionSuccessful();
            a.endTransaction();
            return null;
        } catch (Throwable th) {
            a.endTransaction();
            throw th;
        }
    }

    @Override // ksa
    public final RecyclerView i(View view) {
        ((r7b) this.b).getClass();
        return ((p7b) view).a;
    }

    @Override // we6
    public final void invoke(Object obj) {
        xv9 xv9Var = (xv9) obj;
        ((eye) ((ph8) this.b).b).p.getClass();
        xv9Var.a[0] = true;
        xv9Var.b.countDown();
    }

    @Override // b8f
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ((boe) this.b).i0((d3f) obj, (View) obj2);
    }

    @Override // z55
    public final int k() {
        return aje.u0(aje.U6, ((e7f) this.b).K0);
    }

    @Override // u3a
    public final boolean l1(int i) {
        return true;
    }

    @Override // bva
    public final void m(int i) {
        d8f d8fVar = ((d3f) this.b).D;
        if (d8fVar != null) {
            d8fVar.a(Integer.valueOf(i));
        }
    }

    @Override // ksa
    public final /* synthetic */ void n(RecyclerView recyclerView) {
        g59.a(recyclerView);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        xfg.b((Intent) this.b);
    }

    @Override // u3a
    public final void q(int i) {
        o7f o7fVar = (o7f) this.b;
        if (o7fVar.h == null && !o7fVar.f.e()) {
            o7fVar.w.f.e(false, true);
        }
        o7fVar.f();
    }

    @Override // c08
    public final g0g q1(View view, g0g g0gVar) {
        View fragmentView;
        dq6 dq6Var = (dq6) ((gff) this.b);
        dx5 J0 = nm.J0(g0gVar, false);
        int i = J0.a;
        dq6Var.T = i;
        int i2 = J0.c;
        dq6Var.U = i2;
        dq6Var.S = J0.d;
        boolean a = dq6Var.K.a();
        int M = a ? nm.M(44.0f) : 0;
        dq6Var.K.setPadding(0, 0, 0, dq6Var.S);
        int M2 = nm.M(72.0f) + dq6Var.S + M;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dq6Var.O.getLayoutParams();
        if (marginLayoutParams.height != M2) {
            marginLayoutParams.height = M2;
            dq6Var.O.setLayoutParams(marginLayoutParams);
        }
        int i3 = a ? dq6Var.S + M : 0;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) dq6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i3 || marginLayoutParams2.leftMargin != i || marginLayoutParams2.rightMargin != i2) {
            marginLayoutParams2.leftMargin = i;
            marginLayoutParams2.rightMargin = i2;
            marginLayoutParams2.bottomMargin = i3;
            dq6Var.c.setLayoutParams(marginLayoutParams2);
        }
        dq6Var.L.setPadding(i, 0, i2, dq6Var.S);
        if (a) {
            g0gVar = g0gVar.a.m(0, 0, 0, dq6Var.S);
        }
        dq6Var.t0();
        dq6Var.r0();
        SparseArray sparseArray = dq6Var.a;
        int size = sparseArray.size();
        for (int i4 = 0; i4 < size; i4++) {
            eff effVar = (eff) sparseArray.valueAt(i4);
            if (effVar != null && (fragmentView = effVar.a.getFragmentView()) != null) {
                fef.b(fragmentView, g0gVar);
            }
        }
        return g0g.b;
    }

    @Override // u3a
    public final xo6 r0() {
        return null;
    }

    @Override // zi9
    public final void s(long j, z68 z68Var) {
        lug.b(j, z68Var, ((w7a) this.b).c);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ThemeActivity themeActivity = ((kje) obj).a;
                boolean M0 = themeActivity.M0(nm.S1() ? 18 : 16);
                if (themeActivity.L0(17, true)) {
                    M0 = true;
                }
                if (M0) {
                    c0 c0Var = themeActivity.a;
                    i2 = themeActivity.textSizeRow;
                    c0Var.h(i2, new Object());
                    c0 c0Var2 = themeActivity.a;
                    i3 = themeActivity.bubbleRadiusRow;
                    c0Var2.h(i3, new Object());
                }
                if (themeActivity.c != null) {
                    zie Q0 = aje.Q0("Blue");
                    zie B0 = aje.B0();
                    SparseArray sparseArray = Q0.e0;
                    byte b2 = aje.n;
                    yie yieVar = (yie) sparseArray.get(b2);
                    if (yieVar != null) {
                        vie vieVar = new vie();
                        vieVar.c = "d";
                        vieVar.a = "Blue_99_wp.jpg";
                        vieVar.b = "Blue_99_wp.jpg";
                        yieVar.y = vieVar;
                        Q0.v(vieVar);
                    }
                    if (Q0 == B0) {
                        if (Q0.c0 == b2) {
                            aje.t1(true);
                            break;
                        } else {
                            aje.K1(B0, themeActivity.f == 1, b2, null);
                            themeActivity.a.g(themeActivity.y0);
                            break;
                        }
                    } else {
                        Q0.u(b2);
                        aje.y1(Q0, true, false, true, false, false);
                        themeActivity.c.K1(Q0, null);
                        themeActivity.c.E0(0);
                        break;
                    }
                }
                break;
            case 4:
                ple pleVar = ((yke) obj).a;
                zie zieVar = pleVar.j0;
                aje.i0(zieVar, pleVar.w, true);
                aje.o();
                aje.s1(false, false);
                yv7.e().k(yv7.C4, zieVar, Boolean.valueOf(pleVar.k0), null, -1);
                pleVar.finishFragment();
                break;
            default:
                ((q2f) ((uv8) obj).b).M0(true);
                break;
        }
    }

    @Override // ze9
    public final boolean z(View view) {
        return false;
    }

    public /* synthetic */ uce(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // bva
    public final void o() {
    }

    @Override // u3a
    public final void F1(ArrayList arrayList) {
    }

    @Override // du5
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override // du5
    public final void J(int i, Drawable drawable) {
    }

    @Override // ze9
    public final void r(View view, float f, float f2) {
    }
}
