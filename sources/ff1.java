// default package

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ff1 implements oc3, vd, xmc, r56, oc9, rl7, lr0, qw5, uf9, CameraController.VideoTakeCallback, sg8, y22, mmb, ho4, ResultCallback, qx3, o7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ff1(vr1 vr1Var, boolean z) {
        this.a = (byte) 8;
        this.b = vr1Var;
    }

    @Override // oc3
    public final void a(pc3 pc3Var) {
        rf1 rf1Var = (rf1) this.b;
        qf1 qf1Var = (qf1) pc3Var;
        qf1Var.clear();
        rf1Var.b.add(qf1Var);
    }

    @Override // oc9
    public final void b(ArrayList arrayList) {
        rq1 rq1Var = (rq1) this.b;
        gw1 gw1Var = rq1Var.p;
        if (gw1Var.getParentActivity() == null || gw1Var.getParentActivity() == null) {
            return;
        }
        qq1 qq1Var = new qq1(rq1Var, gw1Var, gw1Var.getParentActivity(), gw1Var.Ga, arrayList);
        boolean U7 = gw1Var.U7();
        qq1Var.g0 = U7;
        qq1Var.h = U7;
        qq1Var.n0 = false;
        gw1Var.L5(false);
        gw1Var.showDialog(qq1Var);
    }

    @Override // uf9
    public final boolean c(int i, View view) {
        Object O;
        h52 h52Var = (h52) this.b;
        jg9 adapter = h52Var.K.getAdapter();
        z42 z42Var = h52Var.M;
        if (adapter == z42Var) {
            O = z42Var.E(i);
        } else {
            g52 g52Var = h52Var.P;
            O = g52Var.O(g52Var.S(i), g52Var.Q(i));
        }
        return h52Var.i0(view, O);
    }

    @Override // qw5
    public final boolean d(xl4 xl4Var, int i, Bundle bundle) {
        d02 d02Var = (d02) this.b;
        ChatActivityEnterView chatActivityEnterView = d02Var.g2;
        if (chatActivityEnterView.Q7) {
            return true;
        }
        int i2 = l21.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((sw5) xl4Var.b).h();
            } catch (Exception unused) {
                return false;
            }
        }
        sw5 sw5Var = (sw5) xl4Var.b;
        if (!sw5Var.getDescription().hasMimeType("image/gif") && !rga.w0(sw5Var.e(), null)) {
            d02Var.K(sw5Var.e(), sw5Var.getDescription().getMimeType(0));
            return true;
        }
        if (chatActivityEnterView.c()) {
            dk.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new q11((Object) d02Var, (Object) xl4Var, (byte) 23), chatActivityEnterView.K4);
            return true;
        }
        d02Var.M(xl4Var, true, 0, 0);
        return true;
    }

    public final gf1 e(w37 w37Var) {
        hf1 hf1Var = (hf1) this.b;
        URL url = (URL) w37Var.b;
        String c = b4f.c("CctTransportBackend");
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
        String str = (String) w37Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    xl4 xl4Var = hf1Var.a;
                    h90 h90Var = (h90) w37Var.c;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    i36 i36Var = (i36) xl4Var.b;
                    o36 o36Var = new o36(bufferedWriter, i36Var.a, i36Var.b, i36Var.c, i36Var.d);
                    o36Var.h(h90Var);
                    o36Var.j();
                    o36Var.b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer valueOf = Integer.valueOf(responseCode);
                    String c2 = b4f.c("CctTransportBackend");
                    if (Log.isLoggable(c2, 4)) {
                        Log.i(c2, String.format("Status Code: %d", valueOf));
                    }
                    b4f.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                    b4f.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new gf1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new gf1(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            gf1 gf1Var = new gf1(responseCode, null, nb0.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return gf1Var;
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
            b4f.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new gf1(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            b4f.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new gf1(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            b4f.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new gf1(400, null, 0L);
        } catch (p64 e4) {
            e = e4;
            b4f.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new gf1(400, null, 0L);
        }
    }

    @Override // qx3
    public final void f() {
        ChatsWidgetConfigActivity chatsWidgetConfigActivity = (ChatsWidgetConfigActivity) this.b;
        int i = ChatsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", chatsWidgetConfigActivity.F);
        chatsWidgetConfigActivity.setResult(-1, intent);
        chatsWidgetConfigActivity.finish();
    }

    public final void g(String str) {
        gw1 gw1Var = ((pu1) this.b).R;
        if (str.startsWith("@")) {
            gw1Var.getMessagesController().I3(str.substring(1), gw1Var, 0, null);
            return;
        }
        if (str.startsWith("#") || str.startsWith("$")) {
            om3 om3Var = new om3(null);
            om3Var.p2 = str;
            gw1Var.presentFragment(om3Var);
        } else {
            if (!str.startsWith("/")) {
                gw1Var.La(0, str, null, null, false);
                return;
            }
            gw1Var.a0.K1(null, str, false, false);
            if (gw1Var.a0.getFieldText() == null) {
                gw1Var.A7(false);
            }
        }
    }

    @Override // y22
    public final float get() {
        return ((t22) this.b).getBottom();
    }

    @Override // xmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        pk1 pk1Var = (pk1) this.b;
        iic iicVar = (iic) obj;
        rk1 rk1Var = pk1Var.f;
        Object obj3 = iicVar.H;
        if (obj3 instanceof TL_stars.StarsTransaction) {
            k9b.m1(pk1Var.getContext(), true, rk1Var.f, pk1Var.c, (TL_stars.StarsTransaction) iicVar.H, pk1Var.b);
        } else if (obj3 instanceof TL_stats.BroadcastRevenueTransaction) {
            vk1.N(pk1Var.getContext(), pk1Var.c, (TL_stats.BroadcastRevenueTransaction) iicVar.H, rk1Var.f, pk1Var.b);
        }
    }

    @Override // mmb
    public final void j0(long j, int i, oe8 oe8Var) {
        oe8Var.run();
    }

    @Override // r56
    public final void k(Exception exc) {
        ((nr0) this.b).setClickable(false);
    }

    @Override // o7
    public final void l(int i) {
        to2 to2Var = ((p) this.b).a;
        if (i == 1 || i == 2) {
            to2Var.a(i == 2);
        } else if (i == 3) {
            to2Var.b();
        }
    }

    @Override // rl7
    public final void n(boolean z) {
        gr5 gr5Var;
        gr5 gr5Var2;
        gr5 gr5Var3;
        gr5 gr5Var4;
        gr5 gr5Var5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                gw1 gw1Var = ((vr1) obj).b.b;
                gw1Var.Ea(gw1Var.s4, true);
                break;
            case 9:
                gw1 gw1Var2 = ((eu1) obj).i1;
                if (z) {
                    gw1Var2.h6();
                    UndoView undoView = gw1Var2.N3;
                    if (undoView != null) {
                        undoView.j(76, 0L, null);
                        break;
                    }
                }
                break;
            default:
                ji2 ji2Var = ((bi2) obj).i1;
                if (z) {
                    gr5Var = ((e) ji2Var).parentLayout;
                    if (gr5Var != null) {
                        gr5Var2 = ((e) ji2Var).parentLayout;
                        List fragmentStack = gr5Var2.getFragmentStack();
                        gr5Var3 = ((e) ji2Var).parentLayout;
                        e eVar = (e) fragmentStack.get(gr5Var3.getFragmentStack().size() - 2);
                        if (!(eVar instanceof fb2)) {
                            ji2Var.finishFragment();
                            break;
                        } else {
                            eVar.removeSelfFromStack();
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ji2Var.N);
                            fb2 fb2Var = new fb2(bundle);
                            fb2Var.r0(ji2Var.r);
                            gr5Var4 = ((e) ji2Var).parentLayout;
                            gr5Var5 = ((e) ji2Var).parentLayout;
                            ((ActionBarLayout) gr5Var4).b(gr5Var5.getFragmentStack().size() - 1, fb2Var);
                            ji2Var.finishFragment();
                            fb2Var.c.j(76, 0L, null);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((sj1) obj).h0(deVar);
                break;
            case 5:
                ((on1) obj).run();
                break;
            case 7:
                gw1 gw1Var = ((wr1) obj).b;
                gw1Var.finishFragment();
                gw1Var.getNotificationCenter().k(sv7.N1, gw1Var.e4);
                break;
            case 11:
                gw1 gw1Var2 = ((ku1) obj).a.R;
                i2 = ((e) gw1Var2).currentAccount;
                hh2.e(i2).a(gw1Var2.l6, true, true);
                break;
            case 12:
                ((xz1) obj).a.V0.p();
                break;
            case 14:
                ((kz1) obj).run();
                mj7.e1().edit().putBoolean("trimvoicehint", false).apply();
                break;
            case 18:
                ((c82) obj).a.Q.p();
                break;
            case 21:
                ((lb2) obj).b.f0();
                break;
            case 22:
                pc2 pc2Var = (pc2) obj;
                boolean z = pc2Var.s;
                if (!z || pc2Var.h.linked_chat_id != 0) {
                    de[] deVarArr = {new de(3, null, pc2Var.getParentActivity())};
                    TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
                    if (z) {
                        tL_channels_setDiscussionGroup.broadcast = mj7.i1(pc2Var.f);
                        tL_channels_setDiscussionGroup.group = new TLRPC.TL_inputChannelEmpty();
                    } else {
                        tL_channels_setDiscussionGroup.broadcast = new TLRPC.TL_inputChannelEmpty();
                        tL_channels_setDiscussionGroup.group = mj7.i1(pc2Var.f);
                    }
                    bm.g3(new dc2(pc2Var, deVarArr, pc2Var.getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new km(pc2Var, deVarArr, (byte) 21)), b2), 500L);
                    break;
                }
                break;
            default:
                ((ff) obj).a(1);
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        hh2 hh2Var = (hh2) this.b;
        Pair pair = (Pair) obj;
        if (pair != null) {
            hh2Var.a.put((Long) pair.first, (Bitmap) pair.second);
        }
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        int i;
        int i2;
        uu6 uu6Var;
        w62 w62Var = (w62) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w62Var.e;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (w62Var.a == null || b32Var.W0 || chatAttachAlertPhotoLayout.e0 == null) {
            return;
        }
        ChatAttachAlertPhotoLayout.W1 = false;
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
                int i4 = ChatAttachAlertPhotoLayout.a2;
                ChatAttachAlertPhotoLayout.a2 = i4 - 1;
                uu6Var = new uu6(i4, w62Var.a.getAbsolutePath(), 0, true, i3, i2);
                uu6Var.E = (int) (j / 1000.0f);
                uu6Var.c = str;
                if (b32Var.Z1 != 0) {
                    lu6 lu6Var = new lu6();
                    uu6Var.A = lu6Var;
                    lu6Var.l = true;
                    lu6Var.u = false;
                    lu6Var.v = 1.0f;
                }
                chatAttachAlertPhotoLayout.J0(uu6Var, false, false);
            }
        } catch (Exception unused2) {
            i = 0;
        }
        int i32 = i;
        int i42 = ChatAttachAlertPhotoLayout.a2;
        ChatAttachAlertPhotoLayout.a2 = i42 - 1;
        uu6Var = new uu6(i42, w62Var.a.getAbsolutePath(), 0, true, i32, i2);
        uu6Var.E = (int) (j / 1000.0f);
        uu6Var.c = str;
        if (b32Var.Z1 != 0 && chatAttachAlertPhotoLayout.e0.isFrontface()) {
            lu6 lu6Var2 = new lu6();
            uu6Var.A = lu6Var2;
            lu6Var2.l = true;
            lu6Var2.u = false;
            lu6Var2.v = 1.0f;
        }
        chatAttachAlertPhotoLayout.J0(uu6Var, false, false);
    }

    @Override // ho4
    public final boolean run() {
        TLRPC.Message message;
        qj5 qj5Var;
        yd2 yd2Var = (yd2) this.b;
        bb7 bb7Var = yd2Var.T5;
        if (bb7Var == null || (message = bb7Var.k) == null) {
            return false;
        }
        if (bb7Var.D != 29 || ((qj5Var = yd2Var.a6) != null && qj5Var.i)) {
            return (message.noforwards && !bb7.e3(message)) || yd2Var.T5.U4() || yd2Var.T5.z2();
        }
        return true;
    }

    @Override // mmb
    public final boolean w(long j, int i, int i2, int i3, nmb nmbVar) {
        w92 w92Var = (w92) ((v92) this.b).T;
        ImageReceiver imageReceiver = w92Var.a;
        nmbVar.c = imageReceiver;
        nmbVar.l = imageReceiver;
        v92 v92Var = w92Var.H;
        nmbVar.m = v92Var;
        boolean z = v92Var.w;
        w92 w92Var2 = w92Var.L.e;
        nmbVar.a = w92Var2;
        nmbVar.k = w92Var2.getAlpha();
        nmbVar.h = 0.0f;
        nmbVar.i = bm.q.y;
        nmbVar.g = (View) w92Var.getParent();
        return true;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ ff1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mmb
    public final void i(boolean z) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
