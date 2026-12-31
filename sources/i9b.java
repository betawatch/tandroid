// default package

import android.database.sqlite.SQLiteDatabase;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.c0;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class i9b implements wsa, CameraController.VideoTakeCallback, lx7, zt2, wjf, mna, te, cze, n8, hb9, mb6, fr7, s26, c05, eqa, gb9, ujb, hf9, g35, rz9, Continuation, lab, xq5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i9b(w6b w6bVar, e94 e94Var) {
        this.a = (byte) 14;
        this.b = w6bVar;
    }

    @Override // xq5
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        wof wofVar;
        int i;
        int i2;
        int i3;
        int i4;
        xof xofVar = (xof) this.b;
        ImageReceiver imageReceiver2 = xofVar.U;
        if (z) {
            if (xofVar.R == null && xofVar.h0 == null) {
                return;
            }
            int M = pm.M(150.0f);
            uh8 uh8Var = xofVar.R;
            if (uh8Var != null) {
                int i5 = (int) xofVar.S;
                ArrayList arrayList = uh8Var.w;
                int indexOf = arrayList.indexOf(uh8Var.b(i5));
                if (indexOf == -1) {
                    z4 = true;
                    i4 = 0;
                } else if (indexOf == arrayList.size() - 1) {
                    int videoDuration = uh8Var.getVideoDuration() / 1000;
                    z4 = true;
                    i4 = Math.min(25, (((int) (videoDuration <= 100 ? Math.ceil(videoDuration) : videoDuration <= 250 ? Math.ceil(videoDuration / 2.0f) : videoDuration <= 500 ? Math.ceil(videoDuration / 4.0f) : videoDuration <= 1000 ? Math.ceil(videoDuration / 5.0f) : Math.ceil(videoDuration / 10.0f))) - ((arrayList.size() - 1) * 25)) + 1);
                } else {
                    z4 = true;
                    i4 = 25;
                }
                float p = imageReceiver2.p() / Math.min(i4, 5);
                float n = imageReceiver2.n() / ((int) Math.ceil(i4 / 5.0f));
                uh8 uh8Var2 = xofVar.R;
                int i6 = (int) xofVar.S;
                int videoDuration2 = uh8Var2.getVideoDuration() / 1000;
                int min = Math.min(videoDuration2 <= 100 ? ((int) Math.ceil(i6)) % 25 : videoDuration2 <= 250 ? ((int) Math.ceil(i6 / 2.0f)) % 25 : videoDuration2 <= 500 ? ((int) Math.ceil(i6 / 4.0f)) % 25 : videoDuration2 <= 1000 ? ((int) Math.ceil(i6 / 5.0f)) % 25 : ((int) Math.ceil(i6 / 10.0f)) % 25, i4 - 1);
                xofVar.V = (int) ((min % 5) * p);
                xofVar.W = (int) ((min / 5) * n);
                i = (int) p;
                xofVar.a0 = i;
                i2 = (int) n;
                xofVar.b0 = i2;
            } else {
                z4 = true;
                int i7 = 0;
                while (true) {
                    if (i7 >= xofVar.h0.size()) {
                        wofVar = null;
                        break;
                    }
                    wofVar = (wof) xofVar.h0.get(i7);
                    double d = i7 == 0 ? 0.0d : wofVar.a;
                    double d2 = i7 == xofVar.h0.size() + (-1) ? 9.9999999E7d : ((wof) xofVar.h0.get(i7 + 1)).a;
                    double d3 = xofVar.S;
                    if (d3 >= d && d3 <= d2) {
                        break;
                    } else {
                        i7++;
                    }
                }
                if (wofVar == null) {
                    return;
                }
                xofVar.V = wofVar.b;
                xofVar.W = wofVar.c;
                i = xofVar.f0;
                xofVar.a0 = i;
                i2 = xofVar.g0;
                xofVar.b0 = i2;
            }
            xofVar.T = z4;
            float f = i / i2;
            if (f > 1.0f) {
                i3 = (int) (M / f);
            } else {
                M = (int) (M * f);
                i3 = M;
            }
            ViewGroup.LayoutParams layoutParams = xofVar.getLayoutParams();
            if (xofVar.getVisibility() == 0 && layoutParams.width == M && layoutParams.height == i3) {
                return;
            }
            layoutParams.width = M;
            layoutParams.height = i3;
            xofVar.setVisibility(0);
            xofVar.requestLayout();
        }
    }

    @Override // rz9
    public final bm6 V() {
        return null;
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        efb efbVar = (efb) this.b;
        ut5 J0 = pm.J0(qbgVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) efbVar.w.getLayoutParams();
        marginLayoutParams.topMargin = efbVar.c ? 0 : qbgVar.d();
        marginLayoutParams.bottomMargin = efbVar.c ? qbgVar.a.f(2).d : qbgVar.a();
        marginLayoutParams.leftMargin = J0.a;
        marginLayoutParams.rightMargin = J0.c;
        teb tebVar = efbVar.s;
        if (tebVar != null) {
            tebVar.requestLayout();
        }
        ueb uebVar = efbVar.w;
        if (uebVar != null) {
            uebVar.requestLayout();
        }
        return qbg.b;
    }

    @Override // s26
    public final void a(String str) {
        zaf zafVar = (zaf) this.b;
        zafVar.Y1 = str;
        zafVar.d2.O(true);
    }

    @Override // zt2
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                ((tr5) obj2).c((y43) obj);
                break;
            default:
                ((u9f) obj2).a((b94) obj);
                break;
        }
    }

    @Override // c05
    public final void b(Canvas canvas) {
        hcf hcfVar = (hcf) this.b;
        canvas.save();
        canvas.translate(hcfVar.a.getX(), hcfVar.a.getY());
        hcfVar.a.draw(canvas);
        canvas.restore();
    }

    @Override // n8
    public final void c() {
        ((l0f) this.b).e();
    }

    @Override // cze
    public final void d(float f) {
        oze ozeVar = (oze) this.b;
        float f2 = ozeVar.k1;
        dze dzeVar = ozeVar.z1;
        ozeVar.b(f2, f / dzeVar.a(), true);
        ozeVar.j();
        if (dzeVar.d && ozeVar.q(ozeVar.l1)) {
            dzeVar.d(ozeVar.D1, true);
        }
        ozeVar.y();
    }

    @Override // gb9
    public final void e(float f, float f2, int i, View view) {
        ugf ugfVar = (ugf) this.b;
        aff G = ugfVar.V1.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof etc) {
                etc etcVar = (etc) obj;
                fwc fwcVar = etcVar.gift;
                if (fwcVar instanceof nxc) {
                    nxc nxcVar = (nxc) fwcVar;
                    zxa zxaVar = new zxa(ugfVar.getContext(), ugfVar.a, ugfVar.R1, ugfVar.K0, null);
                    zxaVar.P2 = ((ArrayList) ugfVar.T1.e).contains(etcVar);
                    zxaVar.p2(nxcVar.slug, nxcVar, null);
                    zxaVar.show();
                }
            }
        }
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        ((a4f) this.b).N.f(i, view);
        return true;
    }

    @Override // mna
    public final float g(RecyclerView recyclerView) {
        return ona.j(recyclerView);
    }

    @Override // lab, kd1
    public final long get() {
        bof bofVar = ((ag8) this.b).a.J2;
        if (bofVar != null) {
            return bofVar.S();
        }
        return 0L;
    }

    @Override // g35
    public final int h() {
        return ave.u0(ave.U6, ((ajf) this.b).K0);
    }

    @Override // mna
    public final RecyclerView i(View view) {
        ((m2b) this.b).getClass();
        return ((k2b) view).a;
    }

    @Override // mb6
    public final void invoke(Object obj) {
        sr9 sr9Var = (sr9) obj;
        ((r9f) ((w6b) this.b).b).p.getClass();
        sr9Var.a[0] = true;
        sr9Var.b.countDown();
    }

    @Override // wjf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 5:
                ((cib) obj3).f0((aff) obj);
                break;
            default:
                ((xz7) obj3).q0((aff) obj, (View) obj2);
                break;
        }
    }

    @Override // wsa
    public final void k(ssa ssaVar, float f, float f2) {
        t9b t9bVar = (t9b) this.b;
        if (t9bVar.v.y) {
            return;
        }
        ssaVar.q = new s9b(t9bVar, (byte) 2);
        float sqrt = (float) Math.sqrt(Math.pow(r0.getHeight(), 2.0d) + Math.pow(r0.getWidth(), 2.0d));
        ArrayList arrayList = t9bVar.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ssa) obj).j(f, f2, sqrt, false);
        }
    }

    @Override // rz9
    public final boolean k1(int i) {
        return true;
    }

    @Override // ujb
    public final Object l() {
        cw9 cw9Var = (cw9) ((yb0) this.b).i;
        SQLiteDatabase a = cw9Var.a();
        a.beginTransaction();
        try {
            a.compileStatement("DELETE FROM log_event_dropped").execute();
            a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + cw9Var.b.a()).execute();
            a.setTransactionSuccessful();
            a.endTransaction();
            return null;
        } catch (Throwable th) {
            a.endTransaction();
            throw th;
        }
    }

    @Override // eqa
    public final void m(int i) {
        yjf yjfVar = ((aff) this.b).D;
        if (yjfVar != null) {
            yjfVar.a(Integer.valueOf(i));
        }
    }

    @Override // fr7
    public final boolean n(z77 z77Var, ClickableSpan clickableSpan) {
        paf pafVar = (paf) this.b;
        String url = clickableSpan instanceof URLSpan ? ((URLSpan) clickableSpan).getURL() : null;
        if (pafVar.M1 == null) {
            return false;
        }
        if (!(clickableSpan instanceof hff)) {
            if (url == null) {
                return false;
            }
            if (!url.startsWith("#") && !url.startsWith("$")) {
                return false;
            }
        }
        pafVar.K0((URLSpan) clickableSpan, pafVar.y1);
        return true;
    }

    @Override // rz9
    public final bm6 o0() {
        return null;
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        odb odbVar = (odb) this.b;
        neb nebVar = odbVar.a;
        ka9 ka9Var = nebVar.S0;
        int i = nebVar.c;
        if (ka9Var != null) {
            ka9Var.g(true);
        }
        if (nebVar.q0()) {
            nebVar.s.d();
        }
        if (nebVar.K1 == null || nebVar.F0 == null) {
            return;
        }
        nebVar.U1 = false;
        nebVar.V1 = false;
        n39 n39Var = nebVar.G0;
        if (n39Var != null) {
            n39Var.f(false);
        }
        if (j <= 800) {
            nebVar.f(false, true);
            nebVar.d0(false);
            nebVar.N0.b(false, true);
            ka9 ka9Var2 = nebVar.S0;
            if (ka9Var2 != null) {
                ka9Var2.g(true);
            }
            try {
                nebVar.K1.delete();
                nebVar.K1 = null;
            } catch (Exception e) {
                qe4.g(e, true);
            }
            if (str != null) {
                try {
                    new File(str).delete();
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            }
            return;
        }
        nebVar.i0(false, true);
        bbb o = bbb.o(nebVar.K1, str, j);
        o.J0 = nebVar.z0;
        o.K0 = nebVar.A0;
        o.A();
        nebVar.f(false, true);
        nebVar.d0(false);
        nebVar.N0.b(false, true);
        ka9 ka9Var3 = nebVar.S0;
        if (ka9Var3 != null) {
            ka9Var3.g(true);
        }
        if (!nebVar.E0.i()) {
            nebVar.O1 = o;
            ra1.a(i, o);
            nebVar.P1 = false;
            int videoWidth = nebVar.F0.getVideoWidth();
            int videoHeight = nebVar.F0.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                bbb bbbVar = nebVar.O1;
                bbbVar.k0 = videoWidth;
                bbbVar.l0 = videoHeight;
                bbbVar.z();
            }
            nebVar.K(new mdb(odbVar, (byte) 3), 0L);
            return;
        }
        nebVar.K1 = null;
        o.P = 1.0f;
        if (nebVar.E0.l(o)) {
            bbb a = bbb.a(nebVar.E0.getLayout(), nebVar.E0.getContent());
            nebVar.O1 = a;
            ra1.a(i, a);
            nebVar.P1 = false;
            int videoWidth2 = nebVar.F0.getVideoWidth();
            int videoHeight2 = nebVar.F0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                bbb bbbVar2 = nebVar.O1;
                bbbVar2.k0 = videoWidth2;
                bbbVar2.l0 = videoHeight2;
                bbbVar2.z();
            }
        }
        nebVar.m0(true);
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                ThemeActivity themeActivity = (ThemeActivity) ((po8) obj).b;
                boolean M0 = themeActivity.M0(pm.S1() ? 18 : 16);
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
                    zue Q0 = ave.Q0("Blue");
                    zue B0 = ave.B0();
                    SparseArray sparseArray = Q0.e0;
                    byte b2 = ave.n;
                    yue yueVar = (yue) sparseArray.get(b2);
                    if (yueVar != null) {
                        vue vueVar = new vue();
                        vueVar.c = "d";
                        vueVar.a = "Blue_99_wp.jpg";
                        vueVar.b = "Blue_99_wp.jpg";
                        yueVar.y = vueVar;
                        Q0.v(vueVar);
                    }
                    if (Q0 == B0) {
                        if (Q0.c0 == b2) {
                            ave.t1(true);
                            break;
                        } else {
                            ave.K1(B0, themeActivity.f == 1, b2, null);
                            themeActivity.a.g(themeActivity.y0);
                            break;
                        }
                    } else {
                        Q0.u(b2);
                        ave.y1(Q0, true, false, true, false, false);
                        themeActivity.c.K1(Q0, null);
                        themeActivity.c.E0(0);
                        break;
                    }
                }
                break;
            case 8:
                kxe kxeVar = (kxe) ((ina) obj).b;
                zue zueVar = kxeVar.j0;
                ave.i0(zueVar, kxeVar.w, true);
                ave.o();
                ave.s1(false, false);
                ws7.e().k(ws7.C4, zueVar, Boolean.valueOf(kxeVar.k0), null, -1);
                kxeVar.finishFragment();
                break;
            default:
                ((nef) ((u4f) obj).b).M0(true);
                break;
        }
    }

    @Override // rz9
    public final void r(int i) {
        jjf jjfVar = (jjf) this.b;
        if (jjfVar.h == null && !jjfVar.f.e()) {
            jjfVar.w.f.e(false, true);
        }
        jjfVar.f();
    }

    @Override // hf9
    public final void s(long j, h48 h48Var) {
        p7h.b(j, h48Var, ((q3a) this.b).c);
    }

    @Override // mna
    public final /* synthetic */ void t(RecyclerView recyclerView) {
        dd8.a(recyclerView);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override // gb9
    public final boolean u(View view) {
        return false;
    }

    public /* synthetic */ i9b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // eqa
    public final void p() {
    }

    @Override // xq5
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override // rz9
    public final void p1(ArrayList arrayList) {
    }

    @Override // xq5
    public final void t0(int i, Drawable drawable) {
    }

    @Override // gb9
    public final void o(View view, float f, float f2) {
    }
}
