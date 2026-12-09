// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.util.SparseArray;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.gms.tasks.CancellationTokenSource;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g76(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0742 A[Catch: all -> 0x07de, InterruptedException -> 0x0820, TryCatch #4 {InterruptedException -> 0x0820, all -> 0x07de, blocks: (B:134:0x062d, B:136:0x0631, B:138:0x063b, B:139:0x0645, B:141:0x064d, B:143:0x0663, B:145:0x066a, B:148:0x0670, B:151:0x0676, B:153:0x067e, B:155:0x0691, B:157:0x0695, B:158:0x06a4, B:159:0x06aa, B:166:0x06e0, B:167:0x06e2, B:172:0x06eb, B:174:0x06ef, B:176:0x06f8, B:178:0x0703, B:180:0x070b, B:182:0x072a, B:184:0x0739, B:185:0x073e, B:187:0x0742, B:192:0x074e, B:194:0x0759, B:195:0x0760, B:204:0x06b5, B:206:0x06ce, B:214:0x0766, B:216:0x0770, B:219:0x0775, B:221:0x077b, B:225:0x078f, B:230:0x07a4, B:232:0x07a8, B:234:0x07b0, B:227:0x07b7, B:241:0x07ba), top: B:133:0x062d }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        byte[] bArr;
        float sqrt;
        long j;
        byte[] bArr2;
        String nativeSessionPush;
        String nativeSessionPush2;
        VoIPService sharedInstance;
        sf6 sf6Var;
        int i2;
        int i3;
        byte b = 5;
        byte b2 = 12;
        byte b3 = 2;
        byte b4 = 0;
        switch (this.a) {
            case 0:
                u11 u11Var = (u11) this.b;
                de deVar = (de) this.c;
                String str = LaunchActivity.C1;
                if (u11Var != null) {
                    u11Var.b();
                }
                deVar.dismiss();
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                String str2 = (String) this.c;
                String str3 = LaunchActivity.C1;
                if (launchActivity.p0.getFragmentStack().isEmpty()) {
                    return;
                }
                launchActivity.p0.getFragmentStack().get(0).presentFragment(new PremiumPreviewFragment(0, Uri.parse(str2).getQueryParameter("ref")));
                return;
            case 2:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                String str4 = LaunchActivity.C1;
                if (!(tLObject instanceof TL_account.resolvedBusinessChatLinks)) {
                    launchActivity2.F0(dk.K(launchActivity2, kh6.M0(2131752690, null), kh6.M0(2131752686, null)));
                    return;
                }
                TL_account.resolvedBusinessChatLinks resolvedbusinesschatlinks = (TL_account.resolvedBusinessChatLinks) tLObject;
                xi7.s1(launchActivity2.P).k4(resolvedbusinesschatlinks.users, false);
                xi7.s1(launchActivity2.P).d4(resolvedbusinesschatlinks.chats, false);
                ml7.a0(launchActivity2.P).o1(resolvedbusinesschatlinks.users, resolvedbusinesschatlinks.chats, true, true);
                Bundle bundle = new Bundle();
                TLRPC.Peer peer = resolvedbusinesschatlinks.peer;
                if (peer instanceof TLRPC.TL_peerUser) {
                    bundle.putLong("user_id", peer.user_id);
                } else if ((peer instanceof TLRPC.TL_peerChat) || (peer instanceof TLRPC.TL_peerChannel)) {
                    bundle.putLong("chat_id", peer.channel_id);
                }
                kw1 kw1Var = new kw1(bundle);
                kw1Var.Ha = resolvedbusinesschatlinks;
                launchActivity2.u0(kw1Var, false, true);
                return;
            case 3:
                fa6 fa6Var = (fa6) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList = fa6Var.Z1;
                hf9 hf9Var = fa6Var.j1;
                if (tLObject2 != null) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_messages_chats) tLObject2).chats);
                    fa6Var.z2 = false;
                    fa6Var.A2.b(fa6Var.e2 + 4);
                    int i4 = 0;
                    while (true) {
                        if (i4 >= hf9Var.getChildCount()) {
                            i = 0;
                        } else if (hf9Var.getChildAt(i4) instanceof da6) {
                            i = hf9Var.getChildAt(i4).getTop();
                        } else {
                            i4++;
                        }
                    }
                    fa6Var.s1();
                    if (fa6Var.c2 >= 0 && i != 0) {
                        ((ra6) hf9Var.getLayoutManager()).g1(fa6Var.c2 + 1, i);
                    }
                }
                int max = Math.max(arrayList.size(), fa6Var.D2.e);
                fa6Var.o2.j(max, false);
                fa6Var.o2.setBagePosition(max / fa6Var.D2.f);
                ca6 ca6Var = fa6Var.o2;
                ca6Var.I = true;
                ca6Var.requestLayout();
                return;
            case 4:
                ((fa6) this.b).T0((fg6) this.c, true);
                return;
            case 5:
                xb6 xb6Var = (xb6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                xb6Var.c();
                if (tLObject3 != null) {
                    xb6Var.a.k0((TL_account.Password) tLObject3);
                    return;
                }
                return;
            case 6:
                ((FiltersSetupActivity) this.c).c0(((xb6) this.b).a.N());
                return;
            case 7:
                dc6 dc6Var = (dc6) this.b;
                if (dc6Var.Q0 == ((jc6) this.c)) {
                    dc6Var.performLongClick();
                    dc6Var.Q0 = null;
                    dc6Var.O0.e(true);
                    return;
                }
                return;
            case 8:
                ((fc6) this.b).m((qg6) this.c, false);
                return;
            case 9:
                ne6 ne6Var = (ne6) this.b;
                xo3 xo3Var = (xo3) this.c;
                ne6Var.getClass();
                DictationAsr.Z();
                SparseArray sparseArray = new SparseArray();
                int i5 = 0;
                while (ne6Var.d) {
                    try {
                        byte[] readIncomingAudio = NativeInstance.readIncomingAudio();
                        long currentTimeMillis = System.currentTimeMillis();
                        if (readIncomingAudio != null) {
                            ByteBuffer order = ByteBuffer.wrap(readIncomingAudio).order(ByteOrder.LITTLE_ENDIAN);
                            while (true) {
                                char c = '\b';
                                if (order.remaining() >= 8) {
                                    int i6 = order.getInt();
                                    int i7 = order.getInt() << 1;
                                    int position = order.position();
                                    if (i7 <= order.remaining()) {
                                        order.position(position + i7);
                                        if (i6 != 0 || ((sharedInstance = VoIPService.getSharedInstance()) != null && !sharedInstance.isMicMute())) {
                                            me6 me6Var = (me6) sparseArray.get(i6);
                                            if (me6Var == null) {
                                                me6Var = new me6(ne6Var, i6);
                                                long j2 = ne6Var.f;
                                                bArr = readIncomingAudio;
                                                ne6Var.f = j2 + 1;
                                                me6Var.f = j2;
                                                if (i6 == 0 && ne6Var.c) {
                                                    ExecutorService executorService = DictationLid.a;
                                                    me6Var.k = xi7.e1().getString("tinylid_lang", null);
                                                }
                                                sparseArray.put(i6, me6Var);
                                            } else {
                                                bArr = readIncomingAudio;
                                            }
                                            int i8 = i7 / 2;
                                            if (i8 == 0) {
                                                sqrt = 0.0f;
                                            } else {
                                                double d = 0.0d;
                                                int i9 = 0;
                                                while (i9 < i8) {
                                                    int i10 = (i9 << 1) + position;
                                                    double d2 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                                                    d += d2 * d2;
                                                    i9++;
                                                    c = c;
                                                }
                                                sqrt = (float) Math.sqrt(d / i8);
                                            }
                                            boolean z = sqrt >= 400.0f;
                                            if (z) {
                                                me6Var.e = currentTimeMillis;
                                            }
                                            if (me6Var.d == null) {
                                                if (z && i5 < 4) {
                                                    String str5 = me6Var.k;
                                                    xo3 k0 = str5 != null ? DictationAsr.k0(str5, xo3Var, false) : null;
                                                    if (k0 == null || !DictationAsr.F((vo3) k0.b)) {
                                                        k0 = xo3Var;
                                                    }
                                                    bp3 c2 = bp3.c(k0, me6Var);
                                                    me6Var.d = c2;
                                                    if (c2 != null) {
                                                        i5++;
                                                        me6Var.h = 0;
                                                        me6Var.g = 0;
                                                        me6Var.e();
                                                        me6Var.c(0, me6Var.c, me6Var.b);
                                                        bp3 bp3Var = me6Var.d;
                                                        byte[] bArr3 = me6Var.b;
                                                        int i11 = me6Var.c;
                                                        long j3 = bp3Var.c;
                                                        if (j3 != 0) {
                                                            j = 0;
                                                            nativeSessionPush2 = DictationAsr.nativeSessionPush(j3, bArr3, 0, i11);
                                                            bp3Var.b(nativeSessionPush2);
                                                        } else {
                                                            j = 0;
                                                        }
                                                        me6Var.c = 0;
                                                        if (me6Var.d == null) {
                                                            bArr2 = bArr;
                                                            me6Var.d(position, i7, bArr2);
                                                            readIncomingAudio = bArr2;
                                                        }
                                                    }
                                                }
                                                j = 0;
                                                if (me6Var.d == null) {
                                                }
                                            } else {
                                                j = 0;
                                            }
                                            bArr2 = bArr;
                                            me6Var.c(position, i7, bArr2);
                                            bp3 bp3Var2 = me6Var.d;
                                            long j4 = bp3Var2.c;
                                            if (j4 != j) {
                                                nativeSessionPush = DictationAsr.nativeSessionPush(j4, bArr2, position, i7);
                                                bp3Var2.b(nativeSessionPush);
                                            }
                                            me6Var.a();
                                            readIncomingAudio = bArr2;
                                        }
                                    }
                                }
                            }
                        }
                        while (true) {
                            Runnable runnable = (Runnable) ne6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                for (int i12 = 0; i12 < sparseArray.size(); i12++) {
                                    me6 me6Var2 = (me6) sparseArray.valueAt(i12);
                                    long j5 = currentTimeMillis - me6Var2.e;
                                    bp3 bp3Var3 = me6Var2.d;
                                    if (bp3Var3 != null) {
                                        if (j5 > 6000) {
                                            bp3Var3.a();
                                            me6Var2.d = null;
                                            i5--;
                                            me6Var2.b();
                                            me6Var2.e();
                                        } else if (j5 > 1600 && me6Var2.i && !me6Var2.j.isEmpty()) {
                                            me6Var2.b();
                                            me6Var2.g = me6Var2.h;
                                        }
                                    }
                                }
                                Thread.sleep(60L);
                            }
                        }
                    } catch (InterruptedException unused) {
                        for (int i13 = 0; i13 < sparseArray.size(); i13++) {
                            me6 me6Var3 = (me6) sparseArray.valueAt(i13);
                            bp3 bp3Var4 = me6Var3.d;
                            if (bp3Var4 != null) {
                                bp3Var4.a();
                                me6Var3.d = null;
                            }
                            me6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            mf4.e("Dictation: live captions", th);
                            for (int i14 = 0; i14 < sparseArray.size(); i14++) {
                                me6 me6Var4 = (me6) sparseArray.valueAt(i14);
                                bp3 bp3Var5 = me6Var4.d;
                                if (bp3Var5 != null) {
                                    bp3Var5.a();
                                    me6Var4.d = null;
                                }
                                me6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i15 = 0; i15 < sparseArray.size(); i15++) {
                                me6 me6Var5 = (me6) sparseArray.valueAt(i15);
                                bp3 bp3Var6 = me6Var5.d;
                                if (bp3Var6 != null) {
                                    bp3Var6.a();
                                    me6Var5.d = null;
                                }
                                me6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i16 = 0; i16 < sparseArray.size(); i16++) {
                    me6 me6Var6 = (me6) sparseArray.valueAt(i16);
                    bp3 bp3Var7 = me6Var6.d;
                    if (bp3Var7 != null) {
                        bp3Var7.a();
                        me6Var6.d = null;
                    }
                    me6Var6.b();
                }
                return;
            case 10:
                ((zkb) this.b).L(ProfileActivity.a3(((if6) this.c).c));
                return;
            case 11:
                wc8 wc8Var = (wc8) this.b;
                bm.g(((df6) this.c).w);
                if (bm.F3()) {
                    Toast.makeText(wc8Var.getContext(), kh6.M0(2131743780, null), 0).show();
                    return;
                }
                return;
            case 12:
                wc8 wc8Var2 = (wc8) this.b;
                if6 if6Var = (if6) this.c;
                long j6 = if6Var.c;
                ie8 ie8Var = wc8Var2.j0;
                if (j6 != njc.h(ie8Var.c2).e() && ((sf6Var = wc8Var2.i0.B0) == null || j6 != gi3.n(sf6Var.l()))) {
                    if (ie8Var.n3 != null) {
                        for (int i17 = 0; i17 < ie8Var.n3.peers.size(); i17++) {
                            if (j6 != gi3.n(ie8Var.n3.peers.get(i17).peer)) {
                            }
                        }
                    }
                    Context context = wc8Var2.getContext();
                    long j7 = if6Var.c;
                    yp0 yp0Var = new yp0(wc8Var2, if6Var, b);
                    f83 f83Var = new f83(b3);
                    vy0 vy0Var = new vy0(1, (iwb) f83Var, context, false);
                    vy0Var.G();
                    LinearLayout j8 = op9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 20.0f);
                    lxb.X(textView, nwb.j5, f83Var);
                    textView.setTypeface(bm.o());
                    textView.setText(kh6.M0(2131751454, null));
                    j8.addView(textView, k1f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    zk5 zk5Var = new zk5(context, f83Var);
                    zk5Var.setText(kh6.M0(2131751551, null));
                    j8.addView(zk5Var, k1f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    ri2 ri2Var = new ri2(context, 4, 21, true, f83Var);
                    mi2 checkBoxRound = ri2Var.getCheckBoxRound();
                    int i18 = nwb.V6;
                    int i19 = nwb.g7;
                    int i20 = nwb.k7;
                    checkBoxRound.b(i18, i19, i20);
                    ri2Var.e(kh6.M0(2131751460, null), null, false, true, false);
                    ri2Var.setOnClickListener(new le(ri2Var, b3));
                    int i21 = nwb.i6;
                    pg0 f0 = nwb.f0(nwb.w0(i21, f83Var), 2, -1);
                    hxb M = lxb.M(i21);
                    ri2Var.setBackground(f0);
                    lxb.j(ri2Var, f0, null, M, f83Var);
                    j8.addView(ri2Var, k1f.o(-1, -2));
                    ri2 ri2Var2 = new ri2(context, 4, 21, true, f83Var);
                    ri2Var2.getCheckBoxRound().b(i18, i19, i20);
                    ri2Var2.e(kh6.a0(null, null, 2131751545, gi3.k(njc.t0, j7)), null, false, true, false);
                    ri2Var2.setOnClickListener(new le(ri2Var2, (byte) 3));
                    pg0 f02 = nwb.f0(nwb.w0(i21, f83Var), 2, -1);
                    hxb M2 = lxb.M(i21);
                    ri2Var2.setBackground(f02);
                    lxb.j(ri2Var2, f02, null, M2, f83Var);
                    j8.addView(ri2Var2, k1f.o(-1, -2));
                    ri2 ri2Var3 = new ri2(context, 4, 21, true, f83Var);
                    ri2Var3.getCheckBoxRound().b(i18, i19, i20);
                    ri2Var3.e(kh6.a0(null, null, 2131751526, gi3.k(njc.t0, j7)), null, false, false, false);
                    ri2Var3.setOnClickListener(new le(ri2Var3, (byte) 4));
                    pg0 f03 = nwb.f0(nwb.w0(i21, f83Var), 2, -1);
                    hxb M3 = lxb.M(i21);
                    ri2Var3.setBackground(f03);
                    lxb.j(ri2Var3, f03, null, M3, f83Var);
                    j8.addView(ri2Var3, k1f.o(-1, -2));
                    wtb wtbVar = new wtb(context, f83Var);
                    wtbVar.setBackgroundColor(-16777216);
                    wtbVar.setFixedSize(12);
                    j8.addView(wtbVar, k1f.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    l61 l61Var = new l61(f83Var, context, true);
                    l61Var.i(kh6.M0(2131751471, null), false, true);
                    l61Var.setOnClickListener(new hi(ri2Var, ri2Var2, ri2Var3, yp0Var, vy0Var, (byte) 8));
                    frameLayout.addView(l61Var, k1f.d(-1, 48.0f, dv7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    j8.addView(frameLayout, k1f.o(-1, -2));
                    vy0Var.N = j8;
                    vy0Var.show();
                    return;
                }
                TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                deletegroupcallmessages.call = wc8Var2.P;
                deletegroupcallmessages.messages.add(Integer.valueOf(if6Var.a));
                ConnectionsManager.getInstance(wc8Var2.O).sendRequest(deletegroupcallmessages, null);
                wc8Var2.b(if6Var.a);
                return;
            case 13:
                sf6 sf6Var2 = (sf6) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                int size = arrayList2.size();
                int i22 = 0;
                while (i22 < size) {
                    Object obj = arrayList2.get(i22);
                    i22++;
                    TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) obj;
                    dv7.f(sf6Var2.e).k(dv7.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.TRUE);
                }
                return;
            case 14:
                qi6 qi6Var = (qi6) this.b;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.c;
                if (gLSurfaceView.getWidth() == 0 || gLSurfaceView.getHeight() == 0) {
                    return;
                }
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect((gLSurfaceView.getHeight() * gLSurfaceView.getWidth()) << 2);
                GLES20.glReadPixels(0, 0, gLSurfaceView.getWidth(), gLSurfaceView.getHeight(), 6408, 5121, allocateDirect);
                Bitmap createBitmap = Bitmap.createBitmap(gLSurfaceView.getWidth(), gLSurfaceView.getHeight(), Bitmap.Config.ARGB_8888);
                createBitmap.copyPixelsFromBuffer(allocateDirect);
                Matrix matrix = new Matrix();
                matrix.preScale(1.0f, -1.0f);
                Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap, 0, 0, createBitmap.getWidth(), createBitmap.getHeight(), matrix, false);
                createBitmap.recycle();
                bm.f3(new ry5(qi6Var, createBitmap2, gLSurfaceView, (byte) 16));
                return;
            case 15:
                qi6 qi6Var2 = (qi6) this.b;
                dj6 dj6Var = (dj6) this.c;
                qi6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                qi6Var2.h0(dj6Var.f);
                qi6Var2.y = false;
                return;
            case 16:
                ((EditText) this.b).removeTextChangedListener((b00) this.c);
                return;
            case 17:
                al6 al6Var = (al6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                yk6 yk6Var = al6Var.a;
                int i23 = 0;
                while (true) {
                    nm2[] nm2VarArr = yk6Var.f;
                    if (i23 >= nm2VarArr.length) {
                        runnable2.run();
                        yk6Var.e = false;
                        return;
                    } else {
                        nm2VarArr[i23].E(0.0f);
                        i23++;
                    }
                }
            case 18:
                il6 il6Var = (il6) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                nn6 nn6Var = il6Var.E;
                nn6Var.y1(false, false);
                bm.w1(il6Var.a);
                nn6Var.C1((TLRPC.TL_auth_authorization) tLObject4, false);
                return;
            case 19:
                il6 il6Var2 = (il6) this.b;
                String str6 = (String) this.c;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = il6Var2.n.current_algo;
                boolean z2 = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow;
                byte[] c3 = z2 ? b0a.c(bm.j1(str6), (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
                gl6 gl6Var = new gl6(il6Var2, b3);
                if (z2) {
                    TL_account.Password password = il6Var2.n;
                    TLRPC.TL_inputCheckPasswordSRP d3 = b0a.d(c3, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                    if (d3 == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "PASSWORD_HASH_INVALID";
                        gl6Var.run(null, tL_error);
                        return;
                    } else {
                        TLRPC.TL_auth_checkPassword tL_auth_checkPassword = new TLRPC.TL_auth_checkPassword();
                        tL_auth_checkPassword.password = d3;
                        i2 = ((e) il6Var2.E).currentAccount;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_auth_checkPassword, gl6Var, 10);
                        return;
                    }
                }
                return;
            case 20:
                am6 am6Var = (am6) this.b;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) this.c;
                am6Var.Q.y1(false, false);
                bm.w1(am6Var.Q.fragmentView.findFocus());
                am6Var.Q.C1((TLRPC.TL_auth_authorization) auth_authorization, true);
                TLRPC.FileLocation fileLocation = am6Var.P;
                if (fileLocation != null) {
                    Utilities.f.b(new g76(am6Var, fileLocation, (byte) 21));
                    return;
                }
                return;
            case 21:
                am6 am6Var2 = (am6) this.b;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) this.c;
                i3 = ((e) am6Var2.Q).currentAccount;
                xi7 s1 = xi7.s1(i3);
                if (fileLocation2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(hf4.A(4));
                    sb.append("/");
                    sb.append(fileLocation2.volume_id);
                    sb.append("_");
                    s1.I2 = op9.l(sb, fileLocation2.local_id, ".jpg");
                    s1.getFileLoader().j0(false, 16777216, s1.I2, true);
                    return;
                }
                return;
            case 22:
                bm6 bm6Var = (bm6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                nn6 nn6Var2 = bm6Var.H;
                nn6Var2.y1(false, true);
                if (tL_error2 != null) {
                    if (tL_error2.text.equals("2FA_RECENT_CONFIRM")) {
                        nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131745778, "ResetAccountCancelledAlert"));
                        return;
                    } else {
                        nn6Var2.z1(kh6.M0(2131745734, null), tL_error2.text);
                        return;
                    }
                }
                if (bm6Var.r == null || bm6Var.s == null || bm6Var.w == null) {
                    nn6Var2.K1(0, true, null, true);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("phoneFormated", bm6Var.r);
                bundle2.putString("phoneHash", bm6Var.s);
                bundle2.putString("code", bm6Var.w);
                nn6Var2.K1(5, true, bundle2, false);
                return;
            case 23:
                rm6 rm6Var = (rm6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = kh6.M0(2131752553, null);
                alertDialog$Builder.a.U = kh6.a0("CancelLinkSuccess", null, 2131752554, kwb.k(new StringBuilder("+"), rm6Var.b, ze8.g()));
                alertDialog$Builder.j(kh6.M0(2131751999, null), null);
                alertDialog$Builder.a.setOnDismissListener(new nm6(rm6Var, b4));
                alertDialog$Builder.o();
                return;
            case 24:
                ((rm6) this.b).h0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 25:
                ((rm6) this.b).v0.C1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                return;
            case 26:
                rm6 rm6Var2 = (rm6) this.b;
                Runnable runnable3 = (Runnable) this.c;
                zl2 zl2Var = rm6Var2.f;
                int i24 = 0;
                while (true) {
                    nm2[] nm2VarArr2 = zl2Var.f;
                    if (i24 >= nm2VarArr2.length) {
                        runnable3.run();
                        zl2Var.e = false;
                        return;
                    } else {
                        nm2VarArr2[i24].E(0.0f);
                        i24++;
                    }
                }
            case 27:
                ((gm3) this.b).a((String) this.c);
                return;
            case 28:
                mn6 mn6Var = (mn6) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                nn6 nn6Var3 = mn6Var.h0;
                SharedPreferences e1 = xi7.e1();
                if (!e1.getBoolean("firstloginshow", true) && !nn6Var3.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    nn6Var3.f0++;
                    try {
                        nn6Var3.getParentActivity().requestPermissions((String[]) arrayList3.toArray(new String[0]), 7);
                        return;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        nn6Var3.F1();
                        return;
                    }
                }
                e1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nn6Var3.getParentActivity());
                int i25 = nwb.L5;
                alertDialog$Builder2.l(R.raw.incoming_calls, 46, nwb.x0(null, i25, false), null);
                alertDialog$Builder2.m(i25, null);
                alertDialog$Builder2.j(kh6.M0(2131751729, "Continue"), null);
                String M0 = kh6.M0(2131754263, "AllowFillNumber");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.U = M0;
                nn6Var3.n = nn6Var3.showDialog(deVar2, true, null);
                nn6Var3.d0 = true;
                return;
            default:
                mn6 mn6Var2 = (mn6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (mn6Var2.o()) {
                    de deVar3 = new de(3, null, mn6Var2.getContext());
                    deVar3.setOnCancelListener(new lt0(cancellationTokenSource, b2));
                    deVar3.show();
                    mn6Var2.c0 = deVar3;
                    return;
                }
                return;
        }
    }
}
