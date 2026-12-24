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
import org.telegram.tlgen.TLMethod_channels_setDiscussionGroup;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ChatsWidgetConfigActivity;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class af1 implements we, mf1, cf3, iyc, gc6, gl9, vs7, bt0, u26, ko9, CameraController.VideoTakeCallback, wo8, x42, mrb, hwb, ResultCallback, k14 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ af1(nt1 nt1Var, boolean z) {
        this.a = (byte) 10;
        this.b = nt1Var;
    }

    @Override // cf3
    public final void a(df3 df3Var) {
        hh1 hh1Var = (hh1) this.b;
        gh1 gh1Var = (gh1) df3Var;
        gh1Var.clear();
        hh1Var.b.add(gh1Var);
    }

    @Override // hwb
    public final void a0(long j, int i, tm8 tm8Var) {
        tm8Var.run();
    }

    @Override // u26
    public final boolean b(oo4 oo4Var, int i, Bundle bundle) {
        z12 z12Var = (z12) this.b;
        ChatActivityEnterView chatActivityEnterView = z12Var.j2;
        if (chatActivityEnterView.o9) {
            return true;
        }
        int i2 = d41.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((w26) oo4Var.b).c();
            } catch (Exception unused) {
                return false;
            }
        }
        w26 w26Var = (w26) oo4Var.b;
        if (!w26Var.getDescription().hasMimeType("image/gif") && !eqa.w0(w26Var.b(), null)) {
            z12Var.K(w26Var.b(), w26Var.getDescription().getMimeType(0));
            return true;
        }
        if (chatActivityEnterView.d()) {
            el.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new g31((Object) z12Var, (Object) oo4Var, (byte) 23), chatActivityEnterView.N4);
            return true;
        }
        z12Var.M(oo4Var, true, 0, 0);
        return true;
    }

    @Override // gl9
    public final void c(ArrayList arrayList) {
        os1 os1Var = (os1) this.b;
        yx1 yx1Var = os1Var.p;
        if (yx1Var.getParentActivity() == null || yx1Var.getParentActivity() == null) {
            return;
        }
        ns1 ns1Var = new ns1(os1Var, yx1Var, yx1Var.getParentActivity(), yx1Var.Ma, arrayList);
        boolean c8 = yx1Var.c8();
        ns1Var.j0 = c8;
        ns1Var.h = c8;
        ns1Var.q0 = false;
        yx1Var.S5(false);
        yx1Var.showDialog(ns1Var);
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        Object O;
        g72 g72Var = (g72) this.b;
        zo9 adapter = g72Var.N.getAdapter();
        y62 y62Var = g72Var.P;
        if (adapter == y62Var) {
            O = y62Var.E(i);
        } else {
            f72 f72Var = g72Var.S;
            O = f72Var.O(f72Var.S(i), f72Var.Q(i));
        }
        return g72Var.h0(view, O);
    }

    @Override // k14
    public final void e() {
        ChatsWidgetConfigActivity chatsWidgetConfigActivity = (ChatsWidgetConfigActivity) this.b;
        int i = ChatsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", chatsWidgetConfigActivity.I);
        chatsWidgetConfigActivity.setResult(-1, intent);
        chatsWidgetConfigActivity.finish();
    }

    public final wg1 f(bb7 bb7Var) {
        xg1 xg1Var = (xg1) this.b;
        URL url = (URL) bb7Var.b;
        String c = dhf.c("CctTransportBackend");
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
        String str = (String) bb7Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    ei3 ei3Var = xg1Var.a;
                    sa0 sa0Var = (sa0) bb7Var.c;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    w96 w96Var = (w96) ei3Var.a;
                    ca6 ca6Var = new ca6(bufferedWriter, w96Var.a, w96Var.b, w96Var.c, w96Var.d);
                    ca6Var.h(sa0Var);
                    ca6Var.j();
                    ca6Var.b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer valueOf = Integer.valueOf(responseCode);
                    String c2 = dhf.c("CctTransportBackend");
                    if (Log.isLoggable(c2, 4)) {
                        Log.i(c2, String.format("Status Code: %d", valueOf));
                    }
                    dhf.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                    dhf.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new wg1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new wg1(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            wg1 wg1Var = new wg1(responseCode, null, yc0.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return wg1Var;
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
            dhf.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new wg1(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            dhf.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new wg1(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            dhf.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new wg1(400, null, 0L);
        } catch (sa4 e4) {
            e = e4;
            dhf.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new wg1(400, null, 0L);
        }
    }

    public final void g(String str) {
        yx1 yx1Var = ((gw1) this.b).U;
        if (str.startsWith("@")) {
            yx1Var.getMessagesController().M3(str.substring(1), yx1Var, 0, null);
            return;
        }
        if (str.startsWith("#") || str.startsWith("$")) {
            gq3 gq3Var = new gq3(null);
            gq3Var.s2 = str;
            yx1Var.presentFragment(gq3Var);
        } else {
            if (!str.startsWith("/")) {
                yx1Var.Va(0, str, null, null, false);
                return;
            }
            yx1Var.e0.R1(null, str, false, false);
            if (yx1Var.e0.getFieldText() == null) {
                yx1Var.J7(false);
            }
        }
    }

    @Override // x42
    public final float get() {
        return ((s42) this.b).getBottom();
    }

    @Override // gc6
    public final void j(Exception exc) {
        ((dt0) this.b).setClickable(false);
    }

    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        jm1 jm1Var = (jm1) this.b;
        htc htcVar = (htc) obj;
        lm1 lm1Var = jm1Var.f;
        Object obj3 = htcVar.H;
        if (obj3 instanceof TL_stars.StarsTransaction) {
            djb.t1(jm1Var.getContext(), true, lm1Var.f, jm1Var.c, (TL_stars.StarsTransaction) htcVar.H, jm1Var.b);
        } else if (obj3 instanceof TL_stats.BroadcastRevenueTransaction) {
            pm1.N(jm1Var.getContext(), jm1Var.c, (TL_stats.BroadcastRevenueTransaction) htcVar.H, lm1Var.f, jm1Var.b);
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        oj2 oj2Var = (oj2) this.b;
        Pair pair = (Pair) obj;
        if (pair != null) {
            oj2Var.a.put((Long) pair.first, (Bitmap) pair.second);
        }
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        int i;
        int i2;
        a27 a27Var;
        v82 v82Var = (v82) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v82Var.e;
        a52 a52Var = chatAttachAlertPhotoLayout.d;
        if (v82Var.a == null || a52Var.Z0 || chatAttachAlertPhotoLayout.h0 == null) {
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
                a27Var = new a27(i4, v82Var.a.getAbsolutePath(), 0, true, i3, i2);
                a27Var.E = (int) (j / 1000.0f);
                a27Var.c = str;
                if (a52Var.c2 != 0) {
                    s17 s17Var = new s17();
                    a27Var.A = s17Var;
                    s17Var.l = true;
                    s17Var.u = false;
                    s17Var.v = 1.0f;
                }
                chatAttachAlertPhotoLayout.I0(a27Var, false, false);
            }
        } catch (Exception unused2) {
            i = 0;
        }
        int i32 = i;
        int i42 = ChatAttachAlertPhotoLayout.X1;
        ChatAttachAlertPhotoLayout.X1 = i42 - 1;
        a27Var = new a27(i42, v82Var.a.getAbsolutePath(), 0, true, i32, i2);
        a27Var.E = (int) (j / 1000.0f);
        a27Var.c = str;
        if (a52Var.c2 != 0 && chatAttachAlertPhotoLayout.h0.isFrontface()) {
            s17 s17Var2 = new s17();
            a27Var.A = s17Var2;
            s17Var2.l = true;
            s17Var2.u = false;
            s17Var2.v = 1.0f;
        }
        chatAttachAlertPhotoLayout.I0(a27Var, false, false);
    }

    @Override // vs7
    public final void p(boolean z) {
        hx5 hx5Var;
        hx5 hx5Var2;
        hx5 hx5Var3;
        hx5 hx5Var4;
        hx5 hx5Var5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                yx1 yx1Var = ((nt1) obj).b.b;
                yx1Var.Oa(yx1Var.w4, true);
                break;
            case 11:
                yx1 yx1Var2 = ((uv1) obj).l1;
                if (z) {
                    yx1Var2.o6();
                    UndoView undoView = yx1Var2.R3;
                    if (undoView != null) {
                        undoView.j(76, 0L, null);
                        break;
                    }
                }
                break;
            default:
                qk2 qk2Var = ((ik2) obj).l1;
                if (z) {
                    hx5Var = ((e) qk2Var).parentLayout;
                    if (hx5Var != null) {
                        hx5Var2 = ((e) qk2Var).parentLayout;
                        List fragmentStack = hx5Var2.getFragmentStack();
                        hx5Var3 = ((e) qk2Var).parentLayout;
                        e eVar = (e) fragmentStack.get(hx5Var3.getFragmentStack().size() - 2);
                        if (!(eVar instanceof jd2)) {
                            qk2Var.finishFragment();
                            break;
                        } else {
                            eVar.removeSelfFromStack();
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", qk2Var.Q);
                            jd2 jd2Var = new jd2(bundle);
                            jd2Var.y0(qk2Var.r);
                            hx5Var4 = ((e) qk2Var).parentLayout;
                            hx5Var5 = ((e) qk2Var).parentLayout;
                            ((ActionBarLayout) hx5Var4).b(hx5Var5.getFragmentStack().size() - 1, jd2Var);
                            qk2Var.finishFragment();
                            jd2Var.c.j(76, 0L, null);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // hwb
    public final boolean r(long j, int i, int i2, int i3, iwb iwbVar) {
        ac2 ac2Var = (ac2) ((zb2) this.b).T;
        ImageReceiver imageReceiver = ac2Var.a;
        iwbVar.c = imageReceiver;
        iwbVar.l = imageReceiver;
        zb2 zb2Var = ac2Var.K;
        iwbVar.m = zb2Var;
        boolean z = zb2Var.w;
        ac2 ac2Var2 = ac2Var.O.e;
        iwbVar.a = ac2Var2;
        iwbVar.k = ac2Var2.getAlpha();
        iwbVar.h = 0.0f;
        iwbVar.i = cn.q.y;
        iwbVar.g = (View) ac2Var.getParent();
        return true;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                svb svbVar = ((jvb) ((df1) obj)).V1;
                ivb ivbVar = svbVar.b1;
                if (ivbVar != null) {
                    ivbVar.s(null, null, true);
                }
                xub xubVar = svbVar.z1;
                if (xubVar != null) {
                    xubVar.h0();
                }
                jvb jvbVar = svbVar.g1;
                if (jvbVar != null) {
                    jvbVar.setHasRoundVideo(false);
                }
                bsb bsbVar = svbVar.O1;
                if (bsbVar != null) {
                    File file = bsbVar.o0;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                        bsbVar = svbVar.O1;
                        bsbVar.o0 = null;
                    }
                    if (bsbVar.p0 != null) {
                        try {
                            new File(svbVar.O1.p0).delete();
                        } catch (Exception unused2) {
                        }
                        svbVar.O1.p0 = null;
                        break;
                    }
                }
                break;
            case 4:
                ((ll1) obj).n0(efVar);
                break;
            case 7:
                ((xo1) obj).run();
                break;
            case 9:
                yx1 yx1Var = ((ot1) obj).b;
                yx1Var.finishFragment();
                yx1Var.getNotificationCenter().k(j38.N1, yx1Var.i4);
                break;
            case 13:
                yx1 yx1Var2 = ((aw1) obj).a.U;
                i2 = ((e) yx1Var2).currentAccount;
                oj2.e(i2).a(yx1Var2.p6, true, true);
                break;
            case 14:
                ((u12) obj).a.Y0.p();
                break;
            case 16:
                ((c12) obj).run();
                pq7.f1().edit().putBoolean("trimvoicehint", false).apply();
                break;
            case 20:
                ((ca2) obj).a.T.p();
                break;
            case 24:
                ((pd2) obj).b.m0();
                break;
            case 25:
                te2 te2Var = (te2) obj;
                boolean z = te2Var.s;
                if (!z || te2Var.h.linked_chat_id != 0) {
                    ef[] efVarArr = {new ef(3, null, te2Var.getParentActivity())};
                    TLMethod_channels_setDiscussionGroup tLMethod_channels_setDiscussionGroup = new TLMethod_channels_setDiscussionGroup();
                    if (z) {
                        tLMethod_channels_setDiscussionGroup.broadcast = pq7.j1(te2Var.f);
                        tLMethod_channels_setDiscussionGroup.group = new TLRPC.TL_inputChannelEmpty();
                    } else {
                        tLMethod_channels_setDiscussionGroup.broadcast = new TLRPC.TL_inputChannelEmpty();
                        tLMethod_channels_setDiscussionGroup.group = pq7.j1(te2Var.f);
                    }
                    cn.h3(new he2(te2Var, efVarArr, te2Var.getConnectionsManager().sendRequest(tLMethod_channels_setDiscussionGroup, new ln(te2Var, efVarArr, (byte) 21)), b2), 500L);
                    break;
                }
                break;
            default:
                ((hg) obj).a(1);
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ af1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // x42
    public final long get() {
        return ((ub2) this.b).g;
    }

    @Override // hwb
    public final void h(boolean z) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
