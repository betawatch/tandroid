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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ eh7(ey eyVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = eyVar;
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
                nh7 nh7Var = (nh7) this.c;
                int i = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (s67.a4(message)) {
                        i = 5;
                    } else if (s67.c5(message)) {
                        i = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = nh7Var.b;
                    if (i == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + s67.B0(message)).stepThis().dispose();
                        break;
                    } else if (i == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + s67.H1(nh7Var.currentAccount, message)).stepThis().dispose();
                        break;
                    } else if (i == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + s67.B0(message)).stepThis().dispose();
                        break;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + s67.B0(message)).stepThis().dispose();
                        nh7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + s67.B0(message)).stepThis().dispose();
                        break;
                    }
                } catch (Exception e) {
                    nh7Var.p(e, true);
                    return;
                }
            case 1:
                int i2 = this.b;
                Context context = (Context) this.c;
                my0[] my0VarArr = (my0[]) this.d;
                String str = ye7.t1(i2).m4.h3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                m11.u(context, str);
                my0VarArr[0].dismiss();
                break;
            case 2:
                int[] iArr = (int[]) this.c;
                int i3 = this.b;
                rb7 rb7Var = (rb7) this.d;
                iArr[0] = i3;
                rb7Var.run();
                break;
            case 3:
                o oVar = (o) this.c;
                String str2 = (String) this.d;
                int i4 = this.b;
                HashMap hashMap = new HashMap(oVar.v0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.v0[0].c.y);
                oVar.X0 = null;
                Utilities.g.c(new o97((Object) oVar, (Object) arrayList, (Object) hashMap, (Object) str2, i4, (byte) 4));
                break;
            case 4:
                int i5 = this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                ye7.t1(i5).k4(tL_chatInviteJoinResultWebView.users, false);
                br0.b(i5).c(-chat.id, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                break;
            case 5:
                o oVar2 = (o) this.c;
                int i6 = this.b;
                vu vuVar = (vu) this.d;
                if (oVar2.J0 == i6 && oVar2.H0 != 0) {
                    ConnectionsManager.getInstance(oVar2.Y).cancelRequest(oVar2.H0, false);
                    oVar2.H0 = 0;
                }
                if (oVar2.O0 == vuVar) {
                    oVar2.O0 = null;
                    break;
                }
                break;
            case 6:
                ey eyVar = (ey) this.c;
                int i7 = this.b;
                int[] iArr2 = (int[]) this.d;
                eyVar.L = i7;
                eyVar.K = iArr2;
                eyVar.N.d0();
                break;
            case 7:
                int[] iArr3 = (int[]) this.c;
                int i8 = this.b;
                kp7[] kp7VarArr = (kp7[]) this.d;
                if (iArr3[0] >= 0) {
                    ConnectionsManager.getInstance(i8).cancelRequest(iArr3[0], true);
                    iArr3[0] = -1;
                }
                if (kp7VarArr[0] != null) {
                    op7.f(i8).n(kp7VarArr[0], 60);
                    kp7VarArr[0] = null;
                    break;
                }
                break;
            case 8:
                r51 r51Var = (r51) this.c;
                r51Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                op7.f(r51Var.a).k(op7.J1, new Object[0]);
                break;
            case 9:
                String str3 = (String) this.c;
                int i9 = this.b;
                my0[] my0VarArr2 = (my0[]) this.d;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse(str3);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                aoc.g(LaunchActivity.H1, i9, tL_inputGroupCallSlug, false, null, null);
                my0VarArr2[0].dismiss();
                break;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                break;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                break;
            case 12:
                zv1 zv1Var = (zv1) this.c;
                int i10 = this.b;
                pz pzVar = (pz) this.d;
                zv1Var.A0.y0(0, i10, null);
                if (!hm.E3(pzVar)) {
                    pzVar.clearFocus();
                    pzVar.requestFocus();
                }
                hm.d3(new lp1(pzVar, null == true ? 1 : 0), 100L);
                break;
            case 13:
                du1 du1Var = (du1) this.c;
                dm1 dm1Var = (dm1) this.d;
                int i11 = this.b;
                s67 messageObject = dm1Var.getMessageObject();
                zv1 zv1Var2 = du1Var.a.R;
                zv1Var2.J(i11, messageObject.e1(), s67.B0(messageObject.k) == zv1Var2.d7 ? 1 : 0, 0, true, true);
                break;
            case 14:
                k32 k32Var = (k32) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i12 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    k32Var.y = tL_webViewResultUrl.query_id;
                    k32Var.n.q(i12, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    hm.c3(k32Var.V);
                    break;
                }
                break;
            case 15:
                ytc.L0(this.b, (wqb) this.d, ((i52) this.c).getContext());
                break;
            case 16:
                d82 d82Var = (d82) this.c;
                int i13 = this.b;
                View view = (View) this.d;
                d82Var.W = 0;
                d82Var.V = i13;
                if (view instanceof tnb) {
                    d82Var.T((tnb) view, true);
                    break;
                } else {
                    d82Var.r.g(d82Var.J0);
                    break;
                }
            case 17:
                w92 w92Var = (w92) this.c;
                hn hnVar = (hn) this.d;
                int i14 = this.b;
                Editable text = w92Var.h.getText();
                int spanStart = text.getSpanStart(hnVar);
                int spanEnd = text.getSpanEnd(hnVar);
                int i15 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    w92Var.h.getText().delete(spanStart, spanEnd);
                    t92 t92Var = w92Var.h;
                    t92Var.setSelection(Math.min(i14 - i15, t92Var.getText().length()));
                    break;
                }
                break;
            case 18:
                ck3 ck3Var = (ck3) this.c;
                int i16 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                bl3 bl3Var = ck3Var.k0;
                ArrayList arrayList2 = bl3Var.T1;
                if (arrayList2 != null && i16 >= 0 && i16 < arrayList2.size()) {
                    bl3Var.T1.add(i16, dialog);
                    bl3Var.f0[0].b(true);
                    break;
                }
                break;
            case 19:
                zk3 zk3Var = (zk3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i17 = this.b;
                al3 al3Var = zk3Var.h;
                bl3 bl3Var2 = zk3Var.i;
                bl3Var2.U1 = true;
                bl3Var2.getMessagesController().b(0, i17, dialog2.id);
                bl3Var2.U1 = false;
                ArrayList X0 = bl3Var2.getMessagesController().X0(0);
                int indexOf = X0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList X02 = bl3Var2.getMessagesController().X0(1);
                    if (!X02.isEmpty() || indexOf != 1) {
                        bl3Var2.U4(true, true);
                        al3Var.y.D();
                        al3Var.b(true);
                        bl3Var2.I2();
                    }
                    if (X02.isEmpty()) {
                        X0.remove(0);
                        if (indexOf == 1) {
                            bl3Var2.U4(true, true);
                            al3Var.b(true);
                            bl3Var2.I2();
                            break;
                        } else {
                            if (!bl3Var2.T1.isEmpty()) {
                                bl3Var2.T1.remove(0);
                            }
                            al3Var.y.D();
                            al3Var.b(true);
                            break;
                        }
                    }
                } else {
                    al3Var.b(false);
                    break;
                }
                break;
            case 20:
                a0a a0aVar = (a0a) this.c;
                int i18 = this.b;
                String str4 = (String) this.d;
                int i19 = a0aVar.t0;
                a0aVar.r = null;
                if (i18 == a0aVar.e0) {
                    if (a0aVar.n >= 0) {
                        ConnectionsManager.getInstance(i19).cancelRequest(a0aVar.n, true);
                    }
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    tL_channels_searchPosts.hashtag = str4;
                    tL_channels_searchPosts.limit = 3;
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    a0aVar.n = ConnectionsManager.getInstance(i19).sendRequest(tL_channels_searchPosts, new ld7((Object) a0aVar, i18, (Object) str4, (byte) 4));
                    break;
                }
                break;
            case 21:
                int i20 = this.b;
                int[] iArr4 = (int[]) this.c;
                vo3 vo3Var = (vo3) this.d;
                op7 f = op7.f(i20);
                for (int i21 : iArr4) {
                    f.n(vo3Var, i21);
                }
                break;
            case 22:
                sr3 sr3Var = (sr3) this.c;
                s67 s67Var = (s67) this.d;
                int i22 = this.b;
                ArrayList arrayList3 = sr3Var.H;
                TLRPC.Document F0 = s67Var.F0();
                for (int i23 = 0; i23 < arrayList3.size(); i23++) {
                    TLRPC.Document F02 = ((s67) arrayList3.get(i23)).F0();
                    if (F02 == null || (F0 != null && F02.id == F0.id)) {
                        arrayList3.remove(i23);
                        sr3Var.getNotificationCenter().k(op7.e5, new Object[0]);
                        if (i22 == 0) {
                            op7.e().k(op7.S4, 1, nd6.a0("MessageNotFound", null, 2131748274, new Object[0]));
                            break;
                        } else if (i22 == -1) {
                            LaunchActivity.F(2);
                            break;
                        }
                    }
                }
                break;
            case 23:
                fz3 fz3Var = (fz3) this.c;
                zj6 zj6Var = (zj6) this.d;
                int i24 = this.b;
                e eVar = fz3Var.U2.m1;
                if (eVar instanceof zv1) {
                    zv1 zv1Var3 = (zv1) eVar;
                    zv1Var3.i6();
                    undoView = zv1Var3.N3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).M;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (zj6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) zj6Var.n(0)).id, Integer.valueOf(i24), 53);
                        break;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(zj6Var.m()), null, null);
                        break;
                    }
                }
                break;
            case 24:
                q24 q24Var = (q24) this.c;
                ie[] ieVarArr = (ie[]) this.d;
                int i25 = this.b;
                ie ieVar = ieVarArr[0];
                if (ieVar != null) {
                    ieVar.setOnCancelListener(new gu0(q24Var, i25, b));
                    ieVarArr[0].show();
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
                rfc rfcVar = (rfc) this.d;
                TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions tL_chatlists_getLeaveChatlistSuggestions = new TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_getLeaveChatlistSuggestions.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = i26;
                eVar2.getConnectionsManager().sendRequest(tL_chatlists_getLeaveChatlistSuggestions, new ld7((Object) eVar2, i26, (Object) rfcVar, (byte) 7));
                break;
            case 28:
                ((View) this.d).postOnAnimation(new om3((o24) this.c, this.b, b2));
                break;
            default:
                l55 l55Var = (l55) this.c;
                y1d y1dVar = (y1d) this.d;
                int i27 = this.b;
                m55 m55Var = l55Var.c;
                if (m55Var.c(y1dVar, i27)) {
                    m55Var.f("invalid streaming JSON");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ eh7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ eh7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ eh7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
