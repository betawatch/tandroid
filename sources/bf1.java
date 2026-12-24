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
import org.telegram.ui.Components.p;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf1 implements jc3, vd, aqc, f66, me9, vm7, jr0, cx5, rh9, CameraController.VideoTakeCallback, ji8, r22, sjb, mob, fo4, ResultCallback, rx3, o7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bf1(pr1 pr1Var, boolean z) {
        this.a = (byte) 8;
        this.b = pr1Var;
    }

    @Override // cx5
    public final boolean a(pr4 pr4Var, int i, Bundle bundle) {
        wz1 wz1Var = (wz1) this.b;
        ChatActivityEnterView chatActivityEnterView = wz1Var.g2;
        if (chatActivityEnterView.R7) {
            return true;
        }
        int i2 = i21.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((ex5) pr4Var.b).h();
            } catch (Exception unused) {
                return false;
            }
        }
        ex5 ex5Var = (ex5) pr4Var.b;
        if (!ex5Var.getDescription().hasMimeType("image/gif") && !pia.w0(ex5Var.f(), null)) {
            wz1Var.K(ex5Var.f(), ex5Var.getDescription().getMimeType(0));
            return true;
        }
        if (chatActivityEnterView.c()) {
            dk.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new n11((Object) wz1Var, (Object) pr4Var, (byte) 23), chatActivityEnterView.K4);
            return true;
        }
        wz1Var.M(pr4Var, true, 0, 0);
        return true;
    }

    @Override // jc3
    public final void b(kc3 kc3Var) {
        nf1 nf1Var = (nf1) this.b;
        mf1 mf1Var = (mf1) kc3Var;
        mf1Var.clear();
        nf1Var.b.add(mf1Var);
    }

    @Override // me9
    public final void c(ArrayList arrayList) {
        qq1 qq1Var = (qq1) this.b;
        zv1 zv1Var = qq1Var.p;
        if (zv1Var.getParentActivity() == null || zv1Var.getParentActivity() == null) {
            return;
        }
        pq1 pq1Var = new pq1(qq1Var, zv1Var, zv1Var.getParentActivity(), zv1Var.Ia, arrayList);
        boolean V7 = zv1Var.V7();
        pq1Var.g0 = V7;
        pq1Var.h = V7;
        pq1Var.n0 = false;
        zv1Var.L5(false);
        zv1Var.showDialog(pq1Var);
    }

    @Override // rx3
    public final void d() {
        ChatsWidgetConfigActivity chatsWidgetConfigActivity = (ChatsWidgetConfigActivity) this.b;
        int i = ChatsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", chatsWidgetConfigActivity.F);
        chatsWidgetConfigActivity.setResult(-1, intent);
        chatsWidgetConfigActivity.finish();
    }

    @Override // rh9
    public final boolean e(int i, View view) {
        Object O;
        b52 b52Var = (b52) this.b;
        gi9 adapter = b52Var.K.getAdapter();
        t42 t42Var = b52Var.M;
        if (adapter == t42Var) {
            O = t42Var.E(i);
        } else {
            a52 a52Var = b52Var.P;
            O = a52Var.O(a52Var.S(i), a52Var.Q(i));
        }
        return b52Var.h0(view, O);
    }

    public final cf1 f(b57 b57Var) {
        df1 df1Var = (df1) this.b;
        URL url = (URL) b57Var.b;
        String c = g7f.c("CctTransportBackend");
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
        String str = (String) b57Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    pr4 pr4Var = df1Var.a;
                    h90 h90Var = (h90) b57Var.c;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    v36 v36Var = (v36) pr4Var.b;
                    b46 b46Var = new b46(bufferedWriter, v36Var.a, v36Var.b, v36Var.c, v36Var.d);
                    b46Var.h(h90Var);
                    b46Var.j();
                    b46Var.b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer valueOf = Integer.valueOf(responseCode);
                    String c2 = g7f.c("CctTransportBackend");
                    if (Log.isLoggable(c2, 4)) {
                        Log.i(c2, String.format("Status Code: %d", valueOf));
                    }
                    g7f.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                    g7f.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new cf1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new cf1(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            cf1 cf1Var = new cf1(responseCode, null, nb0.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return cf1Var;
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
            g7f.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new cf1(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            g7f.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new cf1(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            g7f.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new cf1(400, null, 0L);
        } catch (n64 e4) {
            e = e4;
            g7f.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new cf1(400, null, 0L);
        }
    }

    public final void g(String str) {
        zv1 zv1Var = ((iu1) this.b).R;
        if (str.startsWith("@")) {
            zv1Var.getMessagesController().K3(str.substring(1), zv1Var, 0, null);
            return;
        }
        if (str.startsWith("#") || str.startsWith("$")) {
            om3 om3Var = new om3(null);
            om3Var.p2 = str;
            zv1Var.presentFragment(om3Var);
        } else {
            if (!str.startsWith("/")) {
                zv1Var.Na(0, str, null, null, false);
                return;
            }
            zv1Var.b0.L1(null, str, false, false);
            if (zv1Var.b0.getFieldText() == null) {
                zv1Var.B7(false);
            }
        }
    }

    @Override // mob
    public final void g0(long j, int i, fg8 fg8Var) {
        fg8Var.run();
    }

    @Override // r22
    public final float get() {
        return ((m22) this.b).getBottom();
    }

    @Override // aqc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        mk1 mk1Var = (mk1) this.b;
        ykc ykcVar = (ykc) obj;
        ok1 ok1Var = mk1Var.f;
        Object obj3 = ykcVar.H;
        if (obj3 instanceof TL_stars.StarsTransaction) {
            fbb.m1(mk1Var.getContext(), true, ok1Var.f, mk1Var.c, (TL_stars.StarsTransaction) ykcVar.H, mk1Var.b);
        } else if (obj3 instanceof TL_stats.BroadcastRevenueTransaction) {
            sk1.N(mk1Var.getContext(), mk1Var.c, (TL_stats.BroadcastRevenueTransaction) ykcVar.H, ok1Var.f, mk1Var.b);
        }
    }

    @Override // o7
    public final void k(int i) {
        ro2 ro2Var = ((p) this.b).a;
        if (i == 1 || i == 2) {
            ro2Var.a(i == 2);
        } else if (i == 3) {
            ro2Var.b();
        }
    }

    @Override // f66
    public final void l(Exception exc) {
        ((lr0) this.b).setClickable(false);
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
        xv6 xv6Var;
        q62 q62Var = (q62) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = q62Var.e;
        u22 u22Var = chatAttachAlertPhotoLayout.d;
        if (q62Var.a == null || u22Var.W0 || chatAttachAlertPhotoLayout.e0 == null) {
            return;
        }
        ChatAttachAlertPhotoLayout.Q1 = false;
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
                int i4 = ChatAttachAlertPhotoLayout.U1;
                ChatAttachAlertPhotoLayout.U1 = i4 - 1;
                xv6Var = new xv6(i4, q62Var.a.getAbsolutePath(), 0, true, i3, i2);
                xv6Var.E = (int) (j / 1000.0f);
                xv6Var.c = str;
                if (u22Var.Z1 != 0) {
                    ov6 ov6Var = new ov6();
                    xv6Var.A = ov6Var;
                    ov6Var.l = true;
                    ov6Var.u = false;
                    ov6Var.v = 1.0f;
                }
                chatAttachAlertPhotoLayout.I0(xv6Var, false, false);
            }
        } catch (Exception unused2) {
            i = 0;
        }
        int i32 = i;
        int i42 = ChatAttachAlertPhotoLayout.U1;
        ChatAttachAlertPhotoLayout.U1 = i42 - 1;
        xv6Var = new xv6(i42, q62Var.a.getAbsolutePath(), 0, true, i32, i2);
        xv6Var.E = (int) (j / 1000.0f);
        xv6Var.c = str;
        if (u22Var.Z1 != 0 && chatAttachAlertPhotoLayout.e0.isFrontface()) {
            ov6 ov6Var2 = new ov6();
            xv6Var.A = ov6Var2;
            ov6Var2.l = true;
            ov6Var2.u = false;
            ov6Var2.v = 1.0f;
        }
        chatAttachAlertPhotoLayout.I0(xv6Var, false, false);
    }

    @Override // vm7
    public final void p(boolean z) {
        tr5 tr5Var;
        tr5 tr5Var2;
        tr5 tr5Var3;
        tr5 tr5Var4;
        tr5 tr5Var5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                zv1 zv1Var = ((pr1) obj).b.b;
                zv1Var.Ga(zv1Var.t4, true);
                break;
            case 9:
                zv1 zv1Var2 = ((xt1) obj).i1;
                if (z) {
                    zv1Var2.h6();
                    UndoView undoView = zv1Var2.O3;
                    if (undoView != null) {
                        undoView.j(76, 0L, null);
                        break;
                    }
                }
                break;
            default:
                ji2 ji2Var = ((bi2) obj).i1;
                if (z) {
                    tr5Var = ((e) ji2Var).parentLayout;
                    if (tr5Var != null) {
                        tr5Var2 = ((e) ji2Var).parentLayout;
                        List fragmentStack = tr5Var2.getFragmentStack();
                        tr5Var3 = ((e) ji2Var).parentLayout;
                        e eVar = (e) fragmentStack.get(tr5Var3.getFragmentStack().size() - 2);
                        if (!(eVar instanceof eb2)) {
                            ji2Var.finishFragment();
                            break;
                        } else {
                            eVar.removeSelfFromStack();
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ji2Var.N);
                            eb2 eb2Var = new eb2(bundle);
                            eb2Var.r0(ji2Var.r);
                            tr5Var4 = ((e) ji2Var).parentLayout;
                            tr5Var5 = ((e) ji2Var).parentLayout;
                            ((ActionBarLayout) tr5Var4).b(tr5Var5.getFragmentStack().size() - 1, eb2Var);
                            ji2Var.finishFragment();
                            eb2Var.c.j(76, 0L, null);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // fo4
    public final boolean run() {
        TLRPC.Message message;
        dk5 dk5Var;
        yd2 yd2Var = (yd2) this.b;
        fc7 fc7Var = yd2Var.T5;
        if (fc7Var == null || (message = fc7Var.k) == null) {
            return false;
        }
        if (fc7Var.D != 29 || ((dk5Var = yd2Var.a6) != null && dk5Var.i)) {
            return (message.noforwards && !fc7.m3(message)) || yd2Var.T5.c5() || yd2Var.T5.D2();
        }
        return true;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((pj1) obj).g0(deVar);
                break;
            case 5:
                ((an1) obj).run();
                break;
            case 7:
                zv1 zv1Var = ((qr1) obj).b;
                zv1Var.finishFragment();
                zv1Var.getNotificationCenter().k(xw7.N1, zv1Var.f4);
                break;
            case 11:
                zv1 zv1Var2 = ((du1) obj).a.R;
                i2 = ((e) zv1Var2).currentAccount;
                hh2.e(i2).a(zv1Var2.m6, true, true);
                break;
            case 12:
                ((qz1) obj).a.V0.p();
                break;
            case 14:
                ((dz1) obj).run();
                pk7.e1().edit().putBoolean("trimvoicehint", false).apply();
                break;
            case 18:
                ((x72) obj).a.Q.p();
                break;
            case 22:
                ((kb2) obj).b.f0();
                break;
            case 23:
                oc2 oc2Var = (oc2) obj;
                boolean z = oc2Var.s;
                if (!z || oc2Var.h.linked_chat_id != 0) {
                    de[] deVarArr = {new de(3, null, oc2Var.getParentActivity())};
                    TLMethod_channels_setDiscussionGroup tLMethod_channels_setDiscussionGroup = new TLMethod_channels_setDiscussionGroup();
                    if (z) {
                        tLMethod_channels_setDiscussionGroup.broadcast = pk7.i1(oc2Var.f);
                        tLMethod_channels_setDiscussionGroup.group = new TLRPC.TL_inputChannelEmpty();
                    } else {
                        tLMethod_channels_setDiscussionGroup.broadcast = new TLRPC.TL_inputChannelEmpty();
                        tLMethod_channels_setDiscussionGroup.group = pk7.i1(oc2Var.f);
                    }
                    bm.h3(new cc2(oc2Var, deVarArr, oc2Var.getConnectionsManager().sendRequest(tLMethod_channels_setDiscussionGroup, new km(oc2Var, deVarArr, (byte) 21)), b2), 500L);
                    break;
                }
                break;
            default:
                ((ff) obj).a(1);
                break;
        }
    }

    @Override // mob
    public final boolean v(long j, int i, int i2, int i3, nob nobVar) {
        v92 v92Var = (v92) ((u92) this.b).T;
        ImageReceiver imageReceiver = v92Var.a;
        nobVar.c = imageReceiver;
        nobVar.l = imageReceiver;
        u92 u92Var = v92Var.H;
        nobVar.m = u92Var;
        boolean z = u92Var.w;
        v92 v92Var2 = v92Var.L.e;
        nobVar.a = v92Var2;
        nobVar.k = v92Var2.getAlpha();
        nobVar.h = 0.0f;
        nobVar.i = bm.q.y;
        nobVar.g = (View) v92Var.getParent();
        return true;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ bf1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // r22
    public final long get() {
        return ((p92) this.b).g;
    }

    @Override // mob
    public final void h(boolean z) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
