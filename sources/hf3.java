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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class hf3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hf3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        awa awaVar;
        h94 h94Var;
        int i;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                rf3 rf3Var = (rf3) obj;
                if (rf3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (awaVar = rf3Var.i) != null && awaVar.b && (h94Var = rf3Var.a) != null) {
                    h94Var.h.c(10, null).b();
                    break;
                }
                break;
            case 1:
                ((vf3) obj).i.B();
                break;
            case 2:
                qy0[] qy0VarArr = (qy0[]) obj;
                qy0 qy0Var = qy0VarArr[0];
                if (qy0Var != null) {
                    qy0Var.dismiss();
                    qy0VarArr[0] = null;
                    break;
                }
                break;
            case 3:
                ss3 q = ss3.q(((k5) obj).a);
                q.getMessagesStorage().a.b(new os3(q, b2));
                break;
            case 4:
                ((wm3) obj).updateColors();
                break;
            case 5:
                ((tgc) obj).updateColors();
                break;
            case 6:
                ((n9) obj).updateColors();
                break;
            case 7:
                ((xl3) ((jp2) obj).b).g0.setAlpha(1.0f);
                break;
            case 8:
                Bundle bundle = new Bundle();
                xl3 xl3Var = ((il3) obj).a;
                i = ((e) xl3Var).currentAccount;
                bundle.putLong("user_id", uic.h(i).e());
                bundle.putBoolean("my_profile", true);
                xl3Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 9:
                xl3 xl3Var2 = ((ll3) obj).I0;
                xl3Var2.showDialog(new tr8((e) xl3Var2, 9, true));
                xl3Var2.A0.setIsEditing(false);
                xl3Var2.d5(false);
                break;
            case 10:
                xl3 xl3Var3 = ((ol3) obj).b;
                xl3Var3.A0.setIsEditing(true);
                xl3Var3.d5(true);
                break;
            case 11:
                yl3 yl3Var = (yl3) obj;
                yl3Var.a.a(!r0.f, true);
                ul.f3(yl3Var.f, 3000L);
                break;
            case 12:
                ((l4a) obj).W(false);
                break;
            case 13:
                j4a j4aVar = (j4a) obj;
                wj4 wj4Var = j4aVar.B0;
                if (wj4Var != null) {
                    ((cj3) wj4Var).h(false, null, j4aVar.z0, j4aVar.A0);
                    break;
                }
                break;
            case 14:
                wn3 wn3Var = (wn3) obj;
                wn3Var.c = tn3.d;
                wn3Var.J.clear();
                int i2 = wn3Var.G0;
                if (i2 >= 0 && i2 < wn3Var.b()) {
                    wn3Var.g(wn3Var.G0);
                }
                wn3Var.P();
                break;
            case 15:
                co3 co3Var = ((ao3) obj).d;
                co3Var.s = false;
                co3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(co3Var);
                co3Var.G = 0L;
                b0d b0dVar = (b0d) co3Var;
                c0d c0dVar = b0dVar.M;
                if (c0dVar.d == b0dVar) {
                    c0dVar.h();
                    break;
                }
                break;
            case 16:
                ((eo3) obj).d(null, null);
                break;
            case 17:
                ul.G3((az1) obj);
                break;
            case 18:
                ((ct3) obj).a(false);
                break;
            case 19:
                ((pv3) obj).a();
                break;
            case 20:
                ul.v1(((zba) obj).b.getEditText());
                break;
            case 21:
                ((tw3) obj).e();
                break;
            case 22:
                ((bx3) obj).removeSelfFromStack();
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
                q11.u(((rx3) ((kv) obj).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 28:
                rx3 rx3Var = ((qx3) obj).a;
                rx3Var.n1.setVisibility(4);
                rx3Var.m1.setVisibility(4);
                ImageView imageView = rx3Var.s1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                break;
            default:
                cy3 cy3Var = (cy3) obj;
                ArrayList arrayList = cy3Var.y;
                ArrayList arrayList2 = cy3Var.x;
                if (cy3Var.r != 0) {
                    TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = new TLRPC.TL_sendMessageEmojiInteraction();
                    tL_sendMessageEmojiInteraction.msg_id = cy3Var.r;
                    tL_sendMessageEmojiInteraction.emoticon = cy3Var.w;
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
                        long j = cy3Var.K;
                        if (j != 0) {
                            tL_messages_setTyping.top_msg_id = (int) j;
                            tL_messages_setTyping.flags |= 1;
                        }
                        tL_messages_setTyping.action = tL_sendMessageEmojiInteraction;
                        tL_messages_setTyping.peer = qh7.s1(cy3Var.b).j1(cy3Var.J);
                        ConnectionsManager.getInstance(cy3Var.b).sendRequest(tL_messages_setTyping, null);
                        cy3Var.r = 0;
                        cy3Var.w = null;
                        cy3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                    } catch (JSONException e) {
                        cy3Var.r = 0;
                        cy3Var.w = null;
                        cy3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                        if4.g(e, true);
                    }
                }
                cy3Var.E = null;
                break;
        }
    }
}
