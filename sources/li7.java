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
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class li7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ li7(cx cxVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = cxVar;
        this.b = i;
        this.d = iArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = 5;
        byte b2 = 9;
        UndoView undoView = null;
        switch (this.a) {
            case 0:
                vi7 vi7Var = (vi7) this.c;
                int i = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (z77.a4(message)) {
                        i = 5;
                    } else if (z77.c5(message)) {
                        i = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = vi7Var.b;
                    if (i == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + z77.B0(message)).stepThis().dispose();
                        break;
                    } else if (i == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + z77.H1(vi7Var.currentAccount, message)).stepThis().dispose();
                        break;
                    } else if (i == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + z77.B0(message)).stepThis().dispose();
                        break;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + z77.B0(message)).stepThis().dispose();
                        vi7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + z77.B0(message)).stepThis().dispose();
                        break;
                    }
                } catch (Exception e) {
                    vi7Var.p(e, true);
                    return;
                }
            case 1:
                int i2 = this.b;
                Context context = (Context) this.c;
                yx0[] yx0VarArr = (yx0[]) this.d;
                String str = fg7.s1(i2).l4.i3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                y01.u(context, str);
                yx0VarArr[0].dismiss();
                break;
            case 2:
                int[] iArr = (int[]) this.c;
                int i3 = this.b;
                yc7 yc7Var = (yc7) this.d;
                iArr[0] = i3;
                yc7Var.run();
                break;
            case 3:
                o oVar = (o) this.c;
                String str2 = (String) this.d;
                int i4 = this.b;
                HashMap hashMap = new HashMap(oVar.v0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.v0[0].c.y);
                oVar.X0 = null;
                Utilities.g.c(new va7((Object) oVar, (Object) arrayList, (Object) hashMap, (Object) str2, i4, (byte) 4));
                break;
            case 4:
                int i5 = this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                fg7.s1(i5).j4(tL_chatInviteJoinResultWebView.users, false);
                mq0.b(i5).c(-chat.id, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                break;
            case 5:
                o oVar2 = (o) this.c;
                int i6 = this.b;
                ut utVar = (ut) this.d;
                if (oVar2.J0 == i6 && oVar2.H0 != 0) {
                    ConnectionsManager.getInstance(oVar2.Y).cancelRequest(oVar2.H0, false);
                    oVar2.H0 = 0;
                }
                if (oVar2.O0 == utVar) {
                    oVar2.O0 = null;
                    break;
                }
                break;
            case 6:
                cx cxVar = (cx) this.c;
                int i7 = this.b;
                int[] iArr2 = (int[]) this.d;
                cxVar.L = i7;
                cxVar.K = iArr2;
                cxVar.N.d0();
                break;
            case 7:
                int[] iArr3 = (int[]) this.c;
                int i8 = this.b;
                kr7[] kr7VarArr = (kr7[]) this.d;
                if (iArr3[0] >= 0) {
                    ConnectionsManager.getInstance(i8).cancelRequest(iArr3[0], true);
                    iArr3[0] = -1;
                }
                if (kr7VarArr[0] != null) {
                    or7.f(i8).n(kr7VarArr[0], 60);
                    kr7VarArr[0] = null;
                    break;
                }
                break;
            case 8:
                d51 d51Var = (d51) this.c;
                d51Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                or7.f(d51Var.a).k(or7.J1, new Object[0]);
                break;
            case 9:
                String str3 = (String) this.c;
                int i9 = this.b;
                yx0[] yx0VarArr2 = (yx0[]) this.d;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse(str3);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                gqc.g(LaunchActivity.H1, i9, tL_inputGroupCallSlug, false, null, null);
                yx0VarArr2[0].dismiss();
                break;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                break;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                break;
            case 12:
                ov1 ov1Var = (ov1) this.c;
                int i10 = this.b;
                bz bzVar = (bz) this.d;
                ov1Var.A0.A0(0, i10, null);
                if (!gl.F3(bzVar)) {
                    bzVar.clearFocus();
                    bzVar.requestFocus();
                }
                gl.e3(new zo1(bzVar, null == true ? 1 : 0), 100L);
                break;
            case 13:
                st1 st1Var = (st1) this.c;
                rl1 rl1Var = (rl1) this.d;
                int i11 = this.b;
                z77 messageObject = rl1Var.getMessageObject();
                ov1 ov1Var2 = st1Var.a.R;
                ov1Var2.K(i11, messageObject.e1(), z77.B0(messageObject.k) == ov1Var2.d7 ? 1 : 0, 0, true, true);
                break;
            case 14:
                e32 e32Var = (e32) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i12 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    e32Var.N = tL_webViewResultUrl.query_id;
                    e32Var.J.q(i12, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    gl.d3(e32Var.h0);
                    break;
                }
                break;
            case 15:
                dwc.O0(this.b, (atb) this.d, ((c52) this.c).getContext());
                break;
            case 16:
                b82 b82Var = (b82) this.c;
                int i13 = this.b;
                View view = (View) this.d;
                b82Var.k0 = 0;
                b82Var.j0 = i13;
                if (view instanceof xpb) {
                    b82Var.i0((xpb) view, true);
                    break;
                } else {
                    b82Var.K.g(b82Var.U0);
                    break;
                }
            case 17:
                u92 u92Var = (u92) this.c;
                gm gmVar = (gm) this.d;
                int i14 = this.b;
                Editable text = u92Var.h.getText();
                int spanStart = text.getSpanStart(gmVar);
                int spanEnd = text.getSpanEnd(gmVar);
                int i15 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    u92Var.h.getText().delete(spanStart, spanEnd);
                    r92 r92Var = u92Var.h;
                    r92Var.setSelection(Math.min(i14 - i15, r92Var.getText().length()));
                    break;
                }
                break;
            case 18:
                ak3 ak3Var = (ak3) this.c;
                int i16 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                yk3 yk3Var = ak3Var.k0;
                ArrayList arrayList2 = yk3Var.T1;
                if (arrayList2 != null && i16 >= 0 && i16 < arrayList2.size()) {
                    yk3Var.T1.add(i16, dialog);
                    yk3Var.f0[0].b(true);
                    break;
                }
                break;
            case 19:
                wk3 wk3Var = (wk3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i17 = this.b;
                xk3 xk3Var = wk3Var.h;
                yk3 yk3Var2 = wk3Var.i;
                yk3Var2.U1 = true;
                yk3Var2.getMessagesController().b(0, i17, dialog2.id);
                yk3Var2.U1 = false;
                ArrayList W0 = yk3Var2.getMessagesController().W0(0);
                int indexOf = W0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList W02 = yk3Var2.getMessagesController().W0(1);
                    if (!W02.isEmpty() || indexOf != 1) {
                        yk3Var2.U4(true, true);
                        xk3Var.y.D();
                        xk3Var.b(true);
                        yk3Var2.I2();
                    }
                    if (W02.isEmpty()) {
                        W0.remove(0);
                        if (indexOf == 1) {
                            yk3Var2.U4(true, true);
                            xk3Var.b(true);
                            yk3Var2.I2();
                            break;
                        } else {
                            if (!yk3Var2.T1.isEmpty()) {
                                yk3Var2.T1.remove(0);
                            }
                            xk3Var.y.D();
                            xk3Var.b(true);
                            break;
                        }
                    }
                } else {
                    xk3Var.b(false);
                    break;
                }
                break;
            case 20:
                c2a c2aVar = (c2a) this.c;
                int i18 = this.b;
                String str4 = (String) this.d;
                int i19 = c2aVar.t0;
                c2aVar.r = null;
                if (i18 == c2aVar.e0) {
                    if (c2aVar.n >= 0) {
                        ConnectionsManager.getInstance(i19).cancelRequest(c2aVar.n, true);
                    }
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    tL_channels_searchPosts.hashtag = str4;
                    tL_channels_searchPosts.limit = 3;
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    c2aVar.n = ConnectionsManager.getInstance(i19).sendRequest(tL_channels_searchPosts, new se7((Object) c2aVar, i18, (Object) str4, (byte) 4));
                    break;
                }
                break;
            case 21:
                int i20 = this.b;
                int[] iArr4 = (int[]) this.c;
                uo3 uo3Var = (uo3) this.d;
                or7 f = or7.f(i20);
                for (int i21 : iArr4) {
                    f.n(uo3Var, i21);
                }
                break;
            case 22:
                sr3 sr3Var = (sr3) this.c;
                z77 z77Var = (z77) this.d;
                int i22 = this.b;
                ArrayList arrayList3 = sr3Var.H;
                TLRPC.Document F0 = z77Var.F0();
                for (int i23 = 0; i23 < arrayList3.size(); i23++) {
                    TLRPC.Document F02 = ((z77) arrayList3.get(i23)).F0();
                    if (F02 == null || (F0 != null && F02.id == F0.id)) {
                        arrayList3.remove(i23);
                        sr3Var.getNotificationCenter().k(or7.e5, new Object[0]);
                        if (i22 == 0) {
                            or7.e().k(or7.S4, 1, ue6.a0("MessageNotFound", null, 2131748295, new Object[0]));
                            break;
                        } else if (i22 == -1) {
                            LaunchActivity.E(2);
                            break;
                        }
                    }
                }
                break;
            case 23:
                iz3 iz3Var = (iz3) this.c;
                fl6 fl6Var = (fl6) this.d;
                int i24 = this.b;
                e eVar = iz3Var.Q2.i1;
                if (eVar instanceof ov1) {
                    ov1 ov1Var3 = (ov1) eVar;
                    ov1Var3.i6();
                    undoView = ov1Var3.N3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).M;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (fl6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) fl6Var.n(0)).id, Integer.valueOf(i24), 53);
                        break;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(fl6Var.m()), null, null);
                        break;
                    }
                }
                break;
            case 24:
                t24 t24Var = (t24) this.c;
                hd[] hdVarArr = (hd[]) this.d;
                int i25 = this.b;
                hd hdVar = hdVarArr[0];
                if (hdVar != null) {
                    hdVar.setOnCancelListener(new st0(t24Var, i25, b));
                    hdVarArr[0].show();
                    break;
                }
                break;
            case 25:
                ((FfmpegAudioWaveformLoader) this.c).lambda$new$0((String) this.d, this.b);
                break;
            case 26:
                ((FfmpegAudioWaveformLoader) this.c).lambda$receiveChunk$1((short[]) this.d, this.b);
                break;
            case 27:
                int i26 = this.b;
                e eVar2 = (e) this.c;
                vhc vhcVar = (vhc) this.d;
                TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions tL_chatlists_getLeaveChatlistSuggestions = new TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_getLeaveChatlistSuggestions.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = i26;
                eVar2.getConnectionsManager().sendRequest(tL_chatlists_getLeaveChatlistSuggestions, new se7((Object) eVar2, i26, (Object) vhcVar, (byte) 7));
                break;
            case 28:
                ((View) this.d).postOnAnimation(new lm3((r24) this.c, this.b, b2));
                break;
            default:
                q65 q65Var = (q65) this.c;
                k4d k4dVar = (k4d) this.d;
                int i27 = this.b;
                r65 r65Var = q65Var.c;
                if (r65Var.c(k4dVar, i27)) {
                    r65Var.f("invalid streaming JSON");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ li7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ li7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ li7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
