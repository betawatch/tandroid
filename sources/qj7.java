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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qj7(qx qxVar, int i, int[] iArr, int[] iArr2) {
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
                ak7 ak7Var = (ak7) this.c;
                int i = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (e97.b4(message)) {
                        i = 5;
                    } else if (e97.d5(message)) {
                        i = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = ak7Var.b;
                    if (i == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + e97.B0(message)).stepThis().dispose();
                        break;
                    } else if (i == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + e97.I1(ak7Var.currentAccount, message)).stepThis().dispose();
                        break;
                    } else if (i == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + e97.B0(message)).stepThis().dispose();
                        break;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + e97.B0(message)).stepThis().dispose();
                        ak7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + e97.B0(message)).stepThis().dispose();
                        break;
                    }
                } catch (Exception e) {
                    ak7Var.p(e, true);
                    return;
                }
            case 1:
                int i2 = this.b;
                Context context = (Context) this.c;
                ly0[] ly0VarArr = (ly0[]) this.d;
                String str = kh7.s1(i2).n4.k3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                l11.u(context, str);
                ly0VarArr[0].dismiss();
                break;
            case 2:
                int[] iArr = (int[]) this.c;
                int i3 = this.b;
                ed7 ed7Var = (ed7) this.d;
                iArr[0] = i3;
                ed7Var.run();
                break;
            case 3:
                o oVar = (o) this.c;
                String str2 = (String) this.d;
                int i4 = this.b;
                HashMap hashMap = new HashMap(oVar.v0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.v0[0].c.y);
                oVar.X0 = null;
                Utilities.g.b(new zb7((Object) oVar, (Object) arrayList, (Object) hashMap, (Object) str2, i4, (byte) 4));
                break;
            case 4:
                int i5 = this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                kh7.s1(i5).k4(tL_chatInviteJoinResultWebView.users, false);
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
                nt7[] nt7VarArr = (nt7[]) this.d;
                if (iArr3[0] >= 0) {
                    ConnectionsManager.getInstance(i8).cancelRequest(iArr3[0], true);
                    iArr3[0] = -1;
                }
                if (nt7VarArr[0] != null) {
                    rt7.f(i8).n(nt7VarArr[0], 62);
                    nt7VarArr[0] = null;
                    break;
                }
                break;
            case 8:
                q51 q51Var = (q51) this.c;
                q51Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                rt7.f(q51Var.a).k(128, new Object[0]);
                break;
            case 9:
                String str3 = (String) this.c;
                int i9 = this.b;
                ly0[] ly0VarArr2 = (ly0[]) this.d;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse(str3);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                psc.g(LaunchActivity.H1, i9, tL_inputGroupCallSlug, false, null, null);
                ly0VarArr2[0].dismiss();
                break;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                break;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                break;
            case 12:
                bw1 bw1Var = (bw1) this.c;
                int i10 = this.b;
                pz pzVar = (pz) this.d;
                bw1Var.A0.A0(0, i10, null);
                if (!pl.G3(pzVar)) {
                    pzVar.clearFocus();
                    pzVar.requestFocus();
                }
                pl.f3(new op1(pzVar, null == true ? 1 : 0), 100L);
                break;
            case 13:
                fu1 fu1Var = (fu1) this.c;
                em1 em1Var = (em1) this.d;
                int i11 = this.b;
                e97 messageObject = em1Var.getMessageObject();
                bw1 bw1Var2 = fu1Var.a.R;
                bw1Var2.k(i11, messageObject.f1(), true, e97.B0(messageObject.k) == bw1Var2.d7 ? 1 : 0, true, 0);
                break;
            case 14:
                r32 r32Var = (r32) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i12 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    r32Var.N = tL_webViewResultUrl.query_id;
                    r32Var.J.q(i12, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    pl.e3(r32Var.h0);
                    break;
                }
                break;
            case 15:
                pyc.O0(this.b, (hvb) this.d, ((p52) this.c).getContext());
                break;
            case 16:
                o82 o82Var = (o82) this.c;
                int i13 = this.b;
                View view = (View) this.d;
                o82Var.k0 = 0;
                o82Var.j0 = i13;
                if (view instanceof dsb) {
                    o82Var.i0((dsb) view, true);
                    break;
                } else {
                    o82Var.K.g(o82Var.U0);
                    break;
                }
            case 17:
                ha2 ha2Var = (ha2) this.c;
                pm pmVar = (pm) this.d;
                int i14 = this.b;
                Editable text = ha2Var.h.getText();
                int spanStart = text.getSpanStart(pmVar);
                int spanEnd = text.getSpanEnd(pmVar);
                int i15 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    ha2Var.h.getText().delete(spanStart, spanEnd);
                    ea2 ea2Var = ha2Var.h;
                    ea2Var.setSelection(Math.min(i14 - i15, ea2Var.getText().length()));
                    break;
                }
                break;
            case 18:
                tk3 tk3Var = (tk3) this.c;
                int i16 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                rl3 rl3Var = tk3Var.k0;
                ArrayList arrayList2 = rl3Var.T1;
                if (arrayList2 != null && i16 >= 0 && i16 < arrayList2.size()) {
                    rl3Var.T1.add(i16, dialog);
                    rl3Var.f0[0].b(true);
                    break;
                }
                break;
            case 19:
                pl3 pl3Var = (pl3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i17 = this.b;
                ql3 ql3Var = pl3Var.h;
                rl3 rl3Var2 = pl3Var.i;
                rl3Var2.U1 = true;
                rl3Var2.getMessagesController().b(0, i17, dialog2.id);
                rl3Var2.U1 = false;
                ArrayList W0 = rl3Var2.getMessagesController().W0(0);
                int indexOf = W0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList W02 = rl3Var2.getMessagesController().W0(1);
                    if (!W02.isEmpty() || indexOf != 1) {
                        rl3Var2.U4(true, true);
                        ql3Var.y.D();
                        ql3Var.b(true);
                        rl3Var2.I2();
                    }
                    if (W02.isEmpty()) {
                        W0.remove(0);
                        if (indexOf == 1) {
                            rl3Var2.U4(true, true);
                            ql3Var.b(true);
                            rl3Var2.I2();
                            break;
                        } else {
                            if (!rl3Var2.T1.isEmpty()) {
                                rl3Var2.T1.remove(0);
                            }
                            ql3Var.y.D();
                            ql3Var.b(true);
                            break;
                        }
                    }
                } else {
                    ql3Var.b(false);
                    break;
                }
                break;
            case 20:
                z3a z3aVar = (z3a) this.c;
                int i18 = this.b;
                String str4 = (String) this.d;
                int i19 = z3aVar.t0;
                z3aVar.r = null;
                if (i18 == z3aVar.e0) {
                    if (z3aVar.n >= 0) {
                        ConnectionsManager.getInstance(i19).cancelRequest(z3aVar.n, true);
                    }
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    tL_channels_searchPosts.hashtag = str4;
                    tL_channels_searchPosts.limit = 3;
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    z3aVar.n = ConnectionsManager.getInstance(i19).sendRequest(tL_channels_searchPosts, new vf7((Object) z3aVar, i18, (Object) str4, (byte) 4));
                    break;
                }
                break;
            case 21:
                int i20 = this.b;
                int[] iArr4 = (int[]) this.c;
                pp3 pp3Var = (pp3) this.d;
                rt7 f = rt7.f(i20);
                for (int i21 : iArr4) {
                    f.n(pp3Var, i21);
                }
                break;
            case 22:
                os3 os3Var = (os3) this.c;
                e97 e97Var = (e97) this.d;
                int i22 = this.b;
                ArrayList arrayList3 = os3Var.H;
                TLRPC.Document F0 = e97Var.F0();
                for (int i23 = 0; i23 < arrayList3.size(); i23++) {
                    TLRPC.Document F02 = ((e97) arrayList3.get(i23)).F0();
                    if (F02 == null || (F0 != null && F02.id == F0.id)) {
                        arrayList3.remove(i23);
                        os3Var.getNotificationCenter().k(rt7.g5, new Object[0]);
                        if (i22 == 0) {
                            rt7.e().k(rt7.U4, 1, ag6.a0("MessageNotFound", null, 2131748295, new Object[0]));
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
                lm6 lm6Var = (lm6) this.d;
                int i24 = this.b;
                e eVar = e04Var.Q2.i1;
                if (eVar instanceof bw1) {
                    bw1 bw1Var3 = (bw1) eVar;
                    bw1Var3.i6();
                    undoView = bw1Var3.N3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).M;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (lm6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) lm6Var.n(0)).id, Integer.valueOf(i24), 53);
                        break;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(lm6Var.m()), null, null);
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
                fkc fkcVar = (fkc) this.d;
                TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions tL_chatlists_getLeaveChatlistSuggestions = new TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_getLeaveChatlistSuggestions.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = i26;
                eVar2.getConnectionsManager().sendRequest(tL_chatlists_getLeaveChatlistSuggestions, new vf7((Object) eVar2, i26, (Object) fkcVar, (byte) 7));
                break;
            case 28:
                ((View) this.d).postOnAnimation(new en3(this.c, this.b, (byte) 10));
                break;
            default:
                u75 u75Var = (u75) this.c;
                x6d x6dVar = (x6d) this.d;
                int i27 = this.b;
                v75 v75Var = u75Var.c;
                if (v75Var.c(x6dVar, i27)) {
                    v75Var.f("invalid streaming JSON");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qj7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ qj7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ qj7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
