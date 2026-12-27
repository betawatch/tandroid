// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.text.Editable;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ps7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ps7(bz bzVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = bzVar;
        this.b = i;
        this.d = iArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = 5;
        UndoView undoView = null;
        byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                at7 at7Var = (at7) this.c;
                int i2 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (vh7.m4(message)) {
                        i2 = 5;
                    } else if (vh7.p5(message)) {
                        i2 = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = at7Var.b;
                    if (i2 == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + vh7.E0(message)).stepThis().dispose();
                        break;
                    } else if (i2 == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + vh7.L1(at7Var.currentAccount, message)).stepThis().dispose();
                        break;
                    } else if (i2 == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + vh7.E0(message)).stepThis().dispose();
                        break;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + vh7.E0(message)).stepThis().dispose();
                        at7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + vh7.E0(message)).stepThis().dispose();
                        break;
                    }
                } catch (Exception e) {
                    at7Var.p(e, true);
                    return;
                }
            case 1:
                int i3 = this.b;
                Context context = (Context) this.c;
                d01[] d01VarArr = (d01[]) this.d;
                String str = kq7.w1(i3).r4.q3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                g31.u(context, str);
                d01VarArr[0].dismiss();
                break;
            case 2:
                int[] iArr = (int[]) this.c;
                int i4 = this.b;
                dm7 dm7Var = (dm7) this.d;
                iArr[0] = i4;
                dm7Var.run();
                break;
            case 3:
                o oVar = (o) this.c;
                String str2 = (String) this.d;
                int i5 = this.b;
                HashMap hashMap = new HashMap(oVar.y0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.y0[0].c.y);
                oVar.a1 = null;
                Utilities.g.b(new tk7((Object) oVar, (Object) arrayList, (Object) hashMap, (Object) str2, i5, (byte) 4));
                break;
            case 4:
                int i6 = this.b;
                flc flcVar = (flc) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                kq7.w1(i6).q4(flcVar.users, false);
                vs0.b(i6).c(-chat.id, flcVar.bot_id, flcVar.query_id, false);
                break;
            case 5:
                o oVar2 = (o) this.c;
                int i7 = this.b;
                sv svVar = (sv) this.d;
                if (oVar2.M0 == i7 && oVar2.K0 != 0) {
                    ConnectionsManager.getInstance(oVar2.b0).cancelRequest(oVar2.K0, false);
                    oVar2.K0 = 0;
                }
                if (oVar2.R0 == svVar) {
                    oVar2.R0 = null;
                    break;
                }
                break;
            case 6:
                bz bzVar = (bz) this.c;
                int i8 = this.b;
                int[] iArr2 = (int[]) this.d;
                bzVar.O = i8;
                bzVar.N = iArr2;
                bzVar.Q.d0();
                break;
            case 7:
                int[] iArr3 = (int[]) this.c;
                int i9 = this.b;
                a38[] a38VarArr = (a38[]) this.d;
                if (iArr3[0] >= 0) {
                    ConnectionsManager.getInstance(i9).cancelRequest(iArr3[0], true);
                    iArr3[0] = -1;
                }
                if (a38VarArr[0] != null) {
                    e38.f(i9).n(a38VarArr[0], 62);
                    a38VarArr[0] = null;
                    break;
                }
                break;
            case 8:
                l71 l71Var = (l71) this.c;
                l71Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                e38.f(l71Var.a).k(128, new Object[0]);
                break;
            case 9:
                String str3 = (String) this.c;
                int i10 = this.b;
                d01[] d01VarArr2 = (d01[]) this.d;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse(str3);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                lre.g(LaunchActivity.N1, i10, tL_inputGroupCallSlug, false, null, null);
                d01VarArr2[0].dismiss();
                break;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                break;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                break;
            case 12:
                rx1 rx1Var = (rx1) this.c;
                int i11 = this.b;
                e10 e10Var = (e10) this.d;
                rx1Var.E0.C0(0, i11, null);
                if (!an.J3(e10Var)) {
                    e10Var.clearFocus();
                    e10Var.requestFocus();
                }
                an.i3(new jr1(e10Var, b2), 100L);
                break;
            case 13:
                tv1 tv1Var = (tv1) this.c;
                zn1 zn1Var = (zn1) this.d;
                int i12 = this.b;
                vh7 messageObject = zn1Var.getMessageObject();
                rx1 rx1Var2 = tv1Var.a.U;
                rx1Var2.l(i12, messageObject.i1(), true, vh7.E0(messageObject.k) == rx1Var2.i7 ? 1 : 0, true, 0);
                break;
            case 14:
                n52 n52Var = (n52) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i13 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    n52Var.Q = tL_webViewResultUrl.query_id;
                    n52Var.M.q(i13, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    an.h3(n52Var.k0);
                    break;
                }
                break;
            case 15:
                pxe.Y0(this.b, (krd) this.d, ((m72) this.c).getContext());
                break;
            case 16:
                oa2 oa2Var = (oa2) this.c;
                int i14 = this.b;
                View view = (View) this.d;
                oa2Var.n0 = 0;
                oa2Var.m0 = i14;
                if (view instanceof hod) {
                    oa2Var.j0((hod) view, true);
                    break;
                } else {
                    oa2Var.N.g(oa2Var.X0);
                    break;
                }
            case 17:
                nc2 nc2Var = (nc2) this.c;
                ao aoVar = (ao) this.d;
                int i15 = this.b;
                Editable text = nc2Var.h.getText();
                int spanStart = text.getSpanStart(aoVar);
                int spanEnd = text.getSpanEnd(aoVar);
                int i16 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    nc2Var.h.getText().delete(spanStart, spanEnd);
                    kc2 kc2Var = nc2Var.h;
                    kc2Var.setSelection(Math.min(i15 - i16, kc2Var.getText().length()));
                    break;
                }
                break;
            case 18:
                bp3 bp3Var = (bp3) this.c;
                int i17 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                zp3 zp3Var = bp3Var.n0;
                ArrayList arrayList2 = zp3Var.W1;
                if (arrayList2 != null && i17 >= 0 && i17 < arrayList2.size()) {
                    zp3Var.W1.add(i17, dialog);
                    zp3Var.i0[0].b(true);
                    break;
                }
                break;
            case 19:
                xp3 xp3Var = (xp3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i18 = this.b;
                yp3 yp3Var = xp3Var.h;
                zp3 zp3Var2 = xp3Var.i;
                zp3Var2.X1 = true;
                zp3Var2.getMessagesController().b(0, i18, dialog2.id);
                zp3Var2.X1 = false;
                ArrayList Y0 = zp3Var2.getMessagesController().Y0(0);
                int indexOf = Y0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList Y02 = zp3Var2.getMessagesController().Y0(1);
                    if (!Y02.isEmpty() || indexOf != 1) {
                        zp3Var2.c5(true, true);
                        yp3Var.y.D();
                        yp3Var.b(true);
                        zp3Var2.P2();
                    }
                    if (Y02.isEmpty()) {
                        Y0.remove(0);
                        if (indexOf == 1) {
                            zp3Var2.c5(true, true);
                            yp3Var.b(true);
                            zp3Var2.P2();
                            break;
                        } else {
                            if (!zp3Var2.W1.isEmpty()) {
                                zp3Var2.W1.remove(0);
                            }
                            yp3Var.y.D();
                            yp3Var.b(true);
                            break;
                        }
                    }
                } else {
                    yp3Var.b(false);
                    break;
                }
                break;
            case 20:
                yr3 yr3Var = (yr3) this.c;
                int i19 = this.b;
                String str4 = (String) this.d;
                int i20 = yr3Var.w0;
                yr3Var.r = null;
                if (i19 == yr3Var.h0) {
                    if (yr3Var.n >= 0) {
                        ConnectionsManager.getInstance(i20).cancelRequest(yr3Var.n, true);
                    }
                    hzc hzcVar = new hzc();
                    hzcVar.flags |= 1;
                    hzcVar.hashtag = str4;
                    hzcVar.limit = 3;
                    hzcVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    yr3Var.n = ConnectionsManager.getInstance(i20).sendRequest(hzcVar, new wo7((Object) yr3Var, i19, (Object) str4, (byte) 4));
                    break;
                }
                break;
            case 21:
                int i21 = this.b;
                int[] iArr4 = (int[]) this.c;
                bu3 bu3Var = (bu3) this.d;
                e38 f = e38.f(i21);
                int length = iArr4.length;
                while (b2 < length) {
                    f.n(bu3Var, iArr4[b2]);
                    b2++;
                }
                break;
            case 22:
                cx3 cx3Var = (cx3) this.c;
                vh7 vh7Var = (vh7) this.d;
                int i22 = this.b;
                ArrayList arrayList3 = cx3Var.K;
                TLRPC.Document I0 = vh7Var.I0();
                for (int i23 = 0; i23 < arrayList3.size(); i23++) {
                    TLRPC.Document I02 = ((vh7) arrayList3.get(i23)).I0();
                    if (I02 == null || (I0 != null && I02.id == I0.id)) {
                        arrayList3.remove(i23);
                        cx3Var.getNotificationCenter().k(e38.k5, new Object[0]);
                        if (i22 == 0) {
                            e38.e().k(e38.Y4, 1, qo6.a0("MessageNotFound", null, 2131748191, new Object[0]));
                            break;
                        } else if (i22 == -1) {
                            LaunchActivity.E(2);
                            break;
                        }
                    }
                }
                break;
            case 23:
                y44 y44Var = (y44) this.c;
                fv6 fv6Var = (fv6) this.d;
                int i24 = this.b;
                e eVar = y44Var.T2.l1;
                if (eVar instanceof rx1) {
                    rx1 rx1Var3 = (rx1) eVar;
                    rx1Var3.o6();
                    undoView = rx1Var3.R3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).P;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (fv6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) fv6Var.n(0)).id, Integer.valueOf(i24), 53);
                        break;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(fv6Var.m()), null, null);
                        break;
                    }
                }
                break;
            case 24:
                g84 g84Var = (g84) this.c;
                df[] dfVarArr = (df[]) this.d;
                int i25 = this.b;
                df dfVar = dfVarArr[0];
                if (dfVar != null) {
                    dfVar.setOnCancelListener(new xv0(g84Var, i25, b));
                    dfVarArr[0].show();
                    break;
                }
                break;
            case 25:
                wg wgVar = (wg) this.c;
                int i26 = this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                ((si4) wgVar.c).a(wgVar.b, i26, (ArrayList) wgVar.d);
                if (i26 != -4 && i26 < 0) {
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        Runnable runnable = (Runnable) ni4.g.remove(Long.valueOf(((qi4) obj).c));
                        if (runnable != null) {
                            an.h3(runnable);
                        }
                    }
                    break;
                }
                break;
            case 26:
                ((FfmpegAudioWaveformLoader) this.c).lambda$new$0((String) this.d, this.b);
                break;
            case 27:
                ((FfmpegAudioWaveformLoader) this.c).lambda$receiveChunk$1((short[]) this.d, this.b);
                break;
            case 28:
                int i27 = this.b;
                e eVar2 = (e) this.c;
                qhe qheVar = (qhe) this.d;
                i0d i0dVar = new i0d();
                a4c a4cVar = new a4c();
                i0dVar.chatlist = a4cVar;
                a4cVar.filter_id = i27;
                eVar2.getConnectionsManager().sendRequest(i0dVar, new wo7((Object) eVar2, i27, (Object) qheVar, (byte) 7));
                break;
            default:
                ((View) this.d).postOnAnimation(new f53(this.c, this.b, (byte) 10));
                break;
        }
    }

    public /* synthetic */ ps7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ ps7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ ps7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
