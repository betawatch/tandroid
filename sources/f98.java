// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class f98 implements p22, lb8, hma, o7, rh8, iaf, r31, c08, acf, rdf, w6a, ok, in9, co9, qz9, er4, wbf, u3a, jna, z6a, du5 {
    public final /* synthetic */ byte a;
    public Object b;

    public f98(Context context) {
        boolean isEmpty;
        this.a = (byte) 29;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.b = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (file.createNewFile()) {
                synchronized (this) {
                    isEmpty = sharedPreferences.getAll().isEmpty();
                }
                if (isEmpty) {
                    return;
                }
                Log.i("FirebaseMessaging", "App restored, clearing state");
                z();
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
            }
        }
    }

    @Override // du5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        pa9 x;
        boolean[] zArr = (boolean[]) this.b;
        if (!z || (x = imageReceiver.x()) == null) {
            return;
        }
        byte b = 0;
        if (zArr[0]) {
            return;
        }
        x.J(0, false, false);
        nm.h3(new h15(x, b));
        zArr[0] = true;
    }

    @Override // in9
    public final bhe A0() {
        return (dr9) this.b;
    }

    public final void B(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override // p22
    public final void B0() {
        nm.x1(((u98) this.b).fragmentView.findFocus());
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        xo9 xo9Var = (xo9) this.b;
        xo9Var.E0(i, i2, z);
        vc7 vc7Var = xo9Var.S0;
        if (vc7Var != null) {
            vc7Var.g();
            xo9Var.S0 = null;
        }
    }

    @Override // co9
    public final boolean C1(boolean z) {
        return false;
    }

    @Override // co9
    public final void D(do9 do9Var, int i, int i2) {
        lt9 lt9Var;
        che textSelectionHelper;
        nt9 nt9Var = (nt9) this.b;
        if (nt9Var.x || i == i2 || (lt9Var = nt9Var.s) == null || (textSelectionHelper = ((tp9) lt9Var).a.getTextSelectionHelper()) == null) {
            return;
        }
        do9Var.post(new y01((Object) this, (Object) do9Var, i2, (Object) textSelectionHelper, i, (byte) 4));
    }

    @Override // rdf
    public final int E() {
        return ((vf9) this.b).F();
    }

    @Override // r31
    public final void I(s31 s31Var, c31 c31Var, d31 d31Var, px pxVar) {
        ((hm8) this.b).g(false, c31Var, d31Var, pxVar);
    }

    @Override // in9
    public final nm0 J0() {
        return ((dr9) this.b).a;
    }

    @Override // p22
    public final boolean K1() {
        return false;
    }

    @Override // rdf
    public final int L() {
        vf9 vf9Var = (vf9) this.b;
        return vf9Var.n - vf9Var.B();
    }

    @Override // u3a
    public final xo6 L0() {
        return null;
    }

    @Override // co9
    public final boolean M(do9 do9Var) {
        return false;
    }

    @Override // wbf
    public final void M0(boolean z, float[] fArr) {
        ((n6a) this.b).a0.d(z, fArr);
    }

    @Override // lb8
    public final void N(h7e h7eVar) {
        m mVar = (m) this.b;
        mVar.M0 = h7eVar;
        mVar.P0(h7eVar.info);
    }

    @Override // o7
    public final void O() {
        sh8 sh8Var = (sh8) this.b;
        sh8Var.U.setText(ki6.M0(sh8Var.c0 ? 2131744902 : 2131744901, null));
        sh8Var.U.setIcon(sh8Var.c0 ? R.drawable.msg_media : R.drawable.msg_list);
    }

    @Override // rdf
    public final View R(int i) {
        return ((vf9) this.b).q(i);
    }

    @Override // co9
    public final boolean S(do9 do9Var) {
        return false;
    }

    @Override // in9
    public final void T1() {
        br9 br9Var = ((dr9) this.b).K;
        if (br9Var != null) {
            ((iq9) br9Var).a.f4();
        }
    }

    @Override // wbf
    public final boolean U() {
        return ((n6a) this.b).a0.i != null;
    }

    @Override // in9
    public final boolean X0() {
        br9 br9Var = ((dr9) this.b).K;
        return br9Var != null && ((iq9) br9Var).a.e5();
    }

    @Override // in9
    public final void Z0(int i, int i2) {
        bp9 bp9Var;
        br9 br9Var = ((dr9) this.b).K;
        if (br9Var == null || (bp9Var = ((iq9) br9Var).a.U3) == null) {
            return;
        }
        bp9Var.f(i, i2);
    }

    @Override // in9, co9
    public final void a(do9 do9Var) {
        switch (this.a) {
            case 16:
                br9 br9Var = ((dr9) this.b).K;
                if (br9Var != null) {
                    mq9 mq9Var = ((iq9) br9Var).a;
                    mq9Var.r4(do9Var);
                    mq9Var.s3.L(do9Var, true);
                    break;
                }
                break;
            default:
                lt9 lt9Var = ((nt9) this.b).s;
                if (lt9Var != null) {
                    mq9 mq9Var2 = ((tp9) lt9Var).a;
                    mq9Var2.r4(do9Var);
                    mq9Var2.s3.L(do9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // p22
    public final boolean a0() {
        return false;
    }

    @Override // rh8
    public final void b() {
        ai8 ai8Var = (ai8) this.b;
        ai8Var.a.k0();
        ai8Var.b.k0();
    }

    @Override // rdf
    public final int b0(View view) {
        return vf9.v(view) + ((ViewGroup.MarginLayoutParams) ((wf9) view.getLayoutParams())).bottomMargin;
    }

    @Override // jna, vk4
    public final boolean c() {
        return !((uqa) this.b).r1;
    }

    @Override // r31
    public final void d(s31 s31Var, c31 c31Var, nt0 nt0Var, h62 h62Var) {
        ((hm8) this.b).g(true, c31Var, nt0Var, h62Var);
    }

    @Override // jna
    public final void e(String str, boolean z) {
        uqa uqaVar = (uqa) this.b;
        e eVar = uqaVar.k1;
        if (!z) {
            uqaVar.f1(str);
            return;
        }
        dz0 j = vs8.j(eVar.getParentActivity(), false, 1, null);
        j.R = str;
        j.S = false;
        CharSequence[] charSequenceArr = {ki6.M0(2131747382, "Open"), ki6.M0(2131751690, "Copy")};
        zi ziVar = new zi((Object) this, (Object) str, (byte) 13);
        j.O = charSequenceArr;
        j.N = ziVar;
        eVar.showDialog(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // er4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fr4 fr4Var, uy2 uy2Var) {
        f2 f2Var;
        int i;
        j0a j0aVar;
        if (uy2Var instanceof f2) {
            f2Var = (f2) uy2Var;
            int i2 = f2Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                f2Var.d = i2 - TLObject.FLAG_31;
                Object obj = f2Var.b;
                i = f2Var.d;
                j4f j4fVar = j4f.a;
                if (i != 0) {
                    gwh.b(obj);
                    j0a j0aVar2 = new j0a(fr4Var, f2Var.getContext());
                    try {
                        f2Var.a = j0aVar2;
                        f2Var.d = 1;
                        try {
                            Object invoke = ((kx4) this.b).invoke(j0aVar2, f2Var);
                            qz2 qz2Var = qz2.a;
                            if (invoke != qz2Var) {
                                invoke = j4fVar;
                            }
                            if (invoke == qz2Var) {
                                return qz2Var;
                            }
                            j0aVar = j0aVar2;
                        } catch (Throwable th) {
                            th = th;
                            j0aVar = j0aVar2;
                            j0aVar.releaseIntercepted();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    if (i != 1) {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j0aVar = f2Var.a;
                    try {
                        gwh.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        j0aVar.releaseIntercepted();
                        throw th;
                    }
                }
                j0aVar.releaseIntercepted();
                return j4fVar;
            }
        }
        f2Var = new f2(this, uy2Var);
        Object obj2 = f2Var.b;
        i = f2Var.d;
        j4f j4fVar2 = j4f.a;
        if (i != 0) {
        }
        j0aVar.releaseIntercepted();
        return j4fVar2;
    }

    @Override // w6a
    public final void g(float f) {
        zm9 zm9Var = (zm9) this.b;
        xa7 xa7Var = zm9Var.T;
        if (xa7Var == null) {
            return;
        }
        xa7Var.b0 = f;
        MediaController.x().f0(zm9Var.T, f);
    }

    @Override // z6a
    public final int g0() {
        dva dvaVar = ((eva) this.b).r;
        if (dvaVar == null) {
            return 0;
        }
        return dvaVar.c != null ? (r0.length - 1) * dvaVar.d : dvaVar.a() - dvaVar.b();
    }

    @Override // z6a
    public final CharSequence getContentDescription() {
        x7f x7fVar;
        eva evaVar = (eva) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(evaVar.s)) {
                sb.append(evaVar.s);
            }
            dva dvaVar = evaVar.r;
            if (dvaVar != null && (x7fVar = dvaVar.e) != null) {
                CharSequence charSequence = (CharSequence) x7fVar.h(0, Integer.valueOf(evaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) evaVar.r.e.h(-1, Integer.valueOf(evaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) evaVar.r.e.h(1, Integer.valueOf(evaVar.r.a()));
                if (!TextUtils.isEmpty(charSequence2) && !TextUtils.isEmpty(charSequence3)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence2);
                    sb.append(" – ");
                    sb.append(charSequence3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Throwable th) {
            tg4.g(th, true);
            return evaVar.s;
        }
    }

    @Override // co9
    public final boolean h() {
        return false;
    }

    @Override // co9
    public final void h1(Editable editable) {
        ((nt9) this.b).g();
    }

    @Override // w6a
    public final void i(float f) {
        xa7 xa7Var = ((zm9) this.b).T;
        if (xa7Var == null) {
            return;
        }
        xa7Var.b0 = f;
    }

    @Override // in9
    public final void i1() {
        br9 br9Var = ((dr9) this.b).K;
        if (br9Var != null) {
            mq9 mq9Var = ((iq9) br9Var).a;
            bp9 bp9Var = mq9Var.U3;
            if (bp9Var != null) {
                bp9Var.g();
            }
            mq9Var.s3.onContentChanged();
        }
    }

    @Override // iaf
    public final void invalidate() {
        ((PhotoViewer) this.b).i0.invalidate();
    }

    @Override // rdf
    public final int j(View view) {
        return vf9.y(view) - ((ViewGroup.MarginLayoutParams) ((wf9) view.getLayoutParams())).topMargin;
    }

    @Override // rh8
    public final void j0(String str) {
        ((ai8) this.b).u0(str);
    }

    @Override // p22
    public final void k(o1 o1Var) {
        o1Var.run();
    }

    @Override // u3a
    public final boolean l1(int i) {
        return i == ((oma) this.b).r;
    }

    @Override // jna
    public final void n(j2d j2dVar, xa7 xa7Var) {
        uqa uqaVar = (uqa) this.b;
        gz3.E0(uqaVar.k1, xa7Var, uqaVar.g1, j2dVar.site_name, j2dVar.description, j2dVar.url, j2dVar.embed_url, j2dVar.embed_width, j2dVar.embed_height, -1, false);
    }

    @Override // hma
    public final boolean n0() {
        ((bf8) this.b).C0();
        return true;
    }

    @Override // z6a
    public final void o(boolean z, float f) {
        int round;
        eva evaVar = (eva) this.b;
        dva dvaVar = evaVar.r;
        if (dvaVar == null || evaVar.n == null) {
            return;
        }
        if (dvaVar.c != null) {
            double length = f * (r0.length - 1);
            int j = Utilities.j((int) Math.floor(length), evaVar.r.c.length - 1, 0);
            int j2 = Utilities.j((int) Math.ceil(length), evaVar.r.c.length - 1, 0);
            int[] iArr = evaVar.r.c;
            round = Math.round(nm.Y1(Math.round(((float) (length - Math.floor(length))) * evaVar.r.d) / evaVar.r.d, iArr[j], iArr[j2]));
        } else {
            round = Math.round(((evaVar.r.a() - evaVar.r.b()) * f) + dvaVar.b());
        }
        int i = evaVar.h;
        if (i != Integer.MIN_VALUE) {
            round = Math.max(round, i);
        }
        int i2 = evaVar.f;
        if (i2 != round) {
            if (evaVar.c(i2) != evaVar.c(round)) {
                nm.c4(evaVar.e);
            }
            evaVar.f = round;
            evaVar.e(round, true);
            d8f d8fVar = evaVar.n;
            if (d8fVar != null) {
                d8fVar.a(Integer.valueOf(evaVar.f));
            }
        }
    }

    @Override // qz9
    public final void onRejoinRequested() {
        nm.h3(new vm9(this, (byte) 15));
    }

    @Override // acf
    public final void onStateChanged(boolean z, int i) {
        av8 av8Var = (av8) this.b;
        ccf ccfVar = av8Var.y;
        if (ccfVar == null) {
            return;
        }
        boolean c0 = ccfVar.c0();
        zu8 zu8Var = av8Var.Q;
        if (c0) {
            nm.h3(zu8Var);
        } else {
            nm.r(zu8Var);
        }
    }

    @Override // qz9
    public final void onStreamChannels(ArrayList arrayList) {
        nm.h3(new or9(this, arrayList, (byte) 14));
    }

    @Override // acf
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // acf
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        by9 by9Var = ((av8) this.b).x;
        if (by9Var != null) {
            float f2 = i / i2;
            if (Math.abs(by9Var.D0 - f2) >= 1.0E-4f) {
                by9Var.D0 = f2;
                by9Var.requestLayout();
            }
        }
    }

    @Override // u3a
    public final void q(int i) {
        oma omaVar = (oma) this.b;
        rma rmaVar = omaVar.O;
        omaVar.s = i;
        if (omaVar.w != i) {
            omaVar.d.clear();
        }
        int i2 = omaVar.N;
        if (omaVar.b() != 0 || omaVar.e.e() || omaVar.M) {
            rmaVar.r2.b(i2);
        } else {
            rmaVar.K1.e(false, true);
        }
        omaVar.f();
        int i3 = rma.S2;
        rmaVar.z0(true);
    }

    @Override // c08
    public final g0g q1(View view, g0g g0gVar) {
        vq8 vq8Var = (vq8) this.b;
        dx5 g = g0gVar.a.g(519);
        vq8Var.r = g;
        vq8Var.d.setPadding(g.a, g.b, g.c, g.d);
        vq8Var.c.requestLayout();
        return g0g.b;
    }

    public final void r(oh9 oh9Var) {
        for (int i = 0; i < oh9Var.d; i++) {
            ((HashSet) this.b).add(new nha(((Integer) oh9Var.get(i)).intValue()));
        }
    }

    @Override // u3a
    public final xo6 r0() {
        return null;
    }

    @Override // p22
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        v22 v22Var;
        u98 u98Var = (u98) this.b;
        if (u98Var.getParentActivity() == null || (v22Var = u98Var.V0) == null) {
            return;
        }
        if (i != 8) {
            if (i != 7) {
                v22Var.X(i);
                u98Var.Q1(i);
                return;
            }
            v22Var.V(true);
        }
        HashMap<Object, Object> selectedPhotos = u98Var.V0.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = u98Var.V0.s1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            uu6 uu6Var = (uu6) selectedPhotos.get(selectedPhotosOrder.get(i4));
            ufa ufaVar = new ufa();
            String str = uu6Var.h;
            if (str != null) {
                ufaVar.c = str;
            } else {
                ufaVar.c = uu6Var.I;
            }
            arrayList.add(ufaVar);
            uu6Var.e();
        }
        u98Var.R1(arrayList);
    }

    @Override // in9
    public final void s() {
        dr9 dr9Var = (dr9) this.b;
        br9 br9Var = dr9Var.K;
        if (br9Var != null) {
            ((iq9) br9Var).a.c4(dr9Var.a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x022a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0632  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x05db A[Catch: et4 | pi2 -> 0x066c, TryCatch #1 {et4 | pi2 -> 0x066c, blocks: (B:295:0x05c1, B:296:0x05d7, B:298:0x05db, B:299:0x05de, B:301:0x05e2, B:303:0x05ec, B:305:0x05f2, B:310:0x05f7), top: B:294:0x05c1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final wa7 u(v37 v37Var) {
        int i;
        qm4 qm4Var;
        qm4 qm4Var2;
        qm4 qm4Var3;
        float f;
        float f2;
        sk skVar;
        float f3;
        float f4;
        float f5;
        byte b;
        mm9[] mm9VarArr;
        pi2 pi2Var;
        et4 e;
        ol0 ol0Var;
        int i2;
        zb3 zb3Var;
        int i3;
        q7i q7iVar;
        wa7 wa7Var;
        ArrayList arrayList;
        String str;
        int i4;
        double d;
        double abs;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        u6g u6gVar = (u6g) this.b;
        ol0 ol0Var2 = (ol0) v37Var.c;
        if (ol0Var2 == null) {
            ol0Var2 = ((w37) v37Var.b).F();
            v37Var.c = ol0Var2;
        }
        bf3 bf3Var = new bf3((Object) ol0Var2, (byte) 1);
        int i11 = 0;
        sm4 sm4Var = new sm4(ol0Var2, (byte) 0);
        ArrayList arrayList2 = (ArrayList) sm4Var.d;
        int i12 = ol0Var2.b;
        int i13 = ol0Var2.a;
        int i14 = (i12 * 3) / 388;
        int i15 = 3;
        if (i14 < 3) {
            i14 = 3;
        }
        char c = 5;
        int[] iArr = new int[5];
        int i16 = i14 - 1;
        boolean z = false;
        while (true) {
            char c2 = c;
            int i17 = -1;
            i = i15;
            int i18 = 4;
            if (i16 >= i12 || z) {
                break;
            }
            int i19 = i11;
            int c3 = ol0Var2.c(i11, i16, i11);
            int i20 = i19;
            while (true) {
                if (c3 < i13) {
                    int c4 = ol0Var2.c(c3, i16, i17);
                    iArr[i19] = c4 - c3;
                    if (i19 != i18) {
                        i5 = i18;
                        i6 = i20;
                        if (c4 != i13) {
                            i7 = i19 + 1;
                            int c5 = ol0Var2.c(c4, i16, i6);
                            iArr[i7] = c5 - c4;
                            int i21 = i7 + 1;
                            c3 = c5;
                            i18 = i5;
                            i17 = -1;
                            i20 = 0;
                            i19 = i21;
                        }
                    } else if (c4 == i13) {
                        if (sm4.s(iArr) && sm4Var.w(i16, i13, iArr)) {
                            i14 = iArr[i20];
                            if (sm4Var.b) {
                                z = sm4Var.x();
                            }
                        }
                    } else if (sm4.s(iArr) && sm4Var.w(i16, c4, iArr)) {
                        if (!sm4Var.b) {
                            if (arrayList2.size() > 1) {
                                int size = arrayList2.size();
                                int i22 = i20;
                                qm4 qm4Var4 = null;
                                while (true) {
                                    if (i22 >= size) {
                                        i8 = i18;
                                        i9 = 2;
                                        i10 = i20;
                                        break;
                                    }
                                    Object obj = arrayList2.get(i22);
                                    i22++;
                                    i8 = i18;
                                    qm4 qm4Var5 = (qm4) obj;
                                    int i23 = size;
                                    if (qm4Var5.d >= 2) {
                                        if (qm4Var4 != null) {
                                            sm4Var.b = true;
                                            i9 = 2;
                                            i10 = ((int) (Math.abs(qm4Var4.a - qm4Var5.a) - Math.abs(qm4Var4.b - qm4Var5.b))) / 2;
                                            break;
                                        }
                                        qm4Var4 = qm4Var5;
                                    }
                                    i18 = i8;
                                    size = i23;
                                }
                            } else {
                                i8 = i18;
                                i10 = i20;
                                i9 = 2;
                            }
                            if (i10 > iArr[i9]) {
                                i16 += (i10 - r9) - 2;
                                i14 = i9;
                                break;
                            }
                        } else {
                            z = sm4Var.x();
                            i8 = i18;
                            i9 = 2;
                        }
                        int i24 = i20;
                        i19 = i24;
                        i20 = i19;
                        i14 = i9;
                        i18 = i8;
                        i17 = -1;
                        c3 = ol0Var2.c(c4, i16, i24);
                    } else {
                        i5 = i18;
                        i6 = i20;
                        iArr[i6] = iArr[2];
                        iArr[1] = iArr[i];
                        iArr[2] = iArr[i5];
                        i7 = i;
                        int c52 = ol0Var2.c(c4, i16, i6);
                        iArr[i7] = c52 - c4;
                        int i212 = i7 + 1;
                        c3 = c52;
                        i18 = i5;
                        i17 = -1;
                        i20 = 0;
                        i19 = i212;
                    }
                }
            }
            i16 += i14;
            c = c2;
            i15 = i;
            i11 = 0;
        }
        int size2 = arrayList2.size();
        if (size2 < i) {
            throw hv7.a();
        }
        int size3 = arrayList2.size();
        int i25 = 0;
        int i26 = 0;
        while (i26 < size3) {
            Object obj2 = arrayList2.get(i26);
            i26++;
            if (((qm4) obj2).d >= 2) {
                i25++;
            }
        }
        if (i25 >= 3 || size2 > 25) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                if (((qm4) it.next()).d < 2) {
                    it.remove();
                }
            }
        }
        Collections.sort(arrayList2, sm4.f);
        qm4[] qm4VarArr = new qm4[3];
        int i27 = 0;
        double d2 = Double.MAX_VALUE;
        for (int i28 = 2; i27 < arrayList2.size() - i28; i28 = 2) {
            qm4 qm4Var6 = (qm4) arrayList2.get(i27);
            float f6 = qm4Var6.c;
            i27++;
            int i29 = i27;
            while (i29 < arrayList2.size() - 1) {
                qm4 qm4Var7 = (qm4) arrayList2.get(i29);
                double Q = sm4.Q(qm4Var6, qm4Var7);
                i29++;
                for (int i30 = i29; i30 < arrayList2.size(); i30++) {
                    qm4 qm4Var8 = (qm4) arrayList2.get(i30);
                    if (qm4Var8.c <= 1.4f * f6) {
                        double Q2 = sm4.Q(qm4Var7, qm4Var8);
                        double Q3 = sm4.Q(qm4Var6, qm4Var8);
                        if (Q < Q2) {
                            if (Q2 <= Q3) {
                                Q3 = Q2;
                                Q2 = Q3;
                            } else if (Q >= Q3) {
                                d = Q3;
                                Q3 = Q;
                                abs = Math.abs(Q2 - (d * 2.0d)) + Math.abs(Q2 - (Q3 * 2.0d));
                                if (abs >= d2) {
                                    qm4VarArr[0] = qm4Var6;
                                    qm4VarArr[1] = qm4Var7;
                                    qm4VarArr[2] = qm4Var8;
                                    d2 = abs;
                                }
                            }
                            d = Q;
                            abs = Math.abs(Q2 - (d * 2.0d)) + Math.abs(Q2 - (Q3 * 2.0d));
                            if (abs >= d2) {
                            }
                        } else {
                            if (Q2 < Q3) {
                                d = Q2;
                                if (Q < Q3) {
                                    Q2 = Q3;
                                    Q3 = Q;
                                    abs = Math.abs(Q2 - (d * 2.0d)) + Math.abs(Q2 - (Q3 * 2.0d));
                                    if (abs >= d2) {
                                    }
                                }
                            } else {
                                d = Q3;
                                Q3 = Q2;
                            }
                            Q2 = Q;
                            abs = Math.abs(Q2 - (d * 2.0d)) + Math.abs(Q2 - (Q3 * 2.0d));
                            if (abs >= d2) {
                            }
                        }
                    }
                }
            }
        }
        if (d2 == Double.MAX_VALUE) {
            throw hv7.a();
        }
        float a = mm9.a(qm4VarArr[0], qm4VarArr[1]);
        float a2 = mm9.a(qm4VarArr[1], qm4VarArr[2]);
        float a3 = mm9.a(qm4VarArr[0], qm4VarArr[2]);
        if (a2 >= a && a2 >= a3) {
            qm4Var = qm4VarArr[0];
            qm4Var2 = qm4VarArr[1];
            qm4Var3 = qm4VarArr[2];
        } else if (a3 < a2 || a3 < a) {
            qm4Var = qm4VarArr[2];
            qm4Var2 = qm4VarArr[0];
            qm4Var3 = qm4VarArr[1];
        } else {
            qm4Var = qm4VarArr[1];
            qm4Var2 = qm4VarArr[0];
            qm4Var3 = qm4VarArr[2];
        }
        float f7 = qm4Var.a;
        float f8 = qm4Var.b;
        if (g59.d(qm4Var2.a, f7, qm4Var3.b - f8, (qm4Var2.b - f8) * (qm4Var3.a - f7)) < 0.0f) {
            qm4 qm4Var9 = qm4Var3;
            qm4Var3 = qm4Var2;
            qm4Var2 = qm4Var9;
        }
        qm4VarArr[0] = qm4Var2;
        qm4VarArr[1] = qm4Var;
        qm4VarArr[2] = qm4Var3;
        float p = bf3Var.p(qm4Var, qm4Var3);
        float f9 = qm4Var.a;
        float f10 = qm4Var3.b;
        float f11 = qm4Var3.a;
        float p2 = bf3Var.p(qm4Var, qm4Var2);
        float f12 = qm4Var2.b;
        float f13 = qm4Var2.a;
        float f14 = (p2 + p) / 2.0f;
        if (Float.isNaN(f14) || f14 < 1.0f) {
            throw hv7.a();
        }
        float a4 = mm9.a(qm4Var, qm4Var3) / f14;
        int i31 = (int) (a4 + (a4 < 0.0f ? -0.5f : 0.5f));
        float a5 = mm9.a(qm4Var, qm4Var2) / f14;
        int i32 = (((int) (a5 + (a5 >= 0.0f ? 0.5f : -0.5f))) + i31) / 2;
        int i33 = i32 + 7;
        int i34 = i33 & 3;
        if (i34 == 0) {
            i33 = i32 + 8;
        } else if (i34 == 2) {
            i33 = i32 + 6;
        } else if (i34 == 3) {
            i33 = i32 + 5;
        }
        int i35 = i33;
        int[] iArr2 = l9f.e;
        if (i35 % 4 != 1) {
            throw et4.a();
        }
        try {
            l9f c6 = l9f.c((i35 - 17) / 4);
            int i36 = (c6.a << 2) + 10;
            if (c6.b.length > 0) {
                float f15 = (f11 - f9) + f13;
                f2 = f11;
                float f16 = (f10 - f8) + f12;
                float f17 = 1.0f - (3.0f / i36);
                int z2 = (int) rh4.z(f15, f9, f17, f9);
                int z3 = (int) rh4.z(f16, f8, f17, f8);
                f = f9;
                for (int i37 = 4; i37 <= 16; i37 <<= 1) {
                    try {
                        skVar = bf3Var.r(f14, i37, z2, z3);
                        break;
                    } catch (hv7 unused) {
                    }
                }
            } else {
                f = f9;
                f2 = f11;
            }
            skVar = null;
            float f18 = i35 - 3.5f;
            if (skVar != null) {
                f3 = skVar.a;
                f4 = skVar.b;
                f5 = f18 - 3.0f;
            } else {
                f3 = (f2 - f) + f13;
                f4 = (f10 - f8) + f12;
                f5 = f18;
            }
            float f19 = f4;
            float f20 = qm4Var.a;
            float f21 = qm4Var.b;
            float f22 = qm4Var3.a;
            float f23 = qm4Var3.b;
            float f24 = qm4Var2.a;
            float f25 = qm4Var2.b;
            pf8 a6 = pf8.a(3.5f, 3.5f, f18, 3.5f, f5, f5, 3.5f, f18);
            sk skVar2 = skVar;
            float f26 = a6.e;
            float f27 = a6.i;
            float f28 = f26 * f27;
            float f29 = a6.f;
            float f30 = a6.h;
            float f31 = f28 - (f29 * f30);
            float f32 = a6.g;
            float f33 = f29 * f32;
            float f34 = a6.d;
            float f35 = f33 - (f34 * f27);
            float f36 = (f34 * f30) - (f26 * f32);
            float f37 = a6.c;
            float f38 = f37 * f30;
            float f39 = a6.b;
            float f40 = f38 - (f39 * f27);
            float f41 = a6.a;
            float f42 = (f27 * f41) - (f37 * f32);
            float f43 = (f32 * f39) - (f30 * f41);
            float f44 = (f39 * f29) - (f37 * f26);
            float f45 = (f37 * f34) - (f29 * f41);
            float f46 = (f41 * f26) - (f39 * f34);
            pf8 a7 = pf8.a(f20, f21, f22, f23, f3, f19, f24, f25);
            float f47 = a7.a;
            float f48 = a7.d;
            float f49 = a7.g;
            float f50 = (f49 * f44) + (f48 * f40) + (f47 * f31);
            float f51 = (f49 * f45) + (f48 * f42) + (f47 * f35);
            float f52 = (f49 * f46) + (f48 * f43) + (f47 * f36);
            float f53 = a7.b;
            float f54 = a7.e;
            float f55 = a7.h;
            float f56 = (f55 * f44) + (f54 * f40) + (f53 * f31);
            float f57 = (f55 * f45) + (f54 * f42) + (f53 * f35);
            float f58 = (f55 * f46) + (f54 * f43) + (f53 * f36);
            float f59 = a7.c;
            float f60 = a7.f;
            float f61 = a7.i;
            float f62 = (f44 * f61) + (f40 * f60) + (f31 * f59);
            float f63 = (f45 * f61) + (f42 * f60) + (f35 * f59);
            float f64 = (f61 * f46) + (f60 * f43) + (f59 * f36);
            if (i35 <= 0 || i35 <= 0) {
                throw hv7.a();
            }
            ol0 ol0Var3 = new ol0(i35, i35);
            int[] iArr3 = ol0Var3.d;
            int i38 = ol0Var3.c;
            int i39 = i35 << 1;
            qm4 qm4Var10 = qm4Var;
            float[] fArr = new float[i39];
            int i40 = 0;
            while (i40 < i35) {
                int i41 = i35;
                float f65 = i40 + 0.5f;
                float f66 = (f51 * f65) + f52;
                int i42 = i40;
                float f67 = (f57 * f65) + f58;
                float f68 = (f63 * f65) + f64;
                qm4 qm4Var11 = qm4Var2;
                int i43 = i39 - 1;
                qm4 qm4Var12 = qm4Var3;
                float f69 = f52;
                float f70 = 0.5f;
                int i44 = 0;
                while (i44 < i43) {
                    int i45 = i44;
                    float f71 = 1.0f / ((f62 * f70) + f68);
                    fArr[i45] = emb.A(f50, f70, f66, f71);
                    fArr[i45 + 1] = emb.A(f56, f70, f67, f71);
                    i44 = i45 + 2;
                    f70 += 1.0f;
                }
                int i46 = ol0Var2.b;
                int i47 = 0;
                boolean z4 = true;
                while (i47 < i43 && z4) {
                    int i48 = (int) fArr[i47];
                    int i49 = i47 + 1;
                    int i50 = i47;
                    int i51 = (int) fArr[i49];
                    int i52 = i43;
                    if (i48 < -1 || i48 > i13 || i51 < -1 || i51 > i46) {
                        throw hv7.a();
                    }
                    if (i48 == -1) {
                        fArr[i50] = 0.0f;
                    } else if (i48 == i13) {
                        fArr[i50] = i13 - 1;
                    } else {
                        z4 = false;
                        if (i51 != -1) {
                            fArr[i49] = 0.0f;
                        } else if (i51 == i46) {
                            fArr[i49] = i46 - 1;
                        } else {
                            i47 = i50 + 2;
                            i43 = i52;
                        }
                        z4 = true;
                        i47 = i50 + 2;
                        i43 = i52;
                    }
                    z4 = true;
                    if (i51 != -1) {
                    }
                    z4 = true;
                    i47 = i50 + 2;
                    i43 = i52;
                }
                int i53 = i39 - 2;
                boolean z5 = true;
                while (i53 >= 0 && z5) {
                    int i54 = (int) fArr[i53];
                    int i55 = i53 + 1;
                    int i56 = (int) fArr[i55];
                    int i57 = i53;
                    if (i54 < -1 || i54 > i13 || i56 < -1 || i56 > i46) {
                        throw hv7.a();
                    }
                    if (i54 == -1) {
                        fArr[i57] = 0.0f;
                    } else if (i54 == i13) {
                        fArr[i57] = i13 - 1;
                    } else {
                        z5 = false;
                        if (i56 != -1) {
                            fArr[i55] = 0.0f;
                        } else if (i56 == i46) {
                            fArr[i55] = i46 - 1;
                        } else {
                            i53 = i57 - 2;
                        }
                        z5 = true;
                        i53 = i57 - 2;
                    }
                    z5 = true;
                    if (i56 != -1) {
                    }
                    z5 = true;
                    i53 = i57 - 2;
                }
                int i58 = i42 * i38;
                int i59 = 0;
                int i60 = 0;
                int i61 = 0;
                while (i59 < i39) {
                    try {
                        int i62 = i39;
                        if (ol0Var2.b((int) fArr[i59], (int) fArr[i59 + 1])) {
                            i60 |= 1 << i61;
                        }
                        if ((i61 & 31) == 31) {
                            iArr3[(i61 >>> 5) + i58] = i60;
                            i60 = 0;
                        }
                        i59 += 2;
                        i61++;
                        i39 = i62;
                    } catch (ArrayIndexOutOfBoundsException unused2) {
                        throw hv7.a();
                    }
                }
                int i63 = i39;
                if (i60 != 0) {
                    iArr3[i58 + ((i41 - 1) >>> 5)] = i60;
                }
                i40 = i42 + 1;
                i35 = i41;
                qm4Var2 = qm4Var11;
                qm4Var3 = qm4Var12;
                f52 = f69;
                i39 = i63;
            }
            qm4 qm4Var13 = qm4Var2;
            qm4 qm4Var14 = qm4Var3;
            if (skVar2 == null) {
                b = 3;
                mm9VarArr = new mm9[]{qm4Var13, qm4Var10, qm4Var14};
            } else {
                b = 3;
                mm9VarArr = new mm9[]{qm4Var13, qm4Var10, qm4Var14, skVar2};
            }
            mm9[] mm9VarArr2 = mm9VarArr;
            sm4 sm4Var2 = new sm4(ol0Var3, b);
            try {
                zb3Var = u6gVar.Z0(sm4Var2);
            } catch (et4 e2) {
                e = e2;
                pi2Var = null;
                try {
                    sm4Var2.I();
                    sm4Var2.d = null;
                    sm4Var2.e = null;
                    sm4Var2.b = true;
                    sm4Var2.H();
                    sm4Var2.G();
                    ol0Var = (ol0) sm4Var2.c;
                    i2 = 0;
                    while (i2 < ol0Var.a) {
                        int i64 = i2 + 1;
                        for (int i65 = i64; i65 < ol0Var.b; i65++) {
                            if (ol0Var.b(i2, i65) != ol0Var.b(i65, i2)) {
                                ol0Var.a(i65, i2);
                                ol0Var.a(i2, i65);
                            }
                        }
                        i2 = i64;
                    }
                    zb3 Z0 = u6gVar.Z0(sm4Var2);
                    Z0.e = new q7i((byte) 25);
                    zb3Var = Z0;
                    i3 = zb3Var.f;
                    q7iVar = zb3Var.e;
                    if (q7iVar != null) {
                    }
                    wa7Var = new wa7(zb3Var.a, mm9VarArr2);
                    arrayList = zb3Var.b;
                    if (arrayList != null) {
                    }
                    str = zb3Var.c;
                    if (str != null) {
                    }
                    if (i3 >= 0) {
                        wa7Var.P(lm9.d, Integer.valueOf(i4));
                        wa7Var.P(lm9.e, Integer.valueOf(i3));
                    }
                    wa7Var.P(lm9.c, zb3Var.d);
                    wa7Var.P(lm9.f, "]Q" + ((int) zb3Var.h));
                    return wa7Var;
                } catch (et4 | pi2 unused3) {
                    if (e != null) {
                        throw e;
                    }
                    throw pi2Var;
                }
            } catch (pi2 e3) {
                pi2Var = e3;
                e = null;
                sm4Var2.I();
                sm4Var2.d = null;
                sm4Var2.e = null;
                sm4Var2.b = true;
                sm4Var2.H();
                sm4Var2.G();
                ol0Var = (ol0) sm4Var2.c;
                i2 = 0;
                while (i2 < ol0Var.a) {
                }
                zb3 Z02 = u6gVar.Z0(sm4Var2);
                Z02.e = new q7i((byte) 25);
                zb3Var = Z02;
                i3 = zb3Var.f;
                q7iVar = zb3Var.e;
                if (q7iVar != null) {
                }
                wa7Var = new wa7(zb3Var.a, mm9VarArr2);
                arrayList = zb3Var.b;
                if (arrayList != null) {
                }
                str = zb3Var.c;
                if (str != null) {
                }
                if (i3 >= 0) {
                }
                wa7Var.P(lm9.c, zb3Var.d);
                wa7Var.P(lm9.f, "]Q" + ((int) zb3Var.h));
                return wa7Var;
            }
            i3 = zb3Var.f;
            q7iVar = zb3Var.e;
            if (q7iVar != null) {
                q7iVar.getClass();
                if (mm9VarArr2.length >= 3) {
                    mm9 mm9Var = mm9VarArr2[0];
                    mm9VarArr2[0] = mm9VarArr2[2];
                    mm9VarArr2[2] = mm9Var;
                }
            }
            wa7Var = new wa7(zb3Var.a, mm9VarArr2);
            arrayList = zb3Var.b;
            if (arrayList != null) {
                wa7Var.P(lm9.a, arrayList);
            }
            str = zb3Var.c;
            if (str != null) {
                wa7Var.P(lm9.b, str);
            }
            if (i3 >= 0 && (i4 = zb3Var.g) >= 0) {
                wa7Var.P(lm9.d, Integer.valueOf(i4));
                wa7Var.P(lm9.e, Integer.valueOf(i3));
            }
            wa7Var.P(lm9.c, zb3Var.d);
            wa7Var.P(lm9.f, "]Q" + ((int) zb3Var.h));
            return wa7Var;
        } catch (IllegalArgumentException unused4) {
            throw et4.a();
        }
    }

    @Override // in9
    public final che u0() {
        br9 br9Var = ((dr9) this.b).K;
        if (br9Var != null) {
            return ((iq9) br9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override // lb8
    public final boolean v(String str, String str2, boolean z, n5c n5cVar, bic bicVar) {
        return false;
    }

    @Override // co9
    public final void w1(do9 do9Var) {
        nm0 nm0Var;
        nt9 nt9Var = (nt9) this.b;
        lt9 lt9Var = nt9Var.s;
        if (lt9Var == null || (nm0Var = nt9Var.a) == null) {
            return;
        }
        mq9 mq9Var = ((tp9) lt9Var).a;
        ArrayList arrayList = mq9Var.w3;
        long j = nm0Var.t;
        if (j != 0) {
            int i = -1;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((nm0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                    i = i2;
                }
            }
            if (i >= 0) {
                bp9 bp9Var = mq9Var.U3;
                if (bp9Var != null) {
                    bp9Var.d();
                }
                nm0 nm0Var2 = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
                ArrayList arrayList2 = nm0Var.k;
                ArrayList arrayList3 = nm0Var2.k;
                arrayList3.addAll(arrayList2);
                if (!arrayList3.isEmpty()) {
                    rh4.v(1, arrayList3);
                }
                arrayList.add(i + 1, nm0Var2);
                mq9Var.C4();
                mq9Var.j3.O(false);
                bp9 bp9Var2 = mq9Var.U3;
                if (bp9Var2 != null) {
                    bp9Var2.h();
                }
                mq9Var.post(new ip9(mq9Var, nm0Var2, (byte) 26));
            }
        }
    }

    public final synchronized void z() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override // in9
    public final void z0(CharSequence charSequence) {
        br9 br9Var = ((dr9) this.b).K;
        if (br9Var != null) {
            iq9 iq9Var = (iq9) br9Var;
            if (charSequence == null || charSequence.length() <= 0) {
                return;
            }
            iq9Var.a.D4(charSequence.toString());
        }
    }

    @Override // acf
    public final void onRenderedFirstFrame() {
    }

    @Override // hma
    public final void G() {
    }

    @Override // o7
    public final void m() {
    }

    @Override // p22
    public final void p0() {
    }

    @Override // co9
    public final void q0() {
    }

    @Override // lb8
    public final void t() {
    }

    @Override // z6a
    public final void y() {
    }

    @Override // co9
    public final void F0(CharSequence charSequence) {
    }

    @Override // u3a
    public final void F1(ArrayList arrayList) {
    }

    @Override // p22
    public final void K0(Object obj) {
    }

    @Override // p22
    public final void W(qzc qzcVar) {
    }

    @Override // acf
    public final void onRenderedFirstFrame(al alVar) {
    }

    @Override // acf
    public final void onSeekFinished(al alVar) {
    }

    @Override // acf
    public final void onSeekStarted(al alVar) {
    }

    @Override // acf
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // du5
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override // lb8
    public final void w(p3d p3dVar) {
    }

    @Override // du5
    public final void J(int i, Drawable drawable) {
    }

    @Override // acf
    public final void onError(ccf ccfVar, Exception exc) {
    }

    @Override // co9
    public final void x(int i, int i2) {
    }

    public /* synthetic */ f98(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public f98(byte b) {
        this.a = b;
        switch (b) {
            case 22:
                this.b = new HashSet();
                break;
            default:
                this.b = new u6g((byte) 25);
                break;
        }
    }

    public /* synthetic */ f98(byte b, boolean z) {
        this.a = b;
    }

    public f98(ArrayList arrayList) {
        this.a = (byte) 27;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }

    @Override // p22
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
