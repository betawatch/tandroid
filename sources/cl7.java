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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class cl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cl7(ay ayVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = ayVar;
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
                ml7 ml7Var = (ml7) this.c;
                int i = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (pa7.b4(message)) {
                        i = 5;
                    } else if (pa7.d5(message)) {
                        i = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = ml7Var.b;
                    if (i == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + pa7.B0(message)).stepThis().dispose();
                        break;
                    } else if (i == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + pa7.I1(ml7Var.currentAccount, message)).stepThis().dispose();
                        break;
                    } else if (i == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + pa7.B0(message)).stepThis().dispose();
                        break;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + pa7.B0(message)).stepThis().dispose();
                        ml7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + pa7.B0(message)).stepThis().dispose();
                        break;
                    }
                } catch (Exception e) {
                    ml7Var.p(e, true);
                    return;
                }
            case 1:
                int i2 = this.b;
                Context context = (Context) this.c;
                vy0[] vy0VarArr = (vy0[]) this.d;
                String str = xi7.s1(i2).n4.k3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                v11.u(context, str);
                vy0VarArr[0].dismiss();
                break;
            case 2:
                int[] iArr = (int[]) this.c;
                int i3 = this.b;
                nf7 nf7Var = (nf7) this.d;
                iArr[0] = i3;
                nf7Var.run();
                break;
            case 3:
                o oVar = (o) this.c;
                String str2 = (String) this.d;
                int i4 = this.b;
                HashMap hashMap = new HashMap(oVar.v0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.v0[0].c.y);
                oVar.X0 = null;
                Utilities.g.b(new md7((Object) oVar, (Object) arrayList, (Object) hashMap, (Object) str2, i4, (byte) 4));
                break;
            case 4:
                int i5 = this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                xi7.s1(i5).k4(tL_chatInviteJoinResultWebView.users, false);
                jr0.b(i5).c(-chat.id, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                break;
            case 5:
                o oVar2 = (o) this.c;
                int i6 = this.b;
                su suVar = (su) this.d;
                if (oVar2.J0 == i6 && oVar2.H0 != 0) {
                    ConnectionsManager.getInstance(oVar2.Y).cancelRequest(oVar2.H0, false);
                    oVar2.H0 = 0;
                }
                if (oVar2.O0 == suVar) {
                    oVar2.O0 = null;
                    break;
                }
                break;
            case 6:
                ay ayVar = (ay) this.c;
                int i7 = this.b;
                int[] iArr2 = (int[]) this.d;
                ayVar.L = i7;
                ayVar.K = iArr2;
                ayVar.N.d0();
                break;
            case 7:
                int[] iArr3 = (int[]) this.c;
                int i8 = this.b;
                zu7[] zu7VarArr = (zu7[]) this.d;
                if (iArr3[0] >= 0) {
                    ConnectionsManager.getInstance(i8).cancelRequest(iArr3[0], true);
                    iArr3[0] = -1;
                }
                if (zu7VarArr[0] != null) {
                    dv7.f(i8).n(zu7VarArr[0], 62);
                    zu7VarArr[0] = null;
                    break;
                }
                break;
            case 8:
                a61 a61Var = (a61) this.c;
                a61Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                dv7.f(a61Var.a).k(128, new Object[0]);
                break;
            case 9:
                String str3 = (String) this.c;
                int i9 = this.b;
                vy0[] vy0VarArr2 = (vy0[]) this.d;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse(str3);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                ptc.g(LaunchActivity.H1, i9, tL_inputGroupCallSlug, false, null, null);
                vy0VarArr2[0].dismiss();
                break;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                break;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                break;
            case 12:
                kw1 kw1Var = (kw1) this.c;
                int i10 = this.b;
                a00 a00Var = (a00) this.d;
                kw1Var.A0.A0(0, i10, null);
                if (!bm.H3(a00Var)) {
                    a00Var.clearFocus();
                    a00Var.requestFocus();
                }
                bm.g3(new yp1(a00Var, null == true ? 1 : 0), 100L);
                break;
            case 13:
                ou1 ou1Var = (ou1) this.c;
                pm1 pm1Var = (pm1) this.d;
                int i11 = this.b;
                pa7 messageObject = pm1Var.getMessageObject();
                kw1 kw1Var2 = ou1Var.a.R;
                kw1Var2.k(i11, messageObject.f1(), true, pa7.B0(messageObject.k) == kw1Var2.d7 ? 1 : 0, true, 0);
                break;
            case 14:
                a42 a42Var = (a42) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i12 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    a42Var.N = tL_webViewResultUrl.query_id;
                    a42Var.J.q(i12, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    bm.f3(a42Var.h0);
                    break;
                }
                break;
            case 15:
                ozc.O0(this.b, (iwb) this.d, ((y52) this.c).getContext());
                break;
            case 16:
                x82 x82Var = (x82) this.c;
                int i13 = this.b;
                View view = (View) this.d;
                x82Var.k0 = 0;
                x82Var.j0 = i13;
                if (view instanceof gtb) {
                    x82Var.i0((gtb) view, true);
                    break;
                } else {
                    x82Var.K.g(x82Var.U0);
                    break;
                }
            case 17:
                qa2 qa2Var = (qa2) this.c;
                bn bnVar = (bn) this.d;
                int i14 = this.b;
                Editable text = qa2Var.h.getText();
                int spanStart = text.getSpanStart(bnVar);
                int spanEnd = text.getSpanEnd(bnVar);
                int i15 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    qa2Var.h.getText().delete(spanStart, spanEnd);
                    na2 na2Var = qa2Var.h;
                    na2Var.setSelection(Math.min(i14 - i15, na2Var.getText().length()));
                    break;
                }
                break;
            case 18:
                dl3 dl3Var = (dl3) this.c;
                int i16 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                bm3 bm3Var = dl3Var.k0;
                ArrayList arrayList2 = bm3Var.T1;
                if (arrayList2 != null && i16 >= 0 && i16 < arrayList2.size()) {
                    bm3Var.T1.add(i16, dialog);
                    bm3Var.f0[0].b(true);
                    break;
                }
                break;
            case 19:
                zl3 zl3Var = (zl3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i17 = this.b;
                am3 am3Var = zl3Var.h;
                bm3 bm3Var2 = zl3Var.i;
                bm3Var2.U1 = true;
                bm3Var2.getMessagesController().b(0, i17, dialog2.id);
                bm3Var2.U1 = false;
                ArrayList W0 = bm3Var2.getMessagesController().W0(0);
                int indexOf = W0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList W02 = bm3Var2.getMessagesController().W0(1);
                    if (!W02.isEmpty() || indexOf != 1) {
                        bm3Var2.U4(true, true);
                        am3Var.y.D();
                        am3Var.b(true);
                        bm3Var2.H2();
                    }
                    if (W02.isEmpty()) {
                        W0.remove(0);
                        if (indexOf == 1) {
                            bm3Var2.U4(true, true);
                            am3Var.b(true);
                            bm3Var2.H2();
                            break;
                        } else {
                            if (!bm3Var2.T1.isEmpty()) {
                                bm3Var2.T1.remove(0);
                            }
                            am3Var.y.D();
                            am3Var.b(true);
                            break;
                        }
                    }
                } else {
                    am3Var.b(false);
                    break;
                }
                break;
            case 20:
                d5a d5aVar = (d5a) this.c;
                int i18 = this.b;
                String str4 = (String) this.d;
                int i19 = d5aVar.t0;
                d5aVar.r = null;
                if (i18 == d5aVar.e0) {
                    if (d5aVar.n >= 0) {
                        ConnectionsManager.getInstance(i19).cancelRequest(d5aVar.n, true);
                    }
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    tL_channels_searchPosts.hashtag = str4;
                    tL_channels_searchPosts.limit = 3;
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    d5aVar.n = ConnectionsManager.getInstance(i19).sendRequest(tL_channels_searchPosts, new jh7((Object) d5aVar, i18, (Object) str4, (byte) 4));
                    break;
                }
                break;
            case 21:
                int i20 = this.b;
                int[] iArr4 = (int[]) this.c;
                xp3 xp3Var = (xp3) this.d;
                dv7 f = dv7.f(i20);
                for (int i21 : iArr4) {
                    f.n(xp3Var, i21);
                }
                break;
            case 22:
                ws3 ws3Var = (ws3) this.c;
                pa7 pa7Var = (pa7) this.d;
                int i22 = this.b;
                ArrayList arrayList3 = ws3Var.H;
                TLRPC.Document F0 = pa7Var.F0();
                for (int i23 = 0; i23 < arrayList3.size(); i23++) {
                    TLRPC.Document F02 = ((pa7) arrayList3.get(i23)).F0();
                    if (F02 == null || (F0 != null && F02.id == F0.id)) {
                        arrayList3.remove(i23);
                        ws3Var.getNotificationCenter().k(dv7.g5, new Object[0]);
                        if (i22 == 0) {
                            dv7.e().k(dv7.U4, 1, kh6.a0("MessageNotFound", null, 2131748287, new Object[0]));
                            break;
                        } else if (i22 == -1) {
                            LaunchActivity.E(2);
                            break;
                        }
                    }
                }
                break;
            case 23:
                n04 n04Var = (n04) this.c;
                wn6 wn6Var = (wn6) this.d;
                int i24 = this.b;
                e eVar = n04Var.Q2.i1;
                if (eVar instanceof kw1) {
                    kw1 kw1Var3 = (kw1) eVar;
                    kw1Var3.i6();
                    undoView = kw1Var3.N3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).M;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (wn6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) wn6Var.n(0)).id, Integer.valueOf(i24), 53);
                        break;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(wn6Var.m()), null, null);
                        break;
                    }
                }
                break;
            case 24:
                x34 x34Var = (x34) this.c;
                de[] deVarArr = (de[]) this.d;
                int i25 = this.b;
                de deVar = deVarArr[0];
                if (deVar != null) {
                    deVar.setOnCancelListener(new pu0(x34Var, i25, b));
                    deVarArr[0].show();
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
                glc glcVar = (glc) this.d;
                TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions tL_chatlists_getLeaveChatlistSuggestions = new TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_getLeaveChatlistSuggestions.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = i26;
                eVar2.getConnectionsManager().sendRequest(tL_chatlists_getLeaveChatlistSuggestions, new jh7((Object) eVar2, i26, (Object) glcVar, (byte) 7));
                break;
            case 28:
                ((View) this.d).postOnAnimation(new v23(this.c, this.b, (byte) 11));
                break;
            default:
                f95 f95Var = (f95) this.c;
                y7d y7dVar = (y7d) this.d;
                int i27 = this.b;
                g95 g95Var = f95Var.c;
                if (g95Var.c(y7dVar, i27)) {
                    g95Var.f("invalid streaming JSON");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ cl7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ cl7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ cl7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
