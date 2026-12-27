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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class te1 implements ve, ff1, te3, cge, wb6, bk9, ds7, ws0, k26, fn9, CameraController.VideoTakeCallback, sn8, p42, gqb, cvb, ResultCallback, e14 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ te1(gt1 gt1Var, boolean z) {
        this.a = (byte) 10;
        this.b = gt1Var;
    }

    @Override // te3
    public final void a(ue3 ue3Var) {
        ah1 ah1Var = (ah1) this.b;
        zg1 zg1Var = (zg1) ue3Var;
        zg1Var.clear();
        ah1Var.b.add(zg1Var);
    }

    @Override // k26
    public final boolean b(gk3 gk3Var, int i, Bundle bundle) {
        r12 r12Var = (r12) this.b;
        ChatActivityEnterView chatActivityEnterView = r12Var.j2;
        if (chatActivityEnterView.o9) {
            return true;
        }
        int i2 = w31.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((m26) gk3Var.b).d();
            } catch (Exception unused) {
                return false;
            }
        }
        m26 m26Var = (m26) gk3Var.b;
        if (!m26Var.getDescription().hasMimeType("image/gif") && !xoa.w0(m26Var.c(), null)) {
            r12Var.K(m26Var.c(), m26Var.getDescription().getMimeType(0));
            return true;
        }
        if (chatActivityEnterView.d()) {
            dl.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new z21((Object) r12Var, (Object) gk3Var, (byte) 23), chatActivityEnterView.N4);
            return true;
        }
        r12Var.M(gk3Var, true, 0, 0);
        return true;
    }

    @Override // cvb
    public final void b0(long j, int i, pl8 pl8Var) {
        pl8Var.run();
    }

    @Override // bk9
    public final void c(ArrayList arrayList) {
        hs1 hs1Var = (hs1) this.b;
        qx1 qx1Var = hs1Var.p;
        if (qx1Var.getParentActivity() == null || qx1Var.getParentActivity() == null) {
            return;
        }
        gs1 gs1Var = new gs1(hs1Var, qx1Var, qx1Var.getParentActivity(), qx1Var.Na, arrayList);
        boolean g8 = qx1Var.g8();
        gs1Var.j0 = g8;
        gs1Var.h = g8;
        gs1Var.q0 = false;
        qx1Var.T5(false);
        qx1Var.showDialog(gs1Var);
    }

    public final pg1 d(fa7 fa7Var) {
        qg1 qg1Var = (qg1) this.b;
        URL url = (URL) fa7Var.b;
        String c = xyg.c("CctTransportBackend");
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
        String str = (String) fa7Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    al3 al3Var = qg1Var.a;
                    qa0 qa0Var = (qa0) fa7Var.c;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    m96 m96Var = (m96) al3Var.b;
                    s96 s96Var = new s96(bufferedWriter, m96Var.a, m96Var.b, m96Var.c, m96Var.d);
                    s96Var.h(qa0Var);
                    s96Var.j();
                    s96Var.b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer valueOf = Integer.valueOf(responseCode);
                    String c2 = xyg.c("CctTransportBackend");
                    if (Log.isLoggable(c2, 4)) {
                        Log.i(c2, String.format("Status Code: %d", valueOf));
                    }
                    xyg.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                    xyg.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new pg1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new pg1(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            pg1 pg1Var = new pg1(responseCode, null, wc0.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return pg1Var;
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
            xyg.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new pg1(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            xyg.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new pg1(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            xyg.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new pg1(400, null, 0L);
        } catch (la4 e4) {
            e = e4;
            xyg.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new pg1(400, null, 0L);
        }
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        Object O;
        y62 y62Var = (y62) this.b;
        un9 adapter = y62Var.N.getAdapter();
        q62 q62Var = y62Var.P;
        if (adapter == q62Var) {
            O = q62Var.E(i);
        } else {
            x62 x62Var = y62Var.S;
            O = x62Var.O(x62Var.S(i), x62Var.Q(i));
        }
        return y62Var.i0(view, O);
    }

    @Override // e14
    public final void f() {
        ChatsWidgetConfigActivity chatsWidgetConfigActivity = (ChatsWidgetConfigActivity) this.b;
        int i = ChatsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", chatsWidgetConfigActivity.I);
        chatsWidgetConfigActivity.setResult(-1, intent);
        chatsWidgetConfigActivity.finish();
    }

    @Override // p42
    public final float get() {
        return ((k42) this.b).getBottom();
    }

    public final void h(String str) {
        qx1 qx1Var = ((yv1) this.b).U;
        if (str.startsWith("@")) {
            qx1Var.getMessagesController().O3(str.substring(1), qx1Var, 0, null);
            return;
        }
        if (str.startsWith("#") || str.startsWith("$")) {
            yp3 yp3Var = new yp3(null);
            yp3Var.s2 = str;
            qx1Var.presentFragment(yp3Var);
        } else {
            if (!str.startsWith("/")) {
                qx1Var.Za(0, str, null, null, false);
                return;
            }
            qx1Var.e0.R1(null, str, false, false);
            if (qx1Var.e0.getFieldText() == null) {
                qx1Var.M7(false);
            }
        }
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        cm1 cm1Var = (cm1) this.b;
        zae zaeVar = (zae) obj;
        em1 em1Var = cm1Var.f;
        Object obj3 = zaeVar.H;
        if (obj3 instanceof TL_stars.StarsTransaction) {
            xhb.t1(cm1Var.getContext(), true, em1Var.f, cm1Var.c, (TL_stars.StarsTransaction) zaeVar.H, cm1Var.b);
        } else if (obj3 instanceof TL_stats.BroadcastRevenueTransaction) {
            im1.N(cm1Var.getContext(), cm1Var.c, (TL_stats.BroadcastRevenueTransaction) zaeVar.H, em1Var.f, cm1Var.b);
        }
    }

    @Override // cvb
    public final boolean m(long j, int i, int i2, int i3, dvb dvbVar) {
        rb2 rb2Var = (rb2) ((qb2) this.b).T;
        ImageReceiver imageReceiver = rb2Var.a;
        dvbVar.c = imageReceiver;
        dvbVar.l = imageReceiver;
        qb2 qb2Var = rb2Var.K;
        dvbVar.m = qb2Var;
        boolean z = qb2Var.w;
        rb2 rb2Var2 = rb2Var.O.e;
        dvbVar.a = rb2Var2;
        dvbVar.k = rb2Var2.getAlpha();
        dvbVar.h = 0.0f;
        dvbVar.i = an.q.y;
        dvbVar.g = (View) rb2Var.getParent();
        return true;
    }

    @Override // wb6
    public final void n(Exception exc) {
        ((ys0) this.b).setClickable(false);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                nub nubVar = ((dub) ((we1) obj)).V1;
                cub cubVar = nubVar.b1;
                if (cubVar != null) {
                    cubVar.s(null, null, true);
                }
                rtb rtbVar = nubVar.z1;
                if (rtbVar != null) {
                    rtbVar.h0();
                }
                dub dubVar = nubVar.g1;
                if (dubVar != null) {
                    dubVar.setHasRoundVideo(false);
                }
                vqb vqbVar = nubVar.O1;
                if (vqbVar != null) {
                    File file = vqbVar.o0;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                        vqbVar = nubVar.O1;
                        vqbVar.o0 = null;
                    }
                    if (vqbVar.p0 != null) {
                        try {
                            new File(nubVar.O1.p0).delete();
                        } catch (Exception unused2) {
                        }
                        nubVar.O1.p0 = null;
                        break;
                    }
                }
                break;
            case 4:
                ((el1) obj).o0(dfVar);
                break;
            case 7:
                ((qo1) obj).run();
                break;
            case 9:
                qx1 qx1Var = ((ht1) obj).b;
                qx1Var.finishFragment();
                qx1Var.getNotificationCenter().k(q28.N1, qx1Var.i4);
                break;
            case 13:
                qx1 qx1Var2 = ((sv1) obj).a.U;
                i2 = ((e) qx1Var2).currentAccount;
                ej2.e(i2).a(qx1Var2.q6, true, true);
                break;
            case 14:
                ((m12) obj).a.Y0.p();
                break;
            case 16:
                ((u02) obj).run();
                wp7.g1().edit().putBoolean("trimvoicehint", false).apply();
                break;
            case 20:
                ((u92) obj).a.T.p();
                break;
            case 24:
                ((hd2) obj).b.n0();
                break;
            case 25:
                ke2 ke2Var = (ke2) obj;
                boolean z = ke2Var.s;
                if (!z || ke2Var.h.linked_chat_id != 0) {
                    df[] dfVarArr = {new df(3, null, ke2Var.getParentActivity())};
                    byc bycVar = new byc();
                    if (z) {
                        bycVar.broadcast = wp7.k1(ke2Var.f);
                        bycVar.group = new TLRPC.TL_inputChannelEmpty();
                    } else {
                        bycVar.broadcast = new TLRPC.TL_inputChannelEmpty();
                        bycVar.group = wp7.k1(ke2Var.f);
                    }
                    an.i3(new yd2(ke2Var, dfVarArr, ke2Var.getConnectionsManager().sendRequest(bycVar, new jn(ke2Var, dfVarArr, (byte) 21)), b2), 500L);
                    break;
                }
                break;
            default:
                ((gg) obj).a(1);
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        ej2 ej2Var = (ej2) this.b;
        Pair pair = (Pair) obj;
        if (pair != null) {
            ej2Var.a.put((Long) pair.first, (Bitmap) pair.second);
        }
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        int i;
        int i2;
        f17 f17Var;
        n82 n82Var = (n82) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = n82Var.e;
        s42 s42Var = chatAttachAlertPhotoLayout.d;
        if (n82Var.a == null || s42Var.Z0 || chatAttachAlertPhotoLayout.h0 == null) {
            return;
        }
        ChatAttachAlertPhotoLayout.T1 = false;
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
                int i4 = ChatAttachAlertPhotoLayout.X1;
                ChatAttachAlertPhotoLayout.X1 = i4 - 1;
                f17Var = new f17(i4, n82Var.a.getAbsolutePath(), 0, true, i3, i2);
                f17Var.E = (int) (j / 1000.0f);
                f17Var.c = str;
                if (s42Var.c2 != 0) {
                    x07 x07Var = new x07();
                    f17Var.A = x07Var;
                    x07Var.l = true;
                    x07Var.u = false;
                    x07Var.v = 1.0f;
                }
                chatAttachAlertPhotoLayout.I0(f17Var, false, false);
            }
        } catch (Exception unused2) {
            i = 0;
        }
        int i32 = i;
        int i42 = ChatAttachAlertPhotoLayout.X1;
        ChatAttachAlertPhotoLayout.X1 = i42 - 1;
        f17Var = new f17(i42, n82Var.a.getAbsolutePath(), 0, true, i32, i2);
        f17Var.E = (int) (j / 1000.0f);
        f17Var.c = str;
        if (s42Var.c2 != 0 && chatAttachAlertPhotoLayout.h0.isFrontface()) {
            x07 x07Var2 = new x07();
            f17Var.A = x07Var2;
            x07Var2.l = true;
            x07Var2.u = false;
            x07Var2.v = 1.0f;
        }
        chatAttachAlertPhotoLayout.I0(f17Var, false, false);
    }

    @Override // ds7
    public final void p(boolean z) {
        ww5 ww5Var;
        ww5 ww5Var2;
        ww5 ww5Var3;
        ww5 ww5Var4;
        ww5 ww5Var5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                qx1 qx1Var = ((gt1) obj).b.b;
                qx1Var.Sa(qx1Var.w4, true);
                break;
            case 11:
                qx1 qx1Var2 = ((mv1) obj).l1;
                if (z) {
                    qx1Var2.o6();
                    UndoView undoView = qx1Var2.R3;
                    if (undoView != null) {
                        undoView.j(76, 0L, null);
                        break;
                    }
                }
                break;
            default:
                gk2 gk2Var = ((yj2) obj).l1;
                if (z) {
                    ww5Var = ((e) gk2Var).parentLayout;
                    if (ww5Var != null) {
                        ww5Var2 = ((e) gk2Var).parentLayout;
                        List fragmentStack = ww5Var2.getFragmentStack();
                        ww5Var3 = ((e) gk2Var).parentLayout;
                        e eVar = (e) fragmentStack.get(ww5Var3.getFragmentStack().size() - 2);
                        if (!(eVar instanceof bd2)) {
                            gk2Var.finishFragment();
                            break;
                        } else {
                            eVar.removeSelfFromStack();
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", gk2Var.Q);
                            bd2 bd2Var = new bd2(bundle);
                            bd2Var.y0(gk2Var.r);
                            ww5Var4 = ((e) gk2Var).parentLayout;
                            ww5Var5 = ((e) gk2Var).parentLayout;
                            ((ActionBarLayout) ww5Var4).b(ww5Var5.getFragmentStack().size() - 1, bd2Var);
                            gk2Var.finishFragment();
                            bd2Var.c.j(76, 0L, null);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ te1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // p42
    public final long get() {
        return ((lb2) this.b).g;
    }

    @Override // cvb
    public final void g(boolean z) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
