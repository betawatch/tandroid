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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class d4b implements aoa, CameraController.VideoTakeCallback, vu7, ct2, vjf, pia, te, gze, n8, q79, j96, so7, p06, hy4, ila, p79, meb, ob9, k15, iv9, Continuation, e5b, zo5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d4b(pcb pcbVar, m74 m74Var) {
        this.a = (byte) 14;
        this.b = pcbVar;
    }

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    @Override // iv9
    public final xj6 J0() {
        return null;
    }

    @Override // iv9
    public final boolean X1(int i) {
        return true;
    }

    @Override // p06
    public final void a(String str) {
        abf abfVar = (abf) this.b;
        abfVar.Y1 = str;
        abfVar.d2.O(true);
    }

    @Override // ct2
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                ((vp5) obj2).c((v33) obj);
                break;
            default:
                ((w9f) obj2).a((j74) obj);
                break;
        }
    }

    @Override // hy4
    public final void b(Canvas canvas) {
        icf icfVar = (icf) this.b;
        canvas.save();
        canvas.translate(icfVar.a.getX(), icfVar.a.getY());
        icfVar.a.draw(canvas);
        canvas.restore();
    }

    @Override // n8
    public final void c() {
        ((p0f) this.b).e();
    }

    @Override // gze
    public final void d(float f) {
        sze szeVar = (sze) this.b;
        float f2 = szeVar.k1;
        hze hzeVar = szeVar.z1;
        szeVar.b(f2, f / hzeVar.a(), true);
        szeVar.j();
        if (hzeVar.d && szeVar.q(szeVar.l1)) {
            hzeVar.d(szeVar.D1, true);
        }
        szeVar.y();
    }

    @Override // pia
    public final float e(RecyclerView recyclerView) {
        return ria.j(recyclerView);
    }

    @Override // q79
    public final boolean f(int i, View view) {
        ((e4f) this.b).N.f(i, view);
        return true;
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        tgf tgfVar = (tgf) this.b;
        zef G = tgfVar.V1.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof btc) {
                btc btcVar = (btc) obj;
                cwc cwcVar = btcVar.gift;
                if (cwcVar instanceof kxc) {
                    kxc kxcVar = (kxc) cwcVar;
                    bta btaVar = new bta(tgfVar.getContext(), tgfVar.a, tgfVar.R1, tgfVar.K0, null);
                    btaVar.P2 = ((ArrayList) tgfVar.T1.e).contains(btcVar);
                    btaVar.p2(kxcVar.slug, kxcVar, null);
                    btaVar.show();
                }
            }
        }
    }

    @Override // e5b
    public final long get() {
        aof aofVar = ((hd8) this.b).a.J2;
        if (aofVar != null) {
            return aofVar.S();
        }
        return 0L;
    }

    @Override // aoa
    public final void h(wna wnaVar, float f, float f2) {
        n4b n4bVar = (n4b) this.b;
        if (n4bVar.v.y) {
            return;
        }
        wnaVar.q = new m4b(n4bVar, (byte) 2);
        float sqrt = (float) Math.sqrt(Math.pow(r0.getHeight(), 2.0d) + Math.pow(r0.getWidth(), 2.0d));
        ArrayList arrayList = n4bVar.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wna) obj).j(f, f2, sqrt, false);
        }
    }

    @Override // pia
    public final RecyclerView i(View view) {
        ((nxa) this.b).getClass();
        return ((lxa) view).a;
    }

    @Override // j96
    public final void invoke(Object obj) {
        ln9 ln9Var = (ln9) obj;
        ((s9f) ((pcb) this.b).b).p.getClass();
        ln9Var.a[0] = true;
        ln9Var.b.countDown();
    }

    @Override // k15
    public final int j() {
        return eve.u0(eve.U6, ((zif) this.b).K0);
    }

    @Override // ila
    public final void k(int i) {
        xjf xjfVar = ((zef) this.b).D;
        if (xjfVar != null) {
            xjfVar.a(Integer.valueOf(i));
        }
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 5:
                ((ucb) obj3).g0((zef) obj);
                break;
            default:
                ((hx7) obj3).r0((zef) obj, (View) obj2);
                break;
        }
    }

    @Override // so7
    public final boolean m(n57 n57Var, ClickableSpan clickableSpan) {
        qaf qafVar = (qaf) this.b;
        String url = clickableSpan instanceof URLSpan ? ((URLSpan) clickableSpan).getURL() : null;
        if (qafVar.M1 == null) {
            return false;
        }
        if (!(clickableSpan instanceof gff)) {
            if (url == null) {
                return false;
            }
            if (!url.startsWith("#") && !url.startsWith("$")) {
                return false;
            }
        }
        qafVar.K0((URLSpan) clickableSpan, qafVar.y1);
        return true;
    }

    @Override // meb
    public final Object n() {
        ur9 ur9Var = (ur9) ((xb0) this.b).i;
        SQLiteDatabase a = ur9Var.a();
        a.beginTransaction();
        try {
            a.compileStatement("DELETE FROM log_event_dropped").execute();
            a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + ur9Var.b.a()).execute();
            a.setTransactionSuccessful();
            a.endTransaction();
            return null;
        } catch (Throwable th) {
            a.endTransaction();
            throw th;
        }
    }

    @Override // pia
    public final /* synthetic */ void o(RecyclerView recyclerView) {
        s98.a(recyclerView);
    }

    @Override // iv9
    public final xj6 o1() {
        return null;
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        f8b f8bVar = (f8b) this.b;
        e9b e9bVar = f8bVar.a;
        u69 u69Var = e9bVar.S0;
        int i = e9bVar.c;
        if (u69Var != null) {
            u69Var.g(true);
        }
        if (e9bVar.q0()) {
            e9bVar.s.d();
        }
        if (e9bVar.K1 == null || e9bVar.F0 == null) {
            return;
        }
        e9bVar.U1 = false;
        e9bVar.V1 = false;
        e09 e09Var = e9bVar.G0;
        if (e09Var != null) {
            e09Var.f(false);
        }
        if (j <= 800) {
            e9bVar.f(false, true);
            e9bVar.d0(false);
            e9bVar.N0.b(false, true);
            u69 u69Var2 = e9bVar.S0;
            if (u69Var2 != null) {
                u69Var2.g(true);
            }
            try {
                e9bVar.K1.delete();
                e9bVar.K1 = null;
            } catch (Exception e) {
                xc4.g(e, true);
            }
            if (str != null) {
                try {
                    new File(str).delete();
                    return;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
            }
            return;
        }
        e9bVar.i0(false, true);
        s5b o = s5b.o(e9bVar.K1, str, j);
        o.J0 = e9bVar.z0;
        o.K0 = e9bVar.A0;
        o.A();
        e9bVar.f(false, true);
        e9bVar.d0(false);
        e9bVar.N0.b(false, true);
        u69 u69Var3 = e9bVar.S0;
        if (u69Var3 != null) {
            u69Var3.g(true);
        }
        if (!e9bVar.E0.i()) {
            e9bVar.O1 = o;
            la1.a(i, o);
            e9bVar.P1 = false;
            int videoWidth = e9bVar.F0.getVideoWidth();
            int videoHeight = e9bVar.F0.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                s5b s5bVar = e9bVar.O1;
                s5bVar.k0 = videoWidth;
                s5bVar.l0 = videoHeight;
                s5bVar.z();
            }
            e9bVar.K(new d8b(f8bVar, (byte) 3), 0L);
            return;
        }
        e9bVar.K1 = null;
        o.P = 1.0f;
        if (e9bVar.E0.l(o)) {
            s5b a = s5b.a(e9bVar.E0.getLayout(), e9bVar.E0.getContent());
            e9bVar.O1 = a;
            la1.a(i, a);
            e9bVar.P1 = false;
            int videoWidth2 = e9bVar.F0.getVideoWidth();
            int videoHeight2 = e9bVar.F0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                s5b s5bVar2 = e9bVar.O1;
                s5bVar2.k0 = videoWidth2;
                s5bVar2.l0 = videoHeight2;
                s5bVar2.z();
            }
        }
        e9bVar.m0(true);
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                ThemeActivity themeActivity = (ThemeActivity) ((yk8) obj).b;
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
                    dve Q0 = eve.Q0("Blue");
                    dve B0 = eve.B0();
                    SparseArray sparseArray = Q0.e0;
                    byte b2 = eve.n;
                    cve cveVar = (cve) sparseArray.get(b2);
                    if (cveVar != null) {
                        zue zueVar = new zue();
                        zueVar.c = "d";
                        zueVar.a = "Blue_99_wp.jpg";
                        zueVar.b = "Blue_99_wp.jpg";
                        cveVar.y = zueVar;
                        Q0.v(zueVar);
                    }
                    if (Q0 == B0) {
                        if (Q0.c0 == b2) {
                            eve.t1(true);
                            break;
                        } else {
                            eve.K1(B0, themeActivity.f == 1, b2, null);
                            themeActivity.a.g(themeActivity.y0);
                            break;
                        }
                    } else {
                        Q0.u(b2);
                        eve.y1(Q0, true, false, true, false, false);
                        themeActivity.c.K1(Q0, null);
                        themeActivity.c.E0(0);
                        break;
                    }
                }
                break;
            case 8:
                oxe oxeVar = (oxe) ((dk8) obj).b;
                dve dveVar = oxeVar.j0;
                eve.i0(dveVar, oxeVar.w, true);
                eve.o();
                eve.s1(false, false);
                jq7.e().k(jq7.C4, dveVar, Boolean.valueOf(oxeVar.k0), null, -1);
                oxeVar.finishFragment();
                break;
            default:
                ((mef) ((d0f) obj).b).M0(true);
                break;
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        v9b v9bVar = (v9b) this.b;
        wr5 J0 = pm.J0(mbgVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v9bVar.w.getLayoutParams();
        marginLayoutParams.topMargin = v9bVar.c ? 0 : mbgVar.d();
        marginLayoutParams.bottomMargin = v9bVar.c ? mbgVar.a.f(2).d : mbgVar.a();
        marginLayoutParams.leftMargin = J0.a;
        marginLayoutParams.rightMargin = J0.c;
        k9b k9bVar = v9bVar.s;
        if (k9bVar != null) {
            k9bVar.requestLayout();
        }
        l9b l9bVar = v9bVar.w;
        if (l9bVar != null) {
            l9bVar.requestLayout();
        }
        return mbg.b;
    }

    @Override // ob9
    public final void t(long j, r18 r18Var) {
        p7h.b(j, r18Var, ((gz9) this.b).c);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override // iv9
    public final void x(int i) {
        ijf ijfVar = (ijf) this.b;
        if (ijfVar.h == null && !ijfVar.f.e()) {
            ijfVar.w.f.e(false, true);
        }
        ijfVar.f();
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        uof uofVar;
        int i;
        int i2;
        int i3;
        int i4;
        vof vofVar = (vof) this.b;
        ImageReceiver imageReceiver2 = vofVar.U;
        if (z) {
            if (vofVar.R == null && vofVar.h0 == null) {
                return;
            }
            int M = pm.M(150.0f);
            af8 af8Var = vofVar.R;
            if (af8Var != null) {
                int i5 = (int) vofVar.S;
                ArrayList arrayList = af8Var.w;
                int indexOf = arrayList.indexOf(af8Var.b(i5));
                if (indexOf == -1) {
                    z4 = true;
                    i4 = 0;
                } else if (indexOf == arrayList.size() - 1) {
                    int videoDuration = af8Var.getVideoDuration() / 1000;
                    z4 = true;
                    i4 = Math.min(25, (((int) (videoDuration <= 100 ? Math.ceil(videoDuration) : videoDuration <= 250 ? Math.ceil(videoDuration / 2.0f) : videoDuration <= 500 ? Math.ceil(videoDuration / 4.0f) : videoDuration <= 1000 ? Math.ceil(videoDuration / 5.0f) : Math.ceil(videoDuration / 10.0f))) - ((arrayList.size() - 1) * 25)) + 1);
                } else {
                    z4 = true;
                    i4 = 25;
                }
                float p = imageReceiver2.p() / Math.min(i4, 5);
                float n = imageReceiver2.n() / ((int) Math.ceil(i4 / 5.0f));
                af8 af8Var2 = vofVar.R;
                int i6 = (int) vofVar.S;
                int videoDuration2 = af8Var2.getVideoDuration() / 1000;
                int min = Math.min(videoDuration2 <= 100 ? ((int) Math.ceil(i6)) % 25 : videoDuration2 <= 250 ? ((int) Math.ceil(i6 / 2.0f)) % 25 : videoDuration2 <= 500 ? ((int) Math.ceil(i6 / 4.0f)) % 25 : videoDuration2 <= 1000 ? ((int) Math.ceil(i6 / 5.0f)) % 25 : ((int) Math.ceil(i6 / 10.0f)) % 25, i4 - 1);
                vofVar.V = (int) ((min % 5) * p);
                vofVar.W = (int) ((min / 5) * n);
                i = (int) p;
                vofVar.a0 = i;
                i2 = (int) n;
                vofVar.b0 = i2;
            } else {
                z4 = true;
                int i7 = 0;
                while (true) {
                    if (i7 >= vofVar.h0.size()) {
                        uofVar = null;
                        break;
                    }
                    uofVar = (uof) vofVar.h0.get(i7);
                    double d = i7 == 0 ? 0.0d : uofVar.a;
                    double d2 = i7 == vofVar.h0.size() + (-1) ? 9.9999999E7d : ((uof) vofVar.h0.get(i7 + 1)).a;
                    double d3 = vofVar.S;
                    if (d3 >= d && d3 <= d2) {
                        break;
                    } else {
                        i7++;
                    }
                }
                if (uofVar == null) {
                    return;
                }
                vofVar.V = uofVar.b;
                vofVar.W = uofVar.c;
                i = vofVar.f0;
                vofVar.a0 = i;
                i2 = vofVar.g0;
                vofVar.b0 = i2;
            }
            vofVar.T = z4;
            float f = i / i2;
            if (f > 1.0f) {
                i3 = (int) (M / f);
            } else {
                M = (int) (M * f);
                i3 = M;
            }
            ViewGroup.LayoutParams layoutParams = vofVar.getLayoutParams();
            if (vofVar.getVisibility() == 0 && layoutParams.width == M && layoutParams.height == i3) {
                return;
            }
            layoutParams.width = M;
            layoutParams.height = i3;
            vofVar.setVisibility(0);
            vofVar.requestLayout();
        }
    }

    public /* synthetic */ d4b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ila
    public final void u() {
    }

    @Override // iv9
    public final void L2(ArrayList arrayList) {
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
    }
}
