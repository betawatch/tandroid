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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ig7(dx dxVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = dxVar;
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
                rg7 rg7Var = (rg7) this.c;
                int i = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (y57.a4(message)) {
                        i = 5;
                    } else if (y57.c5(message)) {
                        i = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = rg7Var.b;
                    if (i == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + y57.B0(message)).stepThis().dispose();
                        break;
                    } else if (i == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + y57.H1(rg7Var.currentAccount, message)).stepThis().dispose();
                        break;
                    } else if (i == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + y57.B0(message)).stepThis().dispose();
                        break;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + y57.B0(message)).stepThis().dispose();
                        rg7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + y57.B0(message)).stepThis().dispose();
                        break;
                    }
                } catch (Exception e) {
                    rg7Var.p(e, true);
                    return;
                }
            case 1:
                int i2 = this.b;
                Context context = (Context) this.c;
                nx0[] nx0VarArr = (nx0[]) this.d;
                String str = ce7.s1(i2).l4.h3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                n01.u(context, str);
                nx0VarArr[0].dismiss();
                break;
            case 2:
                int[] iArr = (int[]) this.c;
                int i3 = this.b;
                va7 va7Var = (va7) this.d;
                iArr[0] = i3;
                va7Var.run();
                break;
            case 3:
                o oVar = (o) this.c;
                String str2 = (String) this.d;
                int i4 = this.b;
                HashMap hashMap = new HashMap(oVar.v0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.v0[0].c.y);
                oVar.X0 = null;
                Utilities.g.c(new s87((Object) oVar, (Object) arrayList, (Object) hashMap, (Object) str2, i4, (byte) 4));
                break;
            case 4:
                int i5 = this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                ce7.s1(i5).j4(tL_chatInviteJoinResultWebView.users, false);
                bq0.b(i5).c(-chat.id, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                break;
            case 5:
                o oVar2 = (o) this.c;
                int i6 = this.b;
                vt vtVar = (vt) this.d;
                if (oVar2.J0 == i6 && oVar2.H0 != 0) {
                    ConnectionsManager.getInstance(oVar2.Y).cancelRequest(oVar2.H0, false);
                    oVar2.H0 = 0;
                }
                if (oVar2.O0 == vtVar) {
                    oVar2.O0 = null;
                    break;
                }
                break;
            case 6:
                dx dxVar = (dx) this.c;
                int i7 = this.b;
                int[] iArr2 = (int[]) this.d;
                dxVar.L = i7;
                dxVar.K = iArr2;
                dxVar.N.d0();
                break;
            case 7:
                int[] iArr3 = (int[]) this.c;
                int i8 = this.b;
                ap7[] ap7VarArr = (ap7[]) this.d;
                if (iArr3[0] >= 0) {
                    ConnectionsManager.getInstance(i8).cancelRequest(iArr3[0], true);
                    iArr3[0] = -1;
                }
                if (ap7VarArr[0] != null) {
                    ep7.f(i8).n(ap7VarArr[0], 60);
                    ap7VarArr[0] = null;
                    break;
                }
                break;
            case 8:
                s41 s41Var = (s41) this.c;
                s41Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                ep7.f(s41Var.a).k(ep7.J1, new Object[0]);
                break;
            case 9:
                String str3 = (String) this.c;
                int i9 = this.b;
                nx0[] nx0VarArr2 = (nx0[]) this.d;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse(str3);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                pnc.g(LaunchActivity.H1, i9, tL_inputGroupCallSlug, false, null, null);
                nx0VarArr2[0].dismiss();
                break;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                break;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                break;
            case 12:
                cv1 cv1Var = (cv1) this.c;
                int i10 = this.b;
                py pyVar = (py) this.d;
                cv1Var.A0.z0(0, i10, null);
                if (!gl.F3(pyVar)) {
                    pyVar.clearFocus();
                    pyVar.requestFocus();
                }
                gl.e3(new no1(pyVar, null == true ? 1 : 0), 100L);
                break;
            case 13:
                gt1 gt1Var = (gt1) this.c;
                fl1 fl1Var = (fl1) this.d;
                int i11 = this.b;
                y57 messageObject = fl1Var.getMessageObject();
                cv1 cv1Var2 = gt1Var.a.R;
                cv1Var2.I(i11, messageObject.e1(), y57.B0(messageObject.k) == cv1Var2.d7 ? 1 : 0, 0, true, true);
                break;
            case 14:
                o22 o22Var = (o22) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i12 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    o22Var.y = tL_webViewResultUrl.query_id;
                    o22Var.n.q(i12, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    gl.d3(o22Var.V);
                    break;
                }
                break;
            case 15:
                otc.K0(this.b, (kqb) this.d, ((m42) this.c).getContext());
                break;
            case 16:
                g72 g72Var = (g72) this.c;
                int i13 = this.b;
                View view = (View) this.d;
                g72Var.W = 0;
                g72Var.V = i13;
                if (view instanceof hnb) {
                    g72Var.T((hnb) view, true);
                    break;
                } else {
                    g72Var.r.g(g72Var.J0);
                    break;
                }
            case 17:
                z82 z82Var = (z82) this.c;
                gm gmVar = (gm) this.d;
                int i14 = this.b;
                Editable text = z82Var.h.getText();
                int spanStart = text.getSpanStart(gmVar);
                int spanEnd = text.getSpanEnd(gmVar);
                int i15 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    z82Var.h.getText().delete(spanStart, spanEnd);
                    w82 w82Var = z82Var.h;
                    w82Var.setSelection(Math.min(i14 - i15, w82Var.getText().length()));
                    break;
                }
                break;
            case 18:
                ej3 ej3Var = (ej3) this.c;
                int i16 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                dk3 dk3Var = ej3Var.k0;
                ArrayList arrayList2 = dk3Var.T1;
                if (arrayList2 != null && i16 >= 0 && i16 < arrayList2.size()) {
                    dk3Var.T1.add(i16, dialog);
                    dk3Var.f0[0].b(true);
                    break;
                }
                break;
            case 19:
                bk3 bk3Var = (bk3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i17 = this.b;
                ck3 ck3Var = bk3Var.h;
                dk3 dk3Var2 = bk3Var.i;
                dk3Var2.U1 = true;
                dk3Var2.getMessagesController().b(0, i17, dialog2.id);
                dk3Var2.U1 = false;
                ArrayList W0 = dk3Var2.getMessagesController().W0(0);
                int indexOf = W0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList W02 = dk3Var2.getMessagesController().W0(1);
                    if (!W02.isEmpty() || indexOf != 1) {
                        dk3Var2.T4(true, true);
                        ck3Var.y.D();
                        ck3Var.b(true);
                        dk3Var2.H2();
                    }
                    if (W02.isEmpty()) {
                        W0.remove(0);
                        if (indexOf == 1) {
                            dk3Var2.T4(true, true);
                            ck3Var.b(true);
                            dk3Var2.H2();
                            break;
                        } else {
                            if (!dk3Var2.T1.isEmpty()) {
                                dk3Var2.T1.remove(0);
                            }
                            ck3Var.y.D();
                            ck3Var.b(true);
                            break;
                        }
                    }
                } else {
                    ck3Var.b(false);
                    break;
                }
                break;
            case 20:
                sz9 sz9Var = (sz9) this.c;
                int i18 = this.b;
                String str4 = (String) this.d;
                int i19 = sz9Var.t0;
                sz9Var.r = null;
                if (i18 == sz9Var.e0) {
                    if (sz9Var.n >= 0) {
                        ConnectionsManager.getInstance(i19).cancelRequest(sz9Var.n, true);
                    }
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    tL_channels_searchPosts.hashtag = str4;
                    tL_channels_searchPosts.limit = 3;
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    sz9Var.n = ConnectionsManager.getInstance(i19).sendRequest(tL_channels_searchPosts, new pc7((Object) sz9Var, i18, (Object) str4, (byte) 4));
                    break;
                }
                break;
            case 21:
                int i20 = this.b;
                int[] iArr4 = (int[]) this.c;
                yn3 yn3Var = (yn3) this.d;
                ep7 f = ep7.f(i20);
                for (int i21 : iArr4) {
                    f.n(yn3Var, i21);
                }
                break;
            case 22:
                vq3 vq3Var = (vq3) this.c;
                y57 y57Var = (y57) this.d;
                int i22 = this.b;
                ArrayList arrayList3 = vq3Var.H;
                TLRPC.Document F0 = y57Var.F0();
                for (int i23 = 0; i23 < arrayList3.size(); i23++) {
                    TLRPC.Document F02 = ((y57) arrayList3.get(i23)).F0();
                    if (F02 == null || (F0 != null && F02.id == F0.id)) {
                        arrayList3.remove(i23);
                        vq3Var.getNotificationCenter().k(ep7.e5, new Object[0]);
                        if (i22 == 0) {
                            ep7.e().k(ep7.S4, 1, sc6.a0("MessageNotFound", null, 2131748298, new Object[0]));
                            break;
                        } else if (i22 == -1) {
                            LaunchActivity.F(2);
                            break;
                        }
                    }
                }
                break;
            case 23:
                jy3 jy3Var = (jy3) this.c;
                ej6 ej6Var = (ej6) this.d;
                int i24 = this.b;
                e eVar = jy3Var.U2.m1;
                if (eVar instanceof cv1) {
                    cv1 cv1Var3 = (cv1) eVar;
                    cv1Var3.h6();
                    undoView = cv1Var3.N3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).M;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (ej6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) ej6Var.n(0)).id, Integer.valueOf(i24), 53);
                        break;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(ej6Var.m()), null, null);
                        break;
                    }
                }
                break;
            case 24:
                u14 u14Var = (u14) this.c;
                hd[] hdVarArr = (hd[]) this.d;
                int i25 = this.b;
                hd hdVar = hdVarArr[0];
                if (hdVar != null) {
                    hdVar.setOnCancelListener(new gt0(u14Var, i25, b));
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
                gfc gfcVar = (gfc) this.d;
                TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions tL_chatlists_getLeaveChatlistSuggestions = new TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_getLeaveChatlistSuggestions.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = i26;
                eVar2.getConnectionsManager().sendRequest(tL_chatlists_getLeaveChatlistSuggestions, new pc7((Object) eVar2, i26, (Object) gfcVar, (byte) 7));
                break;
            case 28:
                ((View) this.d).postOnAnimation(new rl3((s14) this.c, this.b, b2));
                break;
            default:
                p45 p45Var = (p45) this.c;
                o1d o1dVar = (o1d) this.d;
                int i27 = this.b;
                q45 q45Var = p45Var.c;
                if (q45Var.c(o1dVar, i27)) {
                    q45Var.f("invalid streaming JSON");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ig7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ ig7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ ig7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
