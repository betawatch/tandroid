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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lh7(dx dxVar, int i, int[] iArr, int[] iArr2) {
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
                uh7 uh7Var = (uh7) this.c;
                int i = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (a77.a4(message)) {
                        i = 5;
                    } else if (a77.c5(message)) {
                        i = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = uh7Var.b;
                    if (i == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + a77.B0(message)).stepThis().dispose();
                        break;
                    } else if (i == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + a77.H1(uh7Var.currentAccount, message)).stepThis().dispose();
                        break;
                    } else if (i == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + a77.B0(message)).stepThis().dispose();
                        break;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + a77.B0(message)).stepThis().dispose();
                        uh7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + a77.B0(message)).stepThis().dispose();
                        break;
                    }
                } catch (Exception e) {
                    uh7Var.p(e, true);
                    return;
                }
            case 1:
                int i2 = this.b;
                Context context = (Context) this.c;
                nx0[] nx0VarArr = (nx0[]) this.d;
                String str = ef7.s1(i2).l4.i3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                n01.u(context, str);
                nx0VarArr[0].dismiss();
                break;
            case 2:
                int[] iArr = (int[]) this.c;
                int i3 = this.b;
                xb7 xb7Var = (xb7) this.d;
                iArr[0] = i3;
                xb7Var.run();
                break;
            case 3:
                o oVar = (o) this.c;
                String str2 = (String) this.d;
                int i4 = this.b;
                HashMap hashMap = new HashMap(oVar.v0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.v0[0].c.y);
                oVar.X0 = null;
                Utilities.g.c(new u97((Object) oVar, (Object) arrayList, (Object) hashMap, (Object) str2, i4, (byte) 4));
                break;
            case 4:
                int i5 = this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                ef7.s1(i5).j4(tL_chatInviteJoinResultWebView.users, false);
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
                hq7[] hq7VarArr = (hq7[]) this.d;
                if (iArr3[0] >= 0) {
                    ConnectionsManager.getInstance(i8).cancelRequest(iArr3[0], true);
                    iArr3[0] = -1;
                }
                if (hq7VarArr[0] != null) {
                    lq7.f(i8).n(hq7VarArr[0], 60);
                    hq7VarArr[0] = null;
                    break;
                }
                break;
            case 8:
                s41 s41Var = (s41) this.c;
                s41Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                lq7.f(s41Var.a).k(lq7.J1, new Object[0]);
                break;
            case 9:
                String str3 = (String) this.c;
                int i9 = this.b;
                nx0[] nx0VarArr2 = (nx0[]) this.d;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse(str3);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                yoc.g(LaunchActivity.H1, i9, tL_inputGroupCallSlug, false, null, null);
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
                if (!hl.F3(pyVar)) {
                    pyVar.clearFocus();
                    pyVar.requestFocus();
                }
                hl.e3(new no1(pyVar, null == true ? 1 : 0), 100L);
                break;
            case 13:
                gt1 gt1Var = (gt1) this.c;
                fl1 fl1Var = (fl1) this.d;
                int i11 = this.b;
                a77 messageObject = fl1Var.getMessageObject();
                cv1 cv1Var2 = gt1Var.a.R;
                cv1Var2.I(i11, messageObject.e1(), a77.B0(messageObject.k) == cv1Var2.d7 ? 1 : 0, 0, true, true);
                break;
            case 14:
                o22 o22Var = (o22) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i12 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    o22Var.y = tL_webViewResultUrl.query_id;
                    o22Var.n.q(i12, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    hl.d3(o22Var.V);
                    break;
                }
                break;
            case 15:
                zuc.N0(this.b, (trb) this.d, ((m42) this.c).getContext());
                break;
            case 16:
                h72 h72Var = (h72) this.c;
                int i13 = this.b;
                View view = (View) this.d;
                h72Var.W = 0;
                h72Var.V = i13;
                if (view instanceof pob) {
                    h72Var.T((pob) view, true);
                    break;
                } else {
                    h72Var.r.g(h72Var.J0);
                    break;
                }
            case 17:
                a92 a92Var = (a92) this.c;
                hm hmVar = (hm) this.d;
                int i14 = this.b;
                Editable text = a92Var.h.getText();
                int spanStart = text.getSpanStart(hmVar);
                int spanEnd = text.getSpanEnd(hmVar);
                int i15 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    a92Var.h.getText().delete(spanStart, spanEnd);
                    x82 x82Var = a92Var.h;
                    x82Var.setSelection(Math.min(i14 - i15, x82Var.getText().length()));
                    break;
                }
                break;
            case 18:
                hj3 hj3Var = (hj3) this.c;
                int i16 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                gk3 gk3Var = hj3Var.k0;
                ArrayList arrayList2 = gk3Var.T1;
                if (arrayList2 != null && i16 >= 0 && i16 < arrayList2.size()) {
                    gk3Var.T1.add(i16, dialog);
                    gk3Var.f0[0].b(true);
                    break;
                }
                break;
            case 19:
                ek3 ek3Var = (ek3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i17 = this.b;
                fk3 fk3Var = ek3Var.h;
                gk3 gk3Var2 = ek3Var.i;
                gk3Var2.U1 = true;
                gk3Var2.getMessagesController().b(0, i17, dialog2.id);
                gk3Var2.U1 = false;
                ArrayList W0 = gk3Var2.getMessagesController().W0(0);
                int indexOf = W0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList W02 = gk3Var2.getMessagesController().W0(1);
                    if (!W02.isEmpty() || indexOf != 1) {
                        gk3Var2.T4(true, true);
                        fk3Var.y.D();
                        fk3Var.b(true);
                        gk3Var2.H2();
                    }
                    if (W02.isEmpty()) {
                        W0.remove(0);
                        if (indexOf == 1) {
                            gk3Var2.T4(true, true);
                            fk3Var.b(true);
                            gk3Var2.H2();
                            break;
                        } else {
                            if (!gk3Var2.T1.isEmpty()) {
                                gk3Var2.T1.remove(0);
                            }
                            fk3Var.y.D();
                            fk3Var.b(true);
                            break;
                        }
                    }
                } else {
                    fk3Var.b(false);
                    break;
                }
                break;
            case 20:
                z0a z0aVar = (z0a) this.c;
                int i18 = this.b;
                String str4 = (String) this.d;
                int i19 = z0aVar.t0;
                z0aVar.r = null;
                if (i18 == z0aVar.e0) {
                    if (z0aVar.n >= 0) {
                        ConnectionsManager.getInstance(i19).cancelRequest(z0aVar.n, true);
                    }
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    tL_channels_searchPosts.hashtag = str4;
                    tL_channels_searchPosts.limit = 3;
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    z0aVar.n = ConnectionsManager.getInstance(i19).sendRequest(tL_channels_searchPosts, new rd7((Object) z0aVar, i18, (Object) str4, (byte) 4));
                    break;
                }
                break;
            case 21:
                int i20 = this.b;
                int[] iArr4 = (int[]) this.c;
                bo3 bo3Var = (bo3) this.d;
                lq7 f = lq7.f(i20);
                for (int i21 : iArr4) {
                    f.n(bo3Var, i21);
                }
                break;
            case 22:
                yq3 yq3Var = (yq3) this.c;
                a77 a77Var = (a77) this.d;
                int i22 = this.b;
                ArrayList arrayList3 = yq3Var.H;
                TLRPC.Document F0 = a77Var.F0();
                for (int i23 = 0; i23 < arrayList3.size(); i23++) {
                    TLRPC.Document F02 = ((a77) arrayList3.get(i23)).F0();
                    if (F02 == null || (F0 != null && F02.id == F0.id)) {
                        arrayList3.remove(i23);
                        yq3Var.getNotificationCenter().k(lq7.e5, new Object[0]);
                        if (i22 == 0) {
                            lq7.e().k(lq7.S4, 1, xd6.a0("MessageNotFound", null, 2131748298, new Object[0]));
                            break;
                        } else if (i22 == -1) {
                            LaunchActivity.F(2);
                            break;
                        }
                    }
                }
                break;
            case 23:
                my3 my3Var = (my3) this.c;
                ik6 ik6Var = (ik6) this.d;
                int i24 = this.b;
                e eVar = my3Var.U2.m1;
                if (eVar instanceof cv1) {
                    cv1 cv1Var3 = (cv1) eVar;
                    cv1Var3.h6();
                    undoView = cv1Var3.N3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).M;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (ik6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) ik6Var.n(0)).id, Integer.valueOf(i24), 53);
                        break;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(ik6Var.m()), null, null);
                        break;
                    }
                }
                break;
            case 24:
                x14 x14Var = (x14) this.c;
                id[] idVarArr = (id[]) this.d;
                int i25 = this.b;
                id idVar = idVarArr[0];
                if (idVar != null) {
                    idVar.setOnCancelListener(new gt0(x14Var, i25, b));
                    idVarArr[0].show();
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
                ngc ngcVar = (ngc) this.d;
                TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions tL_chatlists_getLeaveChatlistSuggestions = new TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_getLeaveChatlistSuggestions.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = i26;
                eVar2.getConnectionsManager().sendRequest(tL_chatlists_getLeaveChatlistSuggestions, new rd7((Object) eVar2, i26, (Object) ngcVar, (byte) 7));
                break;
            case 28:
                ((View) this.d).postOnAnimation(new tl3((v14) this.c, this.b, b2));
                break;
            default:
                t55 t55Var = (t55) this.c;
                f3d f3dVar = (f3d) this.d;
                int i27 = this.b;
                u55 u55Var = t55Var.c;
                if (u55Var.c(f3dVar, i27)) {
                    u55Var.f("invalid streaming JSON");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ lh7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ lh7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ lh7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
