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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ChatsWidgetConfigActivity;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rc1 implements te, dd1, e93, vjf, o06, t49, yf7, nr0, qr5, q79, CameraController.VideoTakeCallback, oa8, c12, e5b, r9b, ResultCallback, dv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rc1(n41 n41Var, boolean z) {
        this.a = (byte) 10;
        this.b = n41Var;
    }

    @Override // r9b
    public final void F(long j, int i, p88 p88Var) {
        p88Var.run();
    }

    @Override // e93
    public final void a(f93 f93Var) {
        ye1 ye1Var = (ye1) this.b;
        xe1 xe1Var = (xe1) f93Var;
        xe1Var.clear();
        ye1Var.b.add(xe1Var);
    }

    @Override // qr5
    public final boolean b(ya3 ya3Var, int i, Bundle bundle) {
        hx1 hx1Var = (hx1) this.b;
        ChatActivityEnterView chatActivityEnterView = hx1Var.j2;
        if (chatActivityEnterView.o9) {
            return true;
        }
        int i2 = f21.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((sr5) ya3Var.b).b();
            } catch (Exception unused) {
                return false;
            }
        }
        sr5 sr5Var = (sr5) ya3Var.b;
        if (!sr5Var.getDescription().hasMimeType("image/gif") && !u6a.w0(sr5Var.a(), null)) {
            hx1Var.K(sr5Var.a(), sr5Var.getDescription().getMimeType(0));
            return true;
        }
        if (chatActivityEnterView.f()) {
            sk.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new j11((Object) hx1Var, (Object) ya3Var, (byte) 23), chatActivityEnterView.N4);
            return true;
        }
        hx1Var.P(ya3Var, true, 0, 0);
        return true;
    }

    public final ne1 c(yy6 yy6Var) {
        oe1 oe1Var = (oe1) this.b;
        URL url = (URL) yy6Var.b;
        String c = e3i.c("CctTransportBackend");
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
        String str = (String) yy6Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    kg4 kg4Var = oe1Var.a;
                    u90 u90Var = (u90) yy6Var.c;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    fy5 fy5Var = (fy5) kg4Var.a;
                    ly5 ly5Var = new ly5(bufferedWriter, fy5Var.a, fy5Var.b, fy5Var.c, fy5Var.d);
                    ly5Var.h(u90Var);
                    ly5Var.j();
                    ly5Var.b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer valueOf = Integer.valueOf(responseCode);
                    String c2 = e3i.c("CctTransportBackend");
                    if (Log.isLoggable(c2, 4)) {
                        Log.i(c2, String.format("Status Code: %d", valueOf));
                    }
                    e3i.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                    e3i.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new ne1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new ne1(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            ne1 ne1Var = new ne1(responseCode, null, ac0.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return ne1Var;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (h34 e) {
            e = e;
            e3i.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new ne1(400, null, 0L);
        } catch (ConnectException e2) {
            e = e2;
            e3i.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new ne1(500, null, 0L);
        } catch (UnknownHostException e3) {
            e = e3;
            e3i.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new ne1(500, null, 0L);
        } catch (IOException e4) {
            e = e4;
            e3i.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new ne1(400, null, 0L);
        }
    }

    @Override // t49
    public final void d(ArrayList arrayList) {
        zp1 zp1Var = (zp1) this.b;
        ku1 ku1Var = zp1Var.p;
        if (ku1Var.getParentActivity() == null || ku1Var.getParentActivity() == null) {
            return;
        }
        yp1 yp1Var = new yp1(zp1Var, ku1Var, ku1Var.getParentActivity(), ku1Var.Na, arrayList, (byte) 0);
        boolean g8 = ku1Var.g8();
        yp1Var.j0 = g8;
        yp1Var.h = g8;
        yp1Var.q0 = false;
        ku1Var.T5(false);
        ku1Var.showDialog(yp1Var);
    }

    @Override // dv3
    public final void e() {
        ChatsWidgetConfigActivity chatsWidgetConfigActivity = (ChatsWidgetConfigActivity) this.b;
        int i = ChatsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", chatsWidgetConfigActivity.I);
        chatsWidgetConfigActivity.setResult(-1, intent);
        chatsWidgetConfigActivity.finish();
    }

    @Override // q79
    public final boolean f(int i, View view) {
        Object O;
        l32 l32Var = (l32) this.b;
        d89 adapter = l32Var.N.getAdapter();
        d32 d32Var = l32Var.P;
        if (adapter == d32Var) {
            O = d32Var.E(i);
        } else {
            k32 k32Var = l32Var.S;
            O = k32Var.O(k32Var.S(i), k32Var.Q(i));
        }
        return l32Var.i0(view, O);
    }

    public final void g(String str) {
        ku1 ku1Var = ((et1) this.b).U;
        if (str.startsWith("@")) {
            ku1Var.getMessagesController().M3(str.substring(1), ku1Var, 0, null);
            return;
        }
        if (str.startsWith("#") || str.startsWith("$")) {
            dk3 dk3Var = new dk3(null);
            dk3Var.s2 = str;
            ku1Var.presentFragment(dk3Var);
        } else {
            if (!str.startsWith("/")) {
                ku1Var.Za(0, str, null, null, false);
                return;
            }
            ku1Var.e0.S1(null, str, false, false);
            if (ku1Var.e0.getFieldText() == null) {
                ku1Var.M7(false);
            }
        }
    }

    @Override // c12
    public final float get() {
        return ((x02) this.b).getBottom();
    }

    @Override // o06
    public final void k(Exception exc) {
        ((pr0) this.b).setClickable(false);
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        uj1 uj1Var = (uj1) this.b;
        zef zefVar = (zef) obj;
        if (zefVar.H instanceof nyc) {
            oxa.t1(uj1Var.getContext(), true, uj1Var.f.f, uj1Var.c, (nyc) zefVar.H, uj1Var.b);
        }
    }

    @Override // yf7
    public final void o(boolean z) {
        hm5 hm5Var;
        hm5 hm5Var2;
        hm5 hm5Var3;
        hm5 hm5Var4;
        hm5 hm5Var5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                ku1 ku1Var = (ku1) ((wq1) ((n41) obj).c).c;
                ku1Var.Sa(ku1Var.w4, true);
                break;
            case 11:
                ku1 ku1Var2 = (ku1) ((ts1) obj).l1;
                if (z) {
                    ku1Var2.o6();
                    UndoView undoView = ku1Var2.R3;
                    if (undoView != null) {
                        undoView.j(76, 0L, null);
                        break;
                    }
                }
                break;
            default:
                nf2 nf2Var = (nf2) ((ts1) obj).l1;
                if (z) {
                    hm5Var = ((e) nf2Var).parentLayout;
                    if (hm5Var != null) {
                        hm5Var2 = ((e) nf2Var).parentLayout;
                        List fragmentStack = hm5Var2.getFragmentStack();
                        hm5Var3 = ((e) nf2Var).parentLayout;
                        e eVar = (e) fragmentStack.get(hm5Var3.getFragmentStack().size() - 2);
                        if (!(eVar instanceof b92)) {
                            nf2Var.finishFragment();
                            break;
                        } else {
                            eVar.removeSelfFromStack();
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", nf2Var.Q);
                            b92 b92Var = new b92(bundle);
                            b92Var.y0(nf2Var.r);
                            hm5Var4 = ((e) nf2Var).parentLayout;
                            hm5Var5 = ((e) nf2Var).parentLayout;
                            ((ActionBarLayout) hm5Var4).b(hm5Var5.getFragmentStack().size() - 1, b92Var);
                            nf2Var.finishFragment();
                            b92Var.c.j(76, 0L, null);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        le2 le2Var = (le2) this.b;
        Pair pair = (Pair) obj;
        if (pair != null) {
            le2Var.a.put((Long) pair.first, (Bitmap) pair.second);
        }
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        int i;
        int i2;
        vp6 vp6Var;
        y42 y42Var = (y42) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var.e;
        f12 f12Var = chatAttachAlertPhotoLayout.d;
        if (y42Var.a == null || f12Var.Z0 || chatAttachAlertPhotoLayout.h0 == null) {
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
                vp6Var = new vp6(i4, y42Var.a.getAbsolutePath(), 0, true, i3, i2);
                vp6Var.E = (int) (j / 1000.0f);
                vp6Var.c = str;
                if (f12Var.c2 != 0) {
                    op6 op6Var = new op6();
                    vp6Var.A = op6Var;
                    op6Var.l = true;
                    op6Var.u = false;
                    op6Var.v = 1.0f;
                }
                chatAttachAlertPhotoLayout.I0(vp6Var, false, false);
            }
        } catch (Exception unused2) {
            i = 0;
        }
        int i32 = i;
        int i42 = ChatAttachAlertPhotoLayout.X1;
        ChatAttachAlertPhotoLayout.X1 = i42 - 1;
        vp6Var = new vp6(i42, y42Var.a.getAbsolutePath(), 0, true, i32, i2);
        vp6Var.E = (int) (j / 1000.0f);
        vp6Var.c = str;
        if (f12Var.c2 != 0 && chatAttachAlertPhotoLayout.h0.isFrontface()) {
            op6 op6Var2 = new op6();
            vp6Var.A = op6Var2;
            op6Var2.l = true;
            op6Var2.u = false;
            op6Var2.v = 1.0f;
        }
        chatAttachAlertPhotoLayout.I0(vp6Var, false, false);
    }

    @Override // r9b
    public final boolean q(long j, int i, int i2, int i3, s9b s9bVar) {
        u72 u72Var = (u72) ((t72) this.b).T;
        ImageReceiver imageReceiver = u72Var.a;
        s9bVar.c = imageReceiver;
        s9bVar.l = imageReceiver;
        t72 t72Var = u72Var.K;
        s9bVar.m = t72Var;
        boolean z = t72Var.w;
        u72 u72Var2 = u72Var.O.e;
        s9bVar.a = u72Var2;
        s9bVar.k = u72Var2.getAlpha();
        s9bVar.h = 0.0f;
        s9bVar.i = pm.q.y;
        s9bVar.g = (View) u72Var.getParent();
        return true;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                e9b e9bVar = ((v8b) ((uc1) obj)).V1;
                u8b u8bVar = e9bVar.b1;
                if (u8bVar != null) {
                    u8bVar.s(null, null, true);
                }
                j8b j8bVar = e9bVar.z1;
                if (j8bVar != null) {
                    j8bVar.h0();
                }
                v8b v8bVar = e9bVar.g1;
                if (v8bVar != null) {
                    v8bVar.setHasRoundVideo(false);
                }
                s5b s5bVar = e9bVar.O1;
                if (s5bVar != null) {
                    File file = s5bVar.o0;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                        s5bVar = e9bVar.O1;
                        s5bVar.o0 = null;
                    }
                    if (s5bVar.p0 != null) {
                        try {
                            new File(e9bVar.O1.p0).delete();
                        } catch (Exception unused2) {
                        }
                        e9bVar.O1.p0 = null;
                        break;
                    }
                }
                break;
            case 4:
                ((xi1) obj).m0(bfVar);
                break;
            case 7:
                ((hm1) obj).run();
                break;
            case 9:
                ku1 ku1Var = (ku1) ((wq1) obj).c;
                ku1Var.finishFragment();
                ku1Var.getNotificationCenter().k(jq7.N1, ku1Var.i4);
                break;
            case 13:
                ku1 ku1Var2 = ((ys1) obj).a.U;
                i2 = ((e) ku1Var2).currentAccount;
                le2.e(i2).a(ku1Var2.q6, true, true);
                break;
            case 14:
                ((ey1) obj).a.Y0.p();
                break;
            case 16:
                ((nx1) obj).run();
                rd7.g1().edit().putBoolean("trimvoicehint", false).apply();
                break;
            case 20:
                ((s62) ((yhg) obj).b).T.p();
                break;
            case 24:
                ((m92) ((wq1) obj).c).l0();
                break;
            case 25:
                ba2 ba2Var = (ba2) obj;
                boolean z = ba2Var.s;
                if (!z || ba2Var.h.linked_chat_id != 0) {
                    bf[] bfVarArr = {new bf(3, null, ba2Var.getParentActivity())};
                    o3e o3eVar = new o3e();
                    if (z) {
                        o3eVar.broadcast = rd7.k1(ba2Var.f);
                        o3eVar.group = new jyb();
                    } else {
                        o3eVar.broadcast = new jyb();
                        o3eVar.group = rd7.k1(ba2Var.f);
                    }
                    pm.i3(new t92(ba2Var, bfVarArr, ba2Var.getConnectionsManager().sendRequest(o3eVar, new ym(ba2Var, bfVarArr, (byte) 21)), b2), 500L);
                    break;
                }
                break;
            default:
                ((wf) obj).a(1);
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }

    public /* synthetic */ rc1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // c12
    public final long get() {
        return ((o72) this.b).g;
    }

    @Override // r9b
    public final void j(boolean z) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(bvb bvbVar) {
    }
}
