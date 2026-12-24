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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class um7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ um7(ay ayVar, int i, int[] iArr, int[] iArr2) {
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
        byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                en7 en7Var = (en7) this.c;
                int i2 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (fc7.k4(message)) {
                        i2 = 5;
                    } else if (fc7.n5(message)) {
                        i2 = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = en7Var.b;
                    if (i2 == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + fc7.E0(message)).stepThis().dispose();
                        break;
                    } else if (i2 == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + fc7.L1(en7Var.currentAccount, message)).stepThis().dispose();
                        break;
                    } else if (i2 == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + fc7.E0(message)).stepThis().dispose();
                        break;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + fc7.E0(message)).stepThis().dispose();
                        en7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + fc7.E0(message)).stepThis().dispose();
                        break;
                    }
                } catch (Exception e) {
                    en7Var.p(e, true);
                    return;
                }
            case 1:
                int i3 = this.b;
                Context context = (Context) this.c;
                ry0[] ry0VarArr = (ry0[]) this.d;
                String str = pk7.u1(i3).n4.o3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                s11.u(context, str);
                ry0VarArr[0].dismiss();
                break;
            case 2:
                int[] iArr = (int[]) this.c;
                int i4 = this.b;
                og7 og7Var = (og7) this.d;
                iArr[0] = i4;
                og7Var.run();
                break;
            case 3:
                o oVar = (o) this.c;
                String str2 = (String) this.d;
                int i5 = this.b;
                HashMap hashMap = new HashMap(oVar.v0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.v0[0].c.y);
                oVar.X0 = null;
                Utilities.g.b(new ef7((Object) oVar, (Object) arrayList, (Object) hashMap, (Object) str2, i5, (byte) 4));
                break;
            case 4:
                int i6 = this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                pk7.u1(i6).m4(tL_chatInviteJoinResultWebView.users, false);
                ir0.b(i6).c(-chat.id, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                break;
            case 5:
                o oVar2 = (o) this.c;
                int i7 = this.b;
                su suVar = (su) this.d;
                if (oVar2.J0 == i7 && oVar2.H0 != 0) {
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
                int i8 = this.b;
                int[] iArr2 = (int[]) this.d;
                ayVar.L = i8;
                ayVar.K = iArr2;
                ayVar.N.d0();
                break;
            case 7:
                int[] iArr3 = (int[]) this.c;
                int i9 = this.b;
                tw7[] tw7VarArr = (tw7[]) this.d;
                if (iArr3[0] >= 0) {
                    ConnectionsManager.getInstance(i9).cancelRequest(iArr3[0], true);
                    iArr3[0] = -1;
                }
                if (tw7VarArr[0] != null) {
                    xw7.f(i9).n(tw7VarArr[0], 62);
                    tw7VarArr[0] = null;
                    break;
                }
                break;
            case 8:
                x51 x51Var = (x51) this.c;
                x51Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                xw7.f(x51Var.a).k(128, new Object[0]);
                break;
            case 9:
                String str3 = (String) this.c;
                int i10 = this.b;
                ry0[] ry0VarArr2 = (ry0[]) this.d;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse(str3);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                syc.g(LaunchActivity.L1, i10, tL_inputGroupCallSlug, false, null, null);
                ry0VarArr2[0].dismiss();
                break;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                break;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                break;
            case 12:
                zv1 zv1Var = (zv1) this.c;
                int i11 = this.b;
                b00 b00Var = (b00) this.d;
                zv1Var.B0.C0(0, i11, null);
                if (!bm.I3(b00Var)) {
                    b00Var.clearFocus();
                    b00Var.requestFocus();
                }
                bm.h3(new rp1(b00Var, b2), 100L);
                break;
            case 13:
                du1 du1Var = (du1) this.c;
                im1 im1Var = (im1) this.d;
                int i12 = this.b;
                fc7 messageObject = im1Var.getMessageObject();
                zv1 zv1Var2 = du1Var.a.R;
                zv1Var2.k(i12, messageObject.i1(), true, fc7.E0(messageObject.k) == zv1Var2.e7 ? 1 : 0, true, 0);
                break;
            case 14:
                p32 p32Var = (p32) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i13 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    p32Var.N = tL_webViewResultUrl.query_id;
                    p32Var.J.q(i13, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    bm.g3(p32Var.h0);
                    break;
                }
                break;
            case 15:
                s4d.P0(this.b, (k0c) this.d, ((o52) this.c).getContext());
                break;
            case 16:
                q82 q82Var = (q82) this.c;
                int i14 = this.b;
                View view = (View) this.d;
                q82Var.k0 = 0;
                q82Var.j0 = i14;
                if (view instanceof gxb) {
                    q82Var.i0((gxb) view, true);
                    break;
                } else {
                    q82Var.K.g(q82Var.U0);
                    break;
                }
            case 17:
                qa2 qa2Var = (qa2) this.c;
                bn bnVar = (bn) this.d;
                int i15 = this.b;
                Editable text = qa2Var.h.getText();
                int spanStart = text.getSpanStart(bnVar);
                int spanEnd = text.getSpanEnd(bnVar);
                int i16 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    qa2Var.h.getText().delete(spanStart, spanEnd);
                    na2 na2Var = qa2Var.h;
                    na2Var.setSelection(Math.min(i15 - i16, na2Var.getText().length()));
                    break;
                }
                break;
            case 18:
                pl3 pl3Var = (pl3) this.c;
                int i17 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                om3 om3Var = pl3Var.k0;
                ArrayList arrayList2 = om3Var.T1;
                if (arrayList2 != null && i17 >= 0 && i17 < arrayList2.size()) {
                    om3Var.T1.add(i17, dialog);
                    om3Var.f0[0].b(true);
                    break;
                }
                break;
            case 19:
                mm3 mm3Var = (mm3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i18 = this.b;
                nm3 nm3Var = mm3Var.h;
                om3 om3Var2 = mm3Var.i;
                om3Var2.U1 = true;
                om3Var2.getMessagesController().b(0, i18, dialog2.id);
                om3Var2.U1 = false;
                ArrayList W0 = om3Var2.getMessagesController().W0(0);
                int indexOf = W0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList W02 = om3Var2.getMessagesController().W0(1);
                    if (!W02.isEmpty() || indexOf != 1) {
                        om3Var2.V4(true, true);
                        nm3Var.y.D();
                        nm3Var.b(true);
                        om3Var2.I2();
                    }
                    if (W02.isEmpty()) {
                        W0.remove(0);
                        if (indexOf == 1) {
                            om3Var2.V4(true, true);
                            nm3Var.b(true);
                            om3Var2.I2();
                            break;
                        } else {
                            if (!om3Var2.T1.isEmpty()) {
                                om3Var2.T1.remove(0);
                            }
                            nm3Var.y.D();
                            nm3Var.b(true);
                            break;
                        }
                    }
                } else {
                    nm3Var.b(false);
                    break;
                }
                break;
            case 20:
                mo3 mo3Var = (mo3) this.c;
                int i19 = this.b;
                String str4 = (String) this.d;
                int i20 = mo3Var.t0;
                mo3Var.r = null;
                if (i19 == mo3Var.e0) {
                    if (mo3Var.n >= 0) {
                        ConnectionsManager.getInstance(i20).cancelRequest(mo3Var.n, true);
                    }
                    TLMethod_channels_searchPosts tLMethod_channels_searchPosts = new TLMethod_channels_searchPosts();
                    tLMethod_channels_searchPosts.flags |= 1;
                    tLMethod_channels_searchPosts.hashtag = str4;
                    tLMethod_channels_searchPosts.limit = 3;
                    tLMethod_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    mo3Var.n = ConnectionsManager.getInstance(i20).sendRequest(tLMethod_channels_searchPosts, new aj7((Object) mo3Var, i19, (Object) str4, (byte) 4));
                    break;
                }
                break;
            case 21:
                int i21 = this.b;
                int[] iArr4 = (int[]) this.c;
                pq3 pq3Var = (pq3) this.d;
                xw7 f = xw7.f(i21);
                int length = iArr4.length;
                while (b2 < length) {
                    f.n(pq3Var, iArr4[b2]);
                    b2++;
                }
                break;
            case 22:
                ot3 ot3Var = (ot3) this.c;
                fc7 fc7Var = (fc7) this.d;
                int i22 = this.b;
                ArrayList arrayList3 = ot3Var.H;
                TLRPC.Document I0 = fc7Var.I0();
                for (int i23 = 0; i23 < arrayList3.size(); i23++) {
                    TLRPC.Document I02 = ((fc7) arrayList3.get(i23)).I0();
                    if (I02 == null || (I0 != null && I02.id == I0.id)) {
                        arrayList3.remove(i23);
                        ot3Var.getNotificationCenter().k(xw7.j5, new Object[0]);
                        if (i22 == 0) {
                            xw7.e().k(xw7.X4, 1, wi6.a0("MessageNotFound", null, 2131748221, new Object[0]));
                            break;
                        } else if (i22 == -1) {
                            LaunchActivity.E(2);
                            break;
                        }
                    }
                }
                break;
            case 23:
                b14 b14Var = (b14) this.c;
                kp6 kp6Var = (kp6) this.d;
                int i24 = this.b;
                e eVar = b14Var.Q2.i1;
                if (eVar instanceof zv1) {
                    zv1 zv1Var3 = (zv1) eVar;
                    zv1Var3.h6();
                    undoView = zv1Var3.O3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).M;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (kp6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) kp6Var.n(0)).id, Integer.valueOf(i24), 53);
                        break;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(kp6Var.m()), null, null);
                        break;
                    }
                }
                break;
            case 24:
                k44 k44Var = (k44) this.c;
                de[] deVarArr = (de[]) this.d;
                int i25 = this.b;
                de deVar = deVarArr[0];
                if (deVar != null) {
                    deVar.setOnCancelListener(new lu0(k44Var, i25, b));
                    deVarArr[0].show();
                    break;
                }
                break;
            case 25:
                wf wfVar = (wf) this.c;
                int i26 = this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                ((ge4) wfVar.c).a(wfVar.b, i26, (ArrayList) wfVar.d);
                if (i26 != -4 && i26 < 0) {
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        Runnable runnable = (Runnable) be4.g.remove(Long.valueOf(((ee4) obj).c));
                        if (runnable != null) {
                            bm.g3(runnable);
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
                cqc cqcVar = (cqc) this.d;
                TLMethod_chatlists_getLeaveChatlistSuggestions tLMethod_chatlists_getLeaveChatlistSuggestions = new TLMethod_chatlists_getLeaveChatlistSuggestions();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tLMethod_chatlists_getLeaveChatlistSuggestions.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = i27;
                eVar2.getConnectionsManager().sendRequest(tLMethod_chatlists_getLeaveChatlistSuggestions, new aj7((Object) eVar2, i27, (Object) cqcVar, (byte) 7));
                break;
            default:
                ((View) this.d).postOnAnimation(new d33(this.c, this.b, (byte) 10));
                break;
        }
    }

    public /* synthetic */ um7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ um7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ um7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
