// default package

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Serializable;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ChatsWidgetConfigActivity;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.p;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class re1 implements sb3, md, nic, hr5, z26, u89, fj7, zq0, zt5, bc9, CameraController.VideoTakeCallback, ad8, t22, cib, bn4, ResultCallback, rw3, m7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ re1(or1 or1Var, boolean z) {
        this.a = (byte) 9;
        this.b = or1Var;
    }

    @Override // cib
    public final void C(long j, int i, va8 va8Var) {
        va8Var.run();
    }

    @Override // hr5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        k79 y;
        bm1 bm1Var;
        em1 em1Var = (em1) this.b;
        if (!z || (y = em1Var.J.y()) == null) {
            return;
        }
        s87 s87Var = em1Var.Q0;
        byte b = 0;
        if (s87Var == null || s87Var.o1) {
            if (y.b0 < 1) {
                y.stop();
                y.J(y.e[0] - 1, false, false);
                return;
            }
            return;
        }
        s87Var.o1 = true;
        y.J(0, false, false);
        ol.d3(new am1(y, b));
        if (s87Var.n1 || em1Var.M1) {
            s87Var.n1 = false;
            em1Var.M1 = false;
            try {
                em1Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (em1Var.getContext() instanceof LaunchActivity) {
                ((LaunchActivity) em1Var.getContext()).w0.c(false);
            }
            TLRPC.VideoSize videoSize = em1Var.J1;
            if (videoSize == null || (bm1Var = em1Var.g1) == null) {
                return;
            }
            bm1Var.q(em1Var, em1Var.I1, videoSize);
        }
    }

    @Override // zt5
    public final boolean a(bo4 bo4Var, int i, Bundle bundle) {
        yz1 yz1Var = (yz1) this.b;
        ChatActivityEnterView chatActivityEnterView = yz1Var.g2;
        if (chatActivityEnterView.U7) {
            return true;
        }
        int i2 = a21.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((bu5) bo4Var.b).h();
            } catch (Exception unused) {
                return false;
            }
        }
        bu5 bu5Var = (bu5) bo4Var.b;
        if (!bu5Var.getDescription().hasMimeType("image/gif") && !cda.w0(bu5Var.f(), null)) {
            yz1Var.K(bu5Var.f(), bu5Var.getDescription().getMimeType(0));
            return true;
        }
        if (chatActivityEnterView.c()) {
            qj.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new f11((Object) yz1Var, (Object) bo4Var, (byte) 23), chatActivityEnterView.K4);
            return true;
        }
        yz1Var.M(bo4Var, true, 0, 0);
        return true;
    }

    @Override // sb3
    public final void b(tb3 tb3Var) {
        df1 df1Var = (df1) this.b;
        cf1 cf1Var = (cf1) tb3Var;
        cf1Var.clear();
        df1Var.b.add(cf1Var);
    }

    @Override // bc9
    public final boolean c(int i, View view) {
        Object O;
        c52 c52Var = (c52) this.b;
        rc9 adapter = c52Var.K.getAdapter();
        u42 u42Var = c52Var.M;
        if (adapter == u42Var) {
            O = u42Var.E(i);
        } else {
            b52 b52Var = c52Var.P;
            O = b52Var.O(b52Var.S(i), b52Var.Q(i));
        }
        return c52Var.h0(view, O);
    }

    @Override // u89
    public final void d(ArrayList arrayList) {
        kq1 kq1Var = (kq1) this.b;
        bw1 bw1Var = kq1Var.p;
        if (bw1Var.getParentActivity() == null || bw1Var.getParentActivity() == null) {
            return;
        }
        jq1 jq1Var = new jq1(kq1Var, bw1Var, bw1Var.getParentActivity(), bw1Var.Da, arrayList);
        boolean X7 = bw1Var.X7();
        jq1Var.g0 = X7;
        jq1Var.h = X7;
        jq1Var.n0 = false;
        bw1Var.M5(false);
        bw1Var.showDialog(jq1Var);
    }

    @Override // rw3
    public final void e() {
        ChatsWidgetConfigActivity chatsWidgetConfigActivity = (ChatsWidgetConfigActivity) this.b;
        int i = ChatsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", chatsWidgetConfigActivity.F);
        chatsWidgetConfigActivity.setResult(-1, intent);
        chatsWidgetConfigActivity.finish();
    }

    @Override // nic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        dk1 dk1Var = (dk1) this.b;
        bec becVar = (bec) obj;
        fk1 fk1Var = dk1Var.f;
        Object obj3 = becVar.H;
        if (obj3 instanceof TL_stars.StarsTransaction) {
            e5b.l1(dk1Var.getContext(), true, fk1Var.e, dk1Var.c, (TL_stars.StarsTransaction) becVar.H, dk1Var.b);
        } else if (obj3 instanceof TL_stats.BroadcastRevenueTransaction) {
            jk1.N(dk1Var.getContext(), dk1Var.c, (TL_stats.BroadcastRevenueTransaction) becVar.H, fk1Var.e, dk1Var.b);
        }
    }

    public final se1 g(n17 n17Var) {
        te1 te1Var = (te1) this.b;
        URL url = (URL) n17Var.b;
        String c = kze.c("CctTransportBackend");
        if (Log.isLoggable(c, 4)) {
            Log.i(c, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(130000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.3.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) n17Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    bo4 bo4Var = te1Var.a;
                    v80 v80Var = (v80) n17Var.c;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    q06 q06Var = (q06) bo4Var.b;
                    w06 w06Var = new w06(bufferedWriter, q06Var.a, q06Var.b, q06Var.c, q06Var.d);
                    w06Var.h(v80Var);
                    w06Var.j();
                    w06Var.b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer valueOf = Integer.valueOf(responseCode);
                    String c2 = kze.c("CctTransportBackend");
                    if (Log.isLoggable(c2, 4)) {
                        Log.i(c2, String.format("Status Code: %d", valueOf));
                    }
                    kze.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                    kze.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new se1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new se1(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            se1 se1Var = new se1(responseCode, null, bb0.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return se1Var;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (ConnectException e) {
            e = e;
            kze.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new se1(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            kze.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new se1(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            kze.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new se1(400, null, 0L);
        } catch (r54 e4) {
            e = e4;
            kze.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new se1(400, null, 0L);
        }
    }

    @Override // t22
    public final float get() {
        return ((o22) this.b).getBottom();
    }

    public final void h(String str) {
        bw1 bw1Var = ((ku1) this.b).R;
        if (str.startsWith("@")) {
            bw1Var.getMessagesController().G3(str.substring(1), bw1Var, 0, null);
            return;
        }
        if (str.startsWith("#") || str.startsWith("$")) {
            rl3 rl3Var = new rl3(null);
            rl3Var.p2 = str;
            bw1Var.presentFragment(rl3Var);
        } else {
            if (!str.startsWith("/")) {
                bw1Var.Oa(0, str, null, null, false);
                return;
            }
            bw1Var.a0.L1(null, str, false, false);
            if (bw1Var.a0.getFieldText() == null) {
                bw1Var.D7(false);
            }
        }
    }

    @Override // fj7
    public final void i(boolean z) {
        qo5 qo5Var;
        qo5 qo5Var2;
        qo5 qo5Var3;
        qo5 qo5Var4;
        qo5 qo5Var5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                bw1 bw1Var = ((or1) obj).b.b;
                bw1Var.Ha(bw1Var.s4, true);
                break;
            case 10:
                bw1 bw1Var2 = ((yt1) obj).i1;
                if (z) {
                    bw1Var2.i6();
                    UndoView undoView = bw1Var2.N3;
                    if (undoView != null) {
                        undoView.j(76, 0L, null);
                        break;
                    }
                }
                break;
            default:
                rh2 rh2Var = ((jh2) obj).i1;
                if (z) {
                    qo5Var = ((e) rh2Var).parentLayout;
                    if (qo5Var != null) {
                        qo5Var2 = ((e) rh2Var).parentLayout;
                        List fragmentStack = qo5Var2.getFragmentStack();
                        qo5Var3 = ((e) rh2Var).parentLayout;
                        e eVar = (e) fragmentStack.get(qo5Var3.getFragmentStack().size() - 2);
                        if (!(eVar instanceof ua2)) {
                            rh2Var.finishFragment();
                            break;
                        } else {
                            eVar.removeSelfFromStack();
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", rh2Var.N);
                            ua2 ua2Var = new ua2(bundle);
                            ua2Var.q0(rh2Var.r);
                            qo5Var4 = ((e) rh2Var).parentLayout;
                            qo5Var5 = ((e) rh2Var).parentLayout;
                            ((ActionBarLayout) qo5Var4).b(qo5Var5.getFragmentStack().size() - 1, ua2Var);
                            rh2Var.finishFragment();
                            ua2Var.c.j(76, 0L, null);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // m7
    public final void k(int i) {
        yn2 yn2Var = ((p) this.b).a;
        if (i == 1 || i == 2) {
            yn2Var.a(i == 2);
        } else if (i == 3) {
            yn2Var.b();
        }
    }

    @Override // z26
    public final void l(Exception exc) {
        ((br0) this.b).setClickable(false);
    }

    @Override // cib
    public final boolean m(long j, int i, int i2, int i3, dib dibVar) {
        p92 p92Var = (p92) ((o92) this.b).T;
        ImageReceiver imageReceiver = p92Var.a;
        dibVar.c = imageReceiver;
        dibVar.l = imageReceiver;
        o92 o92Var = p92Var.H;
        dibVar.m = o92Var;
        boolean z = o92Var.w;
        p92 p92Var2 = p92Var.L.e;
        dibVar.a = p92Var2;
        dibVar.k = p92Var2.getAlpha();
        dibVar.h = 0.0f;
        dibVar.i = ol.q.y;
        dibVar.g = (View) p92Var.getParent();
        return true;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((hj1) obj).i0(pdVar);
                break;
            case 6:
                ((in1) obj).run();
                break;
            case 8:
                bw1 bw1Var = ((pr1) obj).b;
                bw1Var.finishFragment();
                bw1Var.getNotificationCenter().k(128, bw1Var.e4);
                break;
            case 12:
                bw1 bw1Var2 = ((fu1) obj).a.R;
                i2 = ((e) bw1Var2).currentAccount;
                qg2.e(i2).a(bw1Var2.l6, true, true);
                break;
            case 13:
                ((sz1) obj).a.V0.p();
                break;
            case 15:
                ((fz1) obj).run();
                yg7.e1().edit().putBoolean("trimvoicehint", false).apply();
                break;
            case 19:
                ((w72) obj).a.Q.p();
                break;
            case 22:
                ((ab2) obj).b.e0();
                break;
            case 23:
                cc2 cc2Var = (cc2) obj;
                boolean z = cc2Var.s;
                if (!z || cc2Var.h.linked_chat_id != 0) {
                    pd[] pdVarArr = {new pd(3, null, cc2Var.getParentActivity())};
                    TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
                    if (z) {
                        tL_channels_setDiscussionGroup.broadcast = yg7.i1(cc2Var.f);
                        tL_channels_setDiscussionGroup.group = new TLRPC.TL_inputChannelEmpty();
                    } else {
                        tL_channels_setDiscussionGroup.broadcast = new TLRPC.TL_inputChannelEmpty();
                        tL_channels_setDiscussionGroup.group = yg7.i1(cc2Var.f);
                    }
                    ol.e3(new qb2(cc2Var, pdVarArr, cc2Var.getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new xl(cc2Var, pdVarArr, (byte) 21)), b2), 500L);
                    break;
                }
                break;
            default:
                ((se) obj).a(1);
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        qg2 qg2Var = (qg2) this.b;
        Pair pair = (Pair) obj;
        if (pair != null) {
            qg2Var.a.put((Long) pair.first, (Bitmap) pair.second);
        }
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        int i;
        int i2;
        ks6 ks6Var;
        q62 q62Var = (q62) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = q62Var.e;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (q62Var.a == null || w22Var.W0 || chatAttachAlertPhotoLayout.e0 == null) {
            return;
        }
        ChatAttachAlertPhotoLayout.J1 = false;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(new File(str).getAbsolutePath(), options);
            i = options.outWidth;
            try {
                i2 = options.outHeight;
            } catch (Exception unused) {
                i2 = 0;
                int i3 = i;
                int i4 = ChatAttachAlertPhotoLayout.N1;
                ChatAttachAlertPhotoLayout.N1 = i4 - 1;
                ks6Var = new ks6(i4, q62Var.a.getAbsolutePath(), 0, true, i3, i2);
                ks6Var.E = (int) (j / 1000.0f);
                ks6Var.c = str;
                if (w22Var.Z1 != 0) {
                    cs6 cs6Var = new cs6();
                    ks6Var.A = cs6Var;
                    cs6Var.l = true;
                    cs6Var.u = false;
                    cs6Var.v = 1.0f;
                }
                chatAttachAlertPhotoLayout.C0(ks6Var, false, false);
            }
        } catch (Exception unused2) {
            i = 0;
        }
        int i32 = i;
        int i42 = ChatAttachAlertPhotoLayout.N1;
        ChatAttachAlertPhotoLayout.N1 = i42 - 1;
        ks6Var = new ks6(i42, q62Var.a.getAbsolutePath(), 0, true, i32, i2);
        ks6Var.E = (int) (j / 1000.0f);
        ks6Var.c = str;
        if (w22Var.Z1 != 0 && chatAttachAlertPhotoLayout.e0.isFrontface()) {
            cs6 cs6Var2 = new cs6();
            ks6Var.A = cs6Var2;
            cs6Var2.l = true;
            cs6Var2.u = false;
            cs6Var2.v = 1.0f;
        }
        chatAttachAlertPhotoLayout.C0(ks6Var, false, false);
    }

    @Override // bn4
    public final boolean run() {
        TLRPC.Message message;
        ah5 ah5Var;
        ld2 ld2Var = (ld2) this.b;
        s87 s87Var = ld2Var.T5;
        if (s87Var == null || (message = s87Var.k) == null) {
            return false;
        }
        if (s87Var.D != 29 || ((ah5Var = ld2Var.a6) != null && ah5Var.i)) {
            return (message.noforwards && !s87.c3(message)) || ld2Var.T5.R4() || ld2Var.T5.y2();
        }
        return true;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ re1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // cib
    public final void j(boolean z) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }

    @Override // hr5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // hr5
    public final void H(int i, Drawable drawable) {
    }
}
