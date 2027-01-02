// default package

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertController$RecycleListView;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pe implements ResultCallback, iy1, yv2, ed2, ynf, smf, gb1, ll0, pc6, dma {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;

    public pe(int i, byte b) {
        this.a = b;
        switch (b) {
            case 11:
                this.c = new long[i];
                return;
            case 14:
                if (i > 0) {
                    this.c = new Object[i];
                    return;
                } else {
                    ld6.l("The max pool size must be > 0");
                    throw null;
                }
            case 19:
                this.c = new CountDownLatch(1);
                this.b = i;
                return;
            default:
                this.c = ByteBuffer.allocate(i);
                this.b = 0;
                return;
        }
    }

    @Override // iy1
    public final void A() {
        boolean z;
        ku1 ku1Var = (ku1) this.c;
        if (ku1Var.F0 != null) {
            ku1Var.h0 = ku1Var.e0.getBackgroundTop();
        }
        jr1 jr1Var = ku1Var.b2;
        if (jr1Var != null) {
            jr1Var.getAdapter().j0 = true;
        }
        if (ku1Var.M5 != null) {
            pm.i3(new ko1(this, (byte) 10), 30L);
        }
        if (ku1Var.e0.a1()) {
            ku1Var.e0.W1();
            z = true;
        } else {
            z = false;
        }
        ku1Var.e0.N1(true, true, z);
        if (ku1Var.L5 != 0) {
            ku1Var.getConnectionsManager().cancelRequest(ku1Var.L5, true);
            ku1Var.L5 = 0;
        }
        ku1Var.Bd(0, true);
        ku1Var.hd(false);
        ku1Var.be(false);
    }

    @Override // iy1
    public final boolean A0(long j) {
        return false;
    }

    @Override // iy1
    public final void B(float f) {
        ku1 ku1Var = (ku1) this.c;
        if (f != 0.0f) {
            ku1Var.W4 = true;
        }
        ku1Var.W7();
        ku1Var.Y7();
        ku1Var.Qd(false, false);
        ku1Var.q1.invalidate();
        w31 w31Var = w31.x;
        if (w31Var == null || ku1Var.nd == null) {
            return;
        }
        w31Var.l();
    }

    public final boolean B0(int i) {
        return (this.b & i) != 0;
    }

    @Override // iy1
    public final boolean C0() {
        s sVar = ((ku1) this.c).u3;
        return sVar != null && sVar.z();
    }

    @Override // iy1
    public final void D(boolean z) {
        int i;
        int i2;
        ku1 ku1Var = (ku1) this.c;
        if (!z) {
            Activity parentActivity = ku1Var.getParentActivity();
            i = ((e) ku1Var).classGuid;
            pm.a3(parentActivity, i);
        } else {
            Activity parentActivity2 = ku1Var.getParentActivity();
            i2 = ((e) ku1Var).classGuid;
            pm.l3(parentActivity2, i2);
            ku1Var.fragmentView.requestLayout();
        }
    }

    public final void D0(long j, View view, a4b a4bVar) {
        int i = yhf.w0;
        this.b = i;
        this.c = view;
        rd7 w1 = rd7.w1(i);
        w1.S1().g0(j, true);
        view.invalidate();
        qme qmeVar = new qme();
        qmeVar.peer = rd7.w1(this.b).n1(j);
        ConnectionsManager.getInstance(this.b).sendRequest(qmeVar, new hr2(this, j, view, a4bVar, w1, (byte) 3));
    }

    public final cf E() {
        ae aeVar = (ae) this.c;
        ContextThemeWrapper contextThemeWrapper = (ContextThemeWrapper) aeVar.c;
        cf cfVar = new cf(contextThemeWrapper, this.b);
        View view = (View) aeVar.h;
        de deVar = cfVar.f;
        if (view != null) {
            deVar.r = view;
        } else {
            CharSequence charSequence = (CharSequence) aeVar.f;
            if (charSequence != null) {
                deVar.d = charSequence;
                TextView textView = deVar.p;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = aeVar.e;
            if (drawable != null) {
                deVar.n = drawable;
                ImageView imageView = deVar.o;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    deVar.o.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = (CharSequence) aeVar.g;
        if (charSequence2 != null) {
            bl0 bl0Var = (bl0) aeVar.j;
            deVar.getClass();
            Message obtainMessage = bl0Var != null ? deVar.z.obtainMessage(-2, bl0Var) : null;
            deVar.j = charSequence2;
            deVar.k = obtainMessage;
        }
        if (((ListAdapter) aeVar.l) != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) ((LayoutInflater) aeVar.d).inflate(deVar.v, (ViewGroup) null);
            int i = aeVar.b ? deVar.w : deVar.x;
            ListAdapter listAdapter = (ListAdapter) aeVar.l;
            if (listAdapter == null) {
                listAdapter = new ce(contextThemeWrapper, i, R.id.text1, null);
            }
            deVar.s = listAdapter;
            deVar.t = aeVar.a;
            if (((DialogInterface.OnClickListener) aeVar.m) != null) {
                alertController$RecycleListView.setOnItemClickListener(new zd(aeVar, deVar));
            }
            if (aeVar.b) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            deVar.e = alertController$RecycleListView;
        }
        View view2 = (View) aeVar.i;
        if (view2 != null) {
            deVar.f = view2;
            deVar.g = false;
        }
        cfVar.setCancelable(true);
        cfVar.setCanceledOnTouchOutside(true);
        cfVar.setOnCancelListener(null);
        cfVar.setOnDismissListener(null);
        g37 g37Var = (g37) aeVar.k;
        if (g37Var != null) {
            cfVar.setOnKeyListener(g37Var);
        }
        return cfVar;
    }

    @Override // iy1
    public final void E0(CharSequence charSequence, boolean z, boolean z2) {
        CharSequence charSequence2;
        yh5 yh5Var;
        nlb nlbVar;
        ku1 ku1Var = (ku1) this.c;
        boolean z3 = false;
        MediaController.x().Q = !TextUtils.isEmpty(charSequence) || ku1Var.e0.Z0();
        jr1 jr1Var = ku1Var.b2;
        if (jr1Var == null || jr1Var.getAdapter() == null) {
            charSequence2 = charSequence;
        } else {
            charSequence2 = charSequence;
            ku1Var.b2.getAdapter().U(charSequence2, ku1Var.e0.getCursorPosition(), ku1Var.R6, false, false);
        }
        qt4 qt4Var = ku1Var.g6;
        if (qt4Var != null) {
            pm.r(qt4Var);
            ku1Var.g6 = null;
        }
        jlb jlbVar = ku1Var.e;
        if (jlbVar == null || lc2.m(jlbVar)) {
            pr1 pr1Var = ku1Var.e0;
            if (pr1Var.Q3 && (!pr1Var.Z0() || !ku1Var.e0.S2)) {
                if (z) {
                    ku1Var.Fb(charSequence2, true);
                } else {
                    ku1Var.f5(charSequence2);
                    qt4 qt4Var2 = new qt4((Object) this, (Object) charSequence2, z3, (byte) 4);
                    ku1Var.g6 = qt4Var2;
                    pm.i3(qt4Var2, pm.S == null ? 3000L : 1000L);
                }
            }
        }
        xr1 xr1Var = ku1Var.gb;
        if (xr1Var != null) {
            ArrayList arrayList = xr1Var.J;
            for (int i = 0; i < arrayList.size(); i++) {
                ((ow3) arrayList.get(i)).n = true;
            }
        }
        w59 w59Var = w59.B;
        if (w59Var != null) {
            w59Var.l = true;
        }
        w59 w59Var2 = w59.C;
        if (w59Var2 != null) {
            w59Var2.l = true;
        }
        if (z2) {
            return;
        }
        yh5 yh5Var2 = ku1Var.z2;
        if ((yh5Var2 != null && yh5Var2.c0) || ((yh5Var = ku1Var.B2) != null && yh5Var.c0)) {
            if (yh5Var2 != null) {
                yh5Var2.f(true);
            }
            yh5 yh5Var3 = ku1Var.B2;
            if (yh5Var3 != null) {
                yh5Var3.f(true);
                return;
            }
            return;
        }
        hm1 hm1Var = ku1Var.xb;
        if (hif.D(ku1Var.f) || ((nlbVar = ku1Var.y8) != null && nlbVar.slowmode_next_send_date > 0 && ku1Var.k4 == 0)) {
            z3 = true;
        }
        if (ku1Var.C2 || ku1Var.A2 || z3 || yda.K >= 3 || ku1Var.e0.Z0()) {
            return;
        }
        pm.r(hm1Var);
        pm.i3(hm1Var, 4000L);
    }

    @Override // yv2
    public final boolean E1(dsb dsbVar) {
        return false;
    }

    @Override // yv2
    public final Boolean F(dsb dsbVar) {
        return null;
    }

    @Override // iy1
    public final void F0() {
        s sVar = ((ku1) this.c).u3;
        if (sVar != null) {
            sVar.Z();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final mdf G(int i, iz8 iz8Var) {
        String str = (String) iz8Var.c;
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new v98(new aj7(str, iz8Var.a(), "video/mp2t"));
            }
            if (i == 21) {
                return new v98(new dt3());
            }
            if (i == 27) {
                if (B0(4)) {
                    return null;
                }
                return new v98(new xf5(new gz9(y0(iz8Var), (byte) 0), B0(1), B0(8)));
            }
            if (i == 36) {
                return new v98(new zf5(new gz9(y0(iz8Var), (byte) 0)));
            }
            if (i == 45) {
                return new v98(new cj7());
            }
            if (i == 89) {
                return new v98(new dt3((List) iz8Var.d));
            }
            if (i == 172) {
                return new v98(new i4(str, iz8Var.a(), "video/mp2t", (byte) 1));
            }
            if (i == 257) {
                return new ay9(new lu6("application/vnd.dvb.ait", (byte) 8));
            }
            if (i != 138) {
                if (i == 139) {
                    return new v98(new ns3(str, iz8Var.a(), 5408));
                }
                switch (i) {
                    case 15:
                        if (B0(2)) {
                            return null;
                        }
                        return new v98(new pb(iz8Var.a(), str, "video/mp2t", false));
                    case 16:
                        return new v98(new uf5(new gz9(y0(iz8Var), (byte) 1)));
                    case 17:
                        if (B0(2)) {
                            return null;
                        }
                        return new v98(new d16(str, iz8Var.a()));
                    default:
                        switch (i) {
                            case 128:
                                break;
                            case jq7.M1 /* 129 */:
                                return new v98(new i4(str, iz8Var.a(), "video/mp2t", (byte) 0));
                            case jq7.N1 /* 130 */:
                                if (!B0(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i) {
                                    case jq7.R1 /* 134 */:
                                        if (B0(16)) {
                                            return null;
                                        }
                                        return new ay9(new lu6("application/x-scte35", (byte) 8));
                                    case jq7.S1 /* 135 */:
                                        break;
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                        }
                }
            }
            return new v98(new ns3(str, iz8Var.a(), TLObject.FLAG_12));
        }
        return new v98(new rf5(new gz9(y0(iz8Var), (byte) 1), "video/mp2t"));
    }

    @Override // iy1
    public final boolean G0() {
        ku1 ku1Var = (ku1) this.c;
        w8d w8dVar = ku1Var.f;
        return (w8dVar == null || hif.D(w8dVar) || ku1Var.f.bot || ku1Var.h != null || ku1Var.k4 != 0) ? false : true;
    }

    @Override // iy1
    public final void H() {
        ((ku1) this.c).Qc(true, false);
    }

    @Override // iy1
    public final void H0() {
        int i;
        ku1 ku1Var = (ku1) this.c;
        Activity parentActivity = ku1Var.getParentActivity();
        i = ((e) ku1Var).currentAccount;
        long j = ku1Var.q6;
        s77 s77Var = ku1Var.D5;
        if (s77Var == null) {
            s77Var = s77.a();
        }
        new r77(parentActivity, i, j, s77Var, ku1Var, ku1Var.getResourceProvider(), 0, new sl1(ku1Var, (byte) 10)).show();
    }

    public final void I(int i) {
        ByteBuffer allocate = ByteBuffer.allocate(i);
        int position = ((ByteBuffer) this.c).position();
        ((ByteBuffer) this.c).position(0);
        allocate.put((ByteBuffer) this.c);
        allocate.position(position);
        this.c = allocate;
    }

    @Override // iy1
    public final void I0() {
        ((ku1) this.c).Z4();
    }

    @Override // gb1
    public final void J(String str) {
        String c = i4h.c(str);
        if (TextUtils.isEmpty(c)) {
            pm.h3(new ph6((byte) 19));
        } else {
            rd7.w1(this.b).e2().Q(c, null, new qz4((e) this.c, (byte) 1));
        }
    }

    public final void J0(int i) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i2 = this.b;
        if (capacity < i2 + 1) {
            I(i2 + 1024);
        }
        ((ByteBuffer) this.c).put((byte) i);
        this.b++;
    }

    @Override // yv2
    public final boolean J1() {
        return false;
    }

    @Override // yv2
    public final boolean K() {
        return false;
    }

    public final void K0(byte[] bArr) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i = this.b;
        if (capacity < bArr.length + i) {
            I(i + bArr.length + 1024);
        }
        ((ByteBuffer) this.c).put(bArr);
        this.b += bArr.length;
    }

    @Override // ll0
    public final f96 L(xu6 xu6Var) {
        f96 L = ((ll0) this.c).L(xu6Var);
        if (L == null) {
            return null;
        }
        return g4.p(L, new ur4(this, (byte) 4));
    }

    @Override // iy1
    public final void L0() {
        int i;
        int i2;
        ku1 ku1Var = (ku1) this.c;
        ku1Var.p5();
        pr1 pr1Var = ku1Var.e0;
        boolean z = pr1Var.r4;
        ay1 ay1Var = pr1Var.Y0;
        ku1Var.Od.a(z && !(ay1Var != null && ay1Var.getCurrentPage() == 0), true);
        if (z) {
            Activity parentActivity = ku1Var.getParentActivity();
            i2 = ((e) ku1Var).classGuid;
            pm.l3(parentActivity, i2);
            w31 w31Var = w31.x;
            if (w31Var != null && w31Var.m) {
                w31Var.b();
            }
        } else {
            Activity parentActivity2 = ku1Var.getParentActivity();
            i = ((e) ku1Var).classGuid;
            pm.a3(parentActivity2, i);
        }
        jr1 jr1Var = ku1Var.b2;
        float f = 0.0f;
        if (jr1Var != null) {
            jr1Var.animate().alpha((z || ku1Var.isInPreviewMode()) ? 0.0f : 1.0f).setInterpolator(q33.f).start();
        }
        tcb tcbVar = ku1Var.w1;
        if (tcbVar != null) {
            tcbVar.setVisibility(0);
            ViewPropertyAnimator animate = ku1Var.w1.animate();
            if (!z && !ku1Var.isInPreviewMode()) {
                f = 1.0f;
            }
            animate.alpha(f).setInterpolator(q33.f).withEndAction(new xhf(this, z, (byte) 9)).start();
        }
    }

    @Override // iy1
    public final void M() {
        tcb tcbVar = ((ku1) this.c).w1;
        if (tcbVar != null) {
            tcbVar.e();
        }
    }

    @Override // yv2
    public final boolean M0(dsb dsbVar) {
        return false;
    }

    @Override // yv2
    public final boolean N0() {
        return true;
    }

    @Override // yv2
    public final uv5 N1(ViewGroup viewGroup) {
        uv5 I = uv5.I(viewGroup, null, new View(((s62) this.c).getContext()));
        final byte b = 0;
        I.s = (short) 0;
        I.t = false;
        String M0 = md6.M0(2131745800, null);
        final int i = this.b;
        I.b(org.telegram.messenger.beta.R.drawable.msg_replace, M0, new Runnable(this) { // from class: g62
            public final /* synthetic */ pe b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i2 = i;
                pe peVar = this.b;
                switch (b2) {
                    case 0:
                        ((s62) peVar.c).s0(i2);
                        break;
                    default:
                        ((s62) peVar.c).w0(i2, null);
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(org.telegram.messenger.beta.R.drawable.msg_delete, md6.M0(2131751521, null), new Runnable(this) { // from class: g62
            public final /* synthetic */ pe b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i2 = i;
                pe peVar = this.b;
                switch (b22) {
                    case 0:
                        ((s62) peVar.c).s0(i2);
                        break;
                    default:
                        ((s62) peVar.c).w0(i2, null);
                        break;
                }
            }
        }, true);
        return I;
    }

    public final float O() {
        float intBitsToFloat = Float.intBitsToFloat(z0());
        if (Float.isNaN(intBitsToFloat) || Float.isInfinite(intBitsToFloat)) {
            return 0.0f;
        }
        return intBitsToFloat;
    }

    public final int O0(int[] iArr, int i) {
        int i2 = iArr[0];
        int i3 = 1;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            if (u0(i2 + i4)) {
                i5 += i3;
            }
            i4++;
            i3 <<= 1;
        }
        iArr[0] = iArr[0] + i;
        return i5;
    }

    @Override // iy1
    public final void P(CharSequence charSequence, boolean z, int i, int i2, long j) {
        j04 j04Var;
        n57 n57Var;
        int i3;
        long j2;
        r57 r57Var;
        p57 p57Var;
        a9c a9cVar;
        p57 p57Var2;
        ku1 ku1Var = (ku1) this.c;
        ArrayList arrayList = ku1Var.R6;
        if (ku1Var.F0 != null) {
            ku1Var.h0 = ku1Var.e0.getBackgroundTop();
        }
        jr1 jr1Var = ku1Var.b2;
        if (jr1Var != null && jr1Var.getAdapter() != null) {
            ku1Var.b2.getAdapter().x.a(charSequence);
        }
        if (i != 0) {
            int i4 = ku1Var.l4;
            if (i4 == -1) {
                ku1Var.l4 = 0;
                i4 = 0;
            }
            if (charSequence != null) {
                ku1Var.l4 = i4 + 1;
            }
            r57 r57Var2 = ku1Var.C5;
            if (r57Var2 != null && (p57Var2 = r57Var2.b) != null && !p57Var2.e.isEmpty()) {
                ku1Var.l4 = ku1Var.C5.b.e.size() + ku1Var.l4;
            }
            ku1Var.Hd(false);
        }
        if (!TextUtils.isEmpty(charSequence) && (r57Var = ku1Var.C5) != null && (p57Var = r57Var.b) != null && !p57Var.e.isEmpty() && ku1Var.C5.d == null && j <= 0) {
            ArrayList arrayList2 = new ArrayList();
            ku1Var.C5.b.b(arrayList2);
            boolean z2 = arrayList2.size() > 0;
            ylc C1 = ku1Var.getMessagesController().C1(ku1Var.q6);
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList2.size()) {
                    break;
                }
                n57 n57Var2 = (n57) arrayList2.get(i5);
                if (n57Var2 != null && (a9cVar = n57Var2.k) != null && !n57.L5(a9cVar.peer_id, C1)) {
                    z2 = false;
                    break;
                }
                i5++;
            }
            if (z2) {
                w31 I = d41.b0(ku1Var).I(org.telegram.messenger.beta.R.raw.hint_swipe_reply, md6.M0(2131743657, null), md6.M0(2131743656, null));
                p39 p39Var = ((t31) I.e).a;
                p39Var.setScaleX(1.8f);
                p39Var.setScaleY(1.8f);
                I.k(true);
            }
        }
        if (lc2.c0(ku1Var.e) && !ku1Var.B4 && (n57Var = ku1Var.K5) != null) {
            xvb xvbVar = n57Var.j1;
            if (xvbVar != null) {
                j2 = xvbVar.id;
            } else {
                i3 = ((e) ku1Var).currentAccount;
                j2 = n57.j2(i3, ku1Var.K5.k, true, false);
            }
            long j3 = j2;
            if (j3 != 0) {
                ku1Var.getMediaDataController().G(ku1Var.q6, j3, false);
            }
        }
        ku1Var.sc(false, null, null, null, z, i, null, false, j, true);
        pr1 pr1Var = ku1Var.e0;
        if (pr1Var != null && pr1Var.getEmojiView() != null && (j04Var = ku1Var.e0.getEmojiView().X0) != null) {
            if (j04Var.e) {
                rd7.w1(j04Var.a).U4(2, 0, j04Var.b, j04Var.c, null);
            }
            j04Var.f = -1L;
        }
        if (ku1Var.getMessagesController().R3() || ku1Var.getMessagesController().M3 > 0 || ku1Var.getMessagesController().g4 >= 2 || ku1Var.getUserConfig().p() || TextUtils.isEmpty(charSequence) || arrayList == null) {
            return;
        }
        for (int i6 = 1; i6 < Math.min(5, arrayList.size()); i6++) {
            n57 n57Var3 = (n57) arrayList.get(i6);
            if (n57Var3 != null && !n57Var3.c4() && ((n57.f5(n57Var3.k) || n57Var3.u4()) && n57Var3.k.media_unread)) {
                l9f.z(n57Var3, true);
            }
        }
    }

    public final long P0(ab3 ab3Var) {
        r18 r18Var = (r18) this.c;
        int i = 0;
        ab3Var.j(r18Var.a, 0, 1, false);
        int i2 = r18Var.a[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        ab3Var.j(r18Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (r18Var.a[i] & 255);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    @Override // yv2
    public final boolean Q(int i) {
        return false;
    }

    public final void R(le4 le4Var, final String str, final long j, final long j2, final boolean z) {
        ((uo5) this.c).u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = le4Var.S;
        if (j3 == 0 || j3 < elapsedRealtime - 100 || j == j2) {
            le4Var.S = elapsedRealtime;
            final int i = this.b;
            pm.h3(new Runnable() { // from class: do5
                @Override // java.lang.Runnable
                public final void run() {
                    jq7.f(i).k(jq7.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
                }
            });
        }
    }

    @Override // iy1
    public final void R0(View view, CharSequence charSequence, boolean z) {
        ku1 ku1Var = (ku1) this.c;
        ku1Var.Mc(view, charSequence, z);
        t7 t7Var = ku1Var.n0;
        if (t7Var == null || t7Var.getVisibility() == 0) {
            return;
        }
        ku1Var.n0.setVisibility(0);
        s6 s6Var = ku1Var.k0;
        if (s6Var != null) {
            s6Var.e(8);
        }
        jq2 jq2Var = ku1Var.j0;
        if (jq2Var != null) {
            jq2Var.b(false);
        }
    }

    @Override // iy1
    public final ohd S() {
        return ((ku1) this.c).Qa;
    }

    @Override // iy1
    public final void S0(CharSequence charSequence) {
        ((ku1) this.c).Fb(charSequence, true);
    }

    @Override // iy1
    public final boolean T0() {
        p57 p57Var;
        r57 r57Var = ((ku1) this.c).C5;
        return (r57Var == null || (p57Var = r57Var.b) == null || p57Var.e.isEmpty()) ? false : true;
    }

    public final void U0(Object obj) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                fce.b("Already in the pool!");
                return;
            }
        }
        int i3 = this.b;
        if (i3 < objArr.length) {
            objArr[i3] = obj;
            this.b = i3 + 1;
        }
    }

    @Override // ll0
    public final f96 V(byte[] bArr) {
        return g4.p(((ll0) this.c).V(bArr), new ur4(this, (byte) 4));
    }

    public final byte[] W0(int i, int i2) {
        int i3 = i2 - i;
        if (i3 < 0 || i < 0 || this.b < i2) {
            throw new IllegalArgumentException(String.format("Bad range: beginIndex=%d, endIndex=%d, length=%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(this.b)));
        }
        byte[] bArr = new byte[i3];
        if (i3 != 0) {
            System.arraycopy(((ByteBuffer) this.c).array(), i, bArr, 0, i3);
        }
        return bArr;
    }

    @Override // iy1
    public final void X0() {
        int i;
        long j;
        long j2;
        ku1 ku1Var = (ku1) this.c;
        i = ((e) ku1Var).currentAccount;
        hr0 b = hr0.b(i);
        long j3 = ku1Var.q6;
        long b2 = (int) ku1Var.b();
        t25 t25Var = b.a;
        LongSparseArray v = t25Var.v(j3, b2);
        if (v != null && v.size() > 0) {
            int size = v.size();
            byte b3 = 0;
            cr0 cr0Var = null;
            int i2 = 0;
            long j4 = 0;
            while (true) {
                if (i2 >= size) {
                    j = 0;
                    break;
                }
                j4 = v.keyAt(i2);
                cr0Var = (cr0) v.valueAt(i2);
                j = 0;
                if (!cr0Var.e) {
                    break;
                } else {
                    i2++;
                }
            }
            cr0 cr0Var2 = cr0Var;
            long j5 = j4;
            if (cr0Var2 != null && !cr0Var2.e) {
                Runnable runnable = cr0Var2.f;
                if (runnable != null) {
                    pm.r(runnable);
                }
                b.b.E(j3, b2, j5, new Object());
                if (cr0Var2.d) {
                    cr0Var2.e = true;
                    j2 = j5;
                } else {
                    t25Var.G(j3, b2, j5);
                    j2 = j5;
                    jq7 notificationCenter = b.getNotificationCenter();
                    dr0 dr0Var = new dr0(j3, cr0Var2.b, b2);
                    b2 = b2;
                    notificationCenter.k(jq7.U5, dr0Var);
                }
                zuc zucVar = new zuc();
                zucVar.random_id = j2;
                tfe tfeVar = new tfe();
                tfeVar.peer = b.getMessagesController().n1(j3);
                tfeVar.action = zucVar;
                if (b2 != j) {
                    tfeVar.flags |= 1;
                    tfeVar.top_msg_id = (int) b2;
                }
                b.getConnectionsManager().sendRequestTyped(tfeVar, new ar0(b3));
            }
        }
        ku1Var.v5(true);
    }

    @Override // iy1
    public final void Z(float f, int i) {
        s sVar = ((ku1) this.c).u3;
        if (sVar != null) {
            sVar.n(f, i);
        }
    }

    @Override // iy1
    public final void Z0() {
        int i;
        int i2;
        ku1 ku1Var = (ku1) this.c;
        if (ku1Var.l8() || (i = ku1Var.k4) == 6 || i == 8) {
            return;
        }
        rd7 messagesController = ku1Var.getMessagesController();
        long j = ku1Var.q6;
        long j2 = ku1Var.w4;
        i2 = ((e) ku1Var).classGuid;
        messagesController.U4(0, i2, j, j2, null);
    }

    @Override // yv2
    public final long a() {
        return 0L;
    }

    public final void a0(int i, float[] fArr) {
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = O();
        }
    }

    @Override // yv2
    public final boolean b() {
        return false;
    }

    @Override // smf
    public final void b0() {
        ik7 ik7Var = (ik7) this.c;
        int i = this.b;
        td3 td3Var = ik7Var.o;
        td3Var.getClass();
        synchronized (td3Var) {
            d7i.q(ojf.l(td3Var.f, i));
            boolean z = false;
            byte b = 1;
            d7i.q(td3Var.o != -1);
            ((sd3) td3Var.f.get(i)).b = true;
            int i2 = 0;
            while (true) {
                if (i2 >= td3Var.f.size()) {
                    z = true;
                    break;
                } else if (!((sd3) td3Var.f.valueAt(i2)).b) {
                    break;
                } else {
                    i2++;
                }
            }
            td3Var.g = z;
            if (((sd3) td3Var.f.get(td3Var.o)).a.isEmpty()) {
                if (i == td3Var.o) {
                    td3Var.d();
                }
                if (z) {
                    td3Var.a.X();
                    return;
                }
            }
            if (i != td3Var.o && ((sd3) td3Var.f.get(i)).a.size() == 1) {
                td3Var.e.f(new pd3(td3Var, b), true);
            }
        }
    }

    @Override // yv2
    public final n57 b1() {
        return null;
    }

    @Override // yv2
    public final boolean b3() {
        return true;
    }

    @Override // pc6
    public final void c(h1d h1dVar) {
        int i;
        int i2 = this.b;
        qaf qafVar = (qaf) this.c;
        if (i2 != qafVar.R1) {
            return;
        }
        qafVar.P1 = null;
        byte b = 2;
        if (h1dVar == null) {
            if (qafVar.N1) {
                qafVar.dismiss();
                jq7.e().k(jq7.Y4, 1, md6.M0(2131743297, null));
                return;
            }
            dja.u(null, 2131743297, new d41((FrameLayout) qafVar.b, qafVar.K0), null);
            jaf jafVar = qafVar.v1.f;
            String str = qafVar.u1;
            qafVar.t1 = str;
            jafVar.setText(qaf.H0(str, null, null));
            return;
        }
        qafVar.N1 = false;
        CharSequence J0 = qafVar.J0(h1dVar);
        hab habVar = qafVar.Q1;
        habVar.h = J0;
        habVar.f = true;
        if (!habVar.e) {
            try {
                gab gabVar = habVar.b;
                gabVar.getClass();
                gabVar.j(J0, J0.length(), null, 0, true);
            } catch (Exception e) {
                xc4.g(e, true);
                habVar.e = true;
                habVar.n = null;
            }
        }
        try {
            i = habVar.a();
        } catch (Exception unused) {
            i = -1;
        }
        if (habVar.getMeasuredHeight() == 0 || i != habVar.getMeasuredHeight()) {
            habVar.requestLayout();
        }
        habVar.invalidate();
        qafVar.Q1.setOnSettled(new m0f(this, i2, J0, b));
    }

    @Override // iy1
    public final void c0() {
        ku1 ku1Var = (ku1) this.c;
        pr1 pr1Var = ku1Var.e0;
        boolean z = pr1Var.r4;
        ay1 ay1Var = pr1Var.Y0;
        boolean z2 = false;
        boolean z3 = ay1Var != null && ay1Var.getCurrentPage() == 0;
        wn0 wn0Var = ku1Var.Od;
        if (z && !z3) {
            z2 = true;
        }
        wn0Var.a(z2, true);
    }

    @Override // yv2
    public final boolean c1() {
        return false;
    }

    @Override // smf
    public final void d(kmf kmfVar) {
        ik7 ik7Var = (ik7) this.c;
        ik7Var.e.execute(new kd7(ik7Var, kmfVar, (byte) 17));
    }

    @Override // iy1
    public final void d0(boolean z) {
        ((ku1) this.c).Qc(false, z);
    }

    @Override // pc6
    public final void e(rc6 rc6Var) {
        int i = this.b;
        qaf qafVar = (qaf) this.c;
        if (i != qafVar.R1) {
            return;
        }
        qafVar.Q1.c(qafVar.J0(rc6Var.c), rc6Var.d, rc6Var.e, rc6Var.f, rc6Var.g, true);
    }

    @Override // iy1
    public final void e0() {
        tcb tcbVar = ((ku1) this.c).w1;
        if (tcbVar != null) {
            tcbVar.f();
        }
    }

    @Override // yv2
    public final boolean f() {
        return false;
    }

    @Override // yv2
    public final boolean f0() {
        return false;
    }

    @Override // yv2
    public final boolean f2() {
        return false;
    }

    public final Object g() {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object obj = objArr[i2];
        obj.getClass();
        objArr[i2] = null;
        this.b--;
        return obj;
    }

    @Override // iy1
    public final bu1 g0() {
        return ((ku1) this.c).I5;
    }

    @Override // yv2
    public final boolean g1() {
        return false;
    }

    public final byte h0(int i) {
        if (i < 0 || this.b <= i) {
            throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i), Integer.valueOf(this.b)));
        }
        return ((ByteBuffer) this.c).get(i);
    }

    @Override // iy1
    public final void h1() {
        tcb tcbVar = ((ku1) this.c).w1;
        if (tcbVar != null) {
            tcbVar.e();
        }
    }

    @Override // iy1
    public final void i0() {
        a aVar;
        ku1 ku1Var = (ku1) this.c;
        aVar = ((e) ku1Var).actionBar;
        if (aVar.r0 || ku1Var.q8() || !TextUtils.isEmpty(ku1Var.e0.getSlowModeTimer())) {
            return;
        }
        t7 t7Var = ku1Var.n0;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        s6 s6Var = ku1Var.k0;
        if (s6Var != null) {
            s6Var.e(0);
        }
        jq2 jq2Var = ku1Var.j0;
        if (jq2Var != null) {
            jq2Var.b(true);
        }
    }

    public final void j(int i, int i2, int i3) {
        if (i3 == 0 || i >= i2) {
            return;
        }
        int i4 = this.b;
        if (i4 >= 3) {
            int[] iArr = (int[]) this.c;
            if (iArr[i4 - 1] == i3 && iArr[i4 - 2] == i) {
                iArr[i4 - 2] = i2;
                return;
            }
        }
        int i5 = i4 + 3;
        int[] iArr2 = (int[]) this.c;
        if (i5 > iArr2.length) {
            iArr2 = Arrays.copyOf(iArr2, iArr2.length << 1);
            this.c = iArr2;
        }
        int i6 = this.b;
        int i7 = i6 + 1;
        this.b = i7;
        iArr2[i6] = i;
        int i8 = i6 + 2;
        this.b = i8;
        iArr2[i7] = i2;
        this.b = i6 + 3;
        iArr2[i8] = i3;
    }

    @Override // iy1
    public final boolean j0() {
        int i;
        ku1 ku1Var = (ku1) this.c;
        if ((ku1Var.getMessagesController().z2(ku1Var.a()) && !ku1Var.B4) || (i = ku1Var.k4) == 9 || ku1Var.l4 <= 0) {
            return false;
        }
        if (i != 0) {
            return i == 3 && ku1Var.o7() == ku1Var.getUserConfig().e();
        }
        return true;
    }

    @Override // iy1
    public final void j1(int i) {
        int currentActionBarHeight = a.getCurrentActionBarHeight() + pm.M(72.0f);
        ku1 ku1Var = (ku1) this.c;
        if (i < currentActionBarHeight) {
            ku1Var.w5 = false;
            if (ku1Var.w1.getVisibility() == 0) {
                ku1Var.w1.setVisibility(4);
            }
        } else {
            ku1Var.w5 = true;
            if (ku1Var.w1.getVisibility() == 4 && !ku1Var.isInPreviewMode()) {
                ku1Var.w1.setVisibility(0);
            }
        }
        ku1Var.x5 = !ku1Var.e0.a1();
        int i2 = i + (ku1Var.e0.a1() ? 65536 : 0);
        if (this.b != i2) {
            ku1Var.h0 = 0;
        }
        this.b = i2;
    }

    public final void k(long j) {
        int i = this.b;
        long[] jArr = (long[]) this.c;
        if (i == jArr.length) {
            jArr = Arrays.copyOf(jArr, i << 1);
            this.c = jArr;
        }
        int i2 = this.b;
        this.b = i2 + 1;
        jArr[i2] = j;
    }

    @Override // iy1
    public final void k0() {
        ku1 ku1Var = (ku1) this.c;
        ku1Var.U9 = true;
        et1 et1Var = ku1Var.H0;
        if (et1Var != null) {
            et1Var.F(true);
        }
    }

    @Override // iy1
    public final void l() {
        ((ku1) this.c).yd();
    }

    public final int m0(Bitmap bitmap) {
        kkf kkfVar = (kkf) this.c;
        if (kkfVar.c(bitmap)) {
            this.b = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) | (-16777216);
            kkfVar.f(bitmap);
        }
        return this.b;
    }

    @Override // iy1
    public final void n0() {
        ((ku1) this.c).Ka(0, false);
    }

    @Override // ed2
    public final void o(int i, klb klbVar, mlb mlbVar, String str) {
        ((dk3) this.c).removeSelfFromStack();
        jq7.f(this.b).k(jq7.s, new Object[0]);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        jq7.f(this.b).d(new k11(this, (List) obj, (byte) 27));
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(bvb bvbVar) {
        Toast.makeText(((ki1) this.c).getContext(), bvbVar.text, 0).show();
    }

    @Override // ynf
    public final void onStateChanged(boolean z, int i) {
        pm.h3(new nu((Object) this, this.b, i, (byte) 9));
    }

    @Override // ynf
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // iy1
    public final void p() {
        tcb tcbVar = ((ku1) this.c).w1;
        if (tcbVar != null) {
            tcbVar.f();
        }
    }

    @Override // iy1
    public final void p0() {
        ku1 ku1Var = (ku1) this.c;
        u6a sendMessagesHelper = ku1Var.getSendMessagesHelper();
        long j = ku1Var.q6;
        SparseArray sparseArray = sendMessagesHelper.e;
        SparseArray sparseArray2 = sendMessagesHelper.c;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= sparseArray2.size()) {
                int i3 = 0;
                while (true) {
                    if (i3 >= sparseArray.size()) {
                        break;
                    }
                    a9c a9cVar = (a9c) sparseArray.valueAt(i3);
                    if (a9cVar.dialog_id == j) {
                        i = a9cVar.id;
                        break;
                    }
                    i3++;
                }
            } else {
                a9c a9cVar2 = (a9c) sparseArray2.valueAt(i2);
                if (a9cVar2.dialog_id == j) {
                    i = a9cVar2.id;
                    break;
                }
                i2++;
            }
        }
        int i4 = i;
        if (i4 != 0) {
            ku1Var.m(i4, 0, true, 0, true, 0);
        }
    }

    @Override // iy1
    public final void p1() {
        int indexOfChild;
        ku1 ku1Var = (ku1) this.c;
        if (ku1Var.getParentActivity() != null) {
            if ((ku1Var.e == null && ku1Var.z8 == null) || ku1Var.fragmentView == null) {
                return;
            }
            yh5 yh5Var = ku1Var.y2;
            if ((yh5Var == null || !yh5Var.c0) && (indexOfChild = ku1Var.q1.indexOfChild(ku1Var.Y)) != -1) {
                try {
                    ku1Var.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                yh5 yh5Var2 = ku1Var.y2;
                if (yh5Var2 == null) {
                    yh5Var2 = ku1Var.D4(310.0f, 3, indexOfChild + 1, false);
                    ku1Var.y2 = yh5Var2;
                }
                x8d x8dVar = ku1Var.z8;
                if (x8dVar != null && x8dVar.voice_messages_forbidden) {
                    yh5Var2.v(pm.X2(md6.a0(null, null, ku1Var.e0.g1 ? 2131742945 : 2131742867, ku1Var.f.first_name)));
                } else if (lc2.v(ku1Var.e) || lc2.s(ku1Var.e)) {
                    if (lc2.P(20, ku1Var.e)) {
                        ku1Var.y2.v(md6.M0(2131749196, null));
                    } else if (lc2.P(21, ku1Var.e)) {
                        ku1Var.y2.v(md6.M0(2131749199, null));
                    } else if (lc2.P(7, ku1Var.e)) {
                        ku1Var.y2.v(md6.M0(2131749202, null));
                    } else {
                        mlb mlbVar = ku1Var.e.banned_rights;
                        if (mlbVar == null) {
                            return;
                        }
                        boolean F1 = pm.F1(mlbVar);
                        yh5 yh5Var3 = ku1Var.y2;
                        if (F1) {
                            yh5Var3.v(md6.M0(2131753908, null));
                        } else {
                            yh5Var3.v(md6.a0("AttachMediaRestricted", null, 2131753909, md6.v(ku1Var.e.banned_rights.until_date)));
                        }
                    }
                } else {
                    if (ku1Var.c5()) {
                        return;
                    }
                    boolean z = ku1Var.e0.g1;
                    yh5 yh5Var4 = ku1Var.y2;
                    jlb jlbVar = ku1Var.e;
                    if (z) {
                        yh5Var4.v(lc2.L(21, jlbVar));
                    } else {
                        yh5Var4.v(lc2.L(20, jlbVar));
                    }
                }
                View sendButton = ku1Var.e0.getSendButton();
                View audioVideoButtonContainer = ku1Var.e0.getAudioVideoButtonContainer();
                if (sendButton.getAlpha() < audioVideoButtonContainer.getAlpha()) {
                    sendButton = audioVideoButtonContainer;
                }
                ku1Var.y2.A(sendButton, true);
            }
        }
    }

    public final void q(long[] jArr) {
        int length = this.b + jArr.length;
        long[] jArr2 = (long[]) this.c;
        if (length > jArr2.length) {
            jArr2 = Arrays.copyOf(jArr2, Math.max(jArr2.length << 1, length));
            this.c = jArr2;
        }
        System.arraycopy(jArr, 0, jArr2, this.b, jArr.length);
        this.b = length;
    }

    @Override // gb1
    public final boolean q0(String str, za1 za1Var) {
        return false;
    }

    @Override // iy1
    public final void q1(boolean z) {
        ku1 ku1Var = (ku1) this.c;
        View view = ku1Var.P2;
        if (view != null) {
            view.setVisibility(8);
        }
        ku1Var.y5 = !z;
    }

    @Override // yv2
    public final bfc r() {
        return null;
    }

    @Override // iy1
    public final void r0(int i) {
        ku1 ku1Var = (ku1) this.c;
        int i2 = i == 0 ? 8 : 0;
        if (ku1Var.v3.getVisibility() != i2) {
            ku1Var.v3.setVisibility(i2);
        }
    }

    @Override // iy1
    public final void r1(int i, int i2, int i3, long j, long j2, boolean z) {
        ku1 ku1Var = (ku1) this.c;
        boolean z2 = false;
        if (ku1Var.u3 == null && CameraView.isCameraAllowed() && ku1Var.getParentActivity() != null) {
            Activity parentActivity = ku1Var.getParentActivity();
            iu1 iu1Var = ku1Var.Na;
            int i4 = us5.e;
            s sVar = new s(parentActivity, ku1Var, iu1Var, true);
            ku1Var.u3 = sVar;
            sVar.setAnimationCallback(new ql1(ku1Var, (byte) 8));
            ku1Var.u3.setTrimCallback(new ql1(ku1Var, (byte) 9));
            ku1Var.u3.setRecordingUiFrameCallback(new sq1(ku1Var));
            ku1Var.u3.setClipToPadding(false);
            s sVar2 = ku1Var.u3;
            bn0 bn0Var = ku1Var.P;
            tq1 tq1Var = ku1Var.x;
            nnf nnfVar = sVar2.S1;
            ave aveVar = sVar2.h;
            xy xyVar = new xy(sVar2, tq1Var, aveVar != null && aveVar.a(), (byte) 7);
            zm0 c = bn0Var.c(nnfVar, xyVar, false);
            sVar2.Q2 = c;
            c.r(0);
            nnfVar.setGlass(sVar2.Q2);
            View[] viewArr = {sVar2.N, sVar2.M, sVar2.Y0};
            for (int i5 = 0; i5 < 3; i5++) {
                View view = viewArr[i5];
                zm0 c2 = bn0Var.c(view, xyVar, false);
                c2.r(pm.M(3.0f));
                c2.s(pm.M(22.0f));
                view.setBackground(c2);
            }
            int indexOfChild = ku1Var.q1.indexOfChild(ku1Var.Y);
            if (indexOfChild < 0) {
                indexOfChild = ku1Var.q1.getChildCount();
            }
            ku1Var.q1.addView(ku1Var.u3, Math.min(indexOfChild + 1, ku1Var.q1.getChildCount()), f2i.e(-1, -1, 51));
        }
        s sVar3 = ku1Var.u3;
        if (sVar3 != null) {
            if (i == 0) {
                sVar3.O();
                ku1Var.E0.I0();
                ku1Var.H0.O();
            } else {
                if (i == 1 || i == 3 || i == 4) {
                    sVar3.K(i, i2, i3, j, j2, z);
                    return;
                }
                if (i == 2) {
                    z2 = true;
                } else if (i != 5) {
                    return;
                }
                sVar3.l(z2);
            }
        }
    }

    @Override // iy1
    public final boolean s() {
        return ((ku1) this.c).c5();
    }

    public final long s0(int i) {
        if (i >= 0 && i < this.b) {
            return ((long[]) this.c)[i];
        }
        ld6.h(this.b, dja.m(i, "Invalid index ", ", size is "));
        return 0L;
    }

    @Override // iy1
    public final void s1() {
        ku1 ku1Var = (ku1) this.c;
        yh5 yh5Var = ku1Var.z2;
        if (yh5Var != null) {
            yh5Var.f(true);
        }
        yh5 yh5Var2 = ku1Var.B2;
        if (yh5Var2 != null) {
            yh5Var2.f(true);
        }
    }

    @Override // yv2
    public final boolean t() {
        return false;
    }

    @Override // yv2
    public final boolean t0(dsb dsbVar) {
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 23:
                up5 up5Var = (up5) this.c;
                int i = up5Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    int b = up5Var.b(i2);
                    String str = ojf.a;
                    arrayList.add(new String(new byte[]{(byte) (b >> 24), (byte) (b >> 16), (byte) (b >> 8), (byte) b}, StandardCharsets.US_ASCII));
                }
                StringBuilder sb = new StringBuilder("UnsupportedBrands{major=");
                int i3 = this.b;
                String str2 = ojf.a;
                sb.append(new String(new byte[]{(byte) (i3 >> 24), (byte) (i3 >> 16), (byte) (i3 >> 8), (byte) i3}, StandardCharsets.US_ASCII));
                sb.append(", compatible=");
                sb.append(arrayList);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // yv2
    public final boc u() {
        return null;
    }

    public final boolean u0(int i) {
        return (h0(i / 8) & (1 << (i % 8))) != 0;
    }

    @Override // iy1
    public final int v0() {
        return ((ku1) this.c).q1.getHeight();
    }

    @Override // iy1
    public final void v1() {
        a aVar;
        ku1 ku1Var = (ku1) this.c;
        aVar = ((e) ku1Var).actionBar;
        if (aVar.r0) {
            return;
        }
        t7 t7Var = ku1Var.n0;
        if (t7Var != null) {
            t7Var.setVisibility(0);
        }
        s6 s6Var = ku1Var.k0;
        if (s6Var != null) {
            s6Var.e(8);
        }
        jq2 jq2Var = ku1Var.j0;
        if (jq2Var != null) {
            jq2Var.b(false);
        }
    }

    @Override // iy1
    public final int w() {
        return ((ku1) this.c).q1.J();
    }

    @Override // iy1
    public final i0d w0() {
        return null;
    }

    @Override // yv2
    public final String w1(boolean z) {
        return null;
    }

    public final int x(int i, int i2) {
        int z0 = z0();
        if (z0 < 0 || z0 > i || ((z0 * i2) << 2) > ((x8g) this.c).d - this.b) {
            throw x8g.a();
        }
        return z0;
    }

    @Override // gb1
    public final String x0() {
        return null;
    }

    @Override // yv2
    public final boolean y() {
        return true;
    }

    public final List y0(iz8 iz8Var) {
        String str;
        int i;
        List list;
        List list2 = (List) this.c;
        if (B0(32)) {
            return list2;
        }
        r18 r18Var = new r18((byte[]) iz8Var.b);
        while (r18Var.a() > 0) {
            int A = r18Var.A();
            int A2 = r18Var.b + r18Var.A();
            if (A == 134) {
                ArrayList arrayList = new ArrayList();
                int A3 = r18Var.A() & 31;
                for (int i2 = 0; i2 < A3; i2++) {
                    String y = r18Var.y(3, StandardCharsets.UTF_8);
                    int A4 = r18Var.A();
                    boolean z = (A4 & 128) != 0;
                    if (z) {
                        i = A4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte A5 = (byte) r18Var.A();
                    r18Var.O(1);
                    if (z) {
                        boolean z2 = (A5 & 64) != 0;
                        byte[] bArr = dk2.a;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    vo4 vo4Var = new vo4();
                    vo4Var.s = ch7.n(str);
                    vo4Var.d = y;
                    vo4Var.S = i;
                    vo4Var.v = list;
                    arrayList.add(new wo4(vo4Var));
                }
                list2 = arrayList;
            }
            r18Var.N(A2);
        }
        return list2;
    }

    @Override // iy1
    public final void y1() {
        ku1 ku1Var = (ku1) this.c;
        f51 f51Var = ku1Var.c2;
        if (f51Var != null) {
            f51Var.U0(0, null);
        }
        ku1Var.xa();
    }

    @Override // iy1
    public final ylc z() {
        return null;
    }

    public final int z0() {
        int i = this.b;
        int i2 = i + 4;
        x8g x8gVar = (x8g) this.c;
        if (i2 > x8gVar.d) {
            throw x8g.a();
        }
        int i3 = x8gVar.a.getInt(i);
        this.b += 4;
        return i3;
    }

    @Override // ynf
    public final void onRenderedFirstFrame() {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }

    @Override // ynf
    public final void onError(aof aofVar, Exception exc) {
    }

    @Override // yv2
    public final void C2() {
    }

    @Override // smf
    public final void N() {
    }

    @Override // yv2
    public final void l0() {
    }

    @Override // yv2
    public final void m2() {
    }

    @Override // yv2
    public final void o0() {
    }

    @Override // gb1
    public final void onDismiss() {
    }

    @Override // yv2
    public final void C(dsb dsbVar) {
    }

    @Override // yv2
    public final void R2(String str) {
    }

    @Override // yv2
    public final void S1(o6a o6aVar) {
    }

    @Override // yv2
    public final void T(dsb dsbVar) {
    }

    @Override // yv2
    public final void V0(String str) {
    }

    @Override // yv2
    public final void W(dsb dsbVar) {
    }

    @Override // yv2
    public final void Y(String str) {
    }

    @Override // gb1
    public final void d1(dj7 dj7Var) {
    }

    @Override // smf
    public final void m(float f) {
    }

    @Override // ed2
    public final void n(w8d w8dVar) {
    }

    @Override // yv2
    public final void n2(dsb dsbVar) {
    }

    @Override // ynf
    public final void onRenderedFirstFrame(cl clVar) {
    }

    @Override // ynf
    public final void onSeekFinished(cl clVar) {
    }

    @Override // ynf
    public final void onSeekStarted(cl clVar) {
    }

    @Override // ynf
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // yv2
    public final void v(dsb dsbVar) {
    }

    @Override // yv2
    public final void y2(dsb dsbVar) {
    }

    @Override // yv2
    public final void X(a5c a5cVar, boolean z) {
    }

    @Override // yv2
    public final void Z1(Object obj, Object obj2) {
    }

    @Override // smf
    public final void h(int i, int i2) {
    }

    @Override // smf
    public final void i(long j, boolean z) {
    }

    @Override // yv2
    public final void m1(uzc uzcVar, String str) {
    }

    public /* synthetic */ pe(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public /* synthetic */ pe(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public pe(ks2 ks2Var, int i) {
        this.a = (byte) 26;
        c7i.h(ks2Var);
        this.c = ks2Var;
        this.b = i;
    }

    public pe(byte b) {
        this.a = b;
        switch (b) {
            case 18:
                this.c = new r18(8);
                break;
            case 21:
                ConnectionsManager.generateClassGuid();
                break;
            case 24:
                this.c = new kkf();
                break;
            default:
                this.b = 0;
                this.c = new StringBuilder();
                break;
        }
    }

    public pe(int[] iArr, int i) {
        this.a = (byte) 23;
        this.b = i;
        up5 up5Var = up5.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            up5Var = new up5(copyOf, copyOf.length);
        }
        this.c = up5Var;
    }

    public /* synthetic */ pe(byte b, boolean z) {
        this.a = b;
    }

    public pe(x8g x8gVar) {
        this.a = (byte) 25;
        this.c = x8gVar;
        this.b = 20;
    }

    @Override // yv2
    public final void l2(CharSequence charSequence, String str, aw1 aw1Var) {
    }

    public pe(Context context) {
        this.a = (byte) 0;
        int e = cf.e(context, 0);
        this.c = new ae(new ContextThemeWrapper(context, cf.e(context, e)));
        this.b = e;
    }

    public pe(ku1 ku1Var) {
        this.a = (byte) 5;
        this.c = ku1Var;
    }

    @Override // ynf
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // yv2
    public final void Q0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // yv2
    public final void U(dsb dsbVar, String str, Object obj, boolean z, int i, int i2) {
    }
}
