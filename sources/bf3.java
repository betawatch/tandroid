// default package

import android.os.Build;
import android.os.Bundle;
import android.view.Choreographer;
import android.widget.ImageView;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.EglBase;
import org.webrtc.EglBase10Impl;
import org.webrtc.EglBase14Impl;
import org.webrtc.EglRenderer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bf3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fua fuaVar;
        d94 d94Var;
        int i;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                lf3 lf3Var = (lf3) obj;
                if (lf3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (fuaVar = lf3Var.i) != null && fuaVar.b && (d94Var = lf3Var.a) != null) {
                    d94Var.h.c(10, null).b();
                    break;
                }
                break;
            case 1:
                ((pf3) obj).i.y();
                break;
            case 2:
                ky0[] ky0VarArr = (ky0[]) obj;
                ky0 ky0Var = ky0VarArr[0];
                if (ky0Var != null) {
                    ky0Var.dismiss();
                    ky0VarArr[0] = null;
                    break;
                }
                break;
            case 3:
                ms3 q = ms3.q(((k5) obj).a);
                q.getMessagesStorage().a.c(new is3(q, b2));
                break;
            case 4:
                ((qm3) obj).updateColors();
                break;
            case 5:
                ((xec) obj).updateColors();
                break;
            case 6:
                ((l9) obj).updateColors();
                break;
            case 7:
                ((rl3) ((ep2) obj).b).g0.setAlpha(1.0f);
                break;
            case 8:
                Bundle bundle = new Bundle();
                rl3 rl3Var = ((cl3) obj).a;
                i = ((e) rl3Var).currentAccount;
                bundle.putLong("user_id", ygc.h(i).e());
                bundle.putBoolean("my_profile", true);
                rl3Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 9:
                rl3 rl3Var2 = ((fl3) obj).I0;
                rl3Var2.showDialog(new dq8((e) rl3Var2, 9, true));
                rl3Var2.A0.setIsEditing(false);
                rl3Var2.d5(false);
                break;
            case 10:
                rl3 rl3Var3 = ((il3) obj).b;
                rl3Var3.A0.setIsEditing(true);
                rl3Var3.d5(true);
                break;
            case 11:
                sl3 sl3Var = (sl3) obj;
                sl3Var.a.a(!r0.f, true);
                ol.e3(sl3Var.f, 3000L);
                break;
            case 12:
                ((u2a) obj).W(false);
                break;
            case 13:
                s2a s2aVar = (s2a) obj;
                kj4 kj4Var = s2aVar.B0;
                if (kj4Var != null) {
                    ((wi3) kj4Var).i(false, null, s2aVar.z0, s2aVar.A0);
                    break;
                }
                break;
            case 14:
                qn3 qn3Var = (qn3) obj;
                qn3Var.c = nn3.d;
                qn3Var.J.clear();
                int i2 = qn3Var.G0;
                if (i2 >= 0 && i2 < qn3Var.b()) {
                    qn3Var.g(qn3Var.G0);
                }
                qn3Var.P();
                break;
            case 15:
                wn3 wn3Var = ((un3) obj).d;
                wn3Var.s = false;
                wn3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(wn3Var);
                wn3Var.G = 0L;
                dyc dycVar = (dyc) wn3Var;
                fyc fycVar = dycVar.M;
                if (fycVar.d == dycVar) {
                    fycVar.h();
                    break;
                }
                break;
            case 16:
                ((yn3) obj).c(null, null);
                break;
            case 17:
                ol.F3((vy1) obj);
                break;
            case 18:
                ((ws3) obj).a(false);
                break;
            case 19:
                ((jv3) obj).a();
                break;
            case 20:
                ol.u1(((gaa) obj).b.getEditText());
                break;
            case 21:
                ((nw3) obj).e();
                break;
            case 22:
                ((vw3) obj).removeSelfFromStack();
                break;
            case 23:
                ((EglBase10Impl.EglConnection) obj).lambda$new$0();
                break;
            case 24:
                ((EglBase14Impl.EglConnection) obj).lambda$new$0();
                break;
            case 25:
                ((EglRenderer) obj).renderFrameOnRenderThread();
                break;
            case 26:
                ((EglBase.EglConnection) obj).release();
                break;
            case 27:
                k11.u(((lx3) ((ev) obj).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 28:
                lx3 lx3Var = ((kx3) obj).a;
                lx3Var.n1.setVisibility(4);
                lx3Var.m1.setVisibility(4);
                ImageView imageView = lx3Var.s1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                break;
            default:
                wx3 wx3Var = (wx3) obj;
                ArrayList arrayList = wx3Var.y;
                ArrayList arrayList2 = wx3Var.x;
                if (wx3Var.r != 0) {
                    TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = new TLRPC.TL_sendMessageEmojiInteraction();
                    tL_sendMessageEmojiInteraction.msg_id = wx3Var.r;
                    tL_sendMessageEmojiInteraction.emoticon = wx3Var.w;
                    tL_sendMessageEmojiInteraction.interaction = new TLRPC.TL_dataJSON();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("v", 1);
                        JSONArray jSONArray = new JSONArray();
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("i", ((Integer) arrayList.get(i3)).intValue() + 1);
                            jSONObject2.put("t", ((Long) arrayList2.get(i3)).longValue() / 1000.0f);
                            jSONArray.put(i3, jSONObject2);
                        }
                        jSONObject.put("a", jSONArray);
                        tL_sendMessageEmojiInteraction.interaction.data = jSONObject.toString();
                        TLRPC.TL_messages_setTyping tL_messages_setTyping = new TLRPC.TL_messages_setTyping();
                        long j = wx3Var.K;
                        if (j != 0) {
                            tL_messages_setTyping.top_msg_id = (int) j;
                            tL_messages_setTyping.flags |= 1;
                        }
                        tL_messages_setTyping.action = tL_sendMessageEmojiInteraction;
                        tL_messages_setTyping.peer = zg7.s1(wx3Var.b).j1(wx3Var.J);
                        ConnectionsManager.getInstance(wx3Var.b).sendRequest(tL_messages_setTyping, null);
                        wx3Var.r = 0;
                        wx3Var.w = null;
                        wx3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                    } catch (JSONException e) {
                        wx3Var.r = 0;
                        wx3Var.w = null;
                        wx3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                        ve4.g(e, true);
                    }
                }
                wx3Var.E = null;
                break;
        }
    }
}
