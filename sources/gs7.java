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
import org.telegram.tlgen.TLMethod_channels_searchPosts;
import org.telegram.tlgen.TLMethod_chatlists_getLeaveChatlistSuggestions;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;
import org.telegram.ui.o;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class gs7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gs7(dz dzVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = dzVar;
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
                qs7 qs7Var = (qs7) this.c;
                int i2 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (qh7.m4(message)) {
                        i2 = 5;
                    } else if (qh7.p5(message)) {
                        i2 = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = qs7Var.b;
                    if (i2 == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + qh7.E0(message)).stepThis().dispose();
                        break;
                    } else if (i2 == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + qh7.L1(qs7Var.currentAccount, message)).stepThis().dispose();
                        break;
                    } else if (i2 == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + qh7.E0(message)).stepThis().dispose();
                        break;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + qh7.E0(message)).stepThis().dispose();
                        qs7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + qh7.E0(message)).stepThis().dispose();
                        break;
                    }
                } catch (Exception e) {
                    qs7Var.p(e, true);
                    return;
                }
            case 1:
                int i3 = this.b;
                Context context = (Context) this.c;
                h01[] h01VarArr = (h01[]) this.d;
                String str = cq7.w1(i3).r4.o3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                k31.u(context, str);
                h01VarArr[0].dismiss();
                break;
            case 2:
                int[] iArr = (int[]) this.c;
                int i4 = this.b;
                xl7 xl7Var = (xl7) this.d;
                iArr[0] = i4;
                xl7Var.run();
                break;
            case 3:
                o oVar = (o) this.c;
                String str2 = (String) this.d;
                int i5 = this.b;
                HashMap hashMap = new HashMap(oVar.y0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.y0[0].c.y);
                oVar.a1 = null;
                Utilities.g.b(new pk7((Object) oVar, (Object) arrayList, (Object) hashMap, (Object) str2, i5, (byte) 4));
                break;
            case 4:
                int i6 = this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                cq7.w1(i6).p4(tL_chatInviteJoinResultWebView.users, false);
                zs0.b(i6).c(-chat.id, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                break;
            case 5:
                o oVar2 = (o) this.c;
                int i7 = this.b;
                uv uvVar = (uv) this.d;
                if (oVar2.M0 == i7 && oVar2.K0 != 0) {
                    ConnectionsManager.getInstance(oVar2.b0).cancelRequest(oVar2.K0, false);
                    oVar2.K0 = 0;
                }
                if (oVar2.R0 == uvVar) {
                    oVar2.R0 = null;
                    break;
                }
                break;
            case 6:
                dz dzVar = (dz) this.c;
                int i8 = this.b;
                int[] iArr2 = (int[]) this.d;
                dzVar.O = i8;
                dzVar.N = iArr2;
                dzVar.Q.d0();
                break;
            case 7:
                int[] iArr3 = (int[]) this.c;
                int i9 = this.b;
                r28[] r28VarArr = (r28[]) this.d;
                if (iArr3[0] >= 0) {
                    ConnectionsManager.getInstance(i9).cancelRequest(iArr3[0], true);
                    iArr3[0] = -1;
                }
                if (r28VarArr[0] != null) {
                    v28.f(i9).n(r28VarArr[0], 62);
                    r28VarArr[0] = null;
                    break;
                }
                break;
            case 8:
                p71 p71Var = (p71) this.c;
                p71Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                v28.f(p71Var.a).k(128, new Object[0]);
                break;
            case 9:
                String str3 = (String) this.c;
                int i10 = this.b;
                h01[] h01VarArr2 = (h01[]) this.d;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse(str3);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                t6d.g(LaunchActivity.N1, i10, tL_inputGroupCallSlug, false, null, null);
                h01VarArr2[0].dismiss();
                break;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                break;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                break;
            case 12:
                wx1 wx1Var = (wx1) this.c;
                int i11 = this.b;
                g10 g10Var = (g10) this.d;
                wx1Var.E0.C0(0, i11, null);
                if (!cn.I3(g10Var)) {
                    g10Var.clearFocus();
                    g10Var.requestFocus();
                }
                cn.h3(new nr1(g10Var, b2), 100L);
                break;
            case 13:
                yv1 yv1Var = (yv1) this.c;
                do1 do1Var = (do1) this.d;
                int i12 = this.b;
                qh7 messageObject = do1Var.getMessageObject();
                wx1 wx1Var2 = yv1Var.a.U;
                wx1Var2.l(i12, messageObject.i1(), true, qh7.E0(messageObject.k) == wx1Var2.h7 ? 1 : 0, true, 0);
                break;
            case 14:
                s52 s52Var = (s52) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i13 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    s52Var.Q = tL_webViewResultUrl.query_id;
                    s52Var.M.q(i13, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    cn.g3(s52Var.k0);
                    break;
                }
                break;
            case 15:
                ycd.Y0(this.b, (z6c) this.d, ((r72) this.c).getContext());
                break;
            case 16:
                ta2 ta2Var = (ta2) this.c;
                int i14 = this.b;
                View view = (View) this.d;
                ta2Var.n0 = 0;
                ta2Var.m0 = i14;
                if (view instanceof w3c) {
                    ta2Var.i0((w3c) view, true);
                    break;
                } else {
                    ta2Var.N.g(ta2Var.X0);
                    break;
                }
            case 17:
                tc2 tc2Var = (tc2) this.c;
                co coVar = (co) this.d;
                int i15 = this.b;
                Editable text = tc2Var.h.getText();
                int spanStart = text.getSpanStart(coVar);
                int spanEnd = text.getSpanEnd(coVar);
                int i16 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    tc2Var.h.getText().delete(spanStart, spanEnd);
                    qc2 qc2Var = tc2Var.h;
                    qc2Var.setSelection(Math.min(i15 - i16, qc2Var.getText().length()));
                    break;
                }
                break;
            case 18:
                gp3 gp3Var = (gp3) this.c;
                int i17 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                eq3 eq3Var = gp3Var.n0;
                ArrayList arrayList2 = eq3Var.W1;
                if (arrayList2 != null && i17 >= 0 && i17 < arrayList2.size()) {
                    eq3Var.W1.add(i17, dialog);
                    eq3Var.i0[0].b(true);
                    break;
                }
                break;
            case 19:
                cq3 cq3Var = (cq3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i18 = this.b;
                dq3 dq3Var = cq3Var.h;
                eq3 eq3Var2 = cq3Var.i;
                eq3Var2.X1 = true;
                eq3Var2.getMessagesController().b(0, i18, dialog2.id);
                eq3Var2.X1 = false;
                ArrayList Y0 = eq3Var2.getMessagesController().Y0(0);
                int indexOf = Y0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList Y02 = eq3Var2.getMessagesController().Y0(1);
                    if (!Y02.isEmpty() || indexOf != 1) {
                        eq3Var2.c5(true, true);
                        dq3Var.y.D();
                        dq3Var.b(true);
                        eq3Var2.P2();
                    }
                    if (Y02.isEmpty()) {
                        Y0.remove(0);
                        if (indexOf == 1) {
                            eq3Var2.c5(true, true);
                            dq3Var.b(true);
                            eq3Var2.P2();
                            break;
                        } else {
                            if (!eq3Var2.W1.isEmpty()) {
                                eq3Var2.W1.remove(0);
                            }
                            dq3Var.y.D();
                            dq3Var.b(true);
                            break;
                        }
                    }
                } else {
                    dq3Var.b(false);
                    break;
                }
                break;
            case 20:
                lea leaVar = (lea) this.c;
                int i19 = this.b;
                String str4 = (String) this.d;
                int i20 = leaVar.w0;
                leaVar.r = null;
                if (i19 == leaVar.h0) {
                    if (leaVar.n >= 0) {
                        ConnectionsManager.getInstance(i20).cancelRequest(leaVar.n, true);
                    }
                    TLMethod_channels_searchPosts tLMethod_channels_searchPosts = new TLMethod_channels_searchPosts();
                    tLMethod_channels_searchPosts.flags |= 1;
                    tLMethod_channels_searchPosts.hashtag = str4;
                    tLMethod_channels_searchPosts.limit = 3;
                    tLMethod_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    leaVar.n = ConnectionsManager.getInstance(i20).sendRequest(tLMethod_channels_searchPosts, new no7((Object) leaVar, i19, (Object) str4, (byte) 4));
                    break;
                }
                break;
            case 21:
                int i21 = this.b;
                int[] iArr4 = (int[]) this.c;
                fu3 fu3Var = (fu3) this.d;
                v28 f = v28.f(i21);
                int length = iArr4.length;
                while (b2 < length) {
                    f.n(fu3Var, iArr4[b2]);
                    b2++;
                }
                break;
            case 22:
                gx3 gx3Var = (gx3) this.c;
                qh7 qh7Var = (qh7) this.d;
                int i22 = this.b;
                ArrayList arrayList3 = gx3Var.K;
                TLRPC.Document I0 = qh7Var.I0();
                for (int i23 = 0; i23 < arrayList3.size(); i23++) {
                    TLRPC.Document I02 = ((qh7) arrayList3.get(i23)).I0();
                    if (I02 == null || (I0 != null && I02.id == I0.id)) {
                        arrayList3.remove(i23);
                        gx3Var.getNotificationCenter().k(v28.k5, new Object[0]);
                        if (i22 == 0) {
                            v28.e().k(v28.Y4, 1, uo6.a0("MessageNotFound", null, 2131748191, new Object[0]));
                            break;
                        } else if (i22 == -1) {
                            LaunchActivity.E(2);
                            break;
                        }
                    }
                }
                break;
            case 23:
                c54 c54Var = (c54) this.c;
                jv6 jv6Var = (jv6) this.d;
                int i24 = this.b;
                e eVar = c54Var.T2.l1;
                if (eVar instanceof wx1) {
                    wx1 wx1Var3 = (wx1) eVar;
                    wx1Var3.o6();
                    undoView = wx1Var3.R3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).P;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (jv6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) jv6Var.n(0)).id, Integer.valueOf(i24), 53);
                        break;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(jv6Var.m()), null, null);
                        break;
                    }
                }
                break;
            case 24:
                k84 k84Var = (k84) this.c;
                ef[] efVarArr = (ef[]) this.d;
                int i25 = this.b;
                ef efVar = efVarArr[0];
                if (efVar != null) {
                    efVar.setOnCancelListener(new bw0(k84Var, i25, b));
                    efVarArr[0].show();
                    break;
                }
                break;
            case 25:
                xg xgVar = (xg) this.c;
                int i26 = this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                ((xi4) xgVar.c).a(xgVar.b, i26, (ArrayList) xgVar.d);
                if (i26 != -4 && i26 < 0) {
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        Runnable runnable = (Runnable) si4.g.remove(Long.valueOf(((vi4) obj).c));
                        if (runnable != null) {
                            cn.g3(runnable);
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
                cxc cxcVar = (cxc) this.d;
                TLMethod_chatlists_getLeaveChatlistSuggestions tLMethod_chatlists_getLeaveChatlistSuggestions = new TLMethod_chatlists_getLeaveChatlistSuggestions();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tLMethod_chatlists_getLeaveChatlistSuggestions.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = i27;
                eVar2.getConnectionsManager().sendRequest(tLMethod_chatlists_getLeaveChatlistSuggestions, new no7((Object) eVar2, i27, (Object) cxcVar, (byte) 7));
                break;
            default:
                ((View) this.d).postOnAnimation(new l53(this.c, this.b, (byte) 10));
                break;
        }
    }

    public /* synthetic */ gs7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ gs7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ gs7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
