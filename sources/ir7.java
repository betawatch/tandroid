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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ir7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ir7(dy dyVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = dyVar;
        this.b = i;
        this.d = iArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = 5;
        UndoView undoView = null;
        switch (this.a) {
            case 0:
                sr7 sr7Var = (sr7) this.c;
                int i = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (ug7.f4(message)) {
                        i = 5;
                    } else if (ug7.i5(message)) {
                        i = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = sr7Var.b;
                    if (i == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + ug7.B0(message)).stepThis().dispose();
                        break;
                    } else if (i == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + ug7.I1(sr7Var.currentAccount, message)).stepThis().dispose();
                        break;
                    } else if (i == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + ug7.B0(message)).stepThis().dispose();
                        break;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + ug7.B0(message)).stepThis().dispose();
                        sr7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + ug7.B0(message)).stepThis().dispose();
                        break;
                    }
                } catch (Exception e) {
                    sr7Var.p(e, true);
                    return;
                }
            case 1:
                int i2 = this.b;
                Context context = (Context) this.c;
                jz0[] jz0VarArr = (jz0[]) this.d;
                String str = ep7.s1(i2).q4.j3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                l21.u(context, str);
                jz0VarArr[0].dismiss();
                break;
            case 2:
                int[] iArr = (int[]) this.c;
                int i3 = this.b;
                tl7 tl7Var = (tl7) this.d;
                iArr[0] = i3;
                tl7Var.run();
                break;
            case 3:
                o oVar = (o) this.c;
                String str2 = (String) this.d;
                int i4 = this.b;
                HashMap hashMap = new HashMap(oVar.y0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.y0[0].c.y);
                oVar.a1 = null;
                Utilities.g.b(new tj7((Object) oVar, (Object) arrayList, (Object) hashMap, (Object) str2, i4, (byte) 4));
                break;
            case 4:
                int i5 = this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                ep7.s1(i5).k4(tL_chatInviteJoinResultWebView.users, false);
                as0.b(i5).c(-chat.id, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                break;
            case 5:
                o oVar2 = (o) this.c;
                int i6 = this.b;
                uu uuVar = (uu) this.d;
                if (oVar2.M0 == i6 && oVar2.K0 != 0) {
                    ConnectionsManager.getInstance(oVar2.b0).cancelRequest(oVar2.K0, false);
                    oVar2.K0 = 0;
                }
                if (oVar2.R0 == uuVar) {
                    oVar2.R0 = null;
                    break;
                }
                break;
            case 6:
                dy dyVar = (dy) this.c;
                int i7 = this.b;
                int[] iArr2 = (int[]) this.d;
                dyVar.O = i7;
                dyVar.N = iArr2;
                dyVar.Q.d0();
                break;
            case 7:
                int[] iArr3 = (int[]) this.c;
                int i8 = this.b;
                r18[] r18VarArr = (r18[]) this.d;
                if (iArr3[0] >= 0) {
                    ConnectionsManager.getInstance(i8).cancelRequest(iArr3[0], true);
                    iArr3[0] = -1;
                }
                if (r18VarArr[0] != null) {
                    v18.f(i8).n(r18VarArr[0], 62);
                    r18VarArr[0] = null;
                    break;
                }
                break;
            case 8:
                r61 r61Var = (r61) this.c;
                r61Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                v18.f(r61Var.a).k(128, new Object[0]);
                break;
            case 9:
                String str3 = (String) this.c;
                int i9 = this.b;
                jz0[] jz0VarArr2 = (jz0[]) this.d;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse(str3);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                u5d.g(LaunchActivity.L1, i9, tL_inputGroupCallSlug, false, null, null);
                jz0VarArr2[0].dismiss();
                break;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                break;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                break;
            case 12:
                zw1 zw1Var = (zw1) this.c;
                int i10 = this.b;
                g00 g00Var = (g00) this.d;
                zw1Var.D0.C0(0, i10, null);
                if (!cm.H3(g00Var)) {
                    g00Var.clearFocus();
                    g00Var.requestFocus();
                }
                cm.g3(new rq1(g00Var, null == true ? 1 : 0), 100L);
                break;
            case 13:
                cv1 cv1Var = (cv1) this.c;
                hn1 hn1Var = (hn1) this.d;
                int i11 = this.b;
                ug7 messageObject = hn1Var.getMessageObject();
                zw1 zw1Var2 = cv1Var.a.U;
                zw1Var2.l(i11, messageObject.f1(), true, ug7.B0(messageObject.k) == zw1Var2.g7 ? 1 : 0, true, 0);
                break;
            case 14:
                x42 x42Var = (x42) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i12 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    x42Var.Q = tL_webViewResultUrl.query_id;
                    x42Var.M.q(i12, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    cm.f3(x42Var.k0);
                    break;
                }
                break;
            case 15:
                vbd.W0(this.b, (f6c) this.d, ((w62) this.c).getContext());
                break;
            case 16:
                y92 y92Var = (y92) this.c;
                int i13 = this.b;
                View view = (View) this.d;
                y92Var.n0 = 0;
                y92Var.m0 = i13;
                if (view instanceof b3c) {
                    y92Var.i0((b3c) view, true);
                    break;
                } else {
                    y92Var.N.g(y92Var.X0);
                    break;
                }
            case 17:
                ub2 ub2Var = (ub2) this.c;
                cn cnVar = (cn) this.d;
                int i14 = this.b;
                Editable text = ub2Var.h.getText();
                int spanStart = text.getSpanStart(cnVar);
                int spanEnd = text.getSpanEnd(cnVar);
                int i15 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    ub2Var.h.getText().delete(spanStart, spanEnd);
                    rb2 rb2Var = ub2Var.h;
                    rb2Var.setSelection(Math.min(i14 - i15, rb2Var.getText().length()));
                    break;
                }
                break;
            case 18:
                do3 do3Var = (do3) this.c;
                int i16 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                bp3 bp3Var = do3Var.n0;
                ArrayList arrayList2 = bp3Var.W1;
                if (arrayList2 != null && i16 >= 0 && i16 < arrayList2.size()) {
                    bp3Var.W1.add(i16, dialog);
                    bp3Var.i0[0].b(true);
                    break;
                }
                break;
            case 19:
                zo3 zo3Var = (zo3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i17 = this.b;
                ap3 ap3Var = zo3Var.h;
                bp3 bp3Var2 = zo3Var.i;
                bp3Var2.X1 = true;
                bp3Var2.getMessagesController().b(0, i17, dialog2.id);
                bp3Var2.X1 = false;
                ArrayList W0 = bp3Var2.getMessagesController().W0(0);
                int indexOf = W0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList W02 = bp3Var2.getMessagesController().W0(1);
                    if (!W02.isEmpty() || indexOf != 1) {
                        bp3Var2.c5(true, true);
                        ap3Var.y.D();
                        ap3Var.b(true);
                        bp3Var2.P2();
                    }
                    if (W02.isEmpty()) {
                        W0.remove(0);
                        if (indexOf == 1) {
                            bp3Var2.c5(true, true);
                            ap3Var.b(true);
                            bp3Var2.P2();
                            break;
                        } else {
                            if (!bp3Var2.W1.isEmpty()) {
                                bp3Var2.W1.remove(0);
                            }
                            ap3Var.y.D();
                            ap3Var.b(true);
                            break;
                        }
                    }
                } else {
                    ap3Var.b(false);
                    break;
                }
                break;
            case 20:
                ar3 ar3Var = (ar3) this.c;
                int i18 = this.b;
                String str4 = (String) this.d;
                int i19 = ar3Var.w0;
                ar3Var.r = null;
                if (i18 == ar3Var.h0) {
                    if (ar3Var.n >= 0) {
                        ConnectionsManager.getInstance(i19).cancelRequest(ar3Var.n, true);
                    }
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    tL_channels_searchPosts.hashtag = str4;
                    tL_channels_searchPosts.limit = 3;
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    ar3Var.n = ConnectionsManager.getInstance(i19).sendRequest(tL_channels_searchPosts, new qn7((Object) ar3Var, i18, (Object) str4, (byte) 4));
                    break;
                }
                break;
            case 21:
                int i20 = this.b;
                int[] iArr4 = (int[]) this.c;
                at3 at3Var = (at3) this.d;
                v18 f = v18.f(i20);
                for (int i21 : iArr4) {
                    f.n(at3Var, i21);
                }
                break;
            case 22:
                bw3 bw3Var = (bw3) this.c;
                ug7 ug7Var = (ug7) this.d;
                int i22 = this.b;
                ArrayList arrayList3 = bw3Var.K;
                TLRPC.Document F0 = ug7Var.F0();
                for (int i23 = 0; i23 < arrayList3.size(); i23++) {
                    TLRPC.Document F02 = ((ug7) arrayList3.get(i23)).F0();
                    if (F02 == null || (F0 != null && F02.id == F0.id)) {
                        arrayList3.remove(i23);
                        bw3Var.getNotificationCenter().k(v18.g5, new Object[0]);
                        if (i22 == 0) {
                            v18.e().k(v18.U4, 1, on6.a0("MessageNotFound", null, 2131748234, new Object[0]));
                            break;
                        } else if (i22 == -1) {
                            LaunchActivity.E(2);
                            break;
                        }
                    }
                }
                break;
            case 23:
                x34 x34Var = (x34) this.c;
                cu6 cu6Var = (cu6) this.d;
                int i24 = this.b;
                e eVar = x34Var.T2.l1;
                if (eVar instanceof zw1) {
                    zw1 zw1Var3 = (zw1) eVar;
                    zw1Var3.o6();
                    undoView = zw1Var3.Q3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).P;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (cu6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) cu6Var.n(0)).id, Integer.valueOf(i24), 53);
                        break;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(cu6Var.m()), null, null);
                        break;
                    }
                }
                break;
            case 24:
                f74 f74Var = (f74) this.c;
                ee[] eeVarArr = (ee[]) this.d;
                int i25 = this.b;
                ee eeVar = eeVarArr[0];
                if (eeVar != null) {
                    eeVar.setOnCancelListener(new dv0(f74Var, i25, b));
                    eeVarArr[0].show();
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
                yvc yvcVar = (yvc) this.d;
                TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions tL_chatlists_getLeaveChatlistSuggestions = new TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_getLeaveChatlistSuggestions.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = i26;
                eVar2.getConnectionsManager().sendRequest(tL_chatlists_getLeaveChatlistSuggestions, new qn7((Object) eVar2, i26, (Object) yvcVar, (byte) 7));
                break;
            case 28:
                ((View) this.d).postOnAnimation(new k43(this.c, this.b, (byte) 11));
                break;
            default:
                oe5 oe5Var = (oe5) this.c;
                ekd ekdVar = (ekd) this.d;
                int i27 = this.b;
                pe5 pe5Var = oe5Var.c;
                if (pe5Var.c(ekdVar, i27)) {
                    pe5Var.f("invalid streaming JSON");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ir7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ ir7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ ir7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
