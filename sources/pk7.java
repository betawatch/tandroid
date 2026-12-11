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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class pk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pk7(zx zxVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = zxVar;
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
                zk7 zk7Var = (zk7) this.c;
                int i = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (ca7.b4(message)) {
                        i = 5;
                    } else if (ca7.d5(message)) {
                        i = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = zk7Var.b;
                    if (i == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + ca7.B0(message)).stepThis().dispose();
                        break;
                    } else if (i == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + ca7.I1(zk7Var.currentAccount, message)).stepThis().dispose();
                        break;
                    } else if (i == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + ca7.B0(message)).stepThis().dispose();
                        break;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + ca7.B0(message)).stepThis().dispose();
                        zk7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + ca7.B0(message)).stepThis().dispose();
                        break;
                    }
                } catch (Exception e) {
                    zk7Var.p(e, true);
                    return;
                }
            case 1:
                int i2 = this.b;
                Context context = (Context) this.c;
                vy0[] vy0VarArr = (vy0[]) this.d;
                String str = li7.s1(i2).n4.j3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                v11.u(context, str);
                vy0VarArr[0].dismiss();
                break;
            case 2:
                int[] iArr = (int[]) this.c;
                int i3 = this.b;
                bf7 bf7Var = (bf7) this.d;
                iArr[0] = i3;
                bf7Var.run();
                break;
            case 3:
                o oVar = (o) this.c;
                String str2 = (String) this.d;
                int i4 = this.b;
                HashMap hashMap = new HashMap(oVar.v0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.v0[0].c.y);
                oVar.X0 = null;
                Utilities.g.b(new ad7((Object) oVar, (Object) arrayList, (Object) hashMap, (Object) str2, i4, (byte) 4));
                break;
            case 4:
                int i5 = this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                li7.s1(i5).k4(tL_chatInviteJoinResultWebView.users, false);
                kr0.b(i5).c(-chat.id, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                break;
            case 5:
                o oVar2 = (o) this.c;
                int i6 = this.b;
                ru ruVar = (ru) this.d;
                if (oVar2.J0 == i6 && oVar2.H0 != 0) {
                    ConnectionsManager.getInstance(oVar2.Y).cancelRequest(oVar2.H0, false);
                    oVar2.H0 = 0;
                }
                if (oVar2.O0 == ruVar) {
                    oVar2.O0 = null;
                    break;
                }
                break;
            case 6:
                zx zxVar = (zx) this.c;
                int i7 = this.b;
                int[] iArr2 = (int[]) this.d;
                zxVar.L = i7;
                zxVar.K = iArr2;
                zxVar.N.d0();
                break;
            case 7:
                int[] iArr3 = (int[]) this.c;
                int i8 = this.b;
                nu7[] nu7VarArr = (nu7[]) this.d;
                if (iArr3[0] >= 0) {
                    ConnectionsManager.getInstance(i8).cancelRequest(iArr3[0], true);
                    iArr3[0] = -1;
                }
                if (nu7VarArr[0] != null) {
                    ru7.f(i8).n(nu7VarArr[0], 62);
                    nu7VarArr[0] = null;
                    break;
                }
                break;
            case 8:
                a61 a61Var = (a61) this.c;
                a61Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                ru7.f(a61Var.a).k(128, new Object[0]);
                break;
            case 9:
                String str3 = (String) this.c;
                int i9 = this.b;
                vy0[] vy0VarArr2 = (vy0[]) this.d;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse(str3);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                gtc.g(LaunchActivity.I1, i9, tL_inputGroupCallSlug, false, null, null);
                vy0VarArr2[0].dismiss();
                break;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                break;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                break;
            case 12:
                hw1 hw1Var = (hw1) this.c;
                int i10 = this.b;
                zz zzVar = (zz) this.d;
                hw1Var.A0.A0(0, i10, null);
                if (!am.H3(zzVar)) {
                    zzVar.clearFocus();
                    zzVar.requestFocus();
                }
                am.g3(new wp1(zzVar, null == true ? 1 : 0), 100L);
                break;
            case 13:
                lu1 lu1Var = (lu1) this.c;
                mm1 mm1Var = (mm1) this.d;
                int i11 = this.b;
                ca7 messageObject = mm1Var.getMessageObject();
                hw1 hw1Var2 = lu1Var.a.R;
                hw1Var2.k(i11, messageObject.f1(), true, ca7.B0(messageObject.k) == hw1Var2.d7 ? 1 : 0, true, 0);
                break;
            case 14:
                w32 w32Var = (w32) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i12 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    w32Var.N = tL_webViewResultUrl.query_id;
                    w32Var.J.q(i12, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    am.f3(w32Var.h0);
                    break;
                }
                break;
            case 15:
                hzc.P0(this.b, (ewb) this.d, ((u52) this.c).getContext());
                break;
            case 16:
                v82 v82Var = (v82) this.c;
                int i13 = this.b;
                View view = (View) this.d;
                v82Var.k0 = 0;
                v82Var.j0 = i13;
                if (view instanceof btb) {
                    v82Var.i0((btb) view, true);
                    break;
                } else {
                    v82Var.K.g(v82Var.U0);
                    break;
                }
            case 17:
                oa2 oa2Var = (oa2) this.c;
                an anVar = (an) this.d;
                int i14 = this.b;
                Editable text = oa2Var.h.getText();
                int spanStart = text.getSpanStart(anVar);
                int spanEnd = text.getSpanEnd(anVar);
                int i15 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    oa2Var.h.getText().delete(spanStart, spanEnd);
                    la2 la2Var = oa2Var.h;
                    la2Var.setSelection(Math.min(i14 - i15, la2Var.getText().length()));
                    break;
                }
                break;
            case 18:
                cl3 cl3Var = (cl3) this.c;
                int i16 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                am3 am3Var = cl3Var.k0;
                ArrayList arrayList2 = am3Var.T1;
                if (arrayList2 != null && i16 >= 0 && i16 < arrayList2.size()) {
                    am3Var.T1.add(i16, dialog);
                    am3Var.f0[0].b(true);
                    break;
                }
                break;
            case 19:
                yl3 yl3Var = (yl3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i17 = this.b;
                zl3 zl3Var = yl3Var.h;
                am3 am3Var2 = yl3Var.i;
                am3Var2.U1 = true;
                am3Var2.getMessagesController().b(0, i17, dialog2.id);
                am3Var2.U1 = false;
                ArrayList W0 = am3Var2.getMessagesController().W0(0);
                int indexOf = W0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList W02 = am3Var2.getMessagesController().W0(1);
                    if (!W02.isEmpty() || indexOf != 1) {
                        am3Var2.V4(true, true);
                        zl3Var.y.D();
                        zl3Var.b(true);
                        am3Var2.I2();
                    }
                    if (W02.isEmpty()) {
                        W0.remove(0);
                        if (indexOf == 1) {
                            am3Var2.V4(true, true);
                            zl3Var.b(true);
                            am3Var2.I2();
                            break;
                        } else {
                            if (!am3Var2.T1.isEmpty()) {
                                am3Var2.T1.remove(0);
                            }
                            zl3Var.y.D();
                            zl3Var.b(true);
                            break;
                        }
                    }
                } else {
                    zl3Var.b(false);
                    break;
                }
                break;
            case 20:
                v4a v4aVar = (v4a) this.c;
                int i18 = this.b;
                String str4 = (String) this.d;
                int i19 = v4aVar.t0;
                v4aVar.r = null;
                if (i18 == v4aVar.e0) {
                    if (v4aVar.n >= 0) {
                        ConnectionsManager.getInstance(i19).cancelRequest(v4aVar.n, true);
                    }
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    tL_channels_searchPosts.hashtag = str4;
                    tL_channels_searchPosts.limit = 3;
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    v4aVar.n = ConnectionsManager.getInstance(i19).sendRequest(tL_channels_searchPosts, new wg7((Object) v4aVar, i18, (Object) str4, (byte) 4));
                    break;
                }
                break;
            case 21:
                int i20 = this.b;
                int[] iArr4 = (int[]) this.c;
                wp3 wp3Var = (wp3) this.d;
                ru7 f = ru7.f(i20);
                for (int i21 : iArr4) {
                    f.n(wp3Var, i21);
                }
                break;
            case 22:
                us3 us3Var = (us3) this.c;
                ca7 ca7Var = (ca7) this.d;
                int i22 = this.b;
                ArrayList arrayList3 = us3Var.H;
                TLRPC.Document F0 = ca7Var.F0();
                for (int i23 = 0; i23 < arrayList3.size(); i23++) {
                    TLRPC.Document F02 = ((ca7) arrayList3.get(i23)).F0();
                    if (F02 == null || (F0 != null && F02.id == F0.id)) {
                        arrayList3.remove(i23);
                        us3Var.getNotificationCenter().k(ru7.g5, new Object[0]);
                        if (i22 == 0) {
                            ru7.e().k(ru7.U4, 1, jh6.a0("MessageNotFound", null, 2131748279, new Object[0]));
                            break;
                        } else if (i22 == -1) {
                            LaunchActivity.E(2);
                            break;
                        }
                    }
                }
                break;
            case 23:
                l04 l04Var = (l04) this.c;
                vn6 vn6Var = (vn6) this.d;
                int i24 = this.b;
                e eVar = l04Var.Q2.i1;
                if (eVar instanceof hw1) {
                    hw1 hw1Var3 = (hw1) eVar;
                    hw1Var3.j6();
                    undoView = hw1Var3.N3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).M;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (vn6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) vn6Var.n(0)).id, Integer.valueOf(i24), 53);
                        break;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(vn6Var.m()), null, null);
                        break;
                    }
                }
                break;
            case 24:
                v34 v34Var = (v34) this.c;
                ce[] ceVarArr = (ce[]) this.d;
                int i25 = this.b;
                ce ceVar = ceVarArr[0];
                if (ceVar != null) {
                    ceVar.setOnCancelListener(new pu0(v34Var, i25, b));
                    ceVarArr[0].show();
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
                xkc xkcVar = (xkc) this.d;
                TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions tL_chatlists_getLeaveChatlistSuggestions = new TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_getLeaveChatlistSuggestions.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = i26;
                eVar2.getConnectionsManager().sendRequest(tL_chatlists_getLeaveChatlistSuggestions, new wg7((Object) eVar2, i26, (Object) xkcVar, (byte) 7));
                break;
            case 28:
                ((View) this.d).postOnAnimation(new t23(this.c, this.b, (byte) 11));
                break;
            default:
                e95 e95Var = (e95) this.c;
                p7d p7dVar = (p7d) this.d;
                int i27 = this.b;
                f95 f95Var = e95Var.c;
                if (f95Var.c(p7dVar, i27)) {
                    f95Var.f("invalid streaming JSON");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ pk7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ pk7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ pk7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
