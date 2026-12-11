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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kf3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kf3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qwa qwaVar;
        k94 k94Var;
        int i;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                uf3 uf3Var = (uf3) obj;
                if (uf3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (qwaVar = uf3Var.i) != null && qwaVar.b && (k94Var = uf3Var.a) != null) {
                    k94Var.h.c(10, null).b();
                    break;
                }
                break;
            case 1:
                ((yf3) obj).i.B();
                break;
            case 2:
                vy0[] vy0VarArr = (vy0[]) obj;
                vy0 vy0Var = vy0VarArr[0];
                if (vy0Var != null) {
                    vy0Var.dismiss();
                    vy0VarArr[0] = null;
                    break;
                }
                break;
            case 3:
                us3 q = us3.q(((k5) obj).a);
                q.getMessagesStorage().a.b(new qs3(q, b2));
                break;
            case 4:
                ((zm3) obj).updateColors();
                break;
            case 5:
                ((chc) obj).updateColors();
                break;
            case 6:
                ((n9) obj).updateColors();
                break;
            case 7:
                ((am3) ((ii2) obj).b).g0.setAlpha(1.0f);
                break;
            case 8:
                Bundle bundle = new Bundle();
                am3 am3Var = ((ll3) obj).a;
                i = ((e) am3Var).currentAccount;
                bundle.putLong("user_id", djc.h(i).e());
                bundle.putBoolean("my_profile", true);
                am3Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 9:
                am3 am3Var2 = ((ol3) obj).I0;
                am3Var2.showDialog(new os8((e) am3Var2, 9, true));
                am3Var2.A0.setIsEditing(false);
                am3Var2.e5(false);
                break;
            case 10:
                am3 am3Var3 = ((rl3) obj).b;
                am3Var3.A0.setIsEditing(true);
                am3Var3.e5(true);
                break;
            case 11:
                bm3 bm3Var = (bm3) obj;
                bm3Var.a.a(!r0.f, true);
                am.g3(bm3Var.f, 3000L);
                break;
            case 12:
                ((x4a) obj).W(false);
                break;
            case 13:
                v4a v4aVar = (v4a) obj;
                ak4 ak4Var = v4aVar.B0;
                if (ak4Var != null) {
                    ((gj3) ak4Var).i(false, null, v4aVar.z0, v4aVar.A0);
                    break;
                }
                break;
            case 14:
                yn3 yn3Var = (yn3) obj;
                yn3Var.c = vn3.d;
                yn3Var.J.clear();
                int i2 = yn3Var.G0;
                if (i2 >= 0 && i2 < yn3Var.b()) {
                    yn3Var.g(yn3Var.G0);
                }
                yn3Var.P();
                break;
            case 15:
                eo3 eo3Var = ((co3) obj).d;
                eo3Var.s = false;
                eo3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(eo3Var);
                eo3Var.G = 0L;
                l0d l0dVar = (l0d) eo3Var;
                m0d m0dVar = l0dVar.M;
                if (m0dVar.d == l0dVar) {
                    m0dVar.h();
                    break;
                }
                break;
            case 16:
                ((go3) obj).d(null, null);
                break;
            case 17:
                am.H3((az1) obj);
                break;
            case 18:
                ((et3) obj).a(false);
                break;
            case 19:
                ((rv3) obj).a();
                break;
            case 20:
                am.w1(((mca) obj).b.getEditText());
                break;
            case 21:
                ((vw3) obj).e();
                break;
            case 22:
                ((dx3) obj).removeSelfFromStack();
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
                v11.u(((tx3) ((ov) obj).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 28:
                tx3 tx3Var = ((sx3) obj).a;
                tx3Var.n1.setVisibility(4);
                tx3Var.m1.setVisibility(4);
                ImageView imageView = tx3Var.s1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                break;
            default:
                ey3 ey3Var = (ey3) obj;
                ArrayList arrayList = ey3Var.y;
                ArrayList arrayList2 = ey3Var.x;
                if (ey3Var.r != 0) {
                    TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = new TLRPC.TL_sendMessageEmojiInteraction();
                    tL_sendMessageEmojiInteraction.msg_id = ey3Var.r;
                    tL_sendMessageEmojiInteraction.emoticon = ey3Var.w;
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
                        long j = ey3Var.K;
                        if (j != 0) {
                            tL_messages_setTyping.top_msg_id = (int) j;
                            tL_messages_setTyping.flags |= 1;
                        }
                        tL_messages_setTyping.action = tL_sendMessageEmojiInteraction;
                        tL_messages_setTyping.peer = li7.s1(ey3Var.b).j1(ey3Var.J);
                        ConnectionsManager.getInstance(ey3Var.b).sendRequest(tL_messages_setTyping, null);
                        ey3Var.r = 0;
                        ey3Var.w = null;
                        ey3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                    } catch (JSONException e) {
                        ey3Var.r = 0;
                        ey3Var.w = null;
                        ey3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                        lf4.g(e, true);
                    }
                }
                ey3Var.E = null;
                break;
        }
    }
}
