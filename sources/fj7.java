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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fj7(qx qxVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = qxVar;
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
                pj7 pj7Var = (pj7) this.c;
                int i = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (u87.b4(message)) {
                        i = 5;
                    } else if (u87.d5(message)) {
                        i = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = pj7Var.b;
                    if (i == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + u87.B0(message)).stepThis().dispose();
                        break;
                    } else if (i == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + u87.I1(pj7Var.currentAccount, message)).stepThis().dispose();
                        break;
                    } else if (i == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + u87.B0(message)).stepThis().dispose();
                        break;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + u87.B0(message)).stepThis().dispose();
                        pj7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + u87.B0(message)).stepThis().dispose();
                        break;
                    }
                } catch (Exception e) {
                    pj7Var.p(e, true);
                    return;
                }
            case 1:
                int i2 = this.b;
                Context context = (Context) this.c;
                ly0[] ly0VarArr = (ly0[]) this.d;
                String str = ah7.s1(i2).n4.j3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                l11.u(context, str);
                ly0VarArr[0].dismiss();
                break;
            case 2:
                int[] iArr = (int[]) this.c;
                int i3 = this.b;
                dd7 dd7Var = (dd7) this.d;
                iArr[0] = i3;
                dd7Var.run();
                break;
            case 3:
                o oVar = (o) this.c;
                String str2 = (String) this.d;
                int i4 = this.b;
                HashMap hashMap = new HashMap(oVar.v0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.v0[0].c.y);
                oVar.X0 = null;
                Utilities.g.b(new ob7((Object) oVar, (Object) arrayList, (Object) hashMap, (Object) str2, i4, (byte) 4));
                break;
            case 4:
                int i5 = this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                ah7.s1(i5).k4(tL_chatInviteJoinResultWebView.users, false);
                zq0.b(i5).c(-chat.id, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                break;
            case 5:
                o oVar2 = (o) this.c;
                int i6 = this.b;
                iu iuVar = (iu) this.d;
                if (oVar2.J0 == i6 && oVar2.H0 != 0) {
                    ConnectionsManager.getInstance(oVar2.Y).cancelRequest(oVar2.H0, false);
                    oVar2.H0 = 0;
                }
                if (oVar2.O0 == iuVar) {
                    oVar2.O0 = null;
                    break;
                }
                break;
            case 6:
                qx qxVar = (qx) this.c;
                int i7 = this.b;
                int[] iArr2 = (int[]) this.d;
                qxVar.L = i7;
                qxVar.K = iArr2;
                qxVar.N.d0();
                break;
            case 7:
                int[] iArr3 = (int[]) this.c;
                int i8 = this.b;
                as7[] as7VarArr = (as7[]) this.d;
                if (iArr3[0] >= 0) {
                    ConnectionsManager.getInstance(i8).cancelRequest(iArr3[0], true);
                    iArr3[0] = -1;
                }
                if (as7VarArr[0] != null) {
                    es7.f(i8).n(as7VarArr[0], 60);
                    as7VarArr[0] = null;
                    break;
                }
                break;
            case 8:
                q51 q51Var = (q51) this.c;
                q51Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                es7.f(q51Var.a).k(es7.J1, new Object[0]);
                break;
            case 9:
                String str3 = (String) this.c;
                int i9 = this.b;
                ly0[] ly0VarArr2 = (ly0[]) this.d;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse(str3);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                brc.g(LaunchActivity.H1, i9, tL_inputGroupCallSlug, false, null, null);
                ly0VarArr2[0].dismiss();
                break;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                break;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                break;
            case 12:
                cw1 cw1Var = (cw1) this.c;
                int i10 = this.b;
                pz pzVar = (pz) this.d;
                cw1Var.A0.A0(0, i10, null);
                if (!pl.G3(pzVar)) {
                    pzVar.clearFocus();
                    pzVar.requestFocus();
                }
                pl.f3(new qp1(pzVar, null == true ? 1 : 0), 100L);
                break;
            case 13:
                gu1 gu1Var = (gu1) this.c;
                fm1 fm1Var = (fm1) this.d;
                int i11 = this.b;
                u87 messageObject = fm1Var.getMessageObject();
                cw1 cw1Var2 = gu1Var.a.R;
                cw1Var2.k(i11, messageObject.f1(), true, u87.B0(messageObject.k) == cw1Var2.d7 ? 1 : 0, true, 0);
                break;
            case 14:
                s32 s32Var = (s32) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i12 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    s32Var.N = tL_webViewResultUrl.query_id;
                    s32Var.J.q(i12, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    pl.e3(s32Var.h0);
                    break;
                }
                break;
            case 15:
                ywc.O0(this.b, (stb) this.d, ((q52) this.c).getContext());
                break;
            case 16:
                p82 p82Var = (p82) this.c;
                int i13 = this.b;
                View view = (View) this.d;
                p82Var.k0 = 0;
                p82Var.j0 = i13;
                if (view instanceof qqb) {
                    p82Var.i0((qqb) view, true);
                    break;
                } else {
                    p82Var.K.g(p82Var.U0);
                    break;
                }
            case 17:
                ia2 ia2Var = (ia2) this.c;
                pm pmVar = (pm) this.d;
                int i14 = this.b;
                Editable text = ia2Var.h.getText();
                int spanStart = text.getSpanStart(pmVar);
                int spanEnd = text.getSpanEnd(pmVar);
                int i15 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    ia2Var.h.getText().delete(spanStart, spanEnd);
                    fa2 fa2Var = ia2Var.h;
                    fa2Var.setSelection(Math.min(i14 - i15, fa2Var.getText().length()));
                    break;
                }
                break;
            case 18:
                uk3 uk3Var = (uk3) this.c;
                int i16 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                sl3 sl3Var = uk3Var.k0;
                ArrayList arrayList2 = sl3Var.T1;
                if (arrayList2 != null && i16 >= 0 && i16 < arrayList2.size()) {
                    sl3Var.T1.add(i16, dialog);
                    sl3Var.f0[0].b(true);
                    break;
                }
                break;
            case 19:
                ql3 ql3Var = (ql3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i17 = this.b;
                rl3 rl3Var = ql3Var.h;
                sl3 sl3Var2 = ql3Var.i;
                sl3Var2.U1 = true;
                sl3Var2.getMessagesController().b(0, i17, dialog2.id);
                sl3Var2.U1 = false;
                ArrayList W0 = sl3Var2.getMessagesController().W0(0);
                int indexOf = W0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList W02 = sl3Var2.getMessagesController().W0(1);
                    if (!W02.isEmpty() || indexOf != 1) {
                        sl3Var2.U4(true, true);
                        rl3Var.y.D();
                        rl3Var.b(true);
                        sl3Var2.I2();
                    }
                    if (W02.isEmpty()) {
                        W0.remove(0);
                        if (indexOf == 1) {
                            sl3Var2.U4(true, true);
                            rl3Var.b(true);
                            sl3Var2.I2();
                            break;
                        } else {
                            if (!sl3Var2.T1.isEmpty()) {
                                sl3Var2.T1.remove(0);
                            }
                            rl3Var.y.D();
                            rl3Var.b(true);
                            break;
                        }
                    }
                } else {
                    rl3Var.b(false);
                    break;
                }
                break;
            case 20:
                s2a s2aVar = (s2a) this.c;
                int i18 = this.b;
                String str4 = (String) this.d;
                int i19 = s2aVar.t0;
                s2aVar.r = null;
                if (i18 == s2aVar.e0) {
                    if (s2aVar.n >= 0) {
                        ConnectionsManager.getInstance(i19).cancelRequest(s2aVar.n, true);
                    }
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    tL_channels_searchPosts.hashtag = str4;
                    tL_channels_searchPosts.limit = 3;
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    s2aVar.n = ConnectionsManager.getInstance(i19).sendRequest(tL_channels_searchPosts, new mf7((Object) s2aVar, i18, (Object) str4, (byte) 4));
                    break;
                }
                break;
            case 21:
                int i20 = this.b;
                int[] iArr4 = (int[]) this.c;
                pp3 pp3Var = (pp3) this.d;
                es7 f = es7.f(i20);
                for (int i21 : iArr4) {
                    f.n(pp3Var, i21);
                }
                break;
            case 22:
                ns3 ns3Var = (ns3) this.c;
                u87 u87Var = (u87) this.d;
                int i22 = this.b;
                ArrayList arrayList3 = ns3Var.H;
                TLRPC.Document F0 = u87Var.F0();
                for (int i23 = 0; i23 < arrayList3.size(); i23++) {
                    TLRPC.Document F02 = ((u87) arrayList3.get(i23)).F0();
                    if (F02 == null || (F0 != null && F02.id == F0.id)) {
                        arrayList3.remove(i23);
                        ns3Var.getNotificationCenter().k(es7.e5, new Object[0]);
                        if (i22 == 0) {
                            es7.e().k(es7.S4, 1, qf6.a0("MessageNotFound", null, 2131748295, new Object[0]));
                            break;
                        } else if (i22 == -1) {
                            LaunchActivity.E(2);
                            break;
                        }
                    }
                }
                break;
            case 23:
                e04 e04Var = (e04) this.c;
                bm6 bm6Var = (bm6) this.d;
                int i24 = this.b;
                e eVar = e04Var.Q2.i1;
                if (eVar instanceof cw1) {
                    cw1 cw1Var3 = (cw1) eVar;
                    cw1Var3.i6();
                    undoView = cw1Var3.N3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).M;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (bm6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) bm6Var.n(0)).id, Integer.valueOf(i24), 53);
                        break;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(bm6Var.m()), null, null);
                        break;
                    }
                }
                break;
            case 24:
                p34 p34Var = (p34) this.c;
                qd[] qdVarArr = (qd[]) this.d;
                int i25 = this.b;
                qd qdVar = qdVarArr[0];
                if (qdVar != null) {
                    qdVar.setOnCancelListener(new fu0(p34Var, i25, b));
                    qdVarArr[0].show();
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
                qic qicVar = (qic) this.d;
                TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions tL_chatlists_getLeaveChatlistSuggestions = new TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_getLeaveChatlistSuggestions.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = i26;
                eVar2.getConnectionsManager().sendRequest(tL_chatlists_getLeaveChatlistSuggestions, new mf7((Object) eVar2, i26, (Object) qicVar, (byte) 7));
                break;
            case 28:
                ((View) this.d).postOnAnimation(new fn3(this.c, this.b, (byte) 10));
                break;
            default:
                m75 m75Var = (m75) this.c;
                i5d i5dVar = (i5d) this.d;
                int i27 = this.b;
                n75 n75Var = m75Var.c;
                if (n75Var.c(i5dVar, i27)) {
                    n75Var.f("invalid streaming JSON");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ fj7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ fj7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ fj7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
